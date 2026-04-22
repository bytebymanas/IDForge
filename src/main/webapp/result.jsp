<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Generated ID Cards</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/style.css" rel="stylesheet">
</head>
<body class="app-bg">
<div class="brand-ribbon no-print">
    <div class="container">
        <span>Generated Identity Cards</span>
        <strong>Ready to print, save, or share</strong>
    </div>
</div>

<nav class="navbar navbar-dark app-navbar no-print">
    <div class="container">
        <span class="navbar-brand mb-0 h1">IDForge</span>
        <div>
            <button onclick="window.print()" class="btn btn-light btn-sm">Print</button>
            <a href="index.jsp" class="btn btn-outline-light btn-sm ms-2">Create More</a>
        </div>
    </div>
</nav>

<main class="container py-5">
    <div class="text-center mb-4 no-print">
        <h1 class="h3">ID Cards Generated Successfully</h1>
        <p class="text-muted mb-0">Total cards: ${people.size()}</p>
    </div>

    <c:if test="${empty people}">
        <div class="alert alert-warning text-center no-print">
            No valid records found. Please enter records in this format: Name, ID, Branch.
        </div>
    </c:if>

    <div class="id-card-grid">
        <c:forEach var="person" items="${people}">
            <div class="id-card">
                <div class="id-card-header">
                    <c:if test="${not empty logoPath}">
                        <img src="${logoPath}" alt="Logo" class="id-logo">
                    </c:if>
                    <h2>${organizationName}</h2>
                    <span>${userType} Identity Card</span>
                </div>

                <c:if test="${not empty person.photoPath}">
                    <div class="person-photo-wrap">
                        <img src="${person.photoPath}" alt="${person.name}" class="person-photo">
                    </div>
                </c:if>

                <div class="id-card-body">
                    <h3>${person.name}</h3>
                    <p><strong>ID:</strong> ${person.personId}</p>
                    <p><strong>Branch:</strong> ${person.branch}</p>
                    <p><strong>Unique ID:</strong> ${person.generatedId}</p>
                </div>

                <div class="id-card-footer">
                    Authorized Signature
                </div>
            </div>
        </c:forEach>
    </div>
</main>

<footer class="app-footer no-print">
    <div class="container">
        <span>Designed and Developed by</span>
        <strong>bytebymanas</strong>
    </div>
</footer>
</body>
</html>
