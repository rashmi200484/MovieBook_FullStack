package com.fullstack.movieBook.services;

import com.fullstack.movieBook.dao.MovieListDao;
import com.fullstack.movieBook.model.MovieList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieBookService {

    @Autowired
    private final MovieListDao repo;

    public MovieBookService(MovieListDao repo) {
        this.repo = repo;
    }
    public List<MovieList> getMovies() {
        return repo.findAll();

    }
}
