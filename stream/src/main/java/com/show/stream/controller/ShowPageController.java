package com.show.stream.controller;

import com.show.stream.model.Show;
import com.show.stream.repository.ShowRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ShowPageController {

    private final ShowRepository showRepository;

    public ShowPageController(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    @GetMapping("/watchlist")
    public String watchlist(Model model) {
        model.addAttribute("shows", showRepository.findAll());
        model.addAttribute("show", new Show()); // for the add form
        return "watchlist";
    }

    @PostMapping("/watchlist/add")
    public String addShow(@ModelAttribute Show show) {
        showRepository.save(show);
        return "redirect:/watchlist";
    }

    @GetMapping("/watchlist/delete/{id}")
    public String deleteShow(@PathVariable Long id) {
        showRepository.deleteById(id);
        return "redirect:/watchlist";
    }
}
