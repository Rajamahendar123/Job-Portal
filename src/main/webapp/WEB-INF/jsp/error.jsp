<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="pageTitle" value="Something went wrong"/>
<%@ include file="/WEB-INF/jsp/header.jspf" %>

<div class="card narrow">
  <h1>
    <c:choose>
      <c:when test="${pageContext.errorData.statusCode == 403}">Access denied</c:when>
      <c:when test="${pageContext.errorData.statusCode == 404}">Page not found</c:when>
      <c:otherwise>Something went wrong</c:otherwise>
    </c:choose>
  </h1>
  <p class="muted">Please go back and try again.</p>
  <p><a class="btn" href="${ctx}/">Home</a></p>
</div>

<%@ include file="/WEB-INF/jsp/footer.jspf" %>
