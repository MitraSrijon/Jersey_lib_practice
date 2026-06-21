package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Allean_Repository {

    Connection con = null;
    List<Allean> alleans = new ArrayList<>();


    // Creating the connection with database inside the constructor
    public Allean_Repository(){

        //initializing the connection tto database
        String url = "jdbc:mysql://localhost:3306/AllenRepository";
        String uname = "root";
        String passd = "G7@kP4#z";

        try {

            //Loading the Driver
            Class.forName("com.mysql.jdbc.Driver");

            //Creating Connection
            con = DriverManager.getConnection(url,uname,passd);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    //Getting all the values that are present in Database
    public List<Allean> getAlleans() {

        String q = "Select * from Allean";
        Statement stmt = null;
        try {
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(q);

            while (rs.next()){

                Allean a = new Allean();
                a.setId(rs.getInt(1));
                a.setName(rs.getString(2));
                a.setScore(rs.getInt(3));

                alleans.add(a);

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return alleans;
    }

    //Fetches data from database based on the ID given
    public Allean getAllean(int id){
        Allean a = new Allean();
        String q = "select * from Allean Where id = "+id;

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(q);
            if(rs.next()){

                a.setId(rs.getInt(1));
                a.setName(rs.getString(2));
                a.setScore(rs.getInt(3));

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return a;
    }

    //Adding elements in Database
    public void create(Allean a3){

        String q = "Insert into Allean(id, name, score) values (?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, a3.getId());
            ps.setString(2, a3.getName());
            ps.setInt(3,a3.getScore());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    //Updating the values in database
    public void updateAllean(Allean a2) {

        String q = "Update Allean set name = ?, score = ? where id = ? ";
        try {
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1,a2.getName());
            ps.setInt(2, a2.getScore());
            ps.setInt(3,a2.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    //Deleting the user from database
    public void deleteAllean(int id) {

        String q = "Delete from allean where id = "+id;
        try {
            PreparedStatement ps = con.prepareStatement(q);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
