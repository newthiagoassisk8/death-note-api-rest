package com.deathnote.demo.controller;
import com.deathnote.demo.dto.CreateHumanRequest;
import com.deathnote.demo.model.Human;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
public class HumanController {

    private final List<Human> humans = new ArrayList<>(List.of(
            new Human("Matsuda"),
            new Human("Aizawa"),
            new Human("Mogi"),
            new Human("Naomi Misora")
    ));

    @GetMapping("/humans")
    public List<Human> getHumans() {
        return humans;
    }
    @PostMapping("/humans")
    public Human createHuman(@RequestBody CreateHumanRequest request) {

        Human human = new Human(request.name());

        humans.add(human);

        return human;
    }
}