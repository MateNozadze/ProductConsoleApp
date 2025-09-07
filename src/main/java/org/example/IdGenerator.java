package org.example;

import java.util.HashSet;
import java.util.Random;

public class IdGenerator {

    private static Random random = new Random(2);
    static HashSet<Integer> RandId = new HashSet<>();
    public static int generateId(){
        int newId;
        do{
            newId = random.nextInt(1000000);
        }while (RandId.contains(newId));
        RandId.add(newId);
        return newId;
    }
}
