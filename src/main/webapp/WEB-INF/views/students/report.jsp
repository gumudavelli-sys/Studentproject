<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Student-Course Report</title>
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
    <h1>Student–Course Report <small style="font-size:.9rem;color:#64748b;">(INNER JOIN)</small></h1>
  </div>

  <p style="margin-bottom:1rem;color:#64748b;font-size:.9rem;">
    This view uses a custom JPQL <code>INNER JOIN</code> query to combine Student and Course data.
  </p>

  <div class="card">
    <div class="table-wrapper">
      <table>
        <thead>
          <tr>
            <th>#</th>
            <th>Student Name</th>
            <th>Email</th>
            <th>Course Name</th>
            <th>Course Code</th>
            <th>Credits</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="row" items="${rows}" varStatus="s">
            <tr>
              <td>${s.count}</td>
              <td><strong>${row.studentName}</strong></td>
              <td>${row.email}</td>
              <td>${row.courseName}</td>
              <td><span class="badge">${row.courseCode}</span></td>
              <td>${row.credits}</td>
            </tr>
          </c:forEach>
          <c:if test="${empty rows}">
            <tr><td colspan="6" style="text-align:center;color:#64748b;">No data found.</td></tr>
          </c:if>
        </tbody>
      </table>
    </div>
  </div>
</div>
</body>
</html>
