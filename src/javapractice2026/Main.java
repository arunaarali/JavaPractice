package javapractice2026;


public class Main {

    public static void main(String[] args) {

        String str = "Programming";
        int count = 0;

        char [] input = str.toCharArray();

        System.out.println("Duplicate characters are: ");

        for(int i=0; i<input.length; i++){
            for(int j=i+1; j<input.length; j++){
                if(input[i] == input[j]){
                    count++;
                    System.out.println(input[i]);
                    break;
                }
            }

        }
    }
}

