/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arraylists;
import java.util.*;

/**
 *
 * @author Contributor
 */
public class ArrayLists {

    public static void main(String[] args) {
        Scanner ar = new Scanner(System.in);
        
        //Arraylists
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> numbers = new ArrayList<>();
        
        //populate arr
        names.add("see");
        names.add(1, "woq");
        names.add("edsni");
        names.add("Anakzwd");
        names.remove(2);
        numbers.add(1);
        numbers.add(4);
        
        //prompt and add to arrayList
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter name #" +" "+ i);
            String name = ar.next();
            names.add(i,name);
        }
        
        String val = names.get(0);
        for(String name: names){
            System.out.println(name);
        }
    }
}
