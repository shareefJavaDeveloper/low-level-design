package snakeandladder;

import snakeandladder.pojo.*;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Game {

    private Dice dice;
    private Queue<Player> players;
    private Board board;
    private GameStatus GAME_STATUS;


    public Game(Builder builder){
        this.dice = builder.dice;
        this.players = builder.players;
        this.board = builder.board;
        GAME_STATUS = GameStatus.NOT_STARTED;
    }

    public void play(){

        if(players.size()<2){
            System.out.println("Cannot play with less than 2 players ...!");
            return;
        }

        GAME_STATUS = GameStatus.RUNNING;

        while(GAME_STATUS==GameStatus.RUNNING){

            Player currentPlayer = players.poll();

            takeTurn(currentPlayer);

            if(GAME_STATUS==GameStatus.RUNNING)
                players.add(currentPlayer);

        }

        System.out.println("snakeandladder.Game completed..!");
    }

    private void takeTurn(Player player) {

        int currentPosition = player.getPosition();

        System.out.printf("%s rolling the dice at current position %d\n", player.getName(), player.getPosition());

        int roll = dice.roll();
        System.out.printf("%s rolled the dice - %d\n", player.getName(), roll);

        int nextPosition = currentPosition + roll;

        if(nextPosition > board.getFinalPosition()){
            System.out.printf("%s rolled the dice and the next position is %d - Cannot move this player to next position as board size is exceeded - %d\n", player.getName(), nextPosition, board.getFinalPosition());
            return;
        }

        if(nextPosition== board.getFinalPosition()){
            System.out.printf("Hooray! %s reached the final square %d and won!\n", player.getName(), board.getFinalPosition());
            GAME_STATUS = GameStatus.FINISHED;
            return;
        }

        int finalPosition = board.getFinalPosition(nextPosition);

        if(nextPosition>finalPosition){ // snake
            System.out.printf("Oh no! %s was bitten by a snake 🐍 at %d and slid down to %d.\n", player.getName(), nextPosition, finalPosition);
        }

        if(nextPosition<finalPosition){ //ladder
            System.out.printf("Wow! %s found a ladder  at %d and climbed to %d\n", player.getName(), nextPosition, finalPosition);
        }

        System.out.printf("%s position after this turn is %d\n", player.getName(), currentPosition);
        player.setPosition(finalPosition);

        if(roll==6){
            System.out.printf("%s rolled a 6 and gets another turn!\n", player.getName());
            takeTurn(player);
        }

    }


    public static class Builder{

        private Dice dice;
        private Queue<Player> players;
        private Board board;

        public Builder setDice(Dice dice){
            this.dice = dice;

            return this;
        }

        public Builder setPlayers(List<String> players){
            Queue<Player> queue = new LinkedList<>();
            for(String player : players){
                queue.add(new Player(player));
            }
            this.players = queue;
            return this;
        }


        public Builder setBoard(int size, List<BoardEntity> boardEntities){

            this.board = new Board(size, boardEntities);
            return this;

        }

        public Game build(){

            if(dice==null || players == null || board == null){
                throw new IllegalArgumentException("Either dice/players/board is null");
            }

            return new Game(this);
        }

    }

}
