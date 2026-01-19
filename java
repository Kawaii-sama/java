package com.ok.javainonevideo.datatypes;
/*
public class Test {
    public static void main (String[] args) {
        System.out.println("Okay");

        int a = 1; 1 byte -128 to 127
        byte b = 1; 2 bytes
        short c = 1;  4 bytes
        long d = 1;  8 bytes
         */

        //System.out.println(c+d);


        /* do not use for precision but for approximate value
        float(7 significant digits) (4 bytes)
        double (15 significant digits) (8 bytes)
         */

        /*
        boolean = 0/1 (1 bit)
         */

        /*
        char for character (2 bytes)
        character can store alphabets and symbols along with associtaed integral values
        System.out.println((char) 10084);
         */

        /*
        implicit widening conversion
        byte byteValue = 10;
        short shortValue = byteValue;
        int intValue = shortValue;
        long longValue = intValue;
        float floatValue = longValue;
        double doubleValue = floatValue;
         */

        /*
        explicit narrowing conversion
        double doubleValue2 = 123.456;
        float floatValue2 = (float) doubleValue2;
        long longValue2 = (long) floatValue2;
        int intValue2 = (int) longValue2;
         */

import com.ok.javainonevideo.oops.Car;

Test test = new Test();
        Test test2 = new Test();
        /*
        if we want to create a string we can
        either use a literal,
        String s1 = "Hello"; // stored in heap
        String 2 = "Hello"; // refers to address in string pool
        or create an object
        String s3 = new String("Hello"); // new object
        // jvm --> stack memory & heap memory for creating objects
        int a = 1; //stored in stack
        //strings are immutable so that values cant be changed easily
        System.out.println(str1 == str2); //true (same reference in pool)
        System.out.println(str1 == str3); //false (different objects)
        System.out.println(str1.equals(str3)); //true (same value)
        toUppercase, toLowercase, substring, text.contains, text.replace

         airthmetic operator:- +, -, *, /
         z++, ++z, z--, --z

         bitwise operator:- &, |, ^, ~, <<, >>


         relational operator:- <, >, <=, >=, ==, !=

         logical operators:- &&, ||, !

         switch case mein direclty jump kartein hai. hehe

         //ternary operator :- result = (condition) ? valueIfTrue : valueIfFalse;
         String str = a % 2 == 0 ? "Even" : "Odd";

         for (int i : a) {
         System.out.println(i);
         }



    }


}

         */


public class Test {
    public static void main(String[] args) {
        Car car = new Car(color:"Green");
        car.setSpeed(12);
    }
}

/*

interfaces have abstract methods, static constants, default and static methods.
mutilple inheritance can be supported through interfaces

default methods, access specifier (protected) ???

multithreading:- 1. extending Thread, 2. implementing Runnable by passing the object in Thread class object
threads and run through method called start() and we can wait for them through thread.join()
synchronized keyword if shared resource should be used by a single thread at a time


Collection frameworks:-
List --> ArrayList & LinkedList
Set --> HashSet & LinkedHashSet
Map --> HashMap & LinkedHashMap

public class CF {
public static void main(String[] args) {
List <Integer> arrayList = new ArrayList(); //10
arrayList.add(1); arrayList.add(11); arrayList.add(13);
System.out.println(arrayList.get(1));
arrayList.addAll


Linkedlist-> nodes with pointers, no shifting required to insert and delete
Hashset --> unique, fast finding through hashvalue
LinkedHashSet --> maintains order


Map<Integer, String> map = new HashMap <> ();
map.put (1 , "Aashish");
map.put(2, "Bilal");
map.put(3, "Chitraksh");

System.out.println(map.get(2));
}
 */
