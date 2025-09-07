package snakeandladder;

import snakeandladder.pojo.BoardEntity;
import snakeandladder.pojo.Dice;
import snakeandladder.pojo.Ladder;
import snakeandladder.pojo.Snake;

import java.util.Arrays;
import java.util.List;

public class SnakeAndLadderDemoRunner {
    public static void run() {

        List<BoardEntity> boardEntities = Arrays.asList(
                new Snake(34, 10), new Snake(97,61),
                new Ladder(11,23), new Ladder(45,78)
        );

        Game game = new Game.Builder()
                .setBoard(100, boardEntities)
                .setDice(new Dice(1,6))
                .setPlayers(Arrays.asList("laxmi", "yousuf", "munneer"))
                .build();

        game.play();


    }
}