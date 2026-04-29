<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"    uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>${empty course.id ? 'New Course' : 'Edit Course'} – Student Course Manager</title>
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
    <h1>${empty course.id ? 'Add New Course' : 'Edit Course'}</h1>
    <a href="${pageContext.request.contextPath}/courses" class="btn btn-outline">← Back</a>
  </div>

  <c:if test="${not empty errorMsg}">
    <div class="alert alert-danger">${errorMsg}</div>
  </c:if>

  <div class="card">
    <c:choose>
      <c:when test="${empty course.id}">
        <c:set var="actionUrl" value="${pageContext.request.contextPath}/courses/save"/>
      </c:when>
      <c:otherwise>
        <c:set var="actionUrl" value="${pageContext.request.contextPath}/courses/update/${course.id}"/>
      </c:otherwise>
    </c:choose>

    <form:form method="post" action="${actionUrl}" modelAttribute="course">
      <div class="form-row">
        <div class="form-group">
          <form:label path="name">Course Name *</form:label>
          <form:input path="name" cssClass="form-control" placeholder="e.g. Data Structures"/>
          <form:errors path="name" cssClass="error-text"/>
        </div>
        <div class="form-group">
          <form:label path="courseCode">Course Code *</form:label>
          <form:input path="courseCode" cssClass="form-control" placeholder="e.g. CS101"/>
          <form:errors path="courseCode" cssClass="error-text"/>
        </div>
      </div>

      <div class="form-group">
        <form:label path="credits">Credits *</form:label>
        <form:input path="credits" cssClass="form-control" type="number" min="1" max="6"/>
        <form:errors path="credits" cssClass="error-text"/>
      </div>

      <div class="form-group">
        <form:label path="description">Description</form:label>
        <form:textarea path="description" cssClass="form-control" rows="3"
                       placeholder="Brief course description…"/>
      </div>

      <div class="form-actions">
        <button type="submit" class="btn btn-success">
          ${empty course.id ? '✔ Save Course' : '✔ Update Course'}
        </button>
        <a href="${pageContext.request.contextPath}/courses" class="btn btn-outline">Cancel</a>
      </div>
    </form:form>
  </div>
</div>
</body>
</html>
