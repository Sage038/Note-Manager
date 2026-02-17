import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class NoteApp{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int choice;

        while(true){
            System.out.println("\n =========== Notes Manager =============");
            System.out.println("1. Add Notes");
            System.out.println("2. View Notes");
            System.out.println("3. Exit");
            System.out.println("Enter Choice");

            choice = sc.nextInt(); 
            sc.nextLine(); //clear buffer
            
            //Add Note
            if(choice ==1){
                try{
                    FileWriter fw = new FileWriter("notes.txt",true); //append mode

                    System.out.println("Enter your note:");
                    String note = sc.nextLine();
                    fw.write(note + "\n");
                    fw.close();
                    System.out.println("Note saved");
                }catch(IOException e)
                {
                    System.out.println("Error savings note.");
                }
            }

            //view notes

            else if(choice == 2){
                try{
                    FileReader fr = new FileReader("notes.txt");
                    BufferedReader br = new BufferedReader(fr);

                    String line;
                    System.out.println("\n Your notes:");

                    while ((line = br.readLine()) != null) {
                        System.out.println(line);
                        
                    }
                    br.close();
                }
                catch(IOException e)
                {
                    System.out.println("No notes found");
                }
            }

            //exit

            else if(choice == 3){
                System.out.println("program ended:");
                break;
            }
            else{
                System.out.println("Invalid choice!");
            }


        }
        sc.close();
    }
}
