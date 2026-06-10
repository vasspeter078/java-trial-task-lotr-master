package main;

import main.entity.Hero;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Preparation {

    public static List<Hero> setFormation(List<Hero> heroes) {
        //Sorting
        for (int i = 1; i < heroes.size() - 1; i++) {
            for (int j = 0; j < heroes.size() - i; j++) {
                if (heroes.get(j).getHealth() > heroes.get(j + 1).getHealth()) {
                    Hero temp = heroes.get(j);
                    heroes.set(j, heroes.get(j + 1));
                    heroes.set(j + 1, temp);
                }
            }
        }

        //Declaring variables
        int size = heroes.size();
        Hero firstElement = null;
        List<Hero> firstArray = new ArrayList<>();
        Hero middleElement = null;
        List<Hero> secondArray = new ArrayList<>();
        Hero lastElement = null;

        //Last element
        if (!heroes.isEmpty()) {
            lastElement = heroes.getLast();
            heroes.removeLast();
        }

        //First element
        if (!heroes.isEmpty()) {
            firstElement = heroes.getLast();
            heroes.removeLast();
        }

        //Middle element
        if (!heroes.isEmpty()) {
            if (size % 2 != 0) {
                middleElement = heroes.getFirst();
                heroes.removeFirst();
            }
        }

        //Splitting into two
        while (!heroes.isEmpty()) {
            firstArray.add(heroes.getLast());
            heroes.removeLast();
            if (!heroes.isEmpty()) {
                secondArray.add(heroes.getLast());
                heroes.removeLast();
            }
        }

        //Result list
        List<Hero> resultList = new ArrayList<>();

        //Adding the first element
        if (firstElement != null) {
            resultList.add(firstElement);
        }

        //Adding the first array
        if (!firstArray.isEmpty()) {
            for (int i = 0; i < firstArray.size(); i++) {
                resultList.add(firstArray.get(i));
            }
        }

        //Adding the middle element
        if (middleElement != null) {
            resultList.add(middleElement);
        }

        //Adding the second array
        if (!secondArray.isEmpty()) {
            for (int i = 0; i < secondArray.size(); i++) {
                resultList.add(secondArray.get(i));
            }
        }

        //Adding the last element
        if (lastElement != null) {
            resultList.add(lastElement);
        }

        return resultList;
    }
}
