package com.deathnote.demo.model;
import java.util.ArrayList;
import java.util.List;

public class DeathNote {

    private List<Human> victims = new ArrayList<>(List.of(
            new Human("Touta Matsuda"),
            new Human("Shuichi Aizawa"),
            new Human("Kanzo Mogi"),
            new Human("Hideki Ide"),
            new Human("Hirokazu Ukita"),
            new Human("Soichiro Yagami"),
            new Human("Sayu Yagami"),
            new Human("Sachiko Yagami"),
            new Human("Naomi Misora"),
            new Human("Raye Penber"),
            new Human("Kyosuke Higuchi"),
            new Human("Kiyomi Takada"),
            new Human("Teru Mikami"),
            new Human("Watari"),
            new Human("Matt"),
            new Human("Hitoshi Demegawa")));

    public void write(Human human) {
        human.die();
        victims.add(human);
    }

    public List<Human> getVictims() {
        return List.copyOf(victims);
    }

}
