package dev.thatuntil.hlo;

import dev.thatuntil.hlo.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepo extends JpaRepository<Todo, Long> {

}

