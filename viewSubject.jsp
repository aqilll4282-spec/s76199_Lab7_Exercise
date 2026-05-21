<%-- 
    Document   : viewSubject
    Created on : 20 May 2026, 11:34:53 am
    Author     : DELL
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%@page import="java.util.*"%>
<%@page import="com.lab.bean.SubjectBean"%>

<html>
    <body>

        <h2>Registered Subjects</h2>

        <a href="registerSubject.jsp">

            Add Subject

        </a>

        <table border="1">

            <tr>

                <th>ID</th>
                <th>Code</th>
                <th>Name</th>
                <th>Action</th>

            </tr>

            <%

                ArrayList<SubjectBean> list
                        = (ArrayList<SubjectBean>) request.getAttribute(
                                "subjectList");

                for (SubjectBean s : list) {

            %>

            <tr>

                <td><%=s.getId()%></td>

                <td><%=s.getSubjectCode()%></td>

                <td><%=s.getSubjectName()%></td>

                <td>

                    <a href="/Lab7_Exercise/SubjectServlet?action=edit&id=<%=s.getId()%>">

                        Update

                    </a>

                    |

                    <a href="/Lab7_Exercise/SubjectServlet?action=delete&id=<%=s.getId()%>">

                        Delete

                    </a>

                </td>

            </tr>

            <%

                }

            %>

        </table>

    </body>
</html>
