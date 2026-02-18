package com.show.stream.repository;

import com.show.stream.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ShowRepository extends JpaRepository<Show, Long> {

}
