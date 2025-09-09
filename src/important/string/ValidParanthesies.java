package important.string;

public class ValidParanthesies {

    public static void main(String[] args) {
        System.out.println(isValid("({})"));
    }
    public  static boolean isValid(String s) {
        while(true){
            if(s.contains("()")){
                s=s.replace("()","");}
            else if(s.contains("{}")){
               s= s.replace("{}","");}
            else if(s.contains("[]")){
                s=s.replace("[]","");}
            else{
                return s.isEmpty();}
        }
    }
}
