# Oğuz Karan — Java ile Uygulama Geliştirme 1: Tam Haftalık Müfredat Haritası (SRT + Ders Notları)

Bu harita, `transcripts/` altındaki **138 adet video transkriptinin** (`1.HAFTA`–`61.HAFTA` + `Dosyalar` serisi) ve `OzetNotlar.md` dosyasının taranmasıyla **birebir video zaman damgalarına** göre çıkarılmıştır.

---

## ✅ 1.–12. Haftalar (Tamamlandı)
* **1.–2. Hafta (`001`–`004`):** Maven (`.m2`, `<systemPath>`, GitHub Remote Repo, Central), Git/GitHub temelleri, Yazılımda Test Süreçleri & JUnit/Jupiter.
* **3. Hafta (`005`–`006`):** Java 10 `var` Değişkenler (Type Inference), Kodun Çalışma Süresinin Ölçülmesi (`System.nanoTime`, `StopWatch`) → `TimeMeasurementTest.java` ✅
* **4.–5. Hafta (`007`–`010`):** `currentTimeMillis` vs `nanoTime`, Varargs / Ellipsis (`...`) & Overload → `VarargsOverloadTest.java` ✅, Git Branching/Merging.
* **6.–7. Hafta (`011`–`013`):** `BigDecimal` ve `BigInteger` (IEEE 754) → `PrecisionTest.java` ✅, Git Pull Request / Merge.
* **8.–10. Hafta (`014`–`017`):** Linux & VM kurulumu, Dizin Yapısı, Kullanıcı/Grup, `chmod`, `stdin`/`stdout`/`stderr`.
* **11.–12. Hafta (`018`–`021`):** Tarih-Zaman İşlemleri (`Date`, `Calendar`, `GregorianCalendar`, `LocalDate`/`LocalTime`/`LocalDateTime`, `Instant`, `ZonedDateTime`, `ChronoUnit`) → `DateTimeApiTest.java`, `ZonedAndInstantTest.java` ✅ *(+ `StringPoolTest`, `StringPerformanceTest`, `PassByValueTest`, `IntegerCacheTest` ✅)*

---

## 🎯 13.–20. Haftalar (Şu Anki Çalışma Hattımız)

### 📌 13. Hafta (`022` `11.11.2025` & `023` `13.11.2025`) — ŞU AN BURADAYIZ
* **API, Library ve Framework Kavramları** (`022` • `00:40:45–00:54:18`)
* **Nested Types Sınıflandırması** (`022` • `00:55:09–01:42:03`)
* **Local Classes & Nested (Static) Classes** (`023` • `00:26:32–02:11:26`)
* Anonim sınıflar ve Lambda karşılaştırmasına giriş (`023` • `00:40:31–01:27:52`)

### 📌 14. Hafta (`024` `18.11.2025` & `025` `20.11.2025`)
* **Inner Classes (Non-static Nested Classes)** (`024` • `00:05:01–01:29:47`)
* **Builder Pattern** (`024` • `01:02:37`, `025` • `00:42:24–02:04:43`)

### 📌 15. Hafta (`026` `25.11.2025`)
* **Anonim Sınıflar (Anonymous Classes) & Local Classes** (`026` • `00:14:37–02:17:23`)
* **`java.util.Timer` & `TimeUnit`** (`026` • `01:32:43–02:04:21`)

### 📌 16. Hafta (`027` `02.12.2025` & `028` `04.12.2025`)
* **Scheduler / Alarm / CountdownTimer (`TimeUnit`)** (`027` • `01:04:13–01:54:00`, `028` • `00:02:31–02:23:51`)
* **Lambda İfadelerine Giriş** (`028` • `01:30:39–01:55:49`)

### 📌 17.–18. Hafta (`029` `09.12.2025`, `030` `16.12.2025`, `031` `18.12.2025`)
* **Lambda İfadeleri & `@FunctionalInterface`** (`029` • `00:52:27–02:25:21`, `030` • `00:09:16–01:59:23`)
* **Method Reference (`::`)** (`031` • `00:01:06–02:25:39`)

### 📌 19. Hafta (`032` `23.12.2025` & `033` `25.12.2025`)
* **`@Annotation`** (`@Retention`, `@Target`, `@FunctionalInterface`, `@Override`, `@Deprecated`) (`032` • `00:24:05–01:49:41`)
* **Temel Reflection İşlemleri** (`033` • `00:05:17–02:01:46`) & Logging/Lombok'a giriş

### 📌 20. Hafta (`034` `30.12.2025`)
* **Logging (`SLF4J` / `Logger`)** (`034` • `00:00:19–01:47:09`)
* **Lombok (`@Builder` vb.)** (`034` • `00:55:39–01:53:26`)

---

## 📚 21.–40. Haftalar (İleri Core Java, Generics & Collections)
* **21.–26. Hafta (`035`–`044`):** Logging (`Log4j`, `SLF4J`, `Logback`), Lombok, Reflection derinleşme, Custom Annotations & `@SuppressWarnings`, `record`.
* **27.–29. Hafta (`045`–`049`):** `Iterable` & `Iterator` (`046`–`048`), `Optional` / `OptionalInt` / `OptionalLong` / `OptionalDouble` (`048`–`049`).
* **30.–31. Hafta (`050`–`051`):** Generics: **Invariance, Covariance, Contravariance & Wildcards** (`050` • `00:06:56–02:07:59`), `Objects` sınıfı & `Comparable` (`051`).
* **32.–35. Hafta (`052`–`057`):** Collections (`Vector`, `Stack`, `Queue`, `Comparator`).
* **36.–40. Hafta (`058`–`065`):** Hashing, `hashCode()` & `equals()` *(Bonus: `HashCodeEqualsContractTest.java` ✅)*, `HashSet`, `TreeSet`, `HashMap`, `TreeMap`, Javadoc.

---

## 🚀 41.–61. Haftalar & `Dosyalar` Serisi (Stream API, I/O, NIO.2, Concurrency)
* **41.–45. Hafta (`066`–`073`):** Stream API temelleri (`filter`, `Predicate`, `partition`), Reflection callbacks, `Enum`, `Factory`, `Singleton`, DTO Builder.
* **46.–48. Hafta (`074`–`079`):** `java.nio.file` (`Files`, `DirectoryStream`, `walkFileTree`, `FileVisitor`).
* **49.–58. Hafta (`080`–`101`):** Stream API derinleşme (`flatMap`, `MapReduce`, `Collectors.groupingBy`, `partitioningBy`, `IntStream`, `CSV`/text parse).
* **59.–61. Hafta (`102`–`107`):** `Collectors.summarizing*`, `Future`, `Callable`, `Thread` & `Lock`, Database/SQL entegrasyonu.
* **`Dosyalar` Paralel Serisi (29 Video):** `java.io` (`File`, `FileInputStream`/`OutputStream`, `DataOutputStream.writeUTF`, `Serialization`), NIO.2 (`Path.of`, `Channel`, `ByteBuffer`), Concurrency (`Executors`, Java 21 **Virtual Threads / Sanal İplikler**) ve TCP/Socket temelleri.
