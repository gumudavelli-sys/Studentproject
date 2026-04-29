<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"    uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>${empty student.id ? 'Enroll Student' : 'Edit Student'} – Student Course Manager</title>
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
    <h1>${empty student.id ? 'Enroll New Student' : 'Edit Student'}</h1>
    <a href="${pageContext.request.contextPath}/students" class="btn btn-outline">← Back</a>
  </div>

  <c:if test="${not empty errorMsg}">
    <div class="alert alert-danger">${errorMsg}</div>
  </c:if>

  <div class="card">
    <c:choose>
      <c:when test="${empty student.id}">
        <c:set var="actionUrl" value="${pageContext.request.contextPath}/students/save"/>
      </c:when>
      <c:otherwise>
        <c:set var="actionUrl" value="${pageContext.request.contextPath}/students/update/${student.id}"/>
      </c:otherwise>
    </c:choose>

    <form:form method="post" action="${actionUrl}" modelAttribute="student">
      <div class="form-row">
        <div class="form-group">
          <form:label path="firstName">First Name *</form:label>
          <form:input path="firstName" cssClass="form-control" placeholder="First name"/>
          <form:errors path="firstName" cssClass="error-text"/>
        </div>
        <div class="form-group">
          <form:label path="lastName">Last Name *</form:label>
          <form:input path="lastName" cssClass="form-control" placeholder="Last name"/>
          <form:errors path="lastName" cssClass="error-text"/>
        </div>
      </div>

      <div class="form-group">
        <form:label path="email">Email *</form:label>
        <form:input path="email" cssClass="form-control" type="email" placeholder="student@example.com"/>
        <form:errors path="email" cssClass="error-text"/>
      </div>

      <div class="form-group">
        <form:label path="dateOfBirth">Date of Birth</form:label>
        <form:input path="dateOfBirth" cssClass="form-control" type="date"/>
      </div>

      <div class="form-group">
        <label for="courseId">Course *</label>
        <select name="courseId" id="courseId" class="form-control" required>
          <option value="">-- Select a Course --</option>
          <c:forEach var="course" items="${courses}">
            <option value="${course.id}" ${course.id == selectedCourseId ? 'selected' : ''}>${course.courseCode} – ${course.name}</option>
          </c:forEach>
        </select>
      </div>

      <div class="form-actions">
        <button type="submit" class="btn btn-success">
          ${empty student.id ? '✔ Enroll Student' : '✔ Update Student'}
        </button>
        <a href="${pageContext.request.contextPath}/students" class="btn btn-outline">Cancel</a>
      </div>
    </form:form>
  </div>
</div>
</body>
</html>
