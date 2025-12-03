package com.fullstack.movieBook.model;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Data  // No need to have getter/setter methods
@Entity
@Table(name = "movielist")
public class MovieList {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int movieid;
    String moviename;
    String screenname;
    String email;
    @Column(name = "availabletime")
    private List<Timestamp> availabletime;


}
