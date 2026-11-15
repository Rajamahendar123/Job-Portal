<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="pageTitle" value="Log in"/>
<%@ include file="/WEB-INF/jsp/header.jspf" %>

<div class="card narrow">
  <h1>Log in</h1>
  <c:if test="${not empty error}"><p class="errors"><c:out value="${error}"/></p></c:if>
  <form method="post" action="${ctx}/login">
    <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
    <label>Email
      <input type="email" name="email" required value="<c:out value='${email}'/>">
    </label>
    <label>Password
      <input type="password" name="password" required>
    </label>
    <button type="submit" class="btn">Log in</button>
  </form>
  <p class="muted">New here? <a href="${ctx}/register">Create an account</a></p>
</div>

<%@ include file="/WEB-INF/jsp/footer.jspf" %>
