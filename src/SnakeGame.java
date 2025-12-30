import java.awt.*;// draws graphic components-font,dimension,color,canvas
import java.awt.event.*;//keyListener,ActionListener,mouse listener
import java.util.ArrayList;// stores snake body,score in a list
import java.util.Random;// to put random food bits on screen
import javax.swing.*;

public class SnakeGame extends JPanel implements ActionListener,KeyListener {
    private class Tile{
        int x;
        int y;
        Tile(int x,int y)
        {
            this.x=x;
            this.y=y;
        }

    }
    int boardWidth;
    int boardHeight;
    int tileSize=25;

    // reference variable-> Snake
    Tile snakeHead;
    ArrayList <Tile> snakeBody;

    // food->reference variable
    Tile food;
    Random random;

    //game logic
    Timer gameLoop;
    int velocityX;
    int velocityY;
    boolean gameOver=false;


    SnakeGame(int boardWidth,int boardHeight)// panel of snake game
    {
        this.boardWidth=boardWidth;
        this.boardHeight=boardHeight;
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.black);
        addKeyListener(this);
        setFocusable(true);

        snakeHead = new Tile(5, 5);// default position of snake head
        snakeBody= new ArrayList<Tile>(); 

        food= new Tile(10,10);// default position of snake food 
        random=new Random();
        placefood();

        velocityX=0;
        velocityY=0;

        gameLoop=new Timer(100, this);
        gameLoop.start();
        
    }
    
    public void paintComponent(Graphics g)// used to assign paint colors to components
    {
        super.paintComponent(g);
        draw(g);

    }

    public void draw(Graphics g)
    {
        // Grid
        // for(int i=0;i<boardWidth/tileSize;i++)
        // {
        //     //(x1,y1,x2,y2)
        //     g.drawLine(i*tileSize, 0,i*tileSize, boardHeight);// verticle line
        //     g.drawLine( 0, i*tileSize,boardWidth, i*tileSize);// horizontal line 
        // }

        //food
        g.setColor(Color.red);
       // g.fillRect(food.x*tileSize,food.y*tileSize,tileSize,tileSize);
        g.fill3DRect(food.x*tileSize,food.y*tileSize,tileSize,tileSize,true);

        //Snake head- green
        g.setColor(Color.green);
        //g.fillRect(snakeHead.x *tileSize, snakeHead.y * tileSize, tileSize, tileSize);// makes a filled rextangle of green color at positin 5,5 with width and height 25x25.
        // multiply the x and y position with tilesize for exact default position.
        g.fill3DRect(snakeHead.x *tileSize, snakeHead.y * tileSize, tileSize, tileSize,true);

        //snake body
        for(int i=0;i< snakeBody.size();i++)// iterates through array list
        {
            Tile snakePart = snakeBody.get(i);
            //g.fillRect(snakePart.x *tileSize, snakePart.y *tileSize, tileSize, tileSize);
            g.fill3DRect(snakePart.x *tileSize, snakePart.y *tileSize, tileSize, tileSize,true);
        }
        g.setFont(new Font("Arial",Font.PLAIN,18));
        if(gameOver)
        {
            g.setColor(Color.yellow);
            g.drawString("GAME OVER:"+ String.valueOf(snakeBody.size()), tileSize-18,tileSize);
        }
        else{
            g.drawString("SCORE:"+String.valueOf(snakeBody.size()),tileSize-18,tileSize);
        }

    }
    public void placefood()
    {
      food.x=random.nextInt(boardWidth/tileSize);  
      food.y=random.nextInt(boardHeight/tileSize);  
    }
    public boolean collision(Tile tile1,Tile tile2)
    {
        return tile1.x== tile2.x && tile1.y==tile2.y;
    }

    public void move()
    {
        // eat food
        if(collision(snakeHead, food))
        {
            snakeBody.add(new Tile(food.x,food.y));
            placefood();
        }

        // Snake body
        for(int i=snakeBody.size()-1;i>=0;i--)
        {
            Tile snakePart= snakeBody.get(i);
            if(i==0)
            {
                snakePart.x=snakeHead.x;
                snakePart.y=snakeHead.y;
            }
            else
            {
                Tile prevSnakePart=snakeBody.get(i-1);
                snakePart.x=prevSnakePart.x;
                snakePart.y=prevSnakePart.y;
            }  
            
        }

        //Snake head
        snakeHead.x +=velocityX;
        snakeHead.y +=velocityY;

        //game  over condition
        for(int i=0;i<snakeBody.size();i++)
        {
            Tile snakePart= snakeBody.get(i);
            //collide with the snake head
            if(collision(snakeHead, snakePart))
            {
                gameOver=true;
            }
        }
        if(snakeHead.x*tileSize<0|| snakeHead.x*tileSize>boardWidth|| snakeHead.y*tileSize<0||snakeHead.y*tileSize>boardHeight)
        {
            gameOver=true;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if(gameOver)
        {
            gameLoop.stop();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()== KeyEvent.VK_UP && velocityY!=1)
        {
            velocityX=0;
            velocityY=-1;
        }
        else if(e.getKeyCode()== KeyEvent.VK_DOWN && velocityY!=-1)
        {
            velocityX=0;
            velocityY=1;
        }
        else if(e.getKeyCode()== KeyEvent.VK_RIGHT && velocityX!=-1)
        {
            velocityX=1;
            velocityY=0;
        }
        else if(e.getKeyCode()==KeyEvent.VK_LEFT && velocityX!=1)
        {
            velocityX=-1;
            velocityY=0;
        }
    }

    // do not need these
    @Override
    public void keyTyped(KeyEvent e){}
    
    @Override
    public void keyReleased(KeyEvent e) {}

}
