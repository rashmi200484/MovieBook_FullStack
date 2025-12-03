package com.fullstack.movieBook.controller;

import com.fullstack.movieBook.model.MovieList;
import com.fullstack.movieBook.services.MovieBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MovieBookController {

    @Autowired
    MovieBookService movieService;
    /*@GetMapping("/")
    public String home(){
        return "home";
    }*/
    @ResponseBody
    @GetMapping("/movieList")
    public List<MovieList> moviesList(){
        return movieService.getMovies();
          /*String[] movieList={"The Vampire Diaries","Stranger Things"};
        System.out.println("Hello Welcome to Movie Ticket Booking");
        System.out.println("Please find below Movie List:-");
        System.out.println("Movie 1:-" +movieList[0]);
        System.out.println(("Movie2:-"+movieList[1]));
        return movieList;*/
    }
}
