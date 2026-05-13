package com.epam.hometasks.Task4_ArraysAndStrings;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Consumer;

public class DuplicatesInStringAndTheirCOunt {
    public static void main(String[] args) {

        Logger logger = LogManager.getLogger(DuplicatesInStringAndTheirCOunt.class);

        Consumer<String> duplicteChars = (str) -> {
            Map<Character, Integer> dupCountMap = new LinkedHashMap<>();
            for (int i = 0; i < str.length(); i++) {
                char charAti = str.charAt(i);
                if (dupCountMap.containsKey(charAti)) {
                    dupCountMap.put(charAti, dupCountMap.get(charAti) + 1);
                } else dupCountMap.put(charAti, 1);
            }
            logger.info("Counted all the duplicates in the string");
            System.out.println(dupCountMap);
        };


        String duplicate = "abcddett";
        duplicteChars.accept(duplicate);

    }


}
