package GuesserGame.java;

import java.util.Scanner;

class Guesser{
    int GuesserNum;
    public int GuesserNumb(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Guesser guess a number: ");
        GuesserNum = scan.nextInt();
        return GuesserNum;
    }
}

class Player{
    int PlayerNum;
    public int PlayerNumb(){
        Scanner scan = new Scanner(System.in);
        PlayerNum = scan.nextInt();
        return PlayerNum;
    }
}

class Umpire{
    int Guessernum;
    int Playernum1;
    int Playernum2;
    int Playernum3;
    public void CollectNumFromGuesser(){
        Guesser Gu=new Guesser();
        Guessernum = Gu.GuesserNumb();
    }
    public void CollectNumFromPlayers(){
        System.out.println("Player 1 guess a number: ");
        Player p1=new Player();

        System.out.println("Player 2 guess a number: ");
        Player p2=new Player();

        System.out.println("Player 3 guess a number: ");
        Player p3=new Player();

        Playernum1=p1.PlayerNumb();
        Playernum2=p2.PlayerNumb();
        Playernum3=p3.PlayerNumb();
    }

    public void Compare(){
        if (Guessernum==Playernum1){
            if(Guessernum==Playernum2 && Guessernum==Playernum3){
                System.out.println("All players won the game!");
            }
            else if(Guessernum==Playernum2){
                System.out.println("Player 1 and Player 2 won the game");
            }
            else if(Guessernum==Playernum3){
                System.out.println("Player 1 and Player 3 won the game");
            }
            else{
                System.out.println("Only Player 1 won the game");
            }
        }
        else if(Guessernum==Playernum2){
            if(Guessernum==Playernum3){
                System.out.println("Player 2 and Player 3 won the game");
            }
            else{
                System.out.println("Only Player 2 won the game");
            }
        }
        else if(Guessernum==Playernum3){
            System.out.println("Only Player 3 won the game");
        }
        else{
            System.out.println("None of the players won the game");
        }
    }
}


public class MyGuesserGame {
        public static void main(String[] args) {
        System.out.println("-----Game started-----");
        Umpire UM= new Umpire();
        UM.CollectNumFromGuesser();
        UM.CollectNumFromPlayers();
        UM.Compare();
        System.out.println("-----Game over-----");
    }

}
