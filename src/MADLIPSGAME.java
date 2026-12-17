import java.util.Scanner;

public class MADLIPSGAME{
    static void main() {
Scanner sc = new Scanner(System.in);

String adjective1;
String noun1;
String adjective2;
String verb;
String adjective3;


        System.out.print("Enter an adjective(description)");
        adjective1 = sc.nextLine();
        System.out.print("Enter noun:");
        noun1 = sc.nextLine();
        System.out.print("Enter an adjective(description)");
        adjective2 = sc.nextLine();
        System.out.print("Enter verb:");
        verb = sc.nextLine();
        System.out.print("Enter an adjective(description)");
        adjective3 = sc.nextLine();


        System.out.println("--------------------------------");
        System.out.print("Today I went a  "  + adjective1 + "  zoo");
        System.out.print(" In an exhibit, I saw a "+noun1+".");
        System.out.print(noun1 + " was "+adjective2 + " and " + verb + "!");
        System.out.print(" I was "+ adjective3 + " !");

    }
}
