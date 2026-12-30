package com.cfs.movie_management.service;


import com.cfs.movie_management.model.movie;
import com.cfs.movie_management.repo.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class movieService {

    private final MovieRepository movieRepository;

    public movieService(MovieRepository movieRepository)
    {
        this.movieRepository = movieRepository;
    }

    public List<movie> getAllMovies()
    {
       return movieRepository.getAllMovies();


    }

    public movie getMovieByID(Long id)
    {
        return movieRepository.getMovieID(id);
    }

    public movie addMovie(movie movie)
    {
        return movieRepository.saveMovie(movie);
    }

    public List<movie> searchByName(String name)
    {
        return movieRepository.searchByName(name);
    }



}
