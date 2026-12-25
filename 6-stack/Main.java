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

class Main {
    public static void main(String[] args) {

        // Mövzu: Stack əməliyyatları

        // 1
        // Stack istifadə edərək aşağıdakı əməliyyatları yerinə yetir.
        
        // Tələblər
        // Integer tipində Stack yarat.
        // Stack-ə 5, 10, 15, 20, 25 elementlərini əlavə et.
        
        // peek() ilə sonuncu elementi göstər.
        // pop() ilə bir elementi sil.
        // size() ilə Stack-in ölçüsünü göstər.
        // Bütün elementləri ekrana çıxart.

        // Stack<Integer> numbers = new Stack<>();

        // numbers.push(5);
        // numbers.push(10);
        // numbers.push(15);
        // numbers.push(20);
        // numbers.push(25);

        // System.out.println(numbers.peek());
        // System.out.println(numbers);
        // numbers.pop();
        // System.out.println(numbers);
        // System.out.println(numbers.size());
        // System.out.println(numbers);

        // Tapşırıq 66 — Stack ilə String-i tərsinə çevirmək

        // Məqsəd: Stack istifadə edərək String-i tərsinə çevirmək.
        
        // Tələblər
        // reverseString() adlı metod yarat.
        // String parametr qəbul etsin.
        // Stack<Character> istifadə et.
        // String-in bütün simvollarını Stack-ə əlavə et.
        // Stack-dən simvolları çıxararaq yeni String yarat.
        // Nəticəni qaytar.

        
        // String text = "JAVA";

        // System.out.println(reverseString(text));

        // Tapşırıq 67 — Stack ilə mötərizələrin yoxlanılması
        
        // isBalanced() adlı metod yarat.
        
        // Tələblər
        // String parametr qəbul etsin.
        // Stack<Character> istifadə et.
        // Açılan mötərizə ( olduqda Stack-ə əlavə et.
        // Bağlanan mötərizə ) olduqda Stack-dən element çıxart.
        // Əgər mötərizələr düzgün bağlanıbsa true,
        // əks halda false qaytarsın.


        // System.out.println(isBalanced("(())"));
        // System.out.println(isBalanced("(()"));
        // System.out.println(isBalanced("())("));
        // System.out.println(isBalanced("()()"));

        // Tapşırıq 68 — Stack ilə Palindrome yoxlanılması

        // Məqsəd: Stack istifadə edərək verilmiş String-in 
        // palindrome olub-olmadığını yoxlamaq.
        
        // Tələblər:
        // isPalindrome() adlı metod yarat.
        // String parametr qəbul etsin.
        // Stack<Character> istifadə et.
        // String-in simvollarını Stack-ə əlavə et.
        // Stack-dən simvolları çıxararaq ilkin String ilə müqayisə et.
        // Əgər String tərsinə oxunduqda da eynidirsə, true, 
        // əks halda false qaytarsın.

        // System.out.println(isPalindrome("level"));
        // System.out.println(isPalindrome("madam"));
        // System.out.println(isPalindrome("java"));
        // System.out.println(isPalindrome("radar"));
        // System.out.println(isPalindrome("hello"));
        
        
    }  

    // public static  String reverseString(String text){

    //     Stack<Character> stack = new Stack<>();
    //     String newString = "";
    //     for(int i=0; i< text.length() ;i++){
    //         stack.push(text.charAt(i));
    //     }

    //     while(stack.size()>0){
    //         newString+= stack.pop();
    //     }
    //     return  newString;
    //  }

    // public static boolean isBalanced(String text){

    //       Stack<Character> stack = new Stack<>();
    //       for(int i=0; i< text.length() ;i++){
    //            if(text.charAt(i) == '('){
    //                     stack.push(text.charAt(i));
    //             }else if(text.charAt(i) == ')' && !stack.isEmpty()){
    //                     stack.pop();
    //             }else if( stack.isEmpty()){
    //                     return false;
    //             }
    //       }
    //     return stack.isEmpty();
    // }

    // public static boolean isPalindrome(String text){
    //     Stack<Character> stack= new Stack<>();
    //     boolean result = true;
    //     for(int i=0; i<text.length();i++){
    //         stack.push(text.charAt(i));
    //     }
    //     for(int i=0; i<text.length();i++){
    //         if(text.charAt(i)==stack.pop()){
    //             result = true;
    //         }else{
    //             result = false;
    //             break;
    //         }
    //     }

    //     return result;
    // }
}
