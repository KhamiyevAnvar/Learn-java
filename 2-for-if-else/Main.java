// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.Scanner;
import java.time.Year;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

class Main {
    public static void main(String[] args) {

        // Tapşırıq 11. Verilmiş ədədin vurma cədvəlini çıxart.

        // Scanner scanner = new Scanner(System.in);

        // System.out.println("Number :");
        // int num = scanner.nextInt();
       
        // for(int i = 1;i<=10; i++){
        //     int hasil = i * num;
        //     System.out.println(num +" * "+ i +" = "+ hasil);
        // }

        // 

        // Tapşırıq 12. Ədədin faktorialını hesabla.
        // Scanner scanner = new Scanner(System.in);

        // System.out.println("Number :");
        // int num = scanner.nextInt();
        // int faktorial = 1;
        // for(int i = 1;i<=num; i++){
        //    faktorial*=i;
        // }

        // System.out.println(faktorial);
        
        // 
        
        // Tapşırıq 13. Ədədin rəqəmlərinin cəmini tap.
        // Scanner scanner = new Scanner(System.in);

        // System.out.println("Number :");
        // int num = scanner.nextInt();
        // int uzunluq = String.valueOf(num).length();
        // int cem = 0;

        // for(int i = 1;i<=uzunluq; i++){
        //     int qaliq =  num % 10;
        //     num =  num / 10;
        //     cem+=qaliq;
        // }
        
        // System.out.println(cem);

        // 

        // Tapşırıq 14. Ədədin tərsini tap. Məsələn, 123 → 321.
 
        // Scanner scanner = new Scanner(System.in);

        // System.out.println("Number :");
        // int num = scanner.nextInt();
        // int uzunluq = String.valueOf(num).length();
        // String ters="";
        
        // for(int i = 1;i<=uzunluq; i++){
        //     int qaliq =  num % 10;
        //     num =  num / 10;
        //     ters= ters +qaliq;
        // }
        
        // System.out.println(ters);

        // Tapşırıq 15. Sadə ədəd olub-olmadığını yoxla.

        // Scanner scanner = new Scanner(System.in);

        // System.out.println("Number :");
        // int num = scanner.nextInt();
    
        // int say=0;
        
        // for(int i = 1;i<=num; i++){
        //     if(num%i==0){
        //         say++;
        //     }
        // }

        // if(say==2){
        //     System.out.println("Sadə ədəddir.");
        // }else{
        //      System.out.println("Sadə ədəd deyil.");
        // }

        // 3-cü mərhələ: Array və String
        
        // Tapşırıq 16. 5 elementli integer array yarat 
        // və elementləri ekrana çıxart.

        // List<Integer> array = new ArrayList<>(5);

        // array.add(5);
        // array.add(2);
        // array.add(4);
        // array.add(8);
        // array.add(24);

        // array.forEach(element -> System.out.println(element));

        // 
        
        // Tapşırıq 17. Array-in elementlərinin cəmini tap.

        // int[] array = {5, 6, 24, 8, 9};

        // int cem=0;

        // for (int element : array) {
        //     cem += element;
        // }

        // System.out.println(cem);

        // 

        // Tapşırıq 18. Array-də ən böyük elementi tap.

        //  int[] array = {5, 6, 24, 8, 39};

        // int boyuk=0;

        // for (int element : array) {
        //     if(element>boyuk){
        //         boyuk = element;
        //     }
        // }
        // System.out.println("En boyuk eded : " + boyuk);

        // 

        // Tapşırıq 19. Array-də ən kiçik elementi tap.

        //  int[] array = {5, 6,2, 24, 8, 39};

        // int kicik=array[0];

        // for (int element : array) {
        //     if(element<kicik){
        //         kicik = element;
        //     }
        // }
        // System.out.println("En kicik eded : " + kicik);

        // 
        
        // Tapşırıq 20. Array-də neçə cüt ədəd olduğunu tap.

        // int[] array = {5, 6, 2, 24, 8, 39};

        // int say=0;

        // for (int element : array) {
        //     if(element%2 == 0){
        //         say++;
        //     }
        // }
        // System.out.println("Cut eded sayi : " + say + ".");

        // 
        
        // Tapşırıq 21. Array-i tərsinə sırala.

        // int[] array = {5, 6, 2, 24, 8, 39};

        // for (int i=0 ;i< array.length/2 ;i++) {
        //     int first =array[i];
        //     int last = array[array.length-1-i];

        //     array[i] = last;
        //    array[array.length-1-i] = first;

        //         System.out.println(array[i]);
        // }

        // System.out.println(Arrays.toString(array));

        // 

        // Tapşırıq 22. Array-də konkret ədədin olub-olmadığını yoxla. 

        // int eded = 4;
        // int[] array = {5, 6, 2, 24, 8, 39};

        // for(int element:array){
        //     if(element == eded){
        //         System.out.println("Eded var!");
        //     }else{
        //         System.out.println("Yoxdu!");
        //     }
        // }

        // 
        
        // Tapşırıq 23. String-in uzunluğunu tap.

        // String text = "Salam";

        // System.out.println(text.length());

        // Tapşırıq 24. String-i tərsinə çevir.

        // String text = "Salam";
        // String newText = "";
        
        // for(int i=text.length()-1;i>=0;i--){
        //     newText+=text.charAt(i);
        //     System.out.println(text.charAt(i));
        // }
        //  System.out.println(newText);

        // 

        // Tapşırıq 25. Verilmiş sözün palindrome olub-olmadığını
        // yoxla. Məsələn, level.

        // String text = "Level";
        // String newText = "";
        
        // for(int i=text.length()-1;i>=0;i--){
        //     newText+=text.charAt(i);
        // }

        // if(newText.toLowerCase().equals(text.toLowerCase())){
        //     System.out.println("Palidromdu");
        // }
        
        
    }
}
