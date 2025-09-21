public class Practis_1 {
    public static void main(String[] args) {
        String first = "Abra   ";
        String second = "    Cadabra";

        //1.1
        System.out.println(first + second);
        System.out.println("Abra   ".concat("    Cadabra"));

        //1.2
        System.out.println(first.equals(second));
        System.out.println(first.equalsIgnoreCase(second));

        //1.3
        System.out.println(first.substring(3) + second.substring(5));

        // 1.4
        System.out.println("Длина строки 1:" + " " + first.length() + ":" + "длина строки 2:" + " " + second.length());

        //1.5
        System.out.println(first.indexOf('a'));

        //1.6
        boolean text = true;
        String string = String.valueOf(text);
        System.out.println(string);


        //1.7
        System.out.println(first.toLowerCase());
        System.out.println(second.toUpperCase());

        //1.8
        System.out.println(first.replace('b', '%'));

        //1.9
        System.out.println(first.trim() + " " + second.trim());

        //1.10
        System.out.println(first.isEmpty());
        System.out.println(second.isBlank());

        //1.11
        System.out.println(second.split("a"));


    }
}
