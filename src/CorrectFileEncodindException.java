public class CorrectFileEncodindException extends Exception{
    public CorrectFileEncodindException(String message){
        super(message);
    }
    public static void ValidateInput(String input) throws CorrectFileEncodindException{
        boolean f = input.equalsIgnoreCase("utf-8");
        if(f){
            System.out.println("Формат корректен");
        }
        else{
            throw new CorrectFileEncodindException("Некорректный формат кодировки, должен быть UTF-8");
        }
    }
}
