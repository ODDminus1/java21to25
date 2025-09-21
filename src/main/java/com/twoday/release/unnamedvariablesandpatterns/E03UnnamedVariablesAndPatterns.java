void main() {
    try {
        String myString = null;
        System.out.println(myString.toLowerCase());
    } catch (NullPointerException _) {
        System.out.println("Fikk NPE");
    }
}