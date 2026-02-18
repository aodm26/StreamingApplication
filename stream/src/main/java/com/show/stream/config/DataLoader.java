package com.show.stream.config;

import com.show.stream.model.Show;
import com.show.stream.repository.ShowRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ShowRepository showRepository;

    public DataLoader(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    @Override
    public void run(String... args) {
        if (showRepository.count() == 0) {
            showRepository.save(new Show("Breaking Bad", "Netflix", 5, false));
            showRepository.save(new Show("The Boys", "Prime Video", 3, false));
            showRepository.save(new Show("Stranger Things", "Netflix", 4, true));
            showRepository.save(new Show("The Witcher", "Netflix", 3, false));
            showRepository.save(new Show("The Office", "Peacock", 9, true));
            showRepository.save(new Show("Succession", "Max", 4, true));
            showRepository.save(new Show("The Bear", "Hulu", 3, false));
            showRepository.save(new Show("Ted Lasso", "Apple TV", 3, true));
            showRepository.save(new Show("Severance", "Apple TV", 2, false));

        }
    }
}
