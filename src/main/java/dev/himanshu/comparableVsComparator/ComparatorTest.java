package dev.himanshu.comparableVsComparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorTest {
    public static void main(String[] args) {

        Player player1 = new Player(3, "Virat", 38);
        Player player2 = new Player(2, "Rohit", 40);
        Player player3 = new Player(1, "Sachin", 42);

        List<Player> playerList = new ArrayList<>();
        playerList.add(player1);
        playerList.add(player2);
        playerList.add(player3);

//        playerList.sort(new PlayerNameComparator());
//        playerList.sort(new PlayerRankingComparator());
//        System.out.println(playerList);


        /*
        * Java 8 way of creating Comparator
        * */

//        playerList.sort((o1,o2)->Integer.compare(o1.getRanking(), o2.getRanking()));
//        System.out.println(playerList);

//        playerList.sort(Comparator.comparingInt(Player::getRanking));
//        System.out.println(playerList);

        playerList.sort(Comparator.comparing(Player::getName));
        System.out.println(playerList);
    }
}
