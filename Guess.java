import java.util.Random;
import java.util.Scanner;

public class Guess {
		public static void guessGame(Scanner console, Random rand, int max) {
	        int number = rand.nextInt(max + 1);
	        System.out.println("Игра угадай число! число загадано, диапазон: 0-" + max + ", для выхода введи exit");
	        
	        while(true) {
	            try {
	                String guess1 = console.nextLine();
	                if(guess1.equals("exit") || guess1.equals("terminate Guess.java")) {
	                	System.out.println("выход из игры...");
	                	break;
	                }
	                int isCorrect = Integer.parseInt(guess1);
	                
	                if(isCorrect == number) {
	                    System.out.println("\u001B[32m" + "ты выиграл! выход из игры в консоль..." + "\u001B[0m");
	                    break;
	                }
	                else if(isCorrect < 0 || isCorrect > max) {
	                    System.out.println("твоё предполагаемое число вне заданного диапазона!");
	                }
	                else if(isCorrect < number) {
	                    System.out.println("\u001B[33m" + "твоё предполагаемое число меньше загаданного!" + "\u001B[0m");
	                }
	                else if(isCorrect > number) {
	                    System.out.println("\u001B[33m" + "твоё предполагаемое число больше загаданного!" + "\u001B[0m");
	                }
	            }
	            catch(NumberFormatException e) {
	                System.out.println("\\u001B[91m" + "введено не число!");
	            }
	        }
		}
}
