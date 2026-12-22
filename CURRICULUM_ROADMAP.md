# Oğuz Karan — Java ile Uygulama Geliştirme 1: Detaylı Haftalık Müfredat (1.–61. Hafta + Dosyalar)

Bu dosya OzetNotlar.md (17.335 satır) ve 	ranscripts/ altındaki 138 video transkripti çapraz kontrol edilerek hazırlanmıştır.

### ✅ 1. Hafta: Maven ile Kütüphane Kullanımı ve Paketleme
* **Kaynak:** pom.xml • 001 (12.08.2025), 002 (14.08.2025)
* **Özet:** Maven local (.m2), systemPath, GitHub remote repository, Maven Central ve Executable JAR yapısı.
  * Maven Kütüphane Kullanım Yolları: (1) Host makinedeki .m2 local repository, (2) Proje içi <systemPath>, (3) GitHub gibi özel remote repository, (4) Apache Maven Central.
  * Kritik Uyarı (<systemPath> Deprecation): Kütüphaneyi proje içine koyup <systemPath> ile bağlamak sürüm yönetimini zorlaştırır; Maven bu kullanım için uzun süredir deprecated uyarısı vermektedir.
  * GitHub Remote Repo & Arama Sırası: mvn install:install-file ile kurulup raw.github.com üzerinden bağlanır. Maven bağımlılığı sırasıyla local (.m2) → Maven Central → remote repo düzeninde arar.

### ✅ 2. Hafta: Yazılımda Test Süreçleri ve JUnit 5 (Jupiter)
* **Kaynak:** 003 (19.08.2025), 004 (21.08.2025)
* **Özet:** Test piramidi, birim testi yaklaşımları, JUnit terimleri ve Verification vs Validation ayrımı.
  * Test Aşamaları: Programcının kendi yazdığı metodu test ettiği birim testi (unit test) ile başlar; ardından entegrasyon, modül, kabul (acceptance), kurum içi alfa ve gerçek kullanıcı beta testleri gelir.
  * 3 Pratik Yaklaşım: Hiç yapmamak (deadline baskısı), katı katıya her şeyi test etmek ve en ideali olan gereken birimler için birim testi yapmak.
  * JUnit & V&V Ayrımı: setup, teardown, input, expected, actual kavramları. Verification kodun teknik olarak doğru çalışması, Validation ise doğru işi (gereksinimi) yapmasıdır.

### 🔄 3. Hafta: Java 10 var Değişkenler & Kod Çalışma Süresi (System.nanoTime)
* **Kaynak:** TimeMeasurementTest.java ✅ • 005 (26.08.2025), 006 (28.08.2025 • 02:13:31)
* **Özet:** Contextual keyword var (type inference) kuralları ve System.nanoTime ile hassas süre ölçümü.
  * var & Contextual Keyword: Geriye dönük uyumluluk için bağlamsal anahtar sözcüktür. Yalnızca yerel değişkenlerde, döngülerde ve Java 11+ lambda parametrelerinde kullanılabilir; sınıf alanı veya metot parametresi olamaz.
  * Kesin Yasaklar: İlk değer verilmeden (var a;) veya tek deyimde virgülle (var a = 10, b = 20;) bildirilemez. Tür derleme zamanında sabitlenir, çalışma zamanında değişmez.
  * always applicable: Oğuz Hoca derste tür ne olursa olsun kullanılabildiği her yerde var tercih edileceğini vurgular.

### ✅ 4. Hafta: StopWatch, Varargs (Ellipsis ...) & Git Dağıtık VCS
* **Kaynak:** VarargsOverloadTest.java ✅ • 007 (02.09.2025 • 02:14:22), 008 (04.09.2025)
* **Özet:** currentTimeMillis vs nanoTime, Guava/Commons StopWatch, Varargs overload kuralları ve Git temelleri.
  * Süre Ölçümü & StopWatch: Takvim zamanı (currentTimeMillis) hassas ölçümlerde kullanılmaz; System.nanoTime(), Guava Stopwatch veya Apache Commons StopWatch tercih edilir.
  * Varargs / Ellipsis Kuralları: Arka planda dizi referansıdır. Metodun son parametresi olmak zorundadır, birden fazla ellipsis olamaz ve aynı türden dizi parametresiyle (int[] vs int...) overload edilemez.
  * Overload Önceliği: foo(10) çağrısında Exact (int) > Widening (long) > int... > long... sırası işler.

### ✅ 5. Hafta: Git Branching, Merging, Conflict & GitHub İş Akışı
* **Kaynak:** 009 (09.09.2025), 010 (11.09.2025)
* **Özet:** Dağıtık versiyon kontrolü, branch stratejileri, merge conflict çözümü ve Pull Request akışı.
  * Dağıtık Mimari (Linus Torvalds, 2005): Her geliştiricinin kendi lokalinde tüm branch ve commit geçmişi bulunur.
  * Kritik Komutlar & Tuzaklar: git checkout -b (yeni dal açıp geçme) vs git checkout, git rm -r --cached . (stage'den recursive geri alma).
  * GitHub Case-Study: Öğrencilerin feature branch açıp PR göndermesi, PR incelemeleri ve merge conflict çözümü uygulamalı işlenir.

### ✅ 6. Hafta: BigDecimal Sınıfı ve IEEE 754 Yuvarlama Hataları
* **Kaynak:** PrecisionTest.java ✅ • 011 (16.09.2025 • 00:28:16)
* **Özet:** IEEE 754 kayan nokta tuzakları, delta karşılaştırması, BigDecimal maliyeti ve RoundingMode.
  * IEEE 754 Tuzağı: double toplamalarında yuvarlama hatası oluşur; klasik çözüm Math.abs(c - d) < delta (veya JUnit delta overload'u) yaklaşımıdır.
  * Maliyet & Immutability: BigDecimal Number'dan türer, immutable'dır ancak çok makine komutu gerektirdiğinden gerekmediği yerde kullanılmamalıdır.
  * divide() & RoundingMode: Tek parametreli a.divide(b) sonsuz ondalıkta (1/3) exception fırlatır; divide(b, 10, RoundingMode.HALF_UP) veya setScale kullanılmalıdır.

### ✅ 7. Hafta: BigInteger Sınıfı ve Performans Karşılaştırması
* **Kaynak:** 012 (23.09.2025), 013 (25.09.2025)
* **Özet:** BigInteger kapasitesi, sabitleri, rassal sayı üretimi ve long vs BigInteger hız testi.
  * Kapasite & Sabitler: long sınırlarını aşan dev tamsayıları tutar; BigInteger.ZERO, ONE, TWO, TEN sabitlerine sahiptir ve immutable'dır.
  * Rassal Üretim & Aritmetik: new BigInteger(256, random), negate(), multiply(), remainder() ve compareTo() metotları işlenir.
  * StopWatch Performans Testi: Aynı büyük sayı için long tabanlı isPrime ile BigInteger tabanlı isPrime süreleri ölçülerek maliyet farkı somutlaştırılır.

### ✅ 8. Hafta: Linux VM Kurulumu (+ String Immutability & StringBuilder)
* **Kaynak:** StringPerformanceTest.java ✅ • 014 (02.10.2025 • 00:24:06)
* **Özet:** VirtualBox/VMware Ubuntu kurulumu; ek olarak String immutability ve StringBuilder performans testi.
  * Sanallaştırma Hazırlığı: İlerideki UNIX/Linux sistem programlama ve dosya erişim konuları için VirtualBox ve VMware Workstation/Player ile Ubuntu kurulumu anlatılır.
  * String Immutability: String değiştirilemez olduğu için döngüde += her adımda yeni nesne açar; dinamik birleştirmede StringBuilder kullanılır.
  * GitHub PR Kontrolleri: StopWatch ve BigInteger ödev PR'ları incelenir.

### ✅ 9. Hafta: Linux Dizin Yapısı (FHS) ve Kullanıcı/Grup Yönetimi
* **Kaynak:** 015 (07.10.2025), 016 (09.10.2025)
* **Özet:** Linux sistem dizinleri, giriş yöntemleri, /etc/passwd & /etc/shadow ve sudoer kavramı.
  * Dizin Yapısı: /bin, /sbin, /boot, /dev, /etc (editable text config), /home, /root, /usr, /var (loglar), /tmp dizinlerinin görevleri.
  * /etc/passwd & /etc/shadow: passwd dosyası 7 sütunludur (root UID=0); güvenlik için şifre özetleri yalnızca yetkili okunan /etc/shadow'da tutulur.
  * Kullanıcı Yönetimi: useradd -m ... -s /bin/bash, passwd, groupadd ve sudoer yetkisi.

### ✅ 10. Hafta: Dosya Sistemleri, Erişim Hakları (chmod) & stdin/stdout/stderr
* **Kaynak:** 017 (16.10.2025 • 00:40:52 & 01:36:28)
* **Özet:** VFS polymorphism mantığı, rwx izinleri (dizinlerde x hakkı!) ve standart akış yönlendirme.
  * VFS & Dosya Türleri: UNIX/Linux'ta normal dosya (-), dizin (d), pipe (p), soket (s), device (c/b) ve symlink (l) polimorfik biçimde dosya gibi ele alınır.
  * Kritik İzin Kuralı: rwx haklarında özellikle dizinlerde x hakkı o dizinden geçiş (traverse) hakkıdır; ara dizinde x yoksa içindeki dosyaya erişilemez (chmod 0751).
  * Standart Akışlar & Pipe: Java'da System.in, System.out, System.err; kabukta <, >, 2> ve prog1 | prog2 pipe kullanımı.

### ✅ 11. Hafta: Redirection Uygulamaları ve Eski Date / Calendar Sınıfları
* **Kaynak:** 018 (21.10.2025), 019 (23.10.2025 • 00:12:25)
* **Özet:** Date ve Calendar/GregorianCalendar sınıflarının tasarım hataları ve mutability sorunları.
  * java.util.Date: Java 1.0 ile eklendi, çoğu metodu deprecated'dır; ancak JDBC taban sınıfı olduğu için getTime() (1970 Epoch ms) bilinmelidir.
  * Calendar Tasarım Eleştirisi: Mutable'dır, tarih ve zamanı ayırmaz, aylar 0-indexed (0–11) tutulur ve geçersiz tarih sınırlarını kontrol etmez (new GregorianCalendar(2025, -26, 567) hata fırlatmaz!).
  * Ayın Son Günü: Eski API'de getActualMaximum(Calendar.DAY_OF_MONTH) kullanılırdı.

### ✅ 12. Hafta: Java 8 Date-Time API, Wrapper Cache & Pass-by-Value
* **Kaynak:** DateTimeApiTest, ZonedAndInstantTest, IntegerCacheTest, StringPoolTest, PassByValueTest ✅ • 020–021
* **Özet:** LocalDate/LocalDateTime/Instant/ZonedDateTime, ChronoUnit, DateTimeFormatter ve Wrapper Cache.
  * Modern Tasarım: LocalDate, LocalTime, LocalDateTime immutable'dır, ctor'ları private'tır, of()/now() factory metotlarıyla üretilir, aylar 1'den başlar ve ISO-8601 formatında string döner.
  * Süre & Ayın Son Günü: ChronoUnit.DAYS.between(...) ve DateTimeFormatter. Ayın son günü için en düşük maliyetli yol: today.withDayOfMonth(today.lengthOfMonth()).
  * Wrapper & String Pool: Integer/Long -128..127 aralığını cache'ler; referans eşitliği değil içerik için .equals() kullanılır.

### 🔄 13. Hafta: API/Library/Framework Ayrımı & Nested Types (Local Classes)
* **Kaynak:** 022 (11.11.2025 • 00:40:45 & 00:55:09), 023 (13.11.2025 • 00:26:32)
* **Özet:** IoC kavramı, Enum ile tasarım iyileştirme, Top-level vs Nested Types, Local Classes ve Effectively Final.
  * Library vs Framework: Framework yalnızca karmaşıklığı gizlemez, kod akışını ele geçirir (Inversion of Control - IoC) ve yeri geldiğinde programcının kodunu çağırır (Spring, Android, Qt).
  * Nested Types Sınıflandırması: local classes, nested (static) classes, inner classes, anonymous classes, lambda expressions, method reference.
  * Capture & Effectively Final: Yerel sınıfın dış blok değişkenini yakalamasına capture denir (arka planda private final alan + ctor parametresi). Yakalanan değişken effectively final olmalıdır.

### ⬜ 14. Hafta: Nested/Inner Classes & Builder Pattern (Memory Leak Tuzağı)
* **Kaynak:** 024 (18.11.2025 • 01:02:37), 025 (20.11.2025 • 00:42:24)
* **Özet:** Static nested name lookup, Fluent Builder Pattern, Inner class (a.new B()) ve Memory Leak.
  * Static Nested & Name Lookup: Dış sınıfla aynı isimde metot varsa içteki çağrı kendini çağırarak recursion yapar; dış sınıf için nitelikli çağrı (A.bar()) gerekir.
  * Fluent Builder: Sample.Builder ve Prompt.Builder örneklerinde dış sınıf ctor'u private yapılır.
  * Inner Class & Memory Leak: a.new B() sentaksıyla yaratılır, gizlice dış nesne referansı tutar (A.this.foo()). Dış nesne inner'ı, inner da dış nesneyi tutarsa GC toplayamaz ve bellek sızıntısı oluşur.

### ⬜ 15. Hafta: Anonim Sınıflar, Callback/VIP Metotlar & Timer/TimerTask
* **Kaynak:** 026 (25.11.2025 • 00:14:37 & 01:32:43)
* **Özet:** İsimsiz sınıflar (new UDT() {...}), High-order metotlar ve java.util.Timer asenkron zamanlama.
  * Anonim Sınıflar: new <UDT>(...) { ... }; tek adımda hem sınıf bildirir hem nesne yaratır; derleyici Sınıf, Sınıf diye isimlendirir.
  * Callback / VIP Metotlar: Soyut referans alıp içeride sanal metodu çağıran metotlar (Demo.doWork(A a)) high-order metottur.
  * Timer & TimerTask: Ana akışı bloke etmeden periyodik işler için TimerTask.run() override edilip scheduleAtFixedRate(..., 1000, 1000) ile çalıştırılır.

### ⬜ 16. Hafta: Alarm/CountDownScheduler Projeleri & TimeUnit
* **Kaynak:** 027 (02.12.2025 • 01:04:13), 028 (04.12.2025 • 00:02:31 & 01:30:39)
* **Özet:** Dijital saat, TimeUnit dönüşümleri, Alarm (Runnable vs TimerTask) ve CountDownScheduler.
  * TimeUnit & Dijital Saat: TimeUnit.convert / toHours ile birim dönüşümleri ve timer.cancel() ile sonlandırma.
  * Alarm Tasarım Dersi: start metodunun TimerTask (abstract sınıf) yerine Runnable (interface) almasının NYPT açısından daha profesyonel olduğu vurgulanır.
  * CountDownScheduler: onTick(long) ve onFinish() abstract şablon metotlarıyla geri sayım kütüphanesi yazılır.

### ⬜ 17. Hafta: Lambda İfadeleri (8 Biçim) & @FunctionalInterface
* **Kaynak:** 029 (09.12.2025 • 00:52:27)
* **Özet:** Lambda sözdizimi, Closure, Type Inference, Java 11 var parametreleri ve Functional Interface.
  * Functional Interface & 8 Biçim: Yalnızca bir tane abstract metodu olan arayüze atanır. Tek ifadeli biçimde (-> expr) return yazmak derleme hatasıdır.
  * Closure & Effectively Final: Derleyici ayrı .class üretmez (closure); yerel değişkenleri effectively final olarak yakalar.
  * Tür Çıkarımı: Açık tür yazılırsa tüm parametreler için yazılmalıdır; Java 11+ ile parametrelerde var kullanılabilir.

### ⬜ 18. Hafta: Lambda Ambiguity, Scheduler & Method Reference (4 Tür)
* **Kaynak:** 030 (16.12.2025 • 00:09:16), 031 (18.12.2025 • 00:01:06)
* **Özet:** Overload ambiguity çözümü, Scheduler composition ve Method Reference (::) önceliği.
  * Lambda Overload Ambiguity: Farklı fonksiyonel arayüzlerle overload varsa türsüz lambda (a, b) -> ... belirsizlik hatası verir; açık tür gerekir.
  * 4 Tür Method Reference: (1) Static (Integer::sum), (2) Belirli nesne instance (random::nextInt), (3) Türün herhangi bir nesnesi (String::length), (4) Constructor (IntValue::new).
  * Kullanım Önceliği: 1. Method Reference, 2. Lambda Expression, 3. Anonymous Class. java.util.function grupları tanıtılır.

### ⬜ 19. Hafta: @Annotation, @Target/@Retention & Logging Giriş
* **Kaynak:** 032 (23.12.2025 • 00:24:05), 033 (25.12.2025 • 00:05:17)
* **Özet:** @interface bildirimi, RetentionPolicy (RUNTIME/CLASS/SOURCE), standart annotation'lar ve JUL.
  * @Target & @Retention: RUNTIME (reflection ile okunur), CLASS (varsayılan, bytecode'a yazılır ama runtime'da okunamaz), SOURCE (bytecode'a yazılmaz).
  * Standartlar: @FunctionalInterface (derleyici kontrolü + tasarım niyeti), @Deprecated(since, forRemoval), @Override (SOURCE).
  * Logging Severity: FATAL/OFF > ERROR > WARN > INFO > DEBUG > TRACE hiyerarşisi ve java.util.logging.Logger.

### ⬜ 20. Hafta: Log4j2, SLF4J Facade, Logback & Lombok Giriş
* **Kaynak:** 034 (30.12.2025 • 00:00:19 & 00:55:39)
* **Özet:** log4j.xml Appenders/Filters, SLF4J cephe deseni ve Lombok annotation processor.
  * Log4j2 & log4j.xml: Appenders (stdout, stderr, File), PatternLayout ve LevelRangeFilter ile seviye bazlı log yönlendirme.
  * SLF4J (Facade): Uygulama kodunu Logback/Log4j2 bağımlılığından ayırır; alttaki motor değişse bile LoggerFactory.getLogger(...) değişmez.
  * Lombok: SOURCE retention kullanır, çalışma zamanı maliyeti yoktur; @Slf4j, @Log4j2 ile logger alanını build aşamasında üretir.

### ⬜ 21. Hafta: Lombok Pratikleri & Reflection'a Giriş (Class<T>)
* **Kaynak:** 035 (06.01.2025 [2026] • 00:12:28 & 00:18:42)
* **Özet:** Bytecode metadata, tekil Class<T> nesneleri ve Class referansı elde etmenin 3 yolu.
  * Bytecode Metadata & Class<T>: Çalışma zamanında kullanılan her tür (ilkel türler ve diziler [I dahil) için JVM tekil bir Class nesnesi yaratır.
  * Class Elde Etmenin 3 Yolu: (1) int.class / String.class, (2) Class.forName("...") (sadece UDT'ler için), (3) obj.getClass() (dinamik tür).
  * İstisna: İlkel tür Class nesnesi Class<Integer> referansına atanabilir.

### ⬜ 22. Hafta: Reflection: getDeclaredXXX, Singleton Kırma & Enum Singleton
* **Kaynak:** 036 (13.01.2026), 037 (15.01.2026)
* **Özet:** getDeclaredXXX vs getXXX farkı, setAccessible(true) ve Enum Singleton.
  * getDeclaredXXX vs getXXX: getDeclared* taban sınıflar hariç private dahil tüm üyeleri; get* taban sınıf dahil yalnızca public üyeleri döndürür.
  * Singleton Kırma Demosu: getDeclaredConstructor().setAccessible(true) ve getDeclaredField("ms_created").set(null, false) ile flag korumalı Singleton bile aşılır.
  * Enum Singleton: JVM enum'da reflection ile nesne yaratımını engeller; ancak Oğuz Hoca enum'ın asıl okunabilirlik için kullanıldığını vurgular.

### ⬜ 23. Hafta: ReflectionUtil Tasarımı & Metadata Biçimlendirme
* **Kaynak:** 038 (20.01.2026 • 01:12:36), 039 (22.01.2026)
* **Özet:** ReflectionUtil utility sınıfı, callback/filter arayüzleri ve güvenli metot/alan arama.
  * Utility Sınıf Tasarımı: private ctor + UnsupportedOperationException; içinde IMethodCallback, IMethodFilter, IFieldCallback, IFieldFilter tanımlanır.
  * Metadata Okuma: Modifier.toString, getReturnType(), getParameterTypes() ve getExceptionTypes() ile prototip çıkarımı.
  * Güvenli Arama: doWithMethods / findDeclaredMethod ile checked exception yönetimi ve JUnit testleri.

### ⬜ 24. Hafta: Repeatable Annotations & Çalışma Zamanında Okuma
* **Kaynak:** 040 (28.01.2026 • 00:36:32)
* **Özet:** @Repeatable(Container.class), Target/Retention uyumu ve getDeclaredAnnotationsByType.
  * Repeatable Yapı: Aynı elemana birden fazla annotation eklemek için @Repeatable(Container.class) ve container içinde value() dizisi tanımlanır.
  * Uyum Kuralı: Container'ın @Target kümesi repeatable'ın alt kümesi olmalı; pratikte ikisinin Target ve Retention değerleri aynı tutulur.
  * Runtime Okuma: getDeclaredAnnotationsByType(Command.class) ile tekrarlanan annotation'lar reflection üzerinden okunur.

### ⬜ 25. Hafta: CSDFrameworkLibs & DemoRuntimePluginApp
* **Kaynak:** 041 (03.02.2026), 042 (05.02.2026)
* **Özet:** Runtime plugin mimarisi, reflection ile dinamik keşif, Lombok ve SLF4J entegrasyonu.
  * Plugin Mimarisi: Çalışma zamanında annotation'larla işaretlenen sınıfların ve metotların reflection ile keşfedilip dinamik çalıştırılması.
  * Gerçek Proje Disiplini: CSDFrameworkLibs üzerinden Maven bağımlılıkları, Lombok ve SLF4J loglamanın framework yapısında konumlandırılması.

### ⬜ 26. Hafta: DemoCommandPromptApp & Command Prompt Framework
* **Kaynak:** 043 (10.02.2026 • 00:37:35), 044 (12.02.2026 • 00:18:47)
* **Özet:** Konsol tabanlı komut yorumlayıcı (CommandPrompt), komut annotation'ları ve Builder.
  * Command Prompt Framework: Komut metotlarının runtime annotation'larla işaretlenip komut adına göre reflection ile eşleştirilmesi.
  * Builder Evrimi: 14. haftadaki ilkel Prompt/Builder yaklaşımının framework seviyesine taşınması.

### ⬜ 27. Hafta: Command Prompt Tamamlama & Reflection Performans Uyarısı
* **Kaynak:** 045 (17.02.2026), 046 (19.02.2026 • 01:02:53)
* **Özet:** Komut kayıt/hata yönetimi ve Reflection kullanımında performans uyarısı.
  * Framework Tamamlama: register, Builder ile prompt/suffix yapılandırması ve geçersiz komut (Invalid command) senaryoları.
  * Kritik Performans Uyarısı: Reflection göreli yavaş bir işlemdir; framework/plugin/komut yorumlayıcı gibi somut bir gerekçe yoksa normal çağrıların yerine kullanılmamalıdır.

### ⬜ 28. Hafta: Iterator Kalıbı, Iterable/Iterator & Optional'a Giriş
* **Kaynak:** 047 (24.02.2026 • 00:20:33), 048 (26.02.2026 • 00:25:43)
* **Özet:** Iterator Pattern, for-each arka planı, dizi tuzağı, RandomIntGenerator ve OptionalInt.
  * Iterator & for-each: Derleyici for (T t : a) döngüsünü Iterator while döngüsüne çevirir. Kritik tuzak: Diziler for-each ile gezilse de Iterable arayüzünü desteklemez!
  * NoSuchElementException & remove(): Eleman kalmadığında next() exception fırlatır; remove() Java 8'de varsayılan olarak UnsupportedOperationException fırlatır.
  * Optional Giriş: RandomIntGenerator.findFirst ile OptionalInt, isPresent, isEmpty, ifPresentOrElse.

### ⬜ 29. Hafta: Optional Sınıfları, Nullable Kavramı & Tasarım Kuralları
* **Kaynak:** 049 (03.03.2026 • 00:15:20)
* **Özet:** Optional<T>/OptionalInt/Long/Double, güvenli akış metotları ve alan/parametre kuralları.
  * Neden Optional?: Adres anlamında null'ı değil, olmama (nullable) durumunu tür sisteminde ifade eder; primitive'lerde gereksiz boxing'den kaçınmak için OptionalInt/Long/Double kullanılır.
  * Güvenli Akış: empty, of, ofNullable; orElse vs tembel çalışan orElseGet, orElseThrow, map, filter.
  * Tasarım Kuralı: Metot parametresi olarak Optional almak yerine metodu overload etmek daha okunabilir bir tasarımdır.

### ⬜ 30. Hafta: Generics: Invariance, Covariance, Contravariance & PECS
* **Kaynak:** 050 (10.03.2026 • 00:06:56)
* **Özet:** Generic invariance vs dizi covariance, ? extends, ? super ve PECS ilkesi.
  * Invariance: ArrayList<Integer> doğrudan ArrayList<Number>'a atanamaz (diziler ise covariant'tır: String[] -> Object[]).
  * ? extends (Covariance): Üst sınır, read-only / read-safe yapıdır (add yapılamaz).
  * ? super (Contravariance) & PECS: Alt sınır, writable yapıdır. PECS: Producer Extends, Consumer Super (NumberUtil.copy).

### ⬜ 31. Hafta: Objects Yardımcı Sınıfı & Comparable / Comparator
* **Kaynak:** 051 (17.03.2026 • 00:14:49 & 01:45:07)
* **Özet:** Objects.equals/compare/isNull/requireNonNullElseGet ve Comparable doğal sıralama.
  * Objects Sınıfı (Java 7–9): Null-safe Objects.equals, Objects.compare; method reference için isNull/nonNull; tembel mesajlı requireNonNull(ref, Supplier) ve requireNonNullElseGet.
  * Comparable vs Comparator: Doğal sıralama (natural ordering) için sınıf Comparable<T> implemente eder; harici/çoklu sıralama kriterleri için Comparator kullanılır.

### ⬜ 32. Hafta: Collection Sözleşmesi, List, Vector, Stack & LinkedList
* **Kaynak:** 052 (24.03.2026), 053 (26.03.2026 • 00:01:37)
* **Özet:** Collection<E>, Vector vs ArrayList, Stack adapter sınıfı ve LinkedList O(1)/O(n) analizi.
  * Collection Sözleşmesi: add() dönüşü algoritmaya bağlıdır (ArrayList true, HashSet tekrarda false).
  * Vector & Stack: Zorunlu olmadıkça Vector yerine ArrayList kullanılmalıdır. Stack, Vector'dan türemiş bir LIFO adapter sınıfıdır (boşsa EmptyStackException).
  * LinkedList Gerçeği: Düğümler peş peşe bellek gerektirmez (fragmentation yok). İndeks erişimi O(n)'dir; JavaSE LinkedList'te düğüme doğrudan erişilemediği için index ile araya ekleme de O(n)'dir.

### ⬜ 33. Hafta: @SuppressWarnings (JLS) & Queue Arayüzü (FIFO)
* **Kaynak:** 054 (02.04.2026), 055 (07.04.2026)
* **Özet:** @SuppressWarnings destekli türleri, unchecked uyarısı ve Queue metot çiftleri.
  * @SuppressWarnings: JLS'e göre unchecked, deprecation, removal ve preview desteklenir; programcı kesin emin olmadan unchecked bastırmamalıdır.
  * Queue Metot Çiftleri: İstisna fırlatanlar (add, element, remove) vs özel değer (false/null) dönenler (offer, peek, poll).

### ⬜ 34. Hafta: PriorityQueue & Comparator ile Önceliklendirme
* **Kaynak:** 056 (09.04.2026 • 00:00:00 & 00:33:23)
* **Özet:** PriorityQueue çalışma mantığı, ClassCastException ve DeviceData öncelik demosu.
  * PriorityQueue<T>: Elemanların Comparable olmasını bekler (değilse ClassCastException) veya Comparator ile özelleştirilir.
  * Gerçek Hayat Senaryosu: Banka müşteri öncelikleri, OS process yönetimi ve CountDownScheduler ile cihaz verisi önceliklendirme demosu.

### ⬜ 35. Hafta: Deque Arayüzü, ArrayDeque vs LinkedList
* **Kaynak:** 057 (16.04.2026)
* **Özet:** Çift uçlu kuyruk (Deque), ArrayDeque O(1) büyütme ve CSDQueue/CSDMinStack çalışmaları.
  * Deque (Double-Ended Queue): Hem FIFO hem LIFO olarak kullanılabilir (addFirst/offerFirst, removeLast/pollLast).
  * ArrayDeque<E>: Baştan ve sondan amortized O(1) ile büyür, ancak List'i implemente etmez ve remove/contains O(n)'dir.

### ⬜ 36. Hafta: Hashing (Hash Tabloları), Separate Chaining & Open Addressing
* **Kaynak:** 058 (28.04.2026 • 01:10:46), 059 (30.04.2026 • 01:39:00)
* **Özet:** Hash fonksiyonu özellikleri, Separate Chaining (Knuth kuralı) ve Open Addressing.
  * Hash Fonksiyonu: İndeksli arama ile doğrusal aramanın orta noktasıdır; hızlı olmalı ve anahtarları yansız dağıtmalıdır.
  * Separate Chaining: Kovalar bağlı liste başı tutar; ortalama liste boyu 10'u geçmezse çok etkindir (Linux kernel buffer/dentry/inode cache).
  * Open Addressing: Tüm elemanlar tabloda tutulur (linear/quadratic/double probing); tablo yeterince geniş tutulmazsa performans hızla düşer.

### ✅ 37. Hafta: equals() ve hashCode() Sözleşmesi & Objects.hash
* **Kaynak:** HashCodeEqualsContractTest.java ✅ • 060 (05.05.2026 • 00:00:44 & 00:44:46)
* **Özet:** Value class'larda equals/hashCode birlikteliği, Objects.hash vs Objects.hashCode.
  * Altın Sözleşme: equals override eden her value class (Complex, Fraction vb.) kesinlikle hashCode'u da override etmelidir; aksi halde HashSet farklı kovalara koyar.
  * Objects.hash vs Objects.hashCode: Birden fazla alan için varargs Objects.hash(...), tek alan varsa doküman önerisi gereği Objects.hashCode(m_r) kullanılmalıdır.

### ⬜ 38. Hafta: Set Arayüzü, TreeSet, NavigableSet & HashSet
* **Kaynak:** 061 (12.05.2026), 062 (17.05.2026)
* **Özet:** TreeSet sıralama zorunluluğu, Comparator.nullsFirst ve NavigableSet metotları.
  * TreeSet<E>: Elemanları doğal sıralı tutar (Comparable değilse ClassCastException). null eklenirse exception oluşur; çözüm Comparator.nullsFirst/nullsLast.
  * NavigableSet & HashSet: floor, ceiling, subSet ile etkin erişim; HashSet sıra garantisi vermez, null kabul eder ve hız odaklıdır.

### ⬜ 39. Hafta: HashSet areAllDistinct & Map Arayüzüne Giriş
* **Kaynak:** 063 (24.05.2026 • 00:01:05 & 00:28:41)
* **Özet:** Tekillik kontrolü (areAllDistinct) ve Map (Dictionary) hiyerarşisi.
  * areAllDistinct: HashSet.add'in tekrarda false dönmesiyle StringUtil, ArrayUtil ve CollectionUtil.areAllDistinct yazılır.
  * Map Hiyerarşisi: Map<K, V> Collection'dan türemez; anahtarlar Set mantığıyla tekil tutulduğu için anahtar türünde equals/hashCode kritiktir.

### ⬜ 40. Hafta: Map Uygulamaları (TreeMap/HashMap) & Javadoc
* **Kaynak:** 064 (02.06.2026), 065 (04.06.2026)
* **Özet:** put/get null tuzağı (containsKey), NavigableMap Score ve javadoc etiketleri.
  * null Tuzağı: Değer olarak null tutulabiliyorsa get(k) == null anahtarın yokluğunu kanıtlamaz; mutlaka containsKey(k) kullanılmalıdır.
  * NavigableMap & Anagram: Score enum'ında floorKey(grade) ile harf notu; HashMap<Character, Integer> ile anagram kontrolü.
  * Javadoc: @param, @return, @throws, {@link}, {@code}, @apiNote, @implSpec.

### ⬜ 41. Hafta: Javadoc Detayları, Wildcards & Stream API Öncesi Hazırlık
* **Kaynak:** 066 (09.06.2026), 067 (16.06.2026)
* **Özet:** HTML Javadoc üretimi, Iterable birleştirme, DTO hazırlığı ve Comparator lambda pratikleri.
  * Kütüphane Belgeleme: CollectionUtil gibi yardımcı sınıflarda sözleşme (contract) ve HTML etiketli Javadoc disiplini.
  * Koleksiyon Altyapısı: ? extends / ? super, ArrayList vs LinkedList ve TreeSet(Comparator) ile Stream API'ye hazırlık.

### ⬜ 42. Hafta: Stream API'ye Giriş, Pipeline Mimarisi & Lazy Evaluation
* **Kaynak:** 068 (23.06.2026 • 00:50:00 & 01:18:13)
* **Özet:** java.util.stream mantığı, Intermediate vs Terminal işlemler ve Lazy Evaluation.
  * Stream Kavramı: Veri tutmaz, kaynağı değiştirmez, AutoCloseable türevli BaseStream'den gelir.
  * Lazy Evaluation: Ara işlemlerdeki (intermediate) callback'ler ancak zincir sonuna terminal operation eklendiğinde çalışır. Terminal sonrası stream kapanır ve tekrar kullanılamaz.

### ⬜ 43. Hafta: filter, forEach, ProductFactory & StaffFactory
* **Kaynak:** 069 (02.07.2026), 070 (07.07.2026)
* **Özet:** Pipeline sınıflandırması, BigDecimal.compareTo ile aralık sorguları ve LocalDate parse.
  * Metot Sınıflandırması: Static stream dönen = başlatıcı, non-static stream dönen = intermediate, stream dönmeyen = terminal.
  * Zincirleme filter: Tek filter içinde && yerine art arda .filter(...) zincirlemek okunabilirliği artırır.

### ⬜ 44. Hafta: DayOfWeek Enumu ile Stream Filtreleme & Doğrulama
* **Kaynak:** 071 (09.07.2026 • 00:01:17 & 00:02:45)
* **Özet:** DayOfWeek.valueOf, 3 harfli gün kısaltmaları ve anyMatch ön hazırlığı.
  * Enum Doğrulama: DayOfWeek.valueOf ile tam gün eşleme (geçersizde IllegalArgumentException) ve 3 harfli kısaltmalar için isValid kontrolü.
  * Stream İyileştirme Notu: Klasik isValid döngüsünün anyMatch ile çok daha yalın yazılabileceği işaret edilir.

### ⬜ 45. Hafta: map, mapToDouble & DTO Pattern'i
* **Kaynak:** 072 (14.07.2026), 073 (16.07.2026 • 00:28:18 & 00:49:33)
* **Özet:** 1-1 dönüşüm (mapping), Data Transfer Object kavramı ve Stream projeksiyonları.
  * DTO Pattern: Katmanlar arası veri taşıyan, iş kuralı barındırmayan nesnelerdir.
  * Stream Projeksiyonu: Tüm entity'yi taşımak yerine map(s -> new StaffNameAgeDTO(...)) ile yalnızca gereken alanlar projekte edilir.

### ⬜ 46. Hafta: Files, DirectoryStream & Files.walk ile Dizin Kopyalama
* **Kaynak:** 074 (21.07.2026 • 01:14:33), 075 (23.07.2026 • 00:00:30)
* **Özet:** FilenameFilter, DirectoryStream try-with-resources tuzağı ve Files.walk + relativize.
  * DirectoryStream Tuzağı: İsminde Stream geçse de Java 8 Stream API değildir; Closeable olduğu için mutlaka try-with-resources ile açılmalıdır.
  * Özyinelemeli Kopyalama: Files.walk(src) ve dest.resolve(src.relativize(p)) kalıbıyla dizin ağacı kopyalanır.

### ⬜ 47. Hafta: Files.walkFileTree, FileVisitor & count Optimizasyonu
* **Kaynak:** 076 (30.07.2026 • 00:33:16), 077 (31.07.2026)
* **Özet:** FileVisitor callback'leri, dizin silme (postVisitDirectory) ve count() + peek tuzağı.
  * walk vs walkFileTree: Modern kodda Files.walk tercih edilir; ancak dizin silme gibi çıkış anında (postVisitDirectory) işlem gerektiren durumlarda walkFileTree kullanılır.
  * count() Tuzağı: Kaynak boyutu biliniyorsa (List/dizi) count() ara peek işlemini hiç çalıştırmadan sonucu doğrudan döndürebilir.

### ⬜ 48. Hafta: anyMatch, allMatch, noneMatch, peek & Short-Circuiting
* **Kaynak:** 078 (04.08.2026), 079 (06.08.2026 • 00:21:43)
* **Özet:** Short-circuiting terminal işlemler ve debug amaçlı peek kullanımı.
  * Short-Circuiting: anyMatch ilk true'da, allMatch/noneMatch ise ilk false'da akışı durdurup hemen döner.
  * Okunabilirlik & peek: Mantıken birbirine çevrilebilseler de en doğal okunan seçilir; peek ise debug/loglama içindir.

### ⬜ 49. Hafta: takeWhile, Sonsuz Stream'ler (generate/limit) & findFirst/findAny
* **Kaynak:** 080 (12.08.2026 • 01:15:02), 081 (13.08.2026)
* **Özet:** while karşılığı takeWhile, generate + limit ve findFirst sonsuz döngü uyarısı.
  * takeWhile & generate: Koşul bozulunca akışı kesen takeWhile ve Stream.generate + limit(n) ile kontrollü sonsuz akış üretimi.
  * findFirst Uyarısı: Boş dönebileceği için Optional döner; sonsuz stream'de koşul hiç sağlanmazsa sonsuza kadar bekler (mutlaka limit gerekir).

### ⬜ 50. Hafta: reduce, sum, range/rangeClosed & iterate (2/3 Parametreli)
* **Kaynak:** 082 (20.08.2026), 083 (25.08.2026)
* **Özet:** Identity'li/identity'siz reduce, IntStream.sum, rangeClosed ve Java 9 iterate.
  * reduce Overload'ları: Tek parametreli Optional döner; identity alan 2 parametreli overload doğrudan değer döner.
  * range & iterate: rangeClosed kapalı aralık üretir; Java 9 üç parametreli iterate(seed, pred, next) klasik for döngüsünün fonksiyonel karşılığıdır.

### ⬜ 51. Hafta: Stream ile Byte Dosya I/O, toArray & ClassCastException
* **Kaynak:** 084 (01.09.2026 • 00:29:54), 085 (02.09.2026)
* **Özet:** FileInputStream chunk okuma, toArray(String[]::new) ve heterojen Object[] süzme.
  * Byte Chunk Okuma: IntStream.generate(() -> fis.read(buf)).takeWhile(r -> r != -1) ile blok bazlı dosya okuma.
  * toArray Tuzağı: Parametresiz Stream.toArray() Object[] döner ve (String[]) cast'i her zaman ClassCastException fırlatır; çözüm toArray(String[]::new).

### ⬜ 52. Hafta: ordered/unordered Stream, distinct() & sorted()
* **Kaynak:** 086 (07.09.2026), 087 (09.09.2026), 088 (10.09.2026)
* **Özet:** Sıra garantisi, stable distinct(), Comparator ile sorted() ve NumericLottery.
  * ordered vs unordered: List sıralı, HashSet sırasızdır; distinct() nesne eşitliğinde equals/hashCode kullanır.
  * sorted(): Parametresiz çağrıda elemanlar Comparable olmalıdır; yoksa Comparator verilir (ints(1, 50).distinct().limit(6).sorted()).

### ⬜ 53. Hafta: collect, Collectors (toList/toSet/toMap) & flatMap (1-N)
* **Kaynak:** 089 (14.09.2026), 090 (16.09.2026 • 01:00:43), 091 (17.09.2026)
* **Özet:** toList vs Stream.toList(), toMap çakışma merge fonksiyonu ve flatMap düzleştirme.
  * toList vs Stream.toList(): Collectors.toList() mutability garantisi vermez; Java 16+ için değiştirilemez Stream.toList() tercih edilir.
  * toMap & flatMap: toMap'te aynı anahtarda IllegalStateException olmaması için 3. parametre merge function verilir. flatMap 1-N akışları düzleştirir.

### ⬜ 54. Hafta: Collectors.toCollection ile Somut Koleksiyon Belirleme
* **Kaynak:** 092 (21.09.2026)
* **Özet:** toCollection(ArrayList::new / LinkedList::new / HashSet::new) ile mutable hedef.
  * Hedef Tür Kontrolü: toList()/toSet() somut sınıfı garanti etmez; belirli veya mutable bir koleksiyon gerekiyorsa Collectors.toCollection(ArrayList::new) kullanılır.

### ⬜ 55. Hafta: boxed(), summaryStatistics() & Collectors.joining
* **Kaynak:** 093 (28.09.2026), 094 (29.09.2026), 095 (30.09.2026)
* **Özet:** mapToObj yerine boxed(), IntSummaryStatistics ve joining(',', '[[ ', ' ]]').
  * boxed() & summaryStatistics: Primitif stream'den kutulama için boxed() kullanılır. summaryStatistics() tek geçişte min/max/avg/sum/count verir.
  * Collectors.joining: Ayraç, ön ek ve son ek desteğiyle metinleri birleştirir; Homework-004 döngüsüz tamamen Stream API ile çözülür.

### ⬜ 56. Hafta: Collectors.partitioningBy (Tek ve İki Parametreli)
* **Kaynak:** 096 (06.10.2026 • 00:02:10), 097 (11.10.2026)
* **Özet:** Map<Boolean, List<T>> ikili bölümleme ve alt collector (counting, toUnmodifiableSet).
  * İkili Bölümleme: Bir Predicate'e göre elemanları true/false gruplarına ayırır; 2. parametre olarak counting() veya toUnmodifiableSet() alabilir.

### ⬜ 57. Hafta: Collectors.groupingBy & Mutlak Değerlendirme (Score)
* **Kaynak:** 098 (13.10.2026 • 00:05:24 & 02:47:45)
* **Özet:** groupingBy 3 overload, TreeMap fabrikası ve Score enumu ilk tasarımı.
  * groupingBy Overload'ları: Tek parametreli Map<K, List<T>> üretir; 3 parametreli overload ile TreeMap::new gibi özel Map fabrikası verilir.
  * Score Enum: Not aralıklarını (AA–FF) filtreleyerek harf notu bulma ve geçersiz notta IllegalArgumentException fırlatma.

### ⬜ 58. Hafta: NavigableMap Optimizasyonu, StreamSupport & DirectoryList
* **Kaynak:** 099 (19.10.2026), 100 (20.10.2026), 101 (22.10.2026)
* **Özet:** TreeMap.floorKey ile O(log n) Score, Iterable <-> Stream dönüşümleri.
  * O(log n) Score Optimizasyonu: Her sorguda stream kurmak yerine static blokta doldurulan TreeMap üzerinde floorKey(grade) ile nesne üretmeden harf notu bulunur.
  * Iterable <-> Stream: StreamSupport.stream(iterable.spliterator(), false) ve tersi için stream::iterator method reference'ı kullanılır.

### ⬜ 59. Hafta: Collectors.teeing (Java 12), collectingAndThen & flatMapping
* **Kaynak:** 102 (27.10.2026 • 00:11:51), 103 (30.10.2026)
* **Özet:** Tek geçişte çift Collector (teeing), sonuç dönüştürme ve grup içi düzleştirme.
  * Collectors.teeing: Tek stream geçişinde iki farklı Collector'ı (ör. maxBy + minBy) çalıştırıp BiFunction ile DTO'da birleştirir.
  * collectingAndThen & flatMapping: Collector sonucunu son bir fonksiyondan geçirir (Optional::orElseThrow); flatMapping ise groupingBy içinde alt akışları düzleştirir.

### ⬜ 60. Hafta: Parallel Streams & Paralel Akış Kuralları
* **Kaynak:** 104 (09.11.2026), 105 (10.11.2026), 106 (11.11.2026)
* **Özet:** parallelStream(), forEach vs forEachOrdered ve ForkJoinPool koordinasyon maliyeti.
  * Paralellik & Durumsuzluk: Çok çekirdekli yürütmede reduce/collect işlemleri associative ve stateless olmalıdır.
  * Performans Uyarısı: Küçük veri setlerinde ForkJoinPool koordinasyon maliyeti seri akıştan daha yavaş olabilir; forEachOrdered sıra korur ama paralelliği kısıtlar.

### ⬜ 61. Hafta: Concurrency: Thread, Callable, Lock & Proje Disiplini
* **Kaynak:** 107 (16.11.2026 • 01:06:18 & 01:12:01)
* **Özet:** Multithreading temelleri, race condition, Lock/senkronizasyon ve modüler Git/Maven akışı.
  * Yarış Durumu & Lock: Paylaşılan değiştirilebilir veriye birden fazla thread erişirken oluşan race condition'ı önlemek için Lock ve senkronizasyon mekanizmaları gerekir.
  * Callable vs Thread: Değer döndüren ve checked exception fırlatabilen asenkron görevlerde Callable + Future kullanılır.

### ⬜ Dosyalar Serisi (29 Video): Java File I/O, NIO.2, Charset, DataStream & Buffered I/O
* **Kaynak:** Dosyalar 01–31 (18.03.2026 – 26.11.2026)
* **Özet:** File/NIO Path, FileInputStream/OutputStream, StandardCharsets, DataOutputStream.writeUTF, Serialization ve Virtual Threads.
  * I/O & NIO.2 (01–15): File.delete() dolu dizini silemez; Files.walk/walkFileTree ile silinir. Byte akışları try-with-resources içinde kapatılmalı ve read(buf) != -1 ile okunmalıdır.
  * Charset & DataStream (16–25): Platform varsayılan charset'ine güvenmek bozulmaya yol açar (StandardCharsets.UTF_8 kullan). DataOutputStream.writeUTF Modified UTF-8 yazar, sonu EOFException ile yakalanır.
  * Reader/Writer, Serialization & Virtual Threads (26–31): FileReader yerine Charset alan InputStreamReader + BufferedReader.readLine() tercih edilir; serileştirme ve Java 21 Virtual Threads işlenir.

