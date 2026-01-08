import java.awt.*;
import javax.swing.*;

class pirpleCircle{
  int x,y;
  int dx,dy;
  int diameter;// diameter?
  Image img;
  
  pirpleCircle(int x, int y, int dx,int dy){
    this.x = x;
    this.y = y;
    this.dx = dx;
    this.dy = dy;    
    this.img = new ImageIcon("purple-circle.png").getImage();
    // uses ImageIcon class of Graphics2D
  }
  
  void move(){
    //Move bomb down
    this.y += this.dy;
    draw();
  }
  
  void draw(){
    Game.canvas.drawImage(this.img,
                          this.x,
                          this.y,
                          40, //img width
                          40,//img height
                          null);   
  }
  
}