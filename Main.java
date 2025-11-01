import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String args[]) {
        Scanner console = new Scanner(System.in);
        final String username = "average username";
        int attempts = 3;
        Random rand = new Random();
        
        System.out.println("BreadOS beta 0.1.5\nВсе хлебные крошки сохранены!\nВведите пароль для входа в учётную запись системы(" + username + ") или выключите ПК по команде PWR!");
        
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
                    System.out.println("1 - help\n2 - PWR - выключение\n3 - reset - небезопасное выключение\n4 - dir - каталог файлов\n5 - guess - угадай число\n6 - ver - версия КОС\n7 - xguess - угадай число, побольше\n8 - math - калькулятор\n9 - terminate - закончить исполнение файла");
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
                    System.out.println("список файлов: \ncommand.java\nguess.java\nxguess.java\ncalc.java");
                    break;
                }
                case "command.java" -> {
                    System.out.println("ОТКАЗАНО В ДОСТУПЕ");
                    break;
                }
                case "guess", "guess.java" -> {
                    guessGame(console, rand, 100);
                    break;
                }
                case "ver" -> {
                    System.out.println("версия консольной ОС: BreadOS beta 0.1.5\nсписок изменений: \n\nза всеми вопросами - @digidrogen_sulfur_tetraoxid!");
                    break;
                }
                case "xguess", "xguess.java" -> {
                    guessGame(console, rand, 10000);
                    break;
                }
                default -> {
                    System.out.println("неизвестная команда, повторите ввод");
                    break;
                }
                case "math", "calc.java" -> {
                	mathCalculator(console);
                	break;
                }
                case "terminate command.java" -> {
                	throw new RuntimeException("CRITICAL_PROCESS_TERMINATED\n®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ®ÜÚÓÉÞÞÍ®ÐÞÉÍÓÉÖÐ´ÅÖ´¶ØÇµ®©ÉÐÅßÆÁÍ©ÐÁÅ©Ú®ØÚÇÞÁÉ®É¼³²€¾«ÜÞ"); }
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
    
    public static void guessGame(Scanner console, Random rand, int max) {
        int number = rand.nextInt(max + 1);
        System.out.println("Игра угадай число! число загадано, диапазон: 0-" + max + ", для выхода введи exit");
        
        while(true) {
            try {
                String guess1 = console.nextLine();
                if(guess1.equals("exit") || guess1.equals("terminate guess.java") || guess1.equals("terminate xguess.java")) {
                	System.out.println("выход из игры...");
                	break;
                }
                int isCorrect = Integer.parseInt(guess1);
                
                if(isCorrect == number) {
                    System.out.println("ты выиграл! выход из игры в консоль...");
                    break;
                }
                else if(isCorrect < 0 || isCorrect > max) {
                    System.out.println("твоё предполагаемое число вне заданного диапазона!");
                }
                else if(isCorrect < number) {
                    System.out.println("твоё предполагаемое число меньше загаданного!");
                }
                else if(isCorrect > number) {
                    System.out.println("твоё предполагаемое число больше загаданного!");
                }
            }
            catch(NumberFormatException e) {
                System.out.println("введено не число!");
            }
        }
    }
    
    public static void mathCalculator(Scanner console) {
        System.out.println("как работает калькулятор:\nсначало вводите первое число(целое или дробь до 15 цифр) потом оператор(+, -, /, *, ^) и снова число\nесли нужен квадратный корень то сначало вводим число после этого оператор(sqrt) а второе число вводим любое от -2 млрд до 2 млрд");
        System.out.println("для выхода введите exit");
        while(true) {
        	double result = 0;
        	System.out.println("введите число или exit:");
        
        	try {
        		String number1 = console.nextLine();
        		if(number1.equals("exit") || number1.equals("terminate calc.java")) {
        			System.out.println("выход из калькулятора...");
        			break;
        		}
        		double Number1 = Double.parseDouble(number1);
        		
        		System.out.println("теперь введите оператор:");
        		String op = console.nextLine();
        		
        		if(op.equals("sqrt") && Number1 < 0) {
        			System.out.println("создатель из европы, а в европе отрицательные корни это ошибка!");
        			continue;
        		}
        		
        		if(op.equals("sqrt")) {
        			result = Math.sqrt(Number1);
        			System.out.println("квадратный корень " + Number1 + " = " + result);
        			continue;
        		}
        
        		System.out.println("введите второе число:");
        		String number2 = console.nextLine();
        		if(number2.equals("exit") || number2.equals("terminate calc.java")) {
        			System.out.println("выход из калькулятора...");
        			break;
        		}
        		double Number2 = Double.parseDouble(number2);
        
        			switch(op) {
        			case "+" -> result = Number1 + Number2;
        			case "-" -> result = Number1 - Number2;
        			case "*" -> result = Number1 * Number2;
        			case "/" -> {
        				if(Number2 == 0 ) {
        					System.out.println("на ноль делить нельзя!");
        				}
        				else {
        					result = Number1 / Number2;
        				}
        			}
        			case "^" -> result = Math.pow(Number1, Number2);
        		}
        		System.out.println(Number1 + " " + op + " " + Number2 + " = " + result);
       		}
        	catch(NumberFormatException e) {
        		System.out.println("это не число!");
        	}
        }
    }
}
