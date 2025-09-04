package Snake;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class Room {
    private static final Queue<KeyEvent> keyEvents = new ArrayBlockingQueue<>(100);
    private final static int width = 50;
    private final static int height = 20;
    private final Snake snake;
    private Mouse mouse;
    public static Room game;
    private final static JLabel[][] matrix = new JLabel[height][width];
    static JFrame frame = new JFrame("Silent Rider's the Snake");

    public Room(Snake snake) {
        this.snake = snake;
    }

    public static void main(String[] args) throws InterruptedException {
        Snake snake = new Snake(1, 1);
        snake.setDirection(SnakeDirection.DOWN);
        game = new Room(snake);
        game.createMouse();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        Font comic = new Font("Courier",Font.BOLD,29);

        frame.setLayout(new GridLayout(height,width));
        for(int h = 0; h < height; h++){
            for(int w = 0; w < width; w++){
                JLabel square = new JLabel();
                square.setOpaque(true);
                square.setFont(comic);
                frame.add(square);
                matrix[h][w] = square;
            }
        }
        frame.addKeyListener(new KeyListener() {
            public void keyTyped(KeyEvent e) {}
            public void keyReleased(KeyEvent e) {}
            public void keyPressed(KeyEvent e) {keyEvents.add(e);}
        });
        frame.setVisible(true);
        game.run();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Mouse getMouse() {
        return mouse;
    }

    public void run() throws InterruptedException{
        while(snake.isAlive()){
            if(hasKeyEvents()){
                KeyEvent event = getEventFromTop();
                if(event.getKeyCode() == KeyEvent.VK_ESCAPE ) return;
                if(event.getKeyCode() == KeyEvent.VK_W) snake.setDirection(SnakeDirection.UP);
                else if(event.getKeyCode() == KeyEvent.VK_S) snake.setDirection(SnakeDirection.DOWN);
                else if(event.getKeyCode() == KeyEvent.VK_A) snake.setDirection(SnakeDirection.LEFT);
                else if(event.getKeyCode() == KeyEvent.VK_D) snake.setDirection(SnakeDirection.RIGHT);
            }
            snake.move();
            paint();
            sleep();
        }
    }
    public void paint(){
        List<SnakeSection> sections = snake.getSections();
        for(JLabel [] rows: matrix){
            for(JLabel cell: rows){
                cell.setBackground(new Color(254,217,88));
                cell.setText("");
            }
        }
        if(snake.isAlive()){
            matrix[snake.getY()][snake.getX()].setBackground(Color.MAGENTA);
            matrix[snake.getY()][snake.getX()].setText("☺");
            matrix[snake.getY()][snake.getX()].setForeground(Color.BLACK);
        }
        else {
            matrix[snake.getY()][snake.getX()].setBackground(Color.BLACK);
            matrix[snake.getY()][snake.getX()].setText("");
        }
        for(int i = 1; i < sections.size(); i++)
            matrix[sections.get(i).getY()][sections.get(i).getX()].setBackground(new Color(237,145,88));
        matrix[mouse.getY()][mouse.getX()].setBackground(new Color(136,100,242));
        matrix[mouse.getY()][mouse.getX()].setText("☃");
        matrix[mouse.getY()][mouse.getX()].setForeground(Color.WHITE);
    }

    public void createMouse(){
        int x = (int)(Math.random() * width);
        int y = (int)(Math.random() * height);
        mouse = new Mouse(x,y);
    }

    public void eatMouse(){
        createMouse();
    }

    public void sleep() throws InterruptedException{
        int level = snake.getSections().size();
        int delay  = level < 15 ? 325 - ((level + level/5)*10) : 150;
        Thread.sleep(delay);
    }

    public boolean hasKeyEvents() {
        return !keyEvents.isEmpty();
    }

    public KeyEvent getEventFromTop() {
        return keyEvents.poll();
    }
}
