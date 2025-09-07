package snakeandladder.pojo;

public class Player {

    private int position;
    private String name;

    public Player(String name){
        this.name = name;
        this.position = 0;
    }

    public String getName(){
        return this.name;
    }

    public int getPosition(){
        return this.position;
    }

    public int setPosition(int position){
        this.position = position;
        return this.position;
    }

}
