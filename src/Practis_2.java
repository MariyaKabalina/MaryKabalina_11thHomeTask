public class Practis_2 {
    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("AbraCadabra");
        text.append("xxxx");
        text.insert(5, "y");
        text.delete(3, 6);
        text.reverse();
        text.toString();
        System.out.println(text);
    }
}
