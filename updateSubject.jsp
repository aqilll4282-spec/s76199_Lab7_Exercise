<%-- 
    Document   : updateSubject
    Created on : 20 May 2026, 11:35:46 am
    Author     : DELL
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.lab.bean.SubjectBean"%>

<%

    SubjectBean s
            = (SubjectBean) request.getAttribute(
                    "subject");

%>

<html>
    <body>

        <form action="/Lab7_Exercise/SubjectServlet?action=update" method="post">

            <input type="hidden"
                   name="id"
                   value="<%=s.getId()%>">

            Subject Code:

            <input type="text"
                   name="subjectCode"
                   value="<%=s.getSubjectCode()%>">

            <br><br>

            Subject Name:

            <input type="text"
                   name="subjectName"
                   value="<%=s.getSubjectName()%>">

            <br><br>

            <input type="submit"
                   value="Update">

        </form>

    </body>
</html>