package com.idforge.servlet;

import com.idforge.model.Person;
import com.idforge.util.DBUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@WebServlet("/generate")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024,
        maxFileSize = 1024 * 1024 * 5,
        maxRequestSize = 1024 * 1024 * 10
)
public class IdCardServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String organizationName = request.getParameter("organizationName");
        String userType = request.getParameter("userType");
        String batchInput = request.getParameter("batchInput");
        String logoPath = saveLogoIfPresent(request);
        List<String> personPhotoPaths = savePersonPhotos(request);

        List<Person> people = parseBatchInput(batchInput, userType, personPhotoPaths);

        try {
            savePeopleToDatabase(people);
        } catch (SQLException e) {
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        request.setAttribute("organizationName", organizationName);
        request.setAttribute("userType", userType);
        request.setAttribute("logoPath", logoPath);
        request.setAttribute("people", people);

        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }

    private List<Person> parseBatchInput(String batchInput, String userType, List<String> personPhotoPaths) {
        List<Person> people = new ArrayList<>();

        if (batchInput == null || batchInput.trim().isEmpty()) {
            return people;
        }

        String[] lines = batchInput.split("\\r?\\n");

        for (String line : lines) {
            if (line.trim().isEmpty()) {
                continue;
            }

            String[] values = line.split(",");

            if (values.length >= 3) {
                String name = values[0].trim();
                String personId = values[1].trim();
                String branch = values[2].trim();
                String generatedId = generateUniqueId(userType);
                String photoPath = null;

                if (people.size() < personPhotoPaths.size()) {
                    photoPath = personPhotoPaths.get(people.size());
                }

                people.add(new Person(name, personId, branch, generatedId, photoPath));
            }
        }

        return people;
    }

    private String generateUniqueId(String userType) {
        String prefix = "ID";

        if (userType != null && !userType.trim().isEmpty()) {
            prefix = userType.trim().substring(0, Math.min(3, userType.trim().length())).toUpperCase();
        }

        String randomPart = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return prefix + "-" + randomPart;
    }

    private void savePeopleToDatabase(List<Person> people) throws SQLException {
        String sql = "INSERT INTO people (name, person_id, branch, generated_id, photo_path) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            for (Person person : people) {
                statement.setString(1, person.getName());
                statement.setString(2, person.getPersonId());
                statement.setString(3, person.getBranch());
                statement.setString(4, person.getGeneratedId());
                statement.setString(5, person.getPhotoPath());
                statement.addBatch();
            }

            statement.executeBatch();
        }
    }

    private String saveLogoIfPresent(HttpServletRequest request) throws IOException, ServletException {
        Part logoPart = request.getPart("logo");

        if (logoPart == null || logoPart.getSize() == 0) {
            return null;
        }

        String originalFileName = Paths.get(logoPart.getSubmittedFileName()).getFileName().toString();

        if (originalFileName.trim().isEmpty()) {
            return null;
        }

        String uploadFolderPath = request.getServletContext().getRealPath("/uploads");
        File uploadFolder = new File(uploadFolderPath);

        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs();
        }

        String safeFileName = System.currentTimeMillis() + "_" + originalFileName.replaceAll("[^a-zA-Z0-9._-]", "_");
        String fullFilePath = uploadFolderPath + File.separator + safeFileName;
        logoPart.write(fullFilePath);

        return "uploads/" + safeFileName;
    }

    private List<String> savePersonPhotos(HttpServletRequest request) throws IOException, ServletException {
        List<String> photoPaths = new ArrayList<>();

        for (Part part : request.getParts()) {
            if (!"personPhotos".equals(part.getName()) || part.getSize() == 0) {
                continue;
            }

            String originalFileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();

            if (originalFileName.trim().isEmpty()) {
                continue;
            }

            photoPaths.add(saveUploadedFile(part, request, "person_"));
        }

        return photoPaths;
    }

    private String saveUploadedFile(Part part, HttpServletRequest request, String prefix) throws IOException {
        String originalFileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();
        String uploadFolderPath = request.getServletContext().getRealPath("/uploads");
        File uploadFolder = new File(uploadFolderPath);

        if (!uploadFolder.exists()) {
            uploadFolder.mkdirs();
        }

        String safeFileName = prefix + System.currentTimeMillis() + "_"
                + originalFileName.replaceAll("[^a-zA-Z0-9._-]", "_");
        String fullFilePath = uploadFolderPath + File.separator + safeFileName;
        part.write(fullFilePath);

        return "uploads/" + safeFileName;
    }
}
