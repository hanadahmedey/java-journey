import java.util.Scanner;
public class scanner {
    public static void main(String[] args){
        Scanner st = new Scanner (System.in);
        System.out.println("Enter your first name");
        String name = st.nextLine();
        System.out.println("How old are you, " + name);
        String age = st.nextLine();
        System.out.println(age + " looks good on you");
        System.out.println("What is your hobby?");
        String hobby = st.nextLine();
        System.out.println(hobby + " is a nice hobby");



    

}}
