package corejava.strings.stringmethods;


import java.util.Arrays;

public class StringMethods {

    public static void main(String[] args) {

        String name1 = "Pavithra";
        String name2 = new String("pavithra");
        String name3 = "pavithra";

        String designation = "Software Developer";
        String location = new String("Hyderabad");

        String s = "Java";

        // 1. length()
        System.out.println("1. length(): " + name1.length());

        // 2. charAt()
        System.out.println("2. charAt(): " + s.charAt(2));

        // 3. substring(int)
        System.out.println("3. substring(int): " + s.substring(2));

        // 4. substring(int, int)
        System.out.println("4. substring(int, int): " + s.substring(1, 3));

        // 5. equals()
        System.out.println("5. equals(): " + name2.equals(name1));

        // 6. equalsIgnoreCase()
        System.out.println("6. equalsIgnoreCase(): " +
                name2.equalsIgnoreCase(name1));

        // 7. compareTo()
        System.out.println("7. compareTo(): " +
                "Apple".compareTo("Banana"));

        // 8. compareToIgnoreCase()
        System.out.println("8. compareToIgnoreCase(): " +
                "JAVA".compareToIgnoreCase("java"));

        // 9. contains()
        System.out.println("9. contains(): " +
                designation.contains("Developer"));

        // 10. startsWith()
        System.out.println("10. startsWith(): " +
                designation.startsWith("Software"));

        // 11. endsWith()
        System.out.println("11. endsWith(): " +
                designation.endsWith("Developer"));

        // 12. indexOf(char)
        System.out.println("12. indexOf(char): " + s.indexOf('a'));

        // 13. indexOf(String)
        System.out.println("13. indexOf(String): " +
                designation.indexOf("Developer"));

        // 14. lastIndexOf(char)
        System.out.println("14. lastIndexOf(char): " + s.lastIndexOf('a'));

        // 15. lastIndexOf(String)
        System.out.println("15. lastIndexOf(String): " +
                "Java Developer".lastIndexOf("a"));

        // 16. replace(CharSequence, CharSequence)
        System.out.println("16. replace(): " +
                designation.replace("Software", "Java"));

        // 17. replace(char, char)
        System.out.println("17. replace(char): " +
                s.replace('a', 'o'));

        // 18. replaceAll()
        System.out.println("18. replaceAll(): " +
                "abc123".replaceAll("[0-9]", ""));

        // 19. replaceFirst()
        System.out.println("19. replaceFirst(): " +
                "banana".replaceFirst("a", "o"));

        // 20. toUpperCase()
        System.out.println("20. toUpperCase(): " +
                location.toUpperCase());

        // 21. toLowerCase()
        System.out.println("21. toLowerCase(): " +
                name1.toLowerCase());

        // 22. trim()
        System.out.println("22. trim(): " +
                "  Java  ".trim());

        // 23. strip()
        System.out.println("23. strip(): " +
                "  Java  ".strip());

        // 24. isEmpty()
        System.out.println("24. isEmpty(): " +
                "".isEmpty());

        // 25. isBlank()
        System.out.println("25. isBlank(): " +
                "   ".isBlank());

        // 26. concat()
        System.out.println("26. concat(): " +
                "Hello ".concat(name1));

        // 27. split()
        String[] words = "Java Python SQL".split(" ");
        System.out.println("27. split(): " +
                Arrays.toString(words));

        // 28. toCharArray()
        char[] characters = s.toCharArray();
        System.out.println("28. toCharArray(): " +
                Arrays.toString(characters));

        // 29. getBytes()
        byte[] bytes = s.getBytes();
        System.out.println("29. getBytes(): " +
                Arrays.toString(bytes));

        // 30. intern()
        String interned = name2.intern();
        System.out.println("30. intern(): " +
                (interned == name3));

        // 31. matches()
        System.out.println("31. matches(): " +
                "12345".matches("\\d+"));

        // 32. valueOf()
        System.out.println("32. valueOf(): " +
                String.valueOf(100));

        // 33. join()
        System.out.println("33. join(): " +
                String.join("-", "Java", "Python", "SQL"));

        // 34. repeat()
        System.out.println("34. repeat(): " +
                "Hi ".repeat(3));

        // 35. lines()
        System.out.println("35. lines():");
        "Java\nPython\nSQL".lines()
                .forEach(line -> System.out.println(line));

        // 36. codePointAt()
        System.out.println("36. codePointAt(): " +
                "AB".codePointAt(0));

        // 37. codePointBefore()
        System.out.println("37. codePointBefore(): " +
                "AB".codePointBefore(1));

        // 38. codePointCount()
        System.out.println("38. codePointCount(): " +
                s.codePointCount(0, s.length()));

        // 39. contentEquals()
        StringBuffer sb = new StringBuffer("Java");
        System.out.println("39. contentEquals(): " +
                s.contentEquals(sb));

        // 40. regionMatches()
        System.out.println("40. regionMatches(): " +
                s.regionMatches(0, "Java", 0, 4));

        // 41. subSequence()
        System.out.println("41. subSequence(): " +
                s.subSequence(1, 3));

        // 42. hashCode()
        System.out.println("42. hashCode(): " +
                s.hashCode());

        // 43. toString()
        System.out.println("43. toString(): " +
                location.toString());

    }
}
