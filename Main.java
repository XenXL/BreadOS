import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String args[]) {
        Scanner console = new Scanner(System.in);
        final String username = "average username";
        int attempts = 3;
        Random rand = new Random();
        
        System.out.println("BreadOS beta 0.2 azot\nВсе хлебные крошки сохранены!\nВведите пароль для входа в учётную запись системы(" + username + ") или выключите ПК по команде PWR!");
        
        String passwordIn = ""; 
        while(true) {
            if(attempts == 0) {
                console.close();
                throw new RuntimeException("попытки закончились, остановка программы...");
            }
            
            passwordIn = console.nextLine();
            
            if (powerOffChecker(passwordIn)) {
                System.out.println("ТЕПЕРЬ МОЖНО БЕЗОПАСНО ВЫКЛЮЧИТЬ ПК");
                console.close(); 
                return; 
            }
            
            if(passwordChecker(passwordIn)) {
                System.out.println("Добро пожаловать!");
                break;
            } else {
                attempts--;
                System.out.println("неверный пароль! осталось попыток: " + attempts);
            }
        }
        
        System.out.println("система примитивна, зато есть! Для вывода списка команд напишите help");
        commandLoop:    
        while(true) {
            String command = console.nextLine();
            
            switch(command) {
                case "help" -> {
                    System.out.println("1 - help\n2 - PWR - выключение\n3 - reset - небезопасное выключение\n4 - dir - каталог файлов\n5 - guess - угадай число\n6 - ver - версия КОС\n7 - xguess - угадай число, побольше\n8 - math - калькулятор\n9 - terminate - закончить исполнение файла\n10 - time - дата и время");
                    break;
                }
                case "PWR" -> {
                    System.out.println("ТЕПЕРЬ МОЖНО БЕЗОПАСНО ВЫКЛЮЧИТЬ ПК");
                    break commandLoop;
                }
                case "reset" -> {
                    console.close();
                    throw new RuntimeException("Небезопасное выключение...");
                }
                case "dir" -> {
                    System.out.println("список файлов: \nMain.java\nGuess.java\nCalculator.java\nTime.java");
                    break;
                }
                case "command.java" -> {
                    System.out.println("\\u001B[91m" + "ОТКАЗАНО В ДОСТУПЕ" + "\u001B[0m");
                    break;
                }
                case "guess", "guess.java" -> {
                    Guess.guessGame(console, rand, 100);
                    break;
                }
                case "xguess", "guess.java_x" -> {
                    Guess.guessGame(console, rand, 10000);
                    break;
                }
                case "ver" -> {
                    System.out.println("версия консольной ОС: BreadOS beta 0.2 azot\nсписок изменений: \nдобавлена память в калькулятор\nтеперь система разбита на файлы\nдобавлен time с датой и временем\nдобавлены цвета в выводе некоторых программ\nза всеми вопросами - @digidrogen_sulfur_tetraoxid!");
                    break;
                }
                case "math", "calculator.java" -> {
                	Calculator.mathCalculator(console);
                	break;
                }
                case "time", "time.java" -> {
                	Time.timeApp();
                	break;
                }
                case "terminate command.java" -> {
                	throw new RuntimeException("\\u001B[31m" + "CRITICAL_PROCESS_TERMINATED\n®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶\nØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼\n³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅß\nÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞ\nÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³\n²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ" + "\u001B[0m");
                }
                default -> {
                    System.out.println("bad command or file");
                    break;
                }
            }
        }
        
        console.close(); 
    } 
    
    public static boolean passwordChecker(String passwordIn) {
        final String passwordCorrect = "Хлебушек24680";
        return passwordIn.equals(passwordCorrect);
    }
    
    public static boolean powerOffChecker(String passwordIn) {
        final String powerOffCorrect = "PWR";
        return passwordIn.equals(powerOffCorrect);
    }
}