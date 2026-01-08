import java.awt.*;
import javax.swing.*;

public class GameLogic {    
  BackGround bk;// create Background object
  int count;
  int count2;
  String text = "";
  
  blueCircle drop1;
  blueCircle drop2;
  blueCircle drop3;
  blueCircle drop4;
  
  pirpleCircle hit1;
  pirpleCircle hit2;
  pirpleCircle hit3;
  pirpleCircle hit4;
  pirpleCircle hit5;
  pirpleCircle hit6;
  pirpleCircle hit7;
  pirpleCircle hit8;
  
  public GameLogic() {
    // instantiates of notes & background
    bk = new BackGround();
	
	drop1 = new blueCircle(5,300,0,0);
	drop2 = new blueCircle(50,300,0,0);
	drop3 = new blueCircle(95,300,0,0);
	drop4 = new blueCircle(140,300,0,0);
	
	hit1 = new pirpleCircle(5,randInt(-300,-40),0,4);
	hit2 = new pirpleCircle(50,randInt(-300,-40),0,4);
	hit3 = new pirpleCircle(95,randInt(-300,-40),0,4);
	hit4 = new pirpleCircle(140,randInt(-300,-40),0,4);
	hit5 = new pirpleCircle(5,randInt(-300,-40),0,4);
	hit6 = new pirpleCircle(50,randInt(-300,-40),0,4);
	hit7 = new pirpleCircle(95,randInt(-300,-40),0,4);
	hit8 = new pirpleCircle(140,randInt(-300,-40),0,4);
  }
  
  public void gameLoop(){
    bk.drawBk();
	
	drop1.draw();
	drop2.draw();
	drop3.draw();
	drop4.draw();
	
	
//ball 1
	hit1.move();
	if(hit1.y>Game.height){
		hit1.y = randInt(-300,-40);
		count = 0;
	} 
	if(Keys.pressed[Keys.A] && hit1.y > drop1.y+20 && hit1.y < drop1.y+30){
		hit1.y = randInt(-300,-40);
		text = "Late!";
		//Game.canvas.drawString("Late!", 75, 100);
		count += 100;
	} 
	if(Keys.pressed[Keys.A] && hit1.y < drop1.y-20 && hit1.y > drop1.y-30){
		hit1.y = randInt(-300,-40);
		text = "Early!";
		count += 100;
	}
	if(Keys.pressed[Keys.A] && hit1.y >= drop1.y-20 && hit1.y <= drop1.y+20){
		hit1.y = randInt(-300,-40);
		text = "Perfect!";
		count += 200;
	}
	if(count>=0 && count<5000){
		hit1.dy = 4;
	}
	if(count>=5000 && count<10000){
		hit1.dy = 5;
	}
	if(count>=10000){
		hit1.dy = 6;
	}
		
	
//ball 2	
	hit2.move();
	if(hit2.y>Game.height){
		hit2.y = randInt(-300,-40);
		count = 0;
	} 
	if(Keys.pressed[Keys.S] && hit2.y > drop2.y+20 && hit2.y < drop2.y+30){
		hit2.y = randInt(-300,-40);
		text = "Late!";
		//Game.canvas.drawString("Late!", 75, 100);
		count += 100;
	} 
	if(Keys.pressed[Keys.S] && hit2.y < drop2.y-20 && hit2.y > drop2.y-30){
		hit2.y = randInt(-300,-40);
		text = "Early!";
		count += 100;
	}
	if(Keys.pressed[Keys.S] && hit2.y >= drop2.y-20 && hit2.y <= drop2.y+20){
		hit2.y = randInt(-300,-40);
		text = "Perfect!";
		count += 200;
	}
	if(count>=0 && count<5000){
		hit2.dy = 4;
	}
	if(count>=5000 && count<10000){
		hit2.dy = 5;
	}
	if(count>=10000){
		hit2.dy = 6;
	}
		
//ball 3
	hit3.move();
	if(hit3.y>Game.height){
		hit3.y = randInt(-300,-40);
		count = 0;
	} 
	if(Keys.pressed[Keys.K] && hit3.y > drop3.y+20 && hit3.y < drop3.y+30){
		hit3.y = randInt(-300,-40);
		text = "Late!";
		//Game.canvas.drawString("Late!", 75, 100);
		count += 100;
	} 
	if(Keys.pressed[Keys.K] && hit3.y < drop3.y-20 && hit3.y > drop3.y-30){
		hit3.y = randInt(-300,-40);
		text = "Early!";
		count += 100;
	}
	if(Keys.pressed[Keys.K] && hit3.y >= drop3.y-20 && hit3.y <= drop3.y+20){
		hit3.y = randInt(-300,-40);
		text = "Perfect!";
		count += 200;
	}
	if(count>=0 && count<5000){
		hit3.dy = 4;
	}
	if(count>=5000 && count<10000){
		hit3.dy = 5;
	}
	if(count>=10000){
		hit3.dy = 6;
	}
	

//ball 4	
	hit4.move();
	if(hit4.y>Game.height){
		hit4.y = randInt(-300,-40);
		count = 0;
	} 
	if(Keys.pressed[Keys.L] && hit4.y > drop4.y+20 && hit4.y < drop4.y+30){
		hit4.y = randInt(-300,-40);
		text = "Late!";
		//Game.canvas.drawString("Late!", 75, 100);
		count += 100;
	} 
	if(Keys.pressed[Keys.L] && hit4.y < drop4.y-20 && hit4.y > drop4.y-30){
		hit4.y = randInt(-300,-40);
		text = "Early!";
		count += 100;
	}
	if(Keys.pressed[Keys.L] && hit4.y >= drop4.y-20 && hit1.y <= drop4.y+20){
		hit4.y = randInt(-300,-40);
		text = "Perfect!";
		count += 200;
	}
	if(count>=0 && count<5000){
		hit4.dy = 4;
	}
	if(count>=5000 && count<10000){
		hit4.dy = 5;
	}
	if(count>=10000){
		hit4.dy = 6;
	}
	
//ball 5
	hit5.move();
	if(hit5.y>Game.height){
		hit5.y = randInt(-300,-40);
		count = 0;
	} 
	if(Keys.pressed[Keys.A] && hit5.y > drop1.y+20 && hit5.y < drop1.y+30){
		hit5.y = randInt(-300,-40);
		text = "Late!";
		//Game.canvas.drawString("Late!", 75, 100);
		count += 100;
	} 
	if(Keys.pressed[Keys.A] && hit5.y < drop1.y-20 && hit5.y > drop1.y-30){
		hit5.y = randInt(-300,-40);
		text = "Early!";
		count += 100;
	}
	if(Keys.pressed[Keys.A] && hit5.y >= drop1.y-20 && hit5.y <= drop1.y+20){
		hit5.y = randInt(-300,-40);
		text = "Perfect!";
		count += 200;
	}
	if(count>=0 && count<5000){
		hit5.dy = 4;
	}
	if(count>=5000 && count<10000){
		hit5.dy = 5;
	}
	if(count>=10000){
		hit5.dy = 6;
	}
	if(hit5.y>hit1.y-40 && hit5.y<=hit1.y+40){
		hit5.y = randInt(-300,-40);
	}
	
	//ball 6	
	hit6.move();
	if(hit6.y>Game.height){
		hit6.y = randInt(-300,-40);
		count = 0;
	} 
	if(Keys.pressed[Keys.S] && hit6.y > drop2.y+20 && hit6.y < drop2.y+30){
		hit6.y = randInt(-300,-40);
		text = "Late!";
		//Game.canvas.drawString("Late!", 75, 100);
		count += 100;
	} 
	if(Keys.pressed[Keys.S] && hit6.y < drop2.y-20 && hit6.y > drop2.y-30){
		hit6.y = randInt(-300,-40);
		text = "Early!";
		count += 100;
	}
	if(Keys.pressed[Keys.S] && hit6.y >= drop2.y-20 && hit6.y <= drop2.y+20){
		hit6.y = randInt(-300,-40);
		text = "Perfect!";
		count += 200;
	}
	if(count>=0 && count<5000){
		hit6.dy = 4;
	}
	if(count>=5000 && count<10000){
		hit6.dy = 5;
	}
	if(count>=10000){
		hit6.dy = 6;
	}
	if(hit6.y>hit2.y-40 && hit6.y<=hit2.y+40){
		hit6.y = randInt(-300,-40);
	}
		
//ball 7
	hit7.move();
	if(hit7.y>Game.height){
		hit7.y = randInt(-300,-40);
		count = 0;
	} 
	if(Keys.pressed[Keys.K] && hit7.y > drop3.y+20 && hit7.y < drop3.y+30){
		hit7.y = randInt(-300,-40);
		text = "Late!";
		//Game.canvas.drawString("Late!", 75, 100);
		count += 100;
	} 
	if(Keys.pressed[Keys.K] && hit7.y < drop3.y-20 && hit7.y > drop3.y-30){
		hit7.y = randInt(-300,-40);
		text = "Early!";
		count += 100;
	}
	if(Keys.pressed[Keys.K] && hit7.y >= drop3.y-20 && hit7.y <= drop3.y+20){
		hit7.y = randInt(-300,-40);
		text = "Perfect!";
		count += 200;
	}
	if(count>=0 && count<5000){
		hit7.dy = 4;
	}
	if(count>=5000 && count<10000){
		hit7.dy = 5;
	}
	if(count>=10000){
		hit7.dy = 6;
	}
	if(hit7.y>hit3.y-40 && hit7.y<=hit3.y+40){
		hit7.y = randInt(-200,-40);
	}
	

//ball 8	
	hit8.move();
	if(hit8.y>Game.height){
		hit8.y = randInt(-300,-40);
		count = 0;
	} 
	if(Keys.pressed[Keys.L] && hit8.y > drop4.y+20 && hit8.y < drop4.y+30){
		hit8.y = randInt(-300,-40);
		text = "Late!";
		//Game.canvas.drawString("Late!", 75, 100);
		count += 100;
	} 
	if(Keys.pressed[Keys.L] && hit8.y < drop4.y-20 && hit8.y > drop4.y-30){
		hit8.y = randInt(-300,-40);
		text = "Early!";
		count += 100;
	}
	if(Keys.pressed[Keys.L] && hit8.y >= drop4.y-20 && hit1.y <= drop4.y+20){
		hit8.y = randInt(-300,-40);
		text = "Perfect!";
		count += 200;
	}
	if(count>=0 && count<5000){
		hit8.dy = 4;
	}
	if(count>=5000 && count<10000){
		hit8.dy = 5;
	}
	if(count>=10000){
		hit8.dy = 6;
	}
	if(hit8.y>hit4.y-40 && hit8.y<=hit4.y+40){
		hit8.y = randInt(-300,-40);
	}
	
	//best score
	if(count2<count){
		count2 = count;
	}
	
	Game.canvas.drawString("Score: " + count,10,30);
	Game.canvas.drawString("Best Score: " + count2,10,15);
	Game.canvas.drawString(text, 75, 100);
	
	
  }



  // random #
  int randInt(int lower, int upper){
    int range = upper - lower + 1;
    return (int)(Math.random()*range) + lower;
  }


}
