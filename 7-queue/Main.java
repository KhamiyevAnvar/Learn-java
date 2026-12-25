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

        // Queue
        // Tapşırıq 69 — Queue əməliyyatları
        
        // Tələblər
        // Integer tipində bir Queue yarat.
        // Queue-ya 10, 20, 30, 40, 50 elementlərini əlavə et.
        // peek() ilə ilk elementi göstər.
        // poll() ilə ilk elementi sil.
        // size() ilə Queue-nun ölçüsünü göstər.
        // Bütün elementləri ekrana çıxart.

        // Queue<Integer> newQueue = new LinkedList<>();
        // newQueue.add(10);
        // newQueue.add(20);
        // newQueue.add(30);
        // newQueue.add(40);
        // newQueue.add(50);

        // System.out.println(newQueue.peek());
        // System.out.println(newQueue.poll());
        // System.out.println(newQueue.size());
        // System.out.println(newQueue);

        // Tapşırıq 70 — Queue ilə element axtarışı
    
        // Tələblər:
        // Integer tipində Queue yarat.
        // Queue-ya 5, 10, 15, 20, 25 elementlərini əlavə et.
        // contains() metodundan istifadə etmədən 20 elementinin 
        // Queue-da olub-olmadığını yoxla.
        // Element varsa true, yoxdursa false qaytar.
        // Yoxlama zamanı Queue-nun elementləri itməməlidir.

        // Queue<Integer> newQueue = new LinkedList<>();

        // newQueue.offer(5);
        // newQueue.offer(10);
        // newQueue.offer(15);
        // newQueue.offer(20);
        // newQueue.offer(25);

        // boolean result = false;
        // for(Integer element : newQueue) {
        //     if(element.equals(20)){
        //         result = true;
        //     }
        // };

        // System.out.println("20 mövcuddur:" + result);

         // 

        // Tapşırıq 71 — Queue elementlərinin cəmini hesablamaq

        // Məqsəd: Queue elementləri üzərində əməliyyat aparmaq.
        
        // Tələblər
        // Integer tipində Queue yarat.
        // Queue-ya 10, 20, 30, 40, 50 elementlərini əlavə et.
        // sumQueue() adlı metod yarat.
        // Metod Queue parametrini qəbul etsin.
        // Queue-dakı bütün elementlərin cəmini hesablayıb qaytarsın.
        // Hesablama zamanı Queue-nun elementləri itməməlidir.

        // Queue<Integer> numbers = new LinkedList<>();

        // numbers.offer(10);
        // numbers.offer(20);
        // numbers.offer(30);
        // numbers.offer(40);
        // numbers.offer(50);

        
        // System.out.println(numbers);
        // System.out.println(sumQueue(numbers));


        // Tapşırıq 72 — İki Queue-nun birləşdirilməsi

        // Məqsəd: İki Queue ilə işləmək və elementləri 
        // başqa Queue-ya köçürmək.
        
        // Tələblər
        // Integer tipində iki Queue yarat.
        
        // Birinci Queue-ya 10, 20, 30 əlavə et.
        // İkinci Queue-ya 40, 50, 60 əlavə et.
        // mergeQueues() adlı metod yarat.
        // Metod iki Queue parametr qəbul etsin.
        // Hər iki Queue-nun elementlərini yeni Queue-ya əlavə et.
        // Yeni Queue-nu qaytar.
        // İlkin Queue-lar dəyişməz qalmalıdır.

        // Queue<Integer> numbers1 = new LinkedList<>();

        // Queue<Integer> numbers2 = new LinkedList<>();

        // numbers1.offer(10);
        // numbers1.offer(20);
        // numbers1.offer(30);
        // numbers2.offer(40);
        // numbers2.offer(50);
        // numbers2.offer(60);

        // System.out.println(numbers1);
        // System.out.println(numbers2);
        // System.out.println(mergeQueues(numbers1,numbers2));
        
        
    }  

    // public static Integer sumQueue(Queue<Integer> newQueue){
    //     int sum = 0;
    //     for(int element : newQueue){
    //         sum += element;
    //     }

    //     return sum;
    // }


    // public static Queue<Integer> mergeQueues(Queue<Integer> first,Queue<Integer> second){
    //     Queue<Integer> newQueue = new LinkedList<>();
        
    //     for(int element :  first){
    //         newQueue.offer(element);
    //     };

    //     for(int element :  second){
    //         newQueue.offer(element);
    //     }

    //     return newQueue;
    // }

    
}
