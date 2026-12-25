// Online Java Compiler (Editor)
// Write and run Java online using this editor.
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

        // Generics

        //  Tapşırıq 46
        // MyNumber<Integer> number1 = new MyNumber<>(5);

        // MyNumber<String> number2 = new MyNumber<>("Java");
        
        // System.out.println(number1.getValue());
        // System.out.println(number2.getValue());

        // Tapşırıq 47 — İki Generic parametr qəbul edən Class yarat.

        // Tələblər:
        // Pair adlı Generic Class yarat.
        // İki Generic parametr qəbul etsin: T və U.
        // first və second adlı iki field olsun.
        // Constructor vasitəsilə məlumatları təyin et.
        // getFirst() və getSecond() metodları yaz.
        // Main daxilində String və Integer tipləri ilə obyekt yarat.


        // Pair<String, Integer> pair = new Pair<>("Ali", 25);
        
        // System.out.println(pair.getFirst());
        // System.out.println(pair.getSecond());


        // 48-ci tapşırıq
        // Şərt: printArray() adlı Generic Method yarat.

        // Tələblər:
        // İstənilən tipdə array qəbul etsin.
        // Array-in bütün elementlərini ekrana çıxartsın.
        // Həm String, həm də Integer array ilə işləsin.


        // String[] names = {"Ali", "Murad", "Aysel"};
        // Integer[] numbers = {10, 20, 30};
        
        // printArray(names);
        // printArray(numbers);

        // 49-cu tapşırıq
        // Məqsəd: Generic Method vasitəsilə array-də iki elementin
        // yerini dəyişmək.

        // Tələblər:

        // swap() adlı Generic Method yarat.
        // Metod T[] array qəbul etsin.
        // İki əlavə parametr qəbul et: index1 və index2.
        // Həmin index-lərdəki elementlərin yerini dəyiş.
        // Həm String, həm də Integer array ilə işləsin.


        // String[] names = {"Ali", "Murad", "Aysel"};
        // Integer[] numbers = {10, 20, 30};
        
        // swap(names, 0, 2);
        // swap(numbers, 0, 1);
        
        // System.out.println(Arrays.toString(names));
        // System.out.println(Arrays.toString(numbers));


        // 50-ci tapşırıq — Bounded Type Parameters
        // İndi Generic mövzusunda bir az irəli gedirik.

        // Tələblər:
        // printNumber() adlı Generic Method yarat.
        // Yalnız Number tipini və onun alt siniflərini qəbul etsin.
        // Göndərilən məlumatı ekrana çıxartsın.
        // Integer, Double, Float ilə yoxla.


        // printNumber(10);
        // printNumber(15.5);
        // printNumber(20.5f);

        // 51-ci tapşırıq — Generic Method ilə maksimum ədədi tap
        
        // Şərt:
        
        // findMax() adlı Generic Method yarat.
        // Üç parametr qəbul etsin.
        // Yalnız Number və onun alt sinifləri qəbul edilsin.
        // Ən böyük ədədi qaytarsın.

        // System.out.println(findMax(10, 25, 15));
        // System.out.println(findMax(5.5, 2.5, 8.5));

        // 52-ci .Generic Wildcards (? extends)
        // Şərt: sumNumbers() adlı metod yarat.

        // Tələblər:
        // List qəbul etsin.
        // List yalnız Number və onun alt siniflərini qəbul etsin.
        // Bütün elementlərin cəmini hesablasın.
        // Nəticəni double tipində qaytarsın.
        // Integer və Double list-lərlə işləsin.


        // List<Integer> numbers1 = Arrays.asList(10, 20, 30);

        // List<Double> numbers2 = Arrays.asList(2.5, 3.5, 4.0);
        
        // System.out.println(sumNumbers(numbers1));
        // System.out.println(sumNumbers(numbers2));

        // 

        // 53-cü tapşırıq — Generic Wildcard ilə List çap et
        // Məqsəd: ? extends Number istifadə edərək həm Integer,
        // həm də Double List-lərlə işləyən metod yaratmaq.
        
        // Tələblər
        // printNumbers() adlı metod yarat.
        
        // Metod List qəbul etsin.
        
        // Yalnız Number və onun alt siniflərini qəbul etsin.
        
        // Bütün elementləri ekrana çıxarsın.
        
        // Həm Integer, həm də Double List ilə yoxla.

        // List<Integer> numbers1 = Arrays.asList(1, 2, 3);

        // List<Double> numbers2 = Arrays.asList(1.5, 2.5, 3.5);
        
        // printNumbers(numbers1);
        // printNumbers(numbers2);


        // Generics — Tapşırıq 54
        // Orta səviyyə
        // Mövzu: Generic Class və Multiple Type Parameters
        
        // Calculator adlı Generic Class yarat.
        
        // Tələblər:
        // Class iki Generic parametr qəbul etsin: T və U.
        // first və second adlı iki field olsun.
        // Constructor vasitəsilə dəyərləri təyin et.
        // getFirst() və getSecond() metodları yaz.
        // display() metodu hər iki dəyəri ekrana çıxartsın.
        


        // Calculator<String, Integer> obj1 =
        //     new Calculator<>("Java", 25);
        
        // Calculator<Double, String> obj2 =
        //     new Calculator<>(15.5, "Programming");
        
        // obj1.display();
        // obj2.display();


        // Generics — Tapşırıq 55
        // Orta səviyyə
        // Mövzu: Generic Method və Comparable
        
        // findMax() adlı Generic metod yarat.
        
        // Tələblər:
        
        // Metod 3 parametr qəbul etsin.
        
        // Yalnız Comparable interfeysini implement edən tiplərlə işləsin.
        
        // Üç parametrdən ən böyüyünü tapsın.
        
        // Ən böyük elementi geri qaytarsın.


        // System.out.println(findMax(10, 25, 15));
        // System.out.println(findMax("Ali", "Murad", "Aysel"));        
        // System.out.println(findMax(5.5, 8.5, 2.5));



        // Generics — Tapşırıq 56
        // Orta səviyyə
        // Mövzu: Generic Wildcard — ? super
        
        // addNumbers() adlı metod yarat.
        
        // Tələblər
        // Metod List qəbul etsin.
        // ? super Integer istifadə et.
        // List-ə 3 Integer elementi əlavə et: 10, 20, 30.
        // Bütün elementləri ekrana çıxart.

        // List<Number> numbers1 = new ArrayList<>();
        // List<Object> numbers2 = new ArrayList<>();
        
        // addNumbers(numbers1);
        // addNumbers(numbers2);
        
        // System.out.println(numbers1);
        // System.out.println(numbers2);


        // Generics — Tapşırıq 57
        // Orta səviyyə
        // Mövzu: Generic Wildcard — ? extends və ? super fərqi
        // copyNumbers() adlı metod yarat.
        // Tələblər
        // Metod iki List qəbul etsin.
        // Birinci List ? extends Number olsun.
        // İkinci List ? super Number olsun.
        // Birinci List-dəki bütün elementləri ikinci List-ə köçür.
        // for-each və ya addAll() istifadə edə bilərsən.

        
        // List<Integer> source = Arrays.asList(10, 20, 30);

        // List<Number> destination = new ArrayList<>();
        
        // copyNumbers(source, destination);
         
        // System.out.println(destination);

        // 

        // 58 Mövzu: Generic Method — İki List-in müqayisəsi
        // areEqual() adlı Generic metod yarat.
        
        // Tələblər:
        // İki List parametr qəbul etsin.
        // Hər iki List-in ölçüsünü yoxlasın.
        // Elementləri indekslərinə görə müqayisə etsin.
        // Bütün elementlər eynidirsə true, əks halda false qaytarsın.
        // Generic parametrdən istifadə et.


        // List<String> list1 = Arrays.asList("Java", "Python", "C++");
        // List<String> list2 = Arrays.asList("Java", "Python", "C++");
        // List<String> list3 = Arrays.asList("Java", "C#", "C++");
        
        // System.out.println(areEqual(list1, list2));
        // System.out.println(areEqual(list1, list3));


        // 

        // Generics — Tapşırıq 59

        // Mövzu: Generic Method — List-dən element axtarmaq
        // containsElement() adlı Generic metod yarat.
        
        // Tələblər:
        // Generic parametrdən istifadə et.
        // Metod List və axtarılacaq element qəbul etsin.
        // Element List-də varsa true, yoxdursa false qaytarsın.
        // equals() metodundan istifadə et.


        // List<String> names = Arrays.asList("Ali", "Murad", "Aysel");
        // List<Integer> numbers = Arrays.asList(10, 20, 30);
        
        // System.out.println(containsElement(names, "Murad"));
        // System.out.println(containsElement(numbers, 50));


        // 

        // Generics — Tapşırıq 60
        
        // Mövzu: Generic Method — List-də təkrarlanan elementləri tapmaq
        // printDuplicates() adlı metod yarat.
        
        // Tələblər:
        // Generic metod olsun.
        // List qəbul etsin.
        // List-də təkrarlanan elementləri tapsın.
        // Hər təkrarlanan elementi yalnız bir dəfə ekrana çıxartsın.
        // Set istifadə edə bilərsən.


        // List<Integer> numbers =
        //     Arrays.asList(10, 20, 30, 10, 20, 40, 50);
        
        // printDuplicates(numbers);

        // Generics — Tapşırıq 61
        // Mövzu: Generic Class — Box
        
        // Box adlı Generic Class yarat.
        
        // Tələblər:
        // Box<T> adlı class yarat.
        // value adlı private field olsun.
        // Constructor vasitəsilə value təyin edilsin.
        // getValue() metodu olsun.
        // setValue() metodu olsun.
        // display() metodu value-nu ekrana çıxartsın.


        // Box<String> box1 = new Box<>("Java");
        // Box<Integer> box2 = new Box<>(100);
        
        // box1.display();
        // box2.display();
        
        // box1.setValue("Python");
        
        // box1.display();

        // 
        
        // Generics — Tapşırıq 62
        // Mövzu: Bounded Type Parameters — Generic Class
        // NumericBox adlı Generic Class yarat.
        
        // Tələblər:
        // T yalnız Number və onun alt siniflərini qəbul etsin.
        // value adlı private field olsun.
        // Constructor vasitəsilə value təyin edilsin.
        // getValue() metodu olsun.
        // getDoubleValue() metodu value-nu double tipində qaytarsın.

        // NumericBox<Integer> box1 = new NumericBox<>(100);
        // NumericBox<Double> box2 = new NumericBox<>(15.5);
        
        // System.out.println(box1.getDoubleValue());
        // System.out.println(box2.getDoubleValue());


        // Generics — Tapşırıq 63

        // Mövzu: Generic Interface        
        // Storage<T> adlı Generic Interface yarat.
    
        // Tələblər:    
        // Storage<T> adlı interface yarat.
        // save(T data) metodu olsun.
        // getData() metodu olsun.
        // DataStorage<T> adlı class yarat və Storage<T> 
        // interface-ini implement et.
        // Məlumatı saxlamaq üçün private data field istifadə et.



        // DataStorage<String> storage1 = new DataStorage<>();

        // storage1.save("Java");
        // System.out.println(storage1.getData());
        
        // DataStorage<Integer> storage2 = new DataStorage<>();
        
        // storage2.save(100);
        // System.out.println(storage2.getData());

        // 

        // Generics — Tapşırıq 64

        // Mövzu: Generic Method — İki List-i birləşdirmək
        // mergeLists() adlı Generic metod yarat.
        
        // Tələblər:
        // İki List parametr qəbul etsin.
        // Hər iki List eyni Generic tipdə olsun.
        // Yeni ArrayList yaratsın.
        // Birinci və ikinci List-in elementlərini yeni List-ə əlavə etsin.
        // Yeni List-i geri qaytarsın.

        // List<String> list1 = Arrays.asList("Java", "Python");
        // List<String> list2 = Arrays.asList("C++", "JavaScript");
        
        // List<String> result = mergeLists(list1, list2);
        
        // System.out.println(result);
        
    }  

    // public static class MyNumber<T> {

    //     T eded;
    
    //     public MyNumber(T num) {
    //         this.eded = num;
    //     }
    
    //     public T getValue() {
    //         return this.eded;
    //     }
    // }

    // 

    // public static class Pair<T,U> {

    //     private T first ;
    //     private U second;
        
    //     public Pair(T text, U num) {
    //         this.first = text;
    //         this.second = num;
    //     }

    //     public T getFirst(){
    //         return this.first;
    //     }

    //      public U getSecond(){
    //          return this.second;
    //      }
    // }

    // 

    // public static <T> void printArray(T[] array){
    //     for(T element : array) {
    //         System.out.println(element);
    //     };   
    // };
    
    // 

    //  public static <T> void swap(T[] array ,int first, int second){
    //      T ilk = array[first];  
    //      array[first] = array[second];
    //      array[second] = ilk; 
    // };

    // 

    // 50-ci 
    // public static <T extends Number> void  printNumber(T number){
    //     System.out.println(number);
    // }

    // 51
    // public static <T extends Number & Comparable<T>>   
    //     T findMax(T num1, T num2, T num3){

    //     T max = num1;

    //     if(num2.compareTo(max)>0){
    //         max = num2;
    //     };

    //     if(num3.compareTo(max)>0){
    //         max = num3;
    //     };

    //     return max;
    // }; 

    // 
    
    // 52

    // public static double  sumNumbers(List<? extends Number>  listArray){

    //     double sum = 0;
    //     for(Number element : listArray){
    //         sum+= element.doubleValue();
    //     }

    //     return sum;
    // }

    // 
    // 53 

    // public static void printNumbers(List<? extends Number> newList){
    //     newList.forEach(element->{
            // System.out.println(element);
    //     });
    // };

    // 54
    
    // public static class Calculator<T, U>{
        
    //     private T first;
    //     private U second;

    //     public  Calculator(T first, U second){
    //         this.first = first;
    //         this.second = second;
    //     };

    //     public  T getFirst(){
    //         return this.first;
    //     };

    //     public  U getSecond(){
    //          return this.second;
    //     };

    //     public void display(){
    //         System.out.println(this.getFirst());
    //         System.out.println(this.getSecond());
    //     };
    // }

    // 55
    // compareTo()
    // public static <T extends Comparable<T>> T findMax(T a,T b,T c){
    //     T max = a;
    //     if(b.compareTo(max)>0){
    //         max = b;
    //     };

    //     if(c.compareTo(max)>0){
    //         max = c;
    //     };

    //     return max;
    // }

    // 56
    // List<? super Integer>

       // public static void addNumbers(List<? super Integer> newList){
       //     newList.add(10);
       //     newList.add(20);
       //     newList.add(30);
     
       //     newList.forEach(element->{
       //         System.out.println(element);    
       //     });
       // }

      // public static void copyNumbers(List<? extends Number> source,
      //                                List<? super Number> destination){
          
      //     destination.addAll(source);
      // }



        // public static <T> boolean areEqual(List<T> a,
        //                                List<T> b){
    
        //     if (a.size() != b.size()) {
        //         return false;
        //     }
        //     for(int i=0;i<a.size();i++){
        //         if(!a.get(i).equals(b.get(i))){
        //             return false;
        //         }
        //     }
    
        //     return true;
            
        // }

        // public static <T> boolean containsElement(List<T> newList,
        //                                           T searchElement){
        //     for(T element : newList){
        //         if(searchElement.equals(element)){
        //             return true;
        //         }
        //     }
        //      return false;         
        // };


       //public static <T> void printDuplicates(List<T> newList){
       //     Set<T> setList = new HashSet<>();
          

       //     for(T element1: newList){
       //          int say=0;
       //         for(T element2: newList){
       //             if(element1.equals(element2)){
       //                 say++;
       //             };
       //         };
       //          if(say>1){
       //               setList.add(element1);    
       //          }
       //     }
       //     System.out.println(setList);
       // }


        // public static class Box<T>{

        //     private T value;

        //     public Box(T value){
        //         this.value = value;
        //     }

        //     public T getValue(){
        //         return this.value;
        //     }

        //     public void setValue(T value){
        //          this.value = value;
        //     }

        //     public void display(){
        //         System.out.println(this.value);
        //     }
            
        // }

        // public static class NumericBox<T extends Number>{
        //     private T value;

        //     public NumericBox(T value){
        //         this.value=value;
        //     }

        //     public T getValue(){
        //         return this.value;
        //     }

        //      public double getDoubleValue(){
        //         return this.value.doubleValue();
        //     }
        // } 


        // interface Storage<T>{
        //     void save(T data);
        //     T getData();
        // }


        // public static class DataStorage<T> implements Storage<T>{

        //     private T data;

        //     public void  save(T data){
        //         this.data = data;
        //     }

        //     public T getData(){
        //         return this.data;
        //     }  
        // } 


        // public static <T> List<T> mergeLists(List<T> first, List<T> second){

        //     List<T> newList = new ArrayList<>();

        //     for(T element:first){
        //         newList.add(element);
        //     }

        //     for(T element:second){
        //         newList.add(element);
        //     }

        //     return newList;
            
        // }


        

    
}
