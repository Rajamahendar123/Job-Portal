<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<c:set var="pageTitle" value="Applicants"/>
<%@ include file="/WEB-INF/jsp/header.jspf" %>

<p><a href="${ctx}/recruiter/jobs">&larr; Back to my jobs</a></p>
<h1>Applicants for <c:out value="${job.title}"/></h1>
<p class="muted"><c:out value="${job.company}"/> &middot; <c:out value="${job.location}"/></p>

<c:choose>
  <c:when test="${empty applicants}">
    <p class="muted">Nobody has applied to this job yet.</p>
  </c:when>
  <c:otherwise>
    <table>
      <thead><tr><th>Name</th><th>Email</th><th>Applied on</th><th>Status</th><th>Update</th></tr></thead>
      <tbody>
      <c:forEach var="a" items="${applicants}">
        <tr>
          <td><c:out value="${a.seekerName}"/></td>
          <td><a href="mailto:<c:out value='${a.seekerEmail}'/>"><c:out value="${a.seekerEmail}"/></a></td>
          <td><fmt:formatDate value="${a.appliedAt}" pattern="dd MMM yyyy"/></td>
          <td><span class="badge st-${a.status}"><c:out value="${a.status}"/></span></td>
          <td>
            <form class="inline" method="post" action="${ctx}/recruiter/applicants">
              <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
              <input type="hidden" name="jobId" value="${job.id}">
              <input type="hidden" name="applicationId" value="${a.id}">
              <select name="status">
                <option value="APPLIED" ${a.status == 'APPLIED' ? 'selected' : ''}>Applied</option>
                <option value="SHORTLISTED" ${a.status == 'SHORTLISTED' ? 'selected' : ''}>Shortlisted</option>
                <option value="REJECTED" ${a.status == 'REJECTED' ? 'selected' : ''}>Rejected</option>
              </select>
              <button type="submit" class="btn small">Save</button>
            </form>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/jsp/footer.jspf" %>
