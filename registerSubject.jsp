<%-- 
    Document   : registerSubject
    Created on : 20 May 2026, 11:34:19 am
    Author     : DELL
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <body>

        <h2>Register Subject</h2>

        <form action="/Lab7_Exercise/SubjectServlet?action=add" method="post">

            Subject Code:

            <input type="text"
                   name="subjectCode">

            <br><br>

            Subject Name:

            <input type="text"
                   name="subjectName">

            <br><br>

            <input type="submit"
                   value="Register">

        </form>

    </body>
</html>
