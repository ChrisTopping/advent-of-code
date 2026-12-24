package com.cpt.adventofcode.solution.year2026.day4;

import dev.christopping.tensor.Index;
import dev.christopping.tensor.Vector;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class BarcodeAnalyser {

    public static int getShortestSequenceLength(String barcode) {
        Set<String> uniqueColours = Arrays.stream(barcode.replaceAll("/?", "").split(""))
                .collect(Collectors.toSet());

        if (uniqueColours.size() <= 1) {
            return 1;
        }

        for (int i = 1; i < barcode.length(); i++) {
            if (hasShortestSequenceOf(barcode, i)) {
                return i;
            }
        }
        return barcode.length();
    }

    private static boolean hasShortestSequenceOf(String barcode, int length) {
        Vector<Character> pattern = Vector.of();
        for (int i = 0; i < barcode.length(); i++) {
            char colour = barcode.charAt(i);
            if (colour != '?') {
                if (pattern.get(i % length) != null && pattern.get(i % length) != colour) {
                    return false;
                }
                    
                pattern.setIfAbsent(colour, Index.of(i % length));
            }
        }
        return true;
    }
}
