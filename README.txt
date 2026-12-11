DripTrap - mod na Fabric 1.21.4 (client)

JAK ZBUDOWAC .jar
A) GitHub (bez instalowania): wrzuc caly folder do nowego repozytorium na GitHub,
   wejdz w Actions -> build -> Artifacts -> driptrap-jar.
B) Lokalnie: zainstaluj Java 21 i Gradle 8.12, w folderze wpisz:  gradle build
   Plik .jar bedzie w build/libs/ (wez ten bez "-sources").

Do gry: wrzuc .jar + Fabric API do folderu mods (Fabric Loader 0.16+).

JAK DZIALA
Trzymaj pointed dripstone w rece i trzymaj prawy przycisk myszy.
Patrz na blok obok klapy. Mod w kolko: stawia dripstone -> przelacza klape -> przelacza klape.
Tempo: STEP_DELAY_TICKS w DripTrapClient.java.
