/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.controller;

/**
 *
 * Ameera Balqis S74558
 */
import com.lab.bean.SubjectBean;
import com.lab.dao.SubjectDAO;
import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/SubjectServlet")

public class SubjectServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);

    }

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        HttpSession session
                = request.getSession();

        String matricNo
                = (String) session.getAttribute("matricNo");

        SubjectDAO dao
                = new SubjectDAO();

        if (action.equals("add")) {

            SubjectBean s
                    = new SubjectBean();

            s.setMatricNo(matricNo);

            s.setSubjectCode(
                    request.getParameter("subjectCode"));

            s.setSubjectName(
                    request.getParameter("subjectName"));

            dao.addSubject(s);

            response.sendRedirect(
                    "SubjectServlet?action=view");

        } else if (action.equals("view")) {

            ArrayList<SubjectBean> list
                    = dao.getSubjects(matricNo);

            request.setAttribute(
                    "subjectList",
                    list);

            RequestDispatcher rd
                    = request.getRequestDispatcher(
                            "viewSubject.jsp");

            rd.forward(request, response);

        } else if (action.equals("edit")) {

            int id
                    = Integer.parseInt(
                            request.getParameter("id"));

            SubjectBean s
                    = dao.getSubjectById(id);

            request.setAttribute(
                    "subject",
                    s);

            RequestDispatcher rd
                    = request.getRequestDispatcher(
                            "subject/updateSubject.jsp");

            rd.forward(request, response);

        } else if (action.equals("update")) {

            SubjectBean s
                    = new SubjectBean();

            s.setId(
                    Integer.parseInt(
                            request.getParameter("id")));

            s.setSubjectCode(
                    request.getParameter("subjectCode"));

            s.setSubjectName(
                    request.getParameter("subjectName"));

            dao.updateSubject(s);

            response.sendRedirect(
                    "SubjectServlet?action=view");

        } else if (action.equals("delete")) {

            int id
                    = Integer.parseInt(
                            request.getParameter("id"));

            dao.deleteSubject(id);

            response.sendRedirect(
                    "SubjectServlet?action=view");

        }

    }

}
