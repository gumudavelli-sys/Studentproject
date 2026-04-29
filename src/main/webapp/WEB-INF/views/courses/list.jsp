<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Courses – Student Course Manager</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css"/>
</head>
<body>

<nav>
  <a class="brand" href="${pageContext.request.contextPath}/">🎓 StudentCourse</a>
  <a href="${pageContext.request.contextPath}/students">Students</a>
  <a href="${pageContext.request.contextPath}/courses">Courses</a>
  <a href="${pageContext.request.contextPath}/students/report">Report</a>
</nav>

<div class="container">
  <div class="page-header">
    <h1>All Courses</h1>
    <a href="${pageContext.request.contextPath}/courses/new" class="btn btn-primary">+ New Course</a>
  </div>

  <c:if test="${not empty successMsg}">
    <div class="alert alert-success">${successMsg}</div>
  </c:if>

  <div class="card">
    <div class="table-wrapper">
      <table>
        <thead>
          <tr>
            <th>#</th><th>Course Name</th><th>Code</th><th>Credits</th><th>Description</th><th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="c" items="${courses}" varStatus="s">
            <tr>
              <td>${s.count}</td>
              <td><strong>${c.name}</strong></td>
              <td><span class="badge">${c.courseCode}</span></td>
              <td>${c.credits}</td>
              <td>${c.description}</td>
              <td>
                <a href="${pageContext.request.contextPath}/courses/edit/${c.id}" class="btn btn-warning btn-sm">✏ Edit</a>
              </td>
            </tr>
          </c:forEach>
          <c:if test="${empty courses}">
            <tr><td colspan="6" style="text-align:center;color:#64748b;">No courses found.</td></tr>
          </c:if>
        </tbody>
      </table>
    </div>
  </div>
</div>
</body>
</html>
