import java.util.Scanner;

public class Calculator {
	public static void mathCalculator(Scanner console) {
        System.out.println("как работает калькулятор:\nсначало вводите первое число(целое или дробь до 15 цифр) потом оператор(+, -, /, *, ^) и снова число\nесли нужен квадратный корень то сначало вводим число после этого оператор(sqrt)\nдля памяти введи число и после этого английскую M\nдля памяти ответа введи M после получения ответа\nдля выгруза введи M во время ввода числа");
        System.out.println("для выхода введите exit");
        double result = 0;
        double Memory = 0;

        while(true) {
            System.out.println("введите число или exit:");
            
            try {
                String number1 = console.nextLine();
                
                if(number1.equals("exit") || number1.equals("terminate Calculator.java")) {
                    System.out.println("выход из калькулятора...");
                    break;
                }
                
                if(number1.equalsIgnoreCase("M")) {
                    if(Memory != 0) {
                        number1 = String.valueOf(Memory);
                        System.out.println("Используется число из памяти: " + Memory);
                    } else {
                        System.out.println("память пустая!");
                        continue;
                    }
                }
                
                double Number1 = Double.parseDouble(number1);
                
                System.out.println("теперь введите оператор:");
                String op = console.nextLine();
                

                if(op.equals("exit") || op.equals("terminate Calculator.java")) {
                    System.out.println("выход из калькулятора...");
                    break;
                }
                
                if(op.equals("sqrt") && Number1 < 0) {
                    System.out.println("создатель из европы, а в европе отрицательные корни это ошибка!");
                    continue;
                }
                
                if(op.equals("sqrt")) {
                    result = Math.sqrt(Number1);
                    System.out.println("квадратный корень " + Number1 + " = " + result);
                    System.out.println("для сохранения в память введите M+, для продолжения - enter");
                    String next = console.nextLine();
                    if(next.equalsIgnoreCase("M+")) {
                        Memory = result;
                    }
                    continue;
                }
                
                System.out.println("введите второе число:");
                String number2 = console.nextLine();
                                
                if(number2.equals("exit") || number2.equals("terminate Calculator.java")) {
                    System.out.println("выход из калькулятора...");
                    break;
                }
                                
                if(number2.equalsIgnoreCase("M")) {
                    if(Memory != 0) {
                        number2 = String.valueOf(Memory);
                        System.out.println("Используется число из памяти: " + Memory);
                    } else {
                        System.out.println("память пустая!");
                        continue;
                    }
                }
                
                double Number2 = Double.parseDouble(number2);
                                
                switch(op) {
                    case "+" -> result = Number1 + Number2;
                    case "-" -> result = Number1 - Number2;
                    case "*" -> result = Number1 * Number2;
                    case "/" -> {
                        if(Number2 == 0) {
                            System.out.println("на ноль делить нельзя!");
                            continue;
                        } else {
                            result = Number1 / Number2;
                        }
                    }
                    case "^" -> result = Math.pow(Number1, Number2);
                    default -> {
                        System.out.println("неизвестный оператор!");
                        continue;
                    }
                }
                
                System.out.println(Number1 + " " + op + " " + Number2 + " = " + result);
                System.out.println("для сохранения в память введите M+, для продолжения - enter");
                String next = console.nextLine();
                if(next.equalsIgnoreCase("M+")) {
                    Memory = result; 
                }
                
            } catch(NumberFormatException e) {
                System.out.println("это не число!");
            }
        }
    }
}
