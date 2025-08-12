package dev.thatuntil.hlo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class helloworldcontroller {
    @GetMapping("/hello")
    String sayhelo() {
        return "hello";
    }
    @GetMapping("/bye")
    String saybye() {
        return "bye!";
    }
}
