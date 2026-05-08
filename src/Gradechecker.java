
public class Gradechecker {
    public static void main(String[] args) {
        int score = 5;
        if(score >= 80 && score <= 100){
            System.out.println("Excellent");
        }
        else if(score >= 60 && score <= 79){
            System.out.println("Good");
        }
        else if(score >= 50 && score <= 59) {
            System.out.println("Pass");
        }
        else {
            System.out.println("fail");
        }
    }
}