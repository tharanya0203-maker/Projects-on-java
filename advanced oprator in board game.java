import java.util.Scanner;

public class SnakeLadder {
    public static void main(String[] args) {
        int[] snakes = {16, 48, 62, 88, 95};
        int[] snakesTo = {6, 30, 19, 24, 56};
        int[] ladders = {2, 15, 28, 36, 51};
        int[] laddersTo = {38, 26, 44, 57, 67};
        int pos1 = 1, pos2 = 1;
        Scanner scan = new Scanner(System.in);

        while(pos1 < 100 && pos2 < 100) {
            int roll1 = ((int)(Math.random()*6)+1);
            pos1 += roll1;
            pos1 = pos1 > 100 ? pos1 - roll1 : pos1;
            for(int i=0;i<snakes.length;i++) pos1 = pos1==snakes[i]?snakesTo[i]:pos1;
            for(int i=0;i<ladders.length;i++) pos1 = pos1==ladders[i]?laddersTo[i]:pos1;
            System.out.println("You rolled " + roll1 + " - Your position: " + pos1);

            if(pos1>=100) break;

            int roll2 = ((int)(Math.random()*6)+1);
            pos2 += roll2;
            pos2 = pos2 > 100 ? pos2 - roll2 : pos2;
            for(int i=0;i<snakes.length;i++) pos2 = pos2==snakes[i]?snakesTo[i]:pos2;
            for(int i=0;i<ladders.length;i++) pos2 = pos2==ladders[i]?laddersTo[i]:pos2;
            System.out.println("Computer rolled " + roll2 + " - Computer position: " + pos2);
        }
        if(pos1>=100)
            System.out.println("You win!");
        else
            System.out.println("Computer wins!");
    }
}
