package main;

import main.entity.Hero;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Preparation {

    public static List<Hero> setFormation(List<Hero> heroes) {
        // TODO
        //sort asc
        for (int i = 1; i < heroes.size() - 1; i++) {
            for (int j = 0; j < heroes.size() - i; j++) {
                if (heroes.get(j).getHealth() > heroes.get(j + 1).getHealth()) {
                    Hero temp = heroes.get(j);
                    heroes.set(j, heroes.get(j + 1));
                    heroes.set(j + 1, temp);
                }
            }
        }
        int size = heroes.size();
        Hero firstElement = null;
        List<Hero> firstArray = new ArrayList<>();
        Hero middleElement = null;
        List<Hero> secondArray = new ArrayList<>();
        Hero lastElement = null;
        if (!heroes.isEmpty()) {
            lastElement = heroes.getLast();
            heroes.removeLast();
        }
        if (!heroes.isEmpty()) {
            firstElement = heroes.getLast();
            heroes.removeLast();
        }
        if (!heroes.isEmpty()) {
            if (size % 2 != 0) {
                middleElement = heroes.getFirst();
                heroes.removeFirst();
            }
        }
        while (!heroes.isEmpty()) {
            firstArray.add(heroes.getLast());
            heroes.removeLast();
            if (!heroes.isEmpty()) {
                secondArray.add(heroes.getLast());
                heroes.removeLast();
            }
        }
        List<Hero> resultList = new ArrayList<>();
        if (firstElement != null) {
            resultList.add(firstElement);
        }
        if (!firstArray.isEmpty()) {
            for (int i = 0; i < firstArray.size(); i++) {
                resultList.add(firstArray.get(i));
            }
        }
        if (middleElement != null) {
            resultList.add(middleElement);
        }
        if (!secondArray.isEmpty()) {
            for (int i = 0; i < secondArray.size(); i++) {
                resultList.add(secondArray.get(i));
            }
        }
        if (lastElement != null) {
            resultList.add(lastElement);
        }
        return resultList;
    }
}
