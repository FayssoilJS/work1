# TP Java — Projet sans Maven (from scratch)

> Travaux Pratiques réalisés en suivant le tutoriel YouTube du **Professeur Mohamed Youssfi**, qui montre de A à Z comment créer un projet Java complet **sans outil de build** comme Maven ou Gradle — tout est fait manuellement afin de comprendre les concepts de manière fondamentale.

---

## Objectif du TP

L'objectif de ce TP est de comprendre les bases du développement Java sans s'appuyer sur des outils automatiques. On apprend à :

- Organiser manuellement la structure d'un projet Java
- Compiler des fichiers `.java` avec `javac` en gérant le classpath
- Exécuter une application Java avec `java`
- Écrire et exécuter des tests unitaires avec **JUnit 4** sans Maven
- Créer un fichier `.jar` exécutable manuellement

---

## Structure du projet

```
work1/
├── lib/                        # Dépendances externes (JARs)
│   ├── junit-4.13.2.jar
│   └── hamcrest-core-1.3.jar
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── ma/enset/myapp/
│   │   │       ├── MyApp.java          # Classe principale (main)
│   │   │       └── service/
│   │   │           └── MyService.java  # Logique métier
│   │   └── resources/
│   │       └── MANIFEST.TXT           # Manifest pour le JAR
│   └── test/
│       └── java/
│           └── ma/enset/myapp/service/
│               └── MyServiceTest.java  # Tests unitaires JUnit
└── target/
    ├── classes/                # Fichiers .class compilés
    └── app.jar                 # JAR exécutable final
```

---

## Description des classes

### `MyService.java`
Contient la logique métier de l'application. Expose une méthode `compute(double a, double b)` qui retourne la somme de deux nombres.

### `MyApp.java`
Classe principale avec la méthode `main`. Elle attend deux arguments en ligne de commande, appelle `MyService.compute()` et affiche le résultat.

### `MyServiceTest.java`
Classe de test JUnit 4 qui vérifie que `MyService.compute()` retourne bien la bonne valeur.

---

## Compilation

### 1. Créer les dossiers de sortie
```bash
mkdir -p target/classes
```

### 2. Compiler toutes les sources d'un coup
```bash
find src -name "*.java" | xargs javac -cp "lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar" -d target/classes
```

> Sur **Windows**, remplacer `:` par `;` dans le classpath.

---

## Exécution

```bash
java -cp target/classes ma.enset.myapp.MyApp 6 8
```

**Résultat attendu :**
```
La somme de 6.0 et 8.0 est 14.0
```

---

## Tests unitaires (JUnit 4)

### Compiler avec les sources de test
```bash
find src -name "*.java" | xargs javac -cp "lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar" -d target/classes
```

### Exécuter les tests
```bash
java -cp "lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar:target/classes" \
     org.junit.runner.JUnitCore ma.enset.myapp.service.MyServiceTest
```

**Résultat attendu :**
```
JUnit version 4.13.2
.
Time: 0.xxx

OK (1 test)
```

---

## Création du JAR exécutable

```bash
jar --create --file target/app.jar \
    --manifest src/main/resources/MANIFEST.TXT \
    -C target/classes .
```

### Exécuter le JAR
```bash
java -jar target/app.jar 6 8
```

---

## éférence

Tutoriel réalisé d'après le cours YouTube du **Professeur Mohamed Youssfi** — *Bases et Outils de Développement JAVA - Java sans IDE et sans Maven*.
