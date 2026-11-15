<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="pageTitle" value="Register"/>
<%@ include file="/WEB-INF/jsp/header.jspf" %>

<div class="card narrow">
  <h1>Create an account</h1>
  <c:if test="${not empty errors}">
    <ul class="errors">
      <c:forEach var="e" items="${errors}"><li><c:out value="${e}"/></li></c:forEach>
    </ul>
  </c:if>
  <form method="post" action="${ctx}/register">
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <label>Full name
      <input type="text" name="name" maxlength="100" required value="<c:out value='${name}'/>">
    </label>
    <label>Email
      <input type="email" name="email" maxlength="150" required value="<c:out value='${email}'/>">
    </label>
    <label>Password (at least 8 characters)
      <input type="password" name="password" minlength="8" maxlength="100" required>
    </label>
    <label>I am a
      <select name="role" required>
        <option value="SEEKER" ${role == 'SEEKER' || empty role ? 'selected' : ''}>Job seeker</option>
        <option value="RECRUITER" ${role == 'RECRUITER' ? 'selected' : ''}>Recruiter</option>
      </select>
    </label>
    <button type="submit" class="btn">Register</button>
  </form>
  <p class="muted">Already have an account? <a href="${ctx}/login">Log in</a></p>
</div>

<%@ include file="/WEB-INF/jsp/footer.jspf" %>
