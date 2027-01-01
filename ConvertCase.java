package CodingPractice;

public class ConvertCase {

    public static void main(String[] args) {
        String input = "sTriNgBUilDer";
        StringBuilder result = new StringBuilder();

        for(int i=0; i<input.length() ; i++){
            char ch = input.charAt(i);
            if(Character.isUpperCase(ch)){
                result.append(Character.toLowerCase(ch));
            }
            else if(Character.isLowerCase(ch)){
                result.append(Character.toUpperCase(ch));
            }
            else{
                result.append(ch);
            }
        }
        System.out.println(input);
        System.out.println(result);


    }
}
