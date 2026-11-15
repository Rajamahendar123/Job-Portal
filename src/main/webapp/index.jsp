<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:if test="${not empty sessionScope.user}">
  <c:redirect url="${sessionScope.user.recruiter ? '/recruiter/jobs' : '/jobs'}"/>
</c:if>
<c:set var="pageTitle" value="Welcome"/>
<%@ include file="/WEB-INF/jsp/header.jspf" %>

<section class="hero">
  <h1>Find your next job, or your next hire</h1>
  <p>Job seekers search and apply. Recruiters post jobs and track every applicant.</p>
  <p>
    <a class="btn" href="${ctx}/register">Create an account</a>
    <a class="btn secondary" href="${ctx}/login">Log in</a>
  </p>
</section>

<%@ include file="/WEB-INF/jsp/footer.jspf" %>
