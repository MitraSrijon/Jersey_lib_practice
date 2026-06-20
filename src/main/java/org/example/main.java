package org.example;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Path("/alleans")
public class main {

    //Creating object of reposittory
    Allean_Repository repo = new Allean_Repository();


    //Givees all the data present in database
    @GET
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public List<Allean> getName(){

        return repo.getAlleans();
    }

    //Gives all the value for the id given by the user
    @GET
    @Path("allean/{id}")
    public Allean getallean(@PathParam("id") int id){
        return repo.getAllean(id);
    }

    //Adding elements in database
    @POST
    @Path("/allean_add")
    public Allean createAllean(Allean a1){

        repo.create(a1);
        return a1;
    }

    //Updating thee eexisting values in database
    @PUT
    public Allean updateAllean(Allean a2){

        repo.updateAllean(a2);
        return a2;

    }

    //Delete the user from database
    @DELETE
    @Path("/allean/{id}")
    public void deleteAllean(@PathParam("id") int id){

        repo.deleteAllean(id);
    }


}
