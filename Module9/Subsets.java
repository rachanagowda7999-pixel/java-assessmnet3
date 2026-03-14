package Module9;

public class Subsets {

    static void subsets(String str, String ans){
        if(str.length()==0){
            System.out.println(ans);
            return;
        }

        subsets(str.substring(1), ans + str.charAt(0));
        subsets(str.substring(1), ans);
    }

    public static void main(String[] args) {
        subsets("abc","");
    }
}
