<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<c:set var="pageTitle" value="My jobs"/>
<%@ include file="/WEB-INF/jsp/header.jspf" %>

<h1>My jobs</h1>
<c:choose>
  <c:when test="${empty jobs}">
    <p class="muted">You have not posted any jobs yet. <a href="${ctx}/recruiter/post-job">Post your first job</a></p>
  </c:when>
  <c:otherwise>
    <table>
      <thead><tr><th>Title</th><th>Company</th><th>Location</th><th>Posted</th><th>Applicants</th><th></th></tr></thead>
      <tbody>
      <c:forEach var="j" items="${jobs}">
        <tr>
          <td><c:out value="${j.title}"/></td>
          <td><c:out value="${j.company}"/></td>
          <td><c:out value="${j.location}"/></td>
          <td><fmt:formatDate value="${j.postedAt}" pattern="dd MMM yyyy"/></td>
          <td><a href="${ctx}/recruiter/applicants?jobId=${j.id}">${j.applicantCount}</a></td>
          <td class="actions">
            <a class="btn small secondary" href="${ctx}/recruiter/applicants?jobId=${j.id}">View applicants</a>
            <form class="inline" method="post" action="${ctx}/recruiter/jobs"
                  onsubmit="return confirm('Delete this job and all its applications?');">
              <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
              <input type="hidden" name="jobId" value="${j.id}">
              <button type="submit" class="btn small danger">Delete</button>
            </form>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </c:otherwise>
</c:choose>

<%@ include file="/WEB-INF/jsp/footer.jspf" %>
