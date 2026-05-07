package org.example.it210_project.controller;

import org.example.it210_project.model.Movie;
import org.example.it210_project.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/movies")
public class AdminMovieController {
    @Autowired private MovieService movieService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("movies", movieService.getAllMovies()); // Lấy phim từ DB
        return "admin/movie-list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "admin/movie-add";
    }

    // LOGIC: Lưu phim mới từ Form vào DB
    @PostMapping("/add")
    public String handleAdd(@ModelAttribute Movie movie) {
        movieService.saveMovie(movie);
        return "redirect:/admin/movies";
    }

    // LOGIC: Xóa phim theo ID
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return "redirect:/admin/movies";
    }
}