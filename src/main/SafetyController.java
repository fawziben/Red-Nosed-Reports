package main;

public class SafetyController {
    public static boolean checkLine(String line){
        String[] numbers = line.split(" ");
        for (int i =1 ; i< numbers.length - 1 ; i++) {
            System.out.println(numbers.length);
            int a = Integer.parseInt(numbers[i-1]);
            int b = Integer.parseInt(numbers[i]);
            int c = Integer.parseInt(numbers[i+1]);

            if (((a - b) * (b - c) <= 0) || (Math.abs(a - b)>3) || (Math.abs(b - c)>3))  {
                return false;
            }
        }
        return true ;
    }
}
