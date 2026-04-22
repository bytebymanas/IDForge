<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Batch ID Card Generator</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body class="app-bg">
<div class="brand-ribbon">
    <div class="container">
        <span>Batch ID Card Generator</span>
        <strong>Built for fast college and employee ID creation</strong>
    </div>
</div>

<nav class="navbar navbar-dark app-navbar">
    <div class="container">
        <span class="navbar-brand mb-0 h1">IDForge</span>
        <span class="navbar-tagline">Batch ID Card Generator System</span>
    </div>
</nav>

<main class="container py-5">
    <div class="row justify-content-center">
        <div class="col-lg-8 col-xl-7">
            <div class="form-panel">
                <div class="section-ribbon">Create batch IDs</div>
                <h1 class="h3 text-center mb-4">Generate ID Cards</h1>

                <% if (request.getAttribute("errorMessage") != null) { %>
                    <div class="alert alert-danger">
                        <%= request.getAttribute("errorMessage") %>
                    </div>
                <% } %>

                <form action="generate" method="post" enctype="multipart/form-data">
                    <div class="mb-3">
                        <label for="organizationName" class="form-label">Organization / College Name</label>
                        <input type="text" class="form-control" id="organizationName" name="organizationName"
                               placeholder="Example: ABC Institute of Technology" required>
                    </div>

                    <div class="mb-3">
                        <label for="userType" class="form-label">User Type</label>
                        <select class="form-select" id="userType" name="userType" required>
                            <option value="Student">Student</option>
                            <option value="Employee">Employee</option>
                        </select>
                    </div>

                    <div class="mb-3">
                        <label for="batchInput" class="form-label">Batch Input</label>
                        <textarea class="form-control batch-input" id="batchInput" name="batchInput" rows="7"
                                  placeholder="Manas Chhabra, 24BCS80394, CSE&#10;Rahul Sharma, 24BCS80395, IT" required></textarea>
                        <div class="form-text">Format: Name, ID, Branch. Enter one person per line.</div>
                    </div>

                    <div class="mb-3">
                        <label for="logo" class="form-label">Upload Logo (Optional)</label>
                        <input type="file" class="form-control" id="logo" name="logo" accept="image/*">
                    </div>

                    <div class="mb-4">
                        <label for="personPhotos" class="form-label">Upload Person Photos (Optional)</label>
                        <input type="file" class="form-control" id="personPhotos" name="personPhotos"
                               accept="image/*" multiple>
                        <div class="form-text">Select photos in the same order as the batch input lines.</div>
                    </div>

                    <button type="submit" class="btn btn-primary w-100 py-2">Generate ID Cards</button>
                </form>
            </div>
        </div>
    </div>
</main>

<footer class="app-footer">
    <div class="container">
        <span>Designed and Developed by</span>
        <strong>bytebymanas</strong>
    </div>
</footer>
</body>
</html>
