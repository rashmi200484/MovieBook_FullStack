package com.fullstack.movieBook.dao;

import com.fullstack.movieBook.model.MovieList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieListDao extends JpaRepository<MovieList,Integer> {
}
