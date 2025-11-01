import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Введите кодировку файла(Должна быть UTF-8)");
        String input = in.nextLine().trim();
        try{
            CorrectFileEncodindException.ValidateInput(input);
        }
        catch (CorrectFileEncodindException e){
            System.out.println(e.getMessage());
        }

    }
}
