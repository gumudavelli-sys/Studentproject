<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Students – Student Course Manager</title>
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
    <h1>All Students</h1>
    <a href="${pageContext.request.contextPath}/students/new" class="btn btn-primary">+ Enroll Student</a>
  </div>

  <c:if test="${not empty successMsg}">
    <div class="alert alert-success">${successMsg}</div>
  </c:if>

  <div class="card">
    <div class="table-wrapper">
      <table>
        <thead>
          <tr>
            <th>#</th><th>Name</th><th>Email</th><th>Date of Birth</th><th>Course</th><th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="s" items="${students}" varStatus="st">
            <tr>
              <td>${st.count}</td>
              <td><strong>${s.firstName} ${s.lastName}</strong></td>
              <td>${s.email}</td>
              <td>${s.dateOfBirth}</td>
              <td><span class="badge">${s.course.courseCode}</span> ${s.course.name}</td>
              <td>
                <a href="${pageContext.request.contextPath}/students/edit/${s.id}" class="btn btn-warning btn-sm">✏ Edit</a>
              </td>
            </tr>
          </c:forEach>
          <c:if test="${empty students}">
            <tr><td colspan="6" style="text-align:center;color:#64748b;">No students found.</td></tr>
          </c:if>
        </tbody>
      </table>
    </div>
  </div>
</div>
</body>
</html>
