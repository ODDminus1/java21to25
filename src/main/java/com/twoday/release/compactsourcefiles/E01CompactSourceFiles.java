void main() {
    IO.println("Se! Jeg er en java kodelinje uten objekt!");
    var listeAvOrd = List.of("hei", "på", "deg");
    listeAvOrd.stream()
            .map("%s "::formatted)
            .forEach(IO::print);
}