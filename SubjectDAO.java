/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.lab.dao;

/**
 *
 * Ameera Balqis S74558
 */

import com.lab.bean.SubjectBean;
import java.sql.*;
import java.util.ArrayList;

public class SubjectDAO {

    Connection con=null;

    public SubjectDAO(){

        con=DBConnection.getConnection();

    }

    //ADD

    public int addSubject(SubjectBean s){

        int status=0;

        try{

            PreparedStatement ps=
                    con.prepareStatement(
                    "insert into registered_subjects(matric_no,subject_code,subject_name) values(?,?,?)");

            ps.setString(1,s.getMatricNo());
            ps.setString(2,s.getSubjectCode());
            ps.setString(3,s.getSubjectName());

            status=ps.executeUpdate();

        }
        catch(Exception e){

            e.printStackTrace();

        }

        return status;

    }

    //VIEW

    public ArrayList<SubjectBean> getSubjects(String matricNo){

        ArrayList<SubjectBean> list=
                new ArrayList<>();

        try{

            PreparedStatement ps=
                    con.prepareStatement(
                    "select * from registered_subjects where matric_no=?");

            ps.setString(1,matricNo);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                SubjectBean s=
                        new SubjectBean();

                s.setId(rs.getInt("id"));
                s.setMatricNo(rs.getString("matric_no"));
                s.setSubjectCode(rs.getString("subject_code"));
                s.setSubjectName(rs.getString("subject_name"));

                list.add(s);

            }

        }
        catch(Exception e){

            e.printStackTrace();

        }

        return list;

    }

    //GET BY ID

    public SubjectBean getSubjectById(int id){

        SubjectBean s=
                new SubjectBean();

        try{

            PreparedStatement ps=
                    con.prepareStatement(
                    "select * from registered_subjects where id=?");

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                s.setId(rs.getInt("id"));
                s.setSubjectCode(rs.getString("subject_code"));
                s.setSubjectName(rs.getString("subject_name"));

            }

        }
        catch(Exception e){

            e.printStackTrace();

        }

        return s;
    }


    //UPDATE

    public int updateSubject(SubjectBean s){

        int status=0;

        try{

            PreparedStatement ps=
                    con.prepareStatement(
                    "update registered_subjects set subject_code=?,subject_name=? where id=?");

            ps.setString(1,s.getSubjectCode());
            ps.setString(2,s.getSubjectName());
            ps.setInt(3,s.getId());

            status=ps.executeUpdate();

        }
        catch(Exception e){

            e.printStackTrace();

        }

        return status;

    }


    //DELETE

    public int deleteSubject(int id){

        int status=0;

        try{

            PreparedStatement ps=
                    con.prepareStatement(
                    "delete from registered_subjects where id=?");

            ps.setInt(1,id);

            status=ps.executeUpdate();

        }
        catch(Exception e){

            e.printStackTrace();
        }

        return status;
    }


}
