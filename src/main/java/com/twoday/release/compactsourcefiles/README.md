# JEP 512 - Java 25 - Compact Source Files and Instance Main Methods

Inngangsterskelen til Java har lenge vært enormt høy.

```java
public class MyClass {
    static void main(String... args){}
}
```

- Hva er public?
- Hva er class?
- Hvorfor må resten være pakket inn i class?
- Hvorfor må jeg navngi klassen likt som filnavnet?
- Hva er static?
- void?
- hva er args?
- hva betyr dot-dot-dot

Denne nye funksjonaliteten gir en mye lavere inngangsterskel for nye javautviklere.

Gir mulighet for å bruke java for enkel scripting og kommandolinjeverktøy.

Tilbyr implisitt import av `java.base`, samt en forenklet I/O funksjonalitet via `IO`.