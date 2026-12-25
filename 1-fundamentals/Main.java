// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.Scanner;
import java.time.Year;

class Main {
    public static void main(String[] args) {
        // System.out.println("Try clicking the Run button.");

        // Sual: İstifadəçidən adını al və ekrana belə çıxart:
        // Salam, Ali!
        // Java öyrənməyə xoş gəlmisən!

        // Scanner scanner = new Scanner(System.in);

        // System.out.println("Adinizi daxil edin:");
        // String ad = scanner.nextLine();

        // System.out.println("Salam, " + ad + "!");
        // System.out.println("Java oyrenmeye xos gelmisən!");

        // 

        // Sual: İstifadəçidən iki ədəd al və onların cəmini hesabla.

        //  Scanner scanner = new Scanner(System.in);

        // System.out.println("Number1:");
        // int num1 = scanner.nextInt();

        // System.out.println("Number2:");
        // int num2 = scanner.nextInt();

        // int cem = num1 + num2;

        // System.out.println("Cem = " + cem);

        // 

        // Sual: İstifadəçidən iki ədəd al və aşağıdakı 
        // əməliyyatların nəticəsini göstər:
        // Toplama
        // Çıxma
        // Vurma
        // Bölmə

        // Scanner scanner = new Scanner(System.in);

        // System.out.println("Number1:");
        // int num1 = scanner.nextInt();

        // System.out.println("Number2:");
        // int num2 = scanner.nextInt();

        // int toplama = num1 + num2;
        // int cixma = num1 - num2;
        // int vurma = num1 * num2;
        // double bolme = (double) num1 / num2;

        // System.out.println("Toplama = " + toplama);
        // System.out.println("Cixma = " + cixma);
        // System.out.println("Vurma = " + vurma);
        // System.out.println("Bolme = " + bolme);
        
        // 

        // Sual: İstifadəçinin doğum ilini soruş və yaşını hesabla.

        //   Scanner scanner = new Scanner(System.in);

        // System.out.println("Dogum ilinizi daxil edin:");
        // int dogumIli = scanner.nextInt();

        // int cariIl = Year.now().getValue();

        // int yas = cariIl - dogumIli;

        // System.out.println("Yasiniz = " + yas);

        // 

        // Sual: İstifadəçidən bir ədəd al və onun tək, yoxsa 
        // cüt olduğunu müəyyən et.

        //  Scanner scanner = new Scanner(System.in);

        // System.out.println("Number:");
        // int num = scanner.nextInt();

        // if (num == 0) {
        //     System.out.println("Eded 0-dir");
        // }
        // else if (num % 2 == 0) {
        //     System.out.println("Cut ededdir");
        // }
        // else {
        //     System.out.println("Tek ededdir");
        // }

        // Tapşırıq 6. Ədəd müsbət, mənfi və ya sıfırdır?

         // Scanner scanner = new Scanner(System.in);

        // System.out.println("Number:");
        // int num = scanner.nextInt();

        // if (num == 0) {
        //     System.out.println("Eded 0-dir");
        // }
        // else if (num > 0) {
        //     System.out.println("Musbet ededdir");
        // }
        // else {
        //     System.out.println("Menfi ededdir");
        // }

        // Tapşırıq 7. Üç ədəd daxil edilir. Ən böyüyünü tap.

        //  Scanner scanner = new Scanner(System.in);

        // System.out.println("Number1:");
        // int num1 = scanner.nextInt();
        //   System.out.println("Number2:");
        // int num2 = scanner.nextInt();
        //   System.out.println("Number3:");
        // int num3 = scanner.nextInt();

        // if(num1 > num2){
        //     System.out.println("En boyuk: " + num1);
        // }else if(num2 > num3){
        //      System.out.println("En boyuk: " + num2);
        // }else{
        //      System.out.println("En boyuk: " + num3);
        // }

        // Tapşırıq 8. 1-dən 100-ə qədər ədədləri ekrana çıxart.

        // for(int i =1;i<100; i++){
        //     System.out.println(i );
        // }

        // Tapşırıq 9. 1-dən 100-ə qədər cüt ədədləri çıxart.

        // for(int i =1;i<100; i++){
        //     if(i%2 == 0){
        //        System.out.println(i); 
        //     } 
        // }

        //  Tapşırıq 10. 1-dən N-ə qədər bütün ədədlərin cəmini hesabla.

        Scanner scanner = new Scanner(System.in);

        System.out.println("Number :");
        int num = scanner.nextInt();
        int cem=0;
        for(int i =1;i<num; i++){
           cem+=i;
        }
         System.out.println(cem);
         
        
    }
}
