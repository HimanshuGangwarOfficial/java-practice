package dev.himanshu.designpatterns.SOLID.L.solution;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void letBirdsFly(List<FlyingBird> flyingBirds) {
        for(FlyingBird flyingBird: flyingBirds) {
            flyingBird.fly();
        }
    }

    public static void main(String[] args) {
        List<FlyingBird> flyingBirds = new ArrayList<FlyingBird>();
        flyingBirds.add(new Swan());
//        flyingBirds.add(new Penguin());  // It will not allow because Penguin is not a Flying Bird
        letBirdsFly(flyingBirds);
    }
}
