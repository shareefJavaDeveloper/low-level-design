package snakeandladder.pojo;

public class Ladder extends BoardEntity{

    public Ladder(int start, int end){
        super(start, end);
        if(start>=end){
            throw new IllegalArgumentException("start - "+ start +" cannot be greater than end - "+ end +" for an ladder...");
        }
    }

}
