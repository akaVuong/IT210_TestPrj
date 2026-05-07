package org.example.it210_project.service;

import org.example.it210_project.model.Movie;
import org.example.it210_project.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;

    // CORE-04: Lấy danh sách toàn bộ phim
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // CORE-04: Thêm hoặc cập nhật phim
    public Movie saveMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    // CORE-04: Xóa phim[cite: 1]
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
}