<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<c:set var="pageTitle" value="My applications"/>
<%@ include file="/WEB-INF/jsp/header.jspf" %>

<h1>My applications</h1>
<c:choose>
  <c:when test="${empty applications}">
    <p class="muted">You have not applied to any jobs yet. <a href="${ctx}/jobs">Browse jobs</a></p>
  </c:when>
  <c:otherwise>
    <table>
      <thead><tr><th>Job</th><th>Company</th><th>Applied on</th><th>Status</th></tr></thead>
      <tbody>
      <c:forEach var="a" items="${applications}">
        <tr>
          <td><c:out value="${a.jobTitle}"/></td>
          <td><c:out value="${a.company}"/></td>
          <td><fmt:formatDate value="${a.appliedAt}" pattern="dd MMM yyyy"/></td>
          <td><span class="badge st-${a.status}"><c:out value="${a.status}"/></span></td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/jsp/footer.jspf" %>
