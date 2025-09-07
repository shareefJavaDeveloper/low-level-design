package snakeandladder.pojo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {

    private int size;
    private List<BoardEntity> boardEntities;
    private Map<Integer, Integer> snakesAndLadders = null;

    public Board(int size, List<BoardEntity> boardEntities){
        this.size = size;
        this.boardEntities = boardEntities;

        snakesAndLadders = new HashMap<>(boardEntities.size());

        for(BoardEntity boardEntity : boardEntities){
            snakesAndLadders.put(boardEntity.getStart(), boardEntity.getEnd());
        }
    }

    public int getFinalPosition(){
        return size;
    }

    public int getFinalPosition(int position){
        return snakesAndLadders.getOrDefault(position, position);
    }

}
