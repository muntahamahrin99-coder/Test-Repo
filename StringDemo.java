import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;

public class StringDemo {

    public static void main(String[] args) {

        // ==========================================
        // 1. STRING LITERAL
        // ==========================================
        String name1 = "Saiful";
        String name2 = "Saiful";

        System.out.println("=== STRING LITERAL ===");
        System.out.println(name1);
        System.out.println(name2);

        // ==========================================
        // 2. STRING OBJECT
        // ==========================================
        String name3 = new String("Saiful");
        String name4 = new String("Saiful");

        System.out.println("\n=== STRING OBJECT ===");
        System.out.println(name3);
        System.out.println(name4);

        // ==========================================
        // 3. == VS equals()
        // ==========================================
        System.out.println("\n=== COMPARISON ===");

        System.out.println(name1 == name2); // true
        System.out.println(name3 == name4); // false

        System.out.println(name1.equals(name2)); // true
        System.out.println(name3.equals(name4)); // true

        // ==========================================
        // 4. length()
        // ==========================================
        String text = "Java Programming";

        System.out.println("\nlength()");
        System.out.println(text.length());

        // ==========================================
        // 5. charAt()
        // ==========================================
        System.out.println("\ncharAt()");
        System.out.println(text.charAt(0));
        System.out.println(text.charAt(5));

        // ==========================================
        // 6. toUpperCase()
        // ==========================================
        System.out.println("\ntoUpperCase()");
        System.out.println(text.toUpperCase());

        // ==========================================
        // 7. toLowerCase()
        // ==========================================
        System.out.println("\ntoLowerCase()");
        System.out.println(text.toLowerCase());

        // ==========================================
        // 8. contains()
        // ==========================================
        System.out.println("\ncontains()");
        System.out.println(text.contains("Java"));
        System.out.println(text.contains("Python"));

        // ==========================================
        // 9. startsWith()
        // ==========================================
        System.out.println("\nstartsWith()");
        System.out.println(text.startsWith("Java"));

        // ==========================================
        // 10. endsWith()
        // ==========================================
        System.out.println("\nendsWith()");
        System.out.println(text.endsWith("g"));

        // ==========================================
        // 11. indexOf()
        // ==========================================
        System.out.println("\nindexOf()");
        System.out.println(text.indexOf("P"));

        // ==========================================
        // 12. lastIndexOf()
        // ==========================================
        System.out.println("\nlastIndexOf()");
        System.out.println(text.lastIndexOf("a"));

        // ==========================================
        // 13. substring()
        // ==========================================
        System.out.println("\nsubstring()");
        // text = text.substring(5);
        System.out.println(text.substring(5).toUpperCase());
        System.out.println(text.substring(0, 4).toUpperCase());

        // ==========================================
        // 14. replace()
        // ==========================================
        System.out.println("\nreplace()");
        System.out.println(text.replace("Java", "Spring"));
        System.out.println(text);

        // ==========================================
        // 15. trim()
        // ==========================================
        String str = "   Hello Java   ";

        System.out.println("\ntrim()");
        System.out.println(str.trim());

        // ==========================================
        // 16. isEmpty()
        // ==========================================

        String empty;
        System.out.println("\nisEmpty()");
        empty = "";
        System.out.println(empty.isEmpty());

        // ==========================================
        // 17. isBlank() (Java 11+)
        // ==========================================
        String blank = "";

        System.out.println("\nisBlank()");
        System.out.println(blank.isBlank());

        // ==========================================
        // 18. concat()
        // ==========================================
        System.out.println("\nconcat()");
        System.out.println("Hello ".concat("World"));

        // ==========================================
        // 19. compareTo()
        // ==========================================
        System.out.println("\ncompareTo()");
        System.out.println("A".compareTo("a"));

        // ==========================================
        // 20. equalsIgnoreCase()
        // ==========================================
        System.out.println("\nequalsIgnoreCase()");
        String nameL = "JAVA";
        String nameS = "java";
        System.out.println(nameL.equalsIgnoreCase(nameS));

        // ==========================================
        // 21. split()
        // ==========================================
        System.out.println("\nsplit()");

        String csv = "Java,Spring,Angular,Oracle";

        String[] skills = csv.split(",");
        // for (String s : skills) {
        // System.out.println(s);
        // }
        skills[2] = "ReactJS";
        String joinVal = String.join(",", skills);

        System.out.println(joinVal);

        // ==========================================
        // 22. join()
        // ==========================================
        System.out.println("\njoin()");

        System.out.println(
                String.join(" - ",
                        "Java",
                        "Spring",
                        "Angular"));

        // ==========================================
        // 23. valueOf()
        // ==========================================
        System.out.println("\nvalueOf()");

        int number = 100;

        String numberText = String.valueOf(number);

        System.out.println(numberText);

        // ==========================================
        // 24. repeat() (Java 11+)
        // ==========================================
        System.out.println("\nrepeat()");
        String val = "Java";
        System.out.println(val.repeat(10));

        // ==========================================
        // 25. format()
        // ==========================================
        System.out.println("\nformat()");

        String result = String.format("Name: %s Age: %d",
                "Saiful",
                30);

        System.out.println(result);
    }

    static void stringMethods() {
        System.out.println("=== String methods ===");

        String text = "  Hello Java String  ";
        String name = "Java";
        String csv = "red,green,blue";
        String empty = "";
        String blank = "   ";

        System.out.println("Original: [" + text + "]");
        System.out.println("length(): " + text.length());
        System.out.println("isEmpty(): " + empty.isEmpty());
        System.out.println("isBlank(): " + blank.isBlank());
        System.out.println("charAt(2): " + text.charAt(2));
        System.out.println("substring(2): [" + text.substring(2) + "]");
        System.out.println("substring(2, 7): [" + text.substring(2, 7) + "]");

        System.out.println("equals(\"Java\"): " + name.equals("Java"));
        System.out.println("equalsIgnoreCase(\"java\"): " + name.equalsIgnoreCase("java"));
        System.out.println("compareTo(\"Kotlin\"): " + name.compareTo("Kotlin"));
        System.out.println("compareToIgnoreCase(\"java\"): " + name.compareToIgnoreCase("java"));

        System.out.println("contains(\"Java\"): " + text.contains("Java"));
        System.out.println("startsWith(\"  He\"): " + text.startsWith("  He"));
        System.out.println("endsWith(\"  \"): " + text.endsWith("  "));
        System.out.println("indexOf(\"Java\"): " + text.indexOf("Java"));
        System.out.println("lastIndexOf(\"l\"): " + text.lastIndexOf("l"));

        System.out.println("toLowerCase(): " + name.toLowerCase());
        System.out.println("toUpperCase(): " + name.toUpperCase());
        System.out.println("toUpperCase(Locale.ROOT): " + name.toUpperCase(Locale.ROOT));

        System.out.println("trim(): [" + text.trim() + "]");
        System.out.println("strip(): [" + text.strip() + "]");
        System.out.println("stripLeading(): [" + text.stripLeading() + "]");
        System.out.println("stripTrailing(): [" + text.stripTrailing() + "]");

        System.out.println("replace('l', 'L'): " + text.replace('l', 'L'));
        System.out.println("replace(\"Java\", \"Core Java\"): " + text.replace("Java", "Core Java"));
        System.out.println("replaceAll(\"\\\\s+\", \"-\"): " + text.trim().replaceAll("\\s+", "-"));
        System.out.println("replaceFirst(\"l\", \"L\"): " + text.replaceFirst("l", "L"));

        System.out.println("split(\",\"): " + Arrays.toString(csv.split(",")));
        System.out.println("join(\" | \", ...): " + String.join(" | ", "A", "B", "C"));
        System.out.println("concat(\" Language\"): " + name.concat(" Language"));
        System.out.println("repeat(3): " + name.repeat(3));

        System.out.println("toCharArray(): " + Arrays.toString(name.toCharArray()));
        System.out.println("getBytes(): " + Arrays.toString(name.getBytes(StandardCharsets.UTF_8)));
        System.out.println("String.valueOf(123): " + String.valueOf(123));
        System.out.println("String.format(): " + String.format("Name: %s, Age: %d", "Ali", 20));

        System.out.println("matches(\"[A-Za-z]+\\\"): " + name.matches("[A-Za-z]+"));
        System.out.println("intern(): " + name.intern());
        System.out.println();
    }

    static void stringBuilderMethods() {
        System.out.println("=== StringBuilder methods ===");

        StringBuilder sb = new StringBuilder("Java");

        System.out.println("Original: " + sb);
        System.out.println("length(): " + sb.length());
        System.out.println("capacity(): " + sb.capacity());

        sb.append(" Programming");
        System.out.println("append(): " + sb);

        sb.insert(5, "Core ");
        System.out.println("insert(): " + sb);

        sb.replace(5, 10, "Advanced ");
        System.out.println("replace(): " + sb);

        sb.delete(5, 14);
        System.out.println("delete(): " + sb);

        sb.deleteCharAt(4);
        System.out.println("deleteCharAt(): " + sb);

        sb.setCharAt(0, 'j');
        System.out.println("setCharAt(): " + sb);

        System.out.println("charAt(1): " + sb.charAt(1));
        System.out.println("substring(1): " + sb.substring(1));
        System.out.println("substring(1, 4): " + sb.substring(1, 4));
        System.out.println("indexOf(\"Program\"): " + sb.indexOf("Program"));
        System.out.println("lastIndexOf(\"a\"): " + sb.lastIndexOf("a"));

        sb.reverse();
        System.out.println("reverse(): " + sb);

        sb.reverse();
        sb.ensureCapacity(50);
        System.out.println("ensureCapacity(50), capacity(): " + sb.capacity());

        sb.setLength(4);
        System.out.println("setLength(4): " + sb);

        System.out.println("toString(): " + sb.toString());
        System.out.println();
    }

    static void stringBufferMethods() {
        System.out.println("=== StringBuffer methods ===");

        StringBuffer buffer = new StringBuffer("Hello");

        System.out.println("Original: " + buffer);
        System.out.println("length(): " + buffer.length());
        System.out.println("capacity(): " + buffer.capacity());

        buffer.append(" World");
        System.out.println("append(): " + buffer);

        buffer.insert(6, "Java ");
        System.out.println("insert(): " + buffer);

        buffer.replace(6, 11, "Beautiful ");
        System.out.println("replace(): " + buffer);

        buffer.delete(6, 16);
        System.out.println("delete(): " + buffer);

        buffer.deleteCharAt(5);
        System.out.println("deleteCharAt(): " + buffer);

        buffer.setCharAt(0, 'h');
        System.out.println("setCharAt(): " + buffer);

        System.out.println("charAt(1): " + buffer.charAt(1));
        System.out.println("substring(1): " + buffer.substring(1));
        System.out.println("substring(1, 4): " + buffer.substring(1, 4));
        System.out.println("indexOf(\"World\"): " + buffer.indexOf("World"));
        System.out.println("lastIndexOf(\"l\"): " + buffer.lastIndexOf("l"));

        buffer.reverse();
        System.out.println("reverse(): " + buffer);

        buffer.reverse();
        buffer.ensureCapacity(40);
        System.out.println("ensureCapacity(40), capacity(): " + buffer.capacity());

        buffer.setLength(5);
        System.out.println("setLength(5): " + buffer);

        System.out.println("toString(): " + buffer.toString());
        System.out.println();

        System.out.println("Note:");
        System.out.println("String is immutable.");
        System.out.println("StringBuilder is mutable and faster, but not synchronized.");
        System.out.println("StringBuffer is mutable and synchronized, so it is thread-safe.");
    }
}