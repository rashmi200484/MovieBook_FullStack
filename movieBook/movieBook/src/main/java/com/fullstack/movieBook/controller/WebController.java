package com.fullstack.movieBook.controller;

import com.fullstack.movieBook.model.MovieList;
import com.fullstack.movieBook.services.MovieBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class WebController {
    @Autowired
    MovieBookService movieService;
    Model model;
    @GetMapping("/")
    public String home(){
        //List<MovieList> movies = movieService.getMovies();
        //model.addAttribute("movies", movies);    // send list to HTML
        return "home"; // home.html in templates folder
    }
}
