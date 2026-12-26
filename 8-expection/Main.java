// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.*;
import java.util.Scanner;
import java.time.Year;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;
import java.io.*;

class Main {
    public static void main(String[] args) {

        // Expection
        // Tapşırıq 73
        // Məqsəd: Java-da try-catch mexanizmini praktiki öyrənmək.

        // Tələblər
        // divide() adlı metod yarat.
        
        // Metod iki int parametr qəbul etsin.
        // Birinci ədədi ikinci ədədə böl.
        // Əməliyyatı try-catch daxilində yerinə yetir.
        // Əgər ikinci ədəd 0 olarsa, ArithmeticException xətasını qarşıla.
        // Xəta baş verdikdə "Sıfıra bölmək olmaz!" mesajını göstər.
        // Bölmə uğurlu olarsa, nəticəni göstər.

        // divide(10, 2);
        // divide(10, 0);
        // divide(20, 4);

        // 

        // Tapşırıq 74
        // Məqsəd: finally blokunun necə işlədiyini öyrənmək.

        // Tələblər
        // checkNumber() adlı metod yarat.
        // Metod bir int parametr qəbul etsin.
        // try daxilində ədədi ədədi 100 / number əməliyyatı ilə böl.
        // catch ilə ArithmeticException xətasını qarşıla.
        // finally daxilində "Əməliyyat tamamlandı!" mesajını göstər.
        // Metodu main() daxilində iki dəfə çağır:
       
        // checkNumber(10);
        // checkNumber(0);

        // 

        
        // Tapşırıq 75 — throw ilə Exception yaratmaq

        // Məqsəd: Özümüzün şərt əsasında exception yaratmağı öyrənmək.
        
        // Tələblər
        // checkAge() adlı metod yarat.
        // Metod int age parametrini qəbul etsin.
        // Əgər yaş 18-dən kiçikdirsə, throw istifadə edərək
        // IllegalArgumentException yarat.
        // Exception mesajı belə olsun: "Yaş 18-dən kiçik ola bilməz!".
        // Əgər yaş 18 və ya daha böyükdürsə, "Giriş icazəsi verildi!"
        // mesajını göstər.
        
        // Metodu try-catch daxilində çağır.
        // Həm checkAge(20), həm də checkAge(15) ilə yoxla.
        
        // checkAge(20);
        // checkAge(15);

        // Tapşırıq 76 — throws ilə Exception ötürmək

        // Məqsəd: throws açar sözünün necə işlədiyini öyrənmək.

        // Tələblər
        // readFile() adlı metod yarat.
        // Metod daxilində FileReader istifadə et.
        // FileReader ilə "data.txt" faylını açmağa çalış.
        // Metodun başlığında throws IOException yaz.
        // main() daxilində readFile() metodunu try-catch ilə çağır.
        // Fayl mövcud deyilsə, exception-u qarşıla və "Fayl tapılmadı!" mesajını göstər.

        // FileReader data = null;
        // try{
        //     data = readFile();
        //     data.close();
        // }catch(IOException e){
        //     System.out.println("Fayl tapılmadı! " + e);
        // }

        // Tapşırıq 77 

        // Məqsəd: Java-da özümüzə məxsus Exception class
        // yaratmağı öyrənmək.

        // InvalidAgeException adlı yeni class yarat.
        // Bu class Exception class-ından miras alsın (extends).
        // Constructor yarat və String message parametrini qəbul etsin.
        // Constructor daxilində super(message) istifadə et.
        // checkAge() adlı metod yarat.
        // Yaş 18-dən kiçikdirsə, InvalidAgeException at (throw).
        // main() daxilində try-catch ilə həmin exception-u qarşıla.
        // Həm checkAge(15), həm də checkAge(25) ilə yoxla.

        
        // checkAge(15);
        // checkAge(25);

        // 
        
        // Tapşırıq 78 
        // Məqsəd: Bir try-catch strukturunda fərqli Exception
        // növlərini idarə etməyi öyrənmək.

        // Tələblər
        // divideNumbers() adlı metod yarat.
        // İki int parametr qəbul etsin.
        // try daxilində birinci ədədi ikinci ədədə böl.
        // Birinci catch — ArithmeticException xətasını qarşılasın.
        // İkinci catch — ArrayIndexOutOfBoundsException xətasını 
        // qarşılasın.
        // Hər iki xəta üçün fərqli mesaj göstər.
        // Metodu main() daxilində yoxla.

        divideNumbers(10, 0);
        divideNumbers(10, 2);
    }  

    // 73
    // public static void divide(int a, int b){

    //     try{
    //         System.out.println(a/b);
            
    //     }catch(ArithmeticException  error){
    //         System.out.println("Sıfıra bölmək olmaz!");
    //     }
        
    // }

    // 74
    // public static void checkNumber(int number){
    //     try{
    //          System.out.println(100 / number);
    //     }catch(ArithmeticException  e){
    //          System.out.println("xeta :" + e);
    //     }finally{
    //         System.out.println("Əməliyyat tamamlandı!");
    //     }
    // } 

    // 75
    // public static void checkAge(int age){
    //     try{
    //         if(age<18){
    //             throw new IllegalArgumentException ("Yaş 18-dən kiçik ola bilməz!");
    //         }else{
    //             System.out.println( "Giriş icazəsi verildi!");
    //         }
    //     }catch(IllegalArgumentException  e){
    //         System.out.println(e);
    //     }
    // }

    // 76
    // public static FileReader readFile() throws IOException {
    //    FileReader  file =  new FileReader("data.txt") ;

    //     return file;
    // }

    // 77

    // static class InvalidAgeExpection extends Exception{

    //     public InvalidAgeExpection(String message){
    //         super(message);
    //     }
    // } 

    // public static void checkAge(int age){
        
    //     try{
    //         if(age<18){
    //             throw new InvalidAgeExpection ("Yaş 18-dən kiçik ola bilməz!");
    //         }else{
    //             System.out.println(age);
    //         }
    //     }catch(InvalidAgeExpection e){
    //         System.out.println(e.getMessage());
    //     }
    // }

    // 78

    public static void divideNumbers(int a, int b){

        int[] numbers = {10, 20, 30};
        
        try{
            if(b==0){
                throw new ArithmeticException("Sıfıra bölmək olmaz!");
            }else{
                 System.out.println(a/b);
            }


           
            System.out.println(numbers[5]);
            
         // throw new ArrayIndexOutOfBoundsException("Array indeksindən kənara çıxıldı!");
            
        }catch(ArithmeticException e){
             System.out.println(e.getMessage());
        }catch(ArrayIndexOutOfBoundsException e){
             // System.out.println(e.getMessage());
            System.out.println("Array indeksindən kənara çıxıldı!");
        }   
    }
    
}
