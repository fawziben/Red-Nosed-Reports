package main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SafetyController {

    public static boolean checkLine(String line) {
        List<Integer> numbersList = new ArrayList<>();
        for (String s : line.trim().split("\\s+")) {
            numbersList.add(Integer.parseInt(s));
        }

        if (isSafe(numbersList)) return true;

        for (int i = 0; i < numbersList.size(); i++) {
            List<Integer> temp = new ArrayList<>(numbersList);
            temp.remove(i);
            if (isSafe(temp)) return true;
        }

        return false;
    }

    private static boolean isSafe(List<Integer> list) {
        if (list.size() < 2) return true;

        boolean increasing = list.get(1) > list.get(0);

        for (int i = 1; i < list.size(); i++) {
            int diff = list.get(i) - list.get(i - 1);
            if (diff == 0 || Math.abs(diff) > 3) return false;
            if ((increasing && diff < 0) || (!increasing && diff > 0)) return false;
        }
        return true;
    }
}
