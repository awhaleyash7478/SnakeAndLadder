import java.util.Scanner;

import gameLogic.GameBoard;

public class UserRegistration 
{
    Scanner sc;
    public UserRegistration(Scanner sc)
    {
        this.sc=sc;
    }
    String name;
  public void registerUser()
  {
     int ch=0;

    System.out.println("----------Snake & Ladder------------");
    System.out.print("\nEnter your name: ");
    name=sc.nextLine();
   while (true) {
    
   
    System.out.println("1.Start          2.Exit");
    try {
        ch=sc.nextInt();
    } catch (Exception e) {
        System.out.println("Pls enter the valid choice");
    sc.nextLine();
        continue;
    }
       if(ch==1)
       {
       GameBoard gameObj=new GameBoard();
       gameObj.GameBoard();
        
       }else if(ch==2)
       {
        return ;
       }else 
       {
        System.out.println("Pls enter the valid choice");
        continue;
       }
       break;
}


   


  }
}