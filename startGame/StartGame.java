package startGame;
import gameLogic.*;
import java.util.Scanner;
import app.UserRegistration;

public class StartGame {
    Scanner sc;
    String name;
    Dice diceObj;
    public StartGame(Scanner sc)
    {
          diceObj=new Dice();
        this.sc=sc;
    }
    
    public void setName(String name)
    {
        this.name=name;
    }
    
     
   
      
    public void   play()
    {
      
        int ch=0;
        int counter=2;
        int ranNum=0;
     int compRes=0;
      
     while(true) {


         if (counter % 2 == 0) {
             System.out.println(name + " your turn...");
         } else {

             System.out.println("Computer's turn...");
             compRes=diceObj.rollDice();
             counter++;

             new GameBoard(sc).GameBoard(ranNum,compRes);
            // continue;

         }
         System.out.println("1.Roll the dice     2.exit");
         try {
             ch = sc.nextInt();
         } catch (Exception e) {
             System.out.println("Pls enter the valid choice");
             sc.nextLine();
             continue;
         }
         if (ch == 1) {

             ranNum = diceObj.rollDice();


             counter++;
         } else if (ch == 2) {
             return;
         } else {
             System.out.println("Pls enter the valid choice...");
             continue;
         }



         new GameBoard(sc).GameBoard(ranNum,compRes);
         System.out.println("hey eureka you found it");
     }

    }

}
