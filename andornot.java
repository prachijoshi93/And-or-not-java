import java.util.Scanner;
public class andornot{
public static void main(String[]args){
Scanner scanner=new Scanner(System.in);
String username;
System.out.println("Enter your username");
username=scanner.nextLine();
// &&=AND
// ||=OR
// !=NOT

//USERNAME MUST BE BETWEEN 4-12 CHARACTER 
//USERNAME MUST NOT CONTAIN ANY SPACE ND UNDERSCORE

if(username.length()<4 || username.length()>12){
System.out.println("Username must be between 4-12 charachters");}
else if(username.contains( " " )|| username.contains("_")){
System.out.println("Username can't contain space or underscore");}
else{
    System.out.println("hello "+ username);
}
scanner.close();
}
}
