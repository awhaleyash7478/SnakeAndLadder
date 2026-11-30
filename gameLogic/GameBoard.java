package gameLogic;

import java.util.Scanner;

import startGame.StartGame;

public class GameBoard {
    Scanner sc;
    public GameBoard(Scanner sc)
    {
        this.sc=sc;
    }

    public void GameBoard()
    {
        
        int count=100;
        for(int i=1;i<=10;i++)
        {
       
             if(count<=10)
                {
                    count=1;
                     
                }
            System.out.println("+------+------+------+------+------+------+------+------+------+------+");
            for( int j=1;j<=10;j++)
            {
                 if(count==10)
                {
                    System.out.print("| "+count+"   ");
                 break;   
                }
                if(count==100)
                {
                    System.out.print("| "+count+"  ");
                }
                else if(count<10)
                {System.out.print("|  "+count+"   ");
                
                     
                     count++;
                    
                }
                else 
                {
                System.out.print("| "+count+"   ");
                
                }
                if(count>10)
               {
                count--;
            }
        }
      
            System.out.println("|");
        }
                        
               System.out.println("+------+------+------+------+------+------+------+------+------+------+");
            
            
    }

}
