import javax.swing.*;

public class App {
    public static void main(String[] args) throws Exception {
        int boardWidth=600;
        int boardHeight=boardWidth;

        JFrame frame=new JFrame("Snake");
        frame.setVisible(true);
        frame.setSize(boardWidth,boardHeight);
        frame.setLocationRelativeTo(null);// sets the window to the centre
        frame.setResizable(false);// not resizeable
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// the program exits whent he user presses X button

        SnakeGame snakeGame= new SnakeGame(boardWidth, boardHeight);
        frame.add(snakeGame);
        frame.pack();
        snakeGame.requestFocus();// snakeGame listens for key presses
    }
}
