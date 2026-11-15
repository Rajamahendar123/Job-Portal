<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="pageTitle" value="Post a job"/>
<%@ include file="/WEB-INF/jsp/header.jspf" %>

<div class="card">
  <h1>Post a job</h1>
  <c:if test="${not empty errors}">
    <ul class="errors">
      <c:forEach var="e" items="${errors}"><li><c:out value="${e}"/></li></c:forEach>
    </ul>
  </c:if>
  <form method="post" action="${ctx}/recruiter/post-job">
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <label>Job title
      <input type="text" name="title" maxlength="150" required value="<c:out value='${job.title}'/>">
    </label>
    <label>Company
      <input type="text" name="company" maxlength="100" required value="<c:out value='${job.company}'/>">
    </label>
    <label>Location
      <input type="text" name="location" maxlength="100" required value="<c:out value='${job.location}'/>">
    </label>
    <label>Salary (optional, for example 4 to 6 LPA)
      <input type="text" name="salary" maxlength="50" value="<c:out value='${job.salary}'/>">
    </label>
    <label>Description
      <textarea name="description" rows="8" maxlength="5000" required><c:out value="${job.description}"/></textarea>
    </label>
    <button type="submit" class="btn">Post job</button>
  </form>
</div>

<%@ include file="/WEB-INF/jsp/footer.jspf" %>
