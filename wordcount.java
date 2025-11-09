public class wordcount {
    public static void main(String[] args) {
        String str = " Hello World How are you ";
        str = str.trim();
        String[] words = str.split("\\s+");
        System.out.println("Word count is : " + words.length);
    }
}
