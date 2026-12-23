package com.FDE.recommendationEngine.controller;


import com.FDE.recommendationEngine.Service.MovieService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private MovieService movieService;

    public  MovieController(MovieService movieService){
        this.movieService = movieService;
    }


    @GetMapping("/search")
    public void search(@RequestParam String query){
        movieService.search(query);
    }


}
