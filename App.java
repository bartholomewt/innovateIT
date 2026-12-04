import java.util.*;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Branch 1");
        Scanner console = new Scanner(System.in);
        System.out.print("Total Points: ");
        int pointsPossible = console.nextInt();
        System.out.print(curve(pointsPossible));
    }
    public static String curve(int pointsPossible){
        String pointsAndPercent = "";
        for(int i = 0; i < pointsPossible; i++){
            double percent = (pointsPossible - (i+1))/(pointsPossible * .01);
            int fourDigit = (int)Math.round(percent);
            pointsAndPercent += ("" + (pointsPossible - (i+1)) + " " + fourDigit/100 + "." + fourDigit%100 + "\n");
        }
        return pointsAndPercent;
    }
}
