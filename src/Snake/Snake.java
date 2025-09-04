package Snake;

import java.util.ArrayList;
import java.util.List;

public class Snake {
    private final List<SnakeSection> sections;
    private boolean isAlive;
    private SnakeDirection direction;

    public Snake(int x, int y){
        sections = new ArrayList<>();
        SnakeSection head = new SnakeSection(x,y);
        sections.add(head);
        isAlive = true;
    }

    public List<SnakeSection> getSections() {
        return sections;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void setDirection(SnakeDirection direction) {
        this.direction = direction;
    }
    public int getX(){
        return sections.getFirst().getX();
    }
    public int getY(){
        return sections.getFirst().getY();
    }
    public void move(){
        if(!isAlive) return;
        switch (direction){
            case UP: move(0,-1);break;
            case RIGHT: move(1,0);break;
            case DOWN: move(0,1);break;
            case LEFT: move(-1,0);
        }
    }
    public void move(int x, int y){
        SnakeSection motion = new SnakeSection(sections.getFirst().getX()+x, sections.getFirst().getY()+y);
        checkBody(motion);
        checkBorders(motion);
        if (isAlive) {
            sections.addFirst(motion);
            if(motion.getX() == Room.game.getMouse().getX() && motion.getY() == Room.game.getMouse().getY())
                Room.game.eatMouse();
            else sections.removeLast();
        }
    }

    public void checkBorders(SnakeSection head){
        if(head.getX() < 0 || head.getX() >= Room.game.getWidth()) isAlive = false;
        if(head.getY() < 0 || head.getY() >= Room.game.getHeight()) isAlive = false;
    }

    public void checkBody(SnakeSection head){
        for(SnakeSection part: sections) if(part.equals(head)) isAlive = false;
    }
}

