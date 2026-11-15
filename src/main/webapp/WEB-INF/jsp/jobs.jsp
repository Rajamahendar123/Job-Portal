<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<c:set var="pageTitle" value="Browse jobs"/>
<%@ include file="/WEB-INF/jsp/header.jspf" %>

<h1>Browse jobs</h1>
<form class="search" method="get" action="${ctx}/jobs">
  <input type="text" name="q" placeholder="Title, company or keyword" value="<c:out value='${q}'/>">
  <input type="text" name="loc" placeholder="Location" value="<c:out value='${loc}'/>">
  <button type="submit" class="btn">Search</button>
</form>

<c:if test="${empty jobs}">
  <p class="muted">No jobs match your search.</p>
</c:if>

<c:forEach var="j" items="${jobs}">
  <article class="card job">
    <div class="job-head">
      <div>
        <h2><c:out value="${j.title}"/></h2>
        <p class="muted"><c:out value="${j.company}"/> &middot; <c:out value="${j.location}"/>
          <c:if test="${not empty j.salary}"> &middot; <c:out value="${j.salary}"/></c:if>
        </p>
      </div>
      <c:if test="${sessionScope.user.seeker}">
        <c:choose>
          <c:when test="${appliedIds.contains(j.id)}">
            <span class="badge st-APPLIED">Applied</span>
          </c:when>
          <c:otherwise>
            <form method="post" action="${ctx}/seeker/apply">
              <input type="hidden" name="csrfToken" value="${sessionScope.csrfToken}">
              <input type="hidden" name="jobId" value="${j.id}">
              <button type="submit" class="btn">Apply</button>
            </form>
          </c:otherwise>
        </c:choose>
      </c:if>
    </div>
    <p class="desc"><c:out value="${j.description}"/></p>
    <p class="muted small">Posted <fmt:formatDate value="${j.postedAt}" pattern="dd MMM yyyy"/></p>
  </article>
</c:forEach>

<%@ include file="/WEB-INF/jsp/footer.jspf" %>
