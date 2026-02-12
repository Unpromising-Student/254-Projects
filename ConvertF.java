import java.util.Scanner;
public class ConvertF {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        
        //**Convert Farenheit to cent*/
        System.out.print("What temperature, in Farenheit, would you like to convert? ");
        double tempFar = scanner.nextDouble();
        double tempCent = (tempFar - 32) * 5.0/9.0;       //**double tempCent = (tempFar - 32) * 5.0/9.0;
        System.out.println("The temperature, in Centigrade, is " + tempCent);
        scanner.close();}

    }