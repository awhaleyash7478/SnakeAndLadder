package gameLogic;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

import startGame.StartGame;

public class GameBoard {
    Scanner sc;
    public GameBoard(Scanner sc)
    {
        this.sc=sc;
    }

    HashSet<Integer> ladderStart = new HashSet<>(Arrays.asList(4, 13, 33, 42, 50, 62, 74));

HashSet<Integer> snakeStart = new HashSet<>(Arrays.asList(27, 40, 43, 54, 66, 89, 99));
    

    public void GameBoard()
    {
        
        int count=100;
        System.out.println("\n[End]");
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
                {
                     if(count==1)
                {
                    char val1='X';
                    char val2='O';
                    System.out.print("| "+val1+" "+val2+"  ");
                   
                    count++;

                }
                else 
                {
                    if(snakeStart.contains(count))
                {
                        System.out.print("| "+count+"S  ");
                        count++;
                  
                        

                }else if(ladderStart.contains(count)) 
                {
                        System.out.print("| "+count+"L   ");
                  count++;
                      
                }else 
                {
                    System.out.print("|  "+count+"   ");
                    count++;
                  
                }
                     
                    
                }   
                }
                else 
                {
                    if(snakeStart.contains(count))
                {
                        System.out.print("| "+count+"S  ");
                                          

                }else if(ladderStart.contains(count)) 
                {
                        System.out.print("| "+count+"L  ");
                  
                      
                }else 
                {
                System.out.print("| "+count+"   ");
                }
                }
                if(count>10)
               {
                count--;
            }
        }
      
            System.out.println("|");
        }
        
                        
               System.out.println("+------+------+------+------+------+------+------+------+------+------+");
            
             System.out.println("[Start]\n");
    }

}
