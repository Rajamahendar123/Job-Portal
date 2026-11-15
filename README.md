# Online Job Portal (Servlets, JSP, JDBC, MySQL)

A web version of the job portal. Job seekers register, search jobs and apply. Recruiters post jobs, see who applied and mark applicants as shortlisted or rejected.

**Tech stack:** Java 11, Servlets 4.0, JSP + JSTL, JDBC, MySQL 8, Apache Tomcat 9, Maven.

## 1. What you need installed

- JDK 11 or newer
- MySQL 8
- **Apache Tomcat 9** (this project uses the `javax.servlet` packages. Tomcat 10 and newer use `jakarta.servlet` and will not run it.)
- Maven (or Eclipse with its built-in Maven support)

## 2. Set up the database

1. Open MySQL Workbench or the `mysql` command line.
2. Run the file `sql/schema.sql`. It creates the `job_portal` database and three tables.
3. Open `src/main/resources/db.properties` and put your MySQL username and password.

## 3. Run it

**Eclipse (Enterprise Java edition):**
1. File > Import > Maven > Existing Maven Projects, choose this folder.
2. Right click the project > Run As > Run on Server > Tomcat v9.0.
3. Open http://localhost:8080/job-portal/ (the context path may differ, check the URL Eclipse shows).

**Command line:**
1. `mvn clean package` creates `target/job-portal.war`.
2. Copy the WAR into Tomcat's `webapps` folder and start Tomcat.
3. Open http://localhost:8080/job-portal/

## 4. Try it

1. Register one account as a **Recruiter** and one as a **Job seeker** (use two different browsers or a private window).
2. As the recruiter, post a job.
3. As the seeker, search for it and click Apply.
4. As the recruiter, open "View applicants" and change the status. The seeker sees it under "My applications".

## 5. How the code is organised

| Layer | Folder | What it does |
|---|---|---|
| Model | `model/` | Plain Java classes: `User`, `Job`, `Application` |
| DAO | `dao/` | All SQL lives here. JDBC with `PreparedStatement` and try-with-resources |
| Servlets (controllers) | `servlet/` | Read the request, call a DAO, forward to a JSP or redirect |
| Filters | `filter/` | `AuthFilter` checks login and role. `CsrfFilter` checks the form token |
| Views | `webapp/WEB-INF/jsp/` | JSP pages with JSTL. Not reachable by direct URL, only through servlets |
| Utilities | `util/` | `DBUtil` (connections), `PasswordUtil` (hashing), `Validation` |

A request flows like this: browser > filters > servlet > DAO > MySQL, then back through the servlet to a JSP that renders the HTML.

## 6. Things worth knowing for interviews

- **SQL injection:** every query uses `PreparedStatement` with `?` parameters.
- **Passwords** are hashed with salted PBKDF2, never stored as plain text.
- **XSS:** every value shown in a JSP goes through `<c:out>`, which escapes HTML.
- **Sessions:** the login stores the `User` in the `HttpSession`, and the session id is changed after login.
- **CSRF:** every POST form carries a hidden token checked by `CsrfFilter`.
- **Role-based access:** `/seeker/*` pages are for seekers and `/recruiter/*` pages for recruiters. A recruiter can only see applicants of their own jobs, and the DAO also checks ownership in the SQL.
- **Database design:** foreign keys with `ON DELETE CASCADE`, and a unique key on (job, seeker) so nobody can apply twice.
- **Post/Redirect/Get:** after a successful POST the servlet redirects, so refreshing the page does not resubmit the form.

## 7. Ideas to extend it later

- Connection pooling (HikariCP or a Tomcat JNDI DataSource) instead of one connection per query
- Resume upload for applicants
- Pagination on the job list
- Move to Spring Boot to see how a framework replaces the servlet and DAO boilerplate
