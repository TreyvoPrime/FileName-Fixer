import java.util.Scanner;
import java.io.File;
public static void main(String[] args) {
    String directoryPath = "";
    String decision;
    boolean directoryExistCheck= true;
    System.out.println("--BULK FILE RENAMER--");
    Scanner input = new Scanner(System.in);
    System.out.println("Enter the directory path: where your files are located");
    directoryPath = input.nextLine();
    File folderchoice = new File(directoryPath);
    while (directoryExistCheck)
     if (folderchoice.exists() && folderchoice.isDirectory()) {
        System.out.println("Path detected");
        directoryExistCheck = false;
     } else {
        System.out.println("Path not detected, please enter a path again:");
        directoryPath = input.nextLine();
        directoryExistCheck = true;
     }
    System.out.println("The Directory path is set to:" + directoryPath);
    System.out.println("What to do with your files:");
    System.out.println("1. add a prefix: ");
    System.out.println("2. Replace text in a file:");
    System.out.println("3. Create a number Sequence: ");
    decision = input.nextLine();
    if (decision.equals("1")) {

    }

}