# JEP 491 - JAVA 24 - Synchronize Virtual Threads without pinning

Virtual threads har pleid å ha problemet med å ikke frigjøre plattformtråder når prosessen møtte på synchronized blocks.