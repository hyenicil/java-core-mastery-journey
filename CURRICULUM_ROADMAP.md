# Oğuz Karan — Java ile Uygulama Geliştirme 1: Detaylı Haftalık Müfredat (1.–61. Hafta + Dosyalar)

Bu dosya OzetNotlar.md (17.335 satır) ve 	ranscripts/ altındaki 138 video transkripti çapraz kontrol edilerek hazırlanmıştır.

### ✅ 1. Hafta: Maven ile Kütüphane Kullanımı ve Paketleme
* **Kaynak:** pom.xml • 001 (12.08.2025), 002 (14.08.2025)
* **Özet:** Maven local (.m2), systemPath, GitHub remote repository, Maven Central ve Executable JAR yapısı.
  * Maven Kütüphane Kullanımının 4 Yolu: (1) Host makinedeki .m2 local repository (mvn install ile yüklenir, varsayılan yeri/ismi özel durumlar dışında değiştirilmez), (2) Proje içi yerel yoldan <systemPath> ile kullanım, (3) GitHub gibi özel yapılandırılmış remote repository kullanımı, (4) Apache Maven Central kullanımı.
  * Kritik Uyarı (<systemPath> Deprecation): Kütüphaneyi proje içine koyup <systemPath> ile bağlamak sürüm/güncelleme yönetimini zorlaştırır. Bu nedenle Maven bu kullanım için uzun süredir deprecated uyarısı vermektedir ve ileride tamamen devre dışı bırakacaktır (001-DemoMavenLocalAndSystemScope).
  * GitHub Üzerinde Remote Maven Repo: mvn install:install-file -DgroupId=... -DartifactId=... -Dversion=... -Dfile=... -Dpackaging=jar -DgeneratePom=true -DlocalRepositoryPath=. -DcreateChecksum=true ile yerel repo dizinine kurulup git push ile GitHub'a aktarılır ve pom.xml içinde https://raw.github.com/<user>/<repo>/<branch> şablonuyla bağlanır.
  * Bağımlılık Arama Sırası & Executable JAR: <systemPath> yoksa Maven bağımlılığı sırasıyla local repository (.m2) → Maven Central → remote repositories düzeninde arar; uzak repoda bulsa bile önce .m2 içine indirip oradan kullanır. Ayrıca JAR arşiv yapısı, MANIFEST.MF metadata dosyası ve main giriş noktalı Executable JAR kavramı işlenir.

### ✅ 2. Hafta: Yazılımda Test Süreçleri ve JUnit 5 (Jupiter)
* **Kaynak:** 003 (19.08.2025), 004 (21.08.2025)
* **Özet:** Test piramidi, birim testi yaklaşımları, JUnit terimleri ve Verification vs Validation ayrımı.
  * Yazılım Test Piramidi: Test işlemi en alt düzeyde programcının kendi yazdığı metodu (birimi) test ettiği birim testi (unit testing) ile başlar. Parçalar bir araya getirildiğinde entegrasyon testi, büyük bileşenler için modül testi, ürünün bütünü için kabul testleri (acceptance), kurum içi alfa testi ve seçilmiş son kullanıcılarla gerçek hayat beta testi uygulanır.
  * Birim Testinde 3 Pratik Yaklaşım: (1) Hiç birim testi yapmamak (kısa deadline, küçük ekip, pazara erken çıkma baskısı — programcıdan test beklentisi olmaması), (2) Katı katıya her birimi test etmek (ayrı test ekibi veya geniş zaman gerektirir), (3) Gereken birimler için birim testi yapmak (en ideal ama tecrübe gerektiren yaklaşım).
  * JUnit ve Temel Test Terimleri: Otomatik test araçları tekrarlı şablon kodları ortadan kaldırıp programcıyı senaryolara odaklar. Temel terimler: setup (test öncesi hazırlık), teardown (test sonrası temizlik), input (girdi), expected (beklenen çıktı) ve actual (elde edilen gerçek çıktı).
  * Verification & Validation (V&V) Ayrımı: Verification yazılmış olan kodun teknik olarak doğru çalışması, Validation ise kodun doğru işi (müşteri gereksinimini/amacı) yapması anlamına gelir.

### ✅ 3. Hafta: Java 10 var Değişkenler & Kod Çalışma Süresi (System.nanoTime)
* **Kaynak:** VarTypeInferenceTest.java, TimeMeasurementTest.java ✅ • 005 (26.08.2025), 006 (28.08.2025 • 02:13:31)
* **Özet:** Contextual keyword var (type inference) kuralları ve System.nanoTime ile hassas süre ölçümü.
  * var ve Contextual Keyword Kavramı: Java 10 ile dile sonradan eklendiği için geriye dönük uyumluluk amacıyla contextual keyword (bağlamsal anahtar sözcük) olarak tasarlanmıştır; kullanıldığı bağlama göre anahtar sözcük veya değişken adı olabilir. Yalnızca yerel değişkenlerde, döngülerde ve Java 11+ ile lambda ifadelerinde kullanılabilir; sınıf veri elemanı, metot parametresi veya geri dönüş türü olamaz.
  * Type Inference (Tür Çıkarımı) & Kesin Yasaklar: Derleyici ilk değer atama ifadesinin türüne bakarak değişkenin türünü derleme zamanında sabitler (çalışma zamanında asla değişmez). (1) İlk değer verilmeden var a; a = 10; şeklinde bildirilemez, (2) Virgülle ayrılarak var a = 10, b = 20; biçiminde tek deyimde birden fazla var bildirilemez.
  * always applicable Yaklaşımı: for (var i = 0; ...) ve for (var val : arr) döngülerinde de kullanılır. Oğuz Hoca, bazı geliştiricilerin primitive türler dışında var kullandığını ancak derste tür ne olursa olsun kullanılabildiği her yerde always applicable yaklaşımıyla var tercih edileceğini vurgular.

### ✅ 4. Hafta: StopWatch, Varargs (Ellipsis ...) & Git Dağıtık VCS
* **Kaynak:** VarargsOverloadTest.java ✅ • 007 (02.09.2025 • 02:14:22), 008 (04.09.2025)
* **Özet:** currentTimeMillis vs nanoTime, Guava/Commons StopWatch, Varargs overload kuralları ve Git temelleri.
  * Çalışma Süresi Ölçümü (currentTimeMillis vs nanoTime): Takvim zamanı (calendar time) hassas ölçümlerde kullanılamaz. System.currentTimeMillis() 1 Ocak 1970 UTC epoch'tan geçen milisaniyeyi döndürürken, System.nanoTime() nanosaniye mertebesinde daha hassas ölçüm sağlar (NumberUtil.isPrime(6750161072220585911L) testiyle gösterilir).
  * StopWatch Sınıfları: Google Guava (Stopwatch.createStarted()), Apache Commons Lang (org.apache.commons.lang3.time.StopWatch) ve ders kütüphanesi org.csystem.diagnostics.StopWatch (m_start, m_stop, TimeUnit.convert, fluent return this tasarımı) karşılaştırmalı incelenir.
  * Varargs (Ellipsis ...) Kesin Kuralları: <tür>... <isim> parametresi metot bildirimi açısından aslında bir dizi referansıdır. (1) Metodun son parametresi olmak zorundadır, (2) Bir metotta birden fazla ellipsis olamaz, (3) Aynı türden dizi parametreli ve ellipsis parametreli iki metot (int[] vs int...) overload edilemez.
  * Varargs Overload Çözümleme Sırası: Sample.foo(10) çağrısında dönüşüm kalitesi sırası: Tam eşleşme (int) > Genişletme (long) > int... > long...

### ✅ 5. Hafta: Git Branching, Merging, Conflict & GitHub İş Akışı
* **Kaynak:** 009 (09.09.2025), 010 (11.09.2025)
* **Özet:** Dağıtık versiyon kontrolü, branch stratejileri, merge conflict çözümü ve Pull Request akışı.
  * git Tarihçesi ve Dağıtık Mimari: 2005'te Linus Torvalds tarafından Linux çekirdeği için geliştirilmiştir. Dağıtık (distributed) yapısı sayesinde her geliştirici kendi lokalinde tüm branch ve commit geçmişine (history) sahiptir.
  * Temel Kavramlar: Local & Remote Repository, Commit (unique hash + mesaj içeren anlık snapshot), Branch (main ve feature dalları), Merge & Conflict, Clone, Pull ve Push.
  * Uygulamalı Komutlar ve Tuzaklar: git checkout -b feature/... (yeni dal açıp geçme) vs git checkout ... (var olan dala geçme), git branch (* ile aktif dal), git rm -r --cached . (stage edilmiş dosyaları -r recursive olarak unstage etme).
  * GitHub Pull Request (PR) Süreci: JavaApp1-Aug-2025-case-study.git reposu üzerinden branch açma, PR gönderme, PR inceleme ve 2FA/authentication süreçleri uygulamalı yürütülür.

### ✅ 6. Hafta: BigDecimal Sınıfı ve IEEE 754 Yuvarlama Hataları
* **Kaynak:** PrecisionTest.java ✅ • 011 (16.09.2025 • 00:28:16)
* **Özet:** IEEE 754 kayan nokta tuzakları, delta karşılaştırması, BigDecimal maliyeti ve RoundingMode.
  * IEEE 754 Yuvarlama Hataları: double ile yapılan a + b == c karşılaştırmalarında binary temsil nedeniyle yuvarlama hatası oluşur. Klasik çözüm Math.abs(c - d) < 0.000001 (delta yaklaşımı — JUnit assertEquals delta overload'ları da buradan gelir).
  * BigDecimal Temelleri ve Maliyet Uyarısı: java.math.BigDecimal sınıfı Number'dan türetilmiştir ve immutable'dır. Çok fazla makine komutu gerektirdiğinden gerekmediği yerde kesinlikle kullanılmamalıdır.
  * String Ctor & Karşılaştırma: Yuvarlama hatası almamak için String parametreli constructor kullanılmalı (geçersiz formatta exception oluşur); add, equals ve compareTo (-1, 0, 1) metotları işlenir.
  * divide() ve RoundingMode Kuralı: Tek parametreli a.divide(b) çağrısında sonuç sonsuz ondalıklıysa (1 / 3) exception oluşur. Çözüm: a.divide(b, 10, RoundingMode.HALF_UP) veya setScale(20, RoundingMode.HALF_UP) (yeni referans döndürür).

### ✅ 7. Hafta: BigInteger Sınıfı ve Performans Karşılaştırması
* **Kaynak:** 012 (23.09.2025), 013 (25.09.2025)
* **Özet:** BigInteger kapasitesi, sabitleri, rassal sayı üretimi ve long vs BigInteger hız testi.
  * BigInteger Kapasitesi ve Sabitleri: long sınırlarını aşan dev tamsayıları tutabilir, immutable'dır ve sık kullanılan değerler için BigInteger.ZERO, ONE, TWO, TEN sabitlerine (public static final) sahiptir.
  * Rassal Üretim & Aritmetik: new BigInteger(256, random) constructor'ı ile düzgün dağılımlı rassal sayı üretimi, negate(), multiply(), remainder(), compareTo() ve factorial(BigInteger) metotları yazılır.
  * Asallık Testi (isPrime) & Maliyet Ölçümü: 2, 3, 5, 7 katlarını eleyip kareköke (i.multiply(i).compareTo(a) <= 0) kadar giden isPrime(BigInteger) yazılır. 710584055392819667L sayısı için long vs BigInteger süreleri StopWatch ile ölçülerek hız farkı kanıtlanır.

### ✅ 8. Hafta: Linux VM Kurulumu (+ String Immutability & StringBuilder)
* **Kaynak:** StringPerformanceTest.java ✅ • 014 (02.10.2025 • 00:24:06)
* **Özet:** VirtualBox/VMware Ubuntu kurulumu; ek olarak String immutability ve StringBuilder performans testi.
  * Sanallaştırma ve Ubuntu Hazırlığı: İlerleyen haftalarda işlenecek Linux/UNIX sistem programlama ve dosya erişim hakları konularına hazırlık olarak VirtualBox ve VMware Workstation/Player üzerinden Ubuntu sanal makine kurulumu anlatılır.
  * String Immutability & Performans: String sınıfı değiştirilemez olduğu için döngüde += her adımda yeni nesne üretip GC baskısı yaratır; dinamik birleştirmede StringBuilder kullanılır.
  * Case Study Kontrolleri: Öğrencilerin GitHub PR'ları üzerinden StopWatch ve BigInteger uygulamaları gözden geçirilir.

### ✅ 9. Hafta: Linux Dizin Yapısı (FHS) ve Kullanıcı/Grup Yönetimi
* **Kaynak:** 015 (07.10.2025), 016 (09.10.2025)
* **Özet:** Linux sistem dizinleri, giriş yöntemleri, /etc/passwd & /etc/shadow ve sudoer kavramı.
  * FHS Dizin Görevleri: /bin (kabuk komutları), /sbin (root araçları), /boot (grub/kernel), /lib, /dev (aygıt sürücüleri), /etc (editable text configuration), /home, /mnt & /media, /root, /usr, /var (loglar), /sys, /tmp.
  * Sisteme Giriş (Login) Yolları: Text tabanlı terminal (sunucular), GUI (Xwindow) ve uzak bağlantı (ssh oguz@192.168.1.123, telnet, grafiksel için VNC).
  * /etc/passwd & /etc/shadow: passwd normal kullanıcılar için read-only olup : ile ayrılmış 7 sütun içerir (root UID=0). Tek yönlü şifrelenmiş parolalar güvenlik için normal kullanıcıların okuyamadığı /etc/shadow'a taşınmıştır.
  * Kullanıcı/Grup & sudoer: useradd -m bekir -s /bin/bash -d /home/bekir, passwd, groupadd komutları ve Ubuntu/Mint'te ilk kullanıcının otomatik sudoer olması.

### ✅ 10. Hafta: Dosya Sistemleri, Erişim Hakları (chmod) & stdin/stdout/stderr
* **Kaynak:** 017 (16.10.2025 • 00:40:52 & 01:36:28)
* **Özet:** VFS polymorphism mantığı, rwx izinleri (dizinlerde x hakkı!) ve standart akış yönlendirme.
  * Virtual File System (VFS): İkincil bellekteki en küçük okuma/yazma birimi sektördür. UNIX/Linux'ta klasik dosya (-), dizin (d), pipe (p), soket (s), character/block device (c/b) ve symlink (l) bir çeşit polymorphism ile dosya gibi ele alınır.
  * Kritik İzin Kuralı (chmod): 9 karakterlik rwx hakları owner / group / others üçlüsünü temsil eder. Özellikle dizinlerde x hakkı o dizinden geçiş (traverse) hakkıdır; ara dizinlerde x yoksa /a/b/c/test.txt dosyasına erişilemez (chmod 0751).
  * stdin, stdout, stderr & Pipe: Java'da System.in (InputStream), System.out ve System.err (PrintStream). Hata mesajlarını stderr'a basmak bir convention'dır. Kabukta < input.txt > output.txt 2> error.txt ve prog1.jar | prog2.jar (pipe) gösterilir.

### ✅ 11. Hafta: Redirection Uygulamaları ve Eski Date / Calendar Sınıfları
* **Kaynak:** 018 (21.10.2025), 019 (23.10.2025 • 00:12:25)
* **Özet:** Date ve Calendar/GregorianCalendar sınıflarının tasarım hataları ve mutability sorunları.
  * java.util.Date: Java 1.0 ile eklendi ve pek çok metodu Java 1.1 ile deprecated oldu (doğru çalışmıyor). Ancak JDBC sınıflarına taban sınıf teşkil ettiği için new Date(), getTime() (1 Ocak 1970 GMT ms) ve new Date(ms) bilinmelidir.
  * Calendar Tasarım Eleştirisi: Mutable'dır, tarih ile zamanı ayırmaz, her alan için ayrı getter yerine get(Calendar.DAY_OF_MONTH) gibi sabit int alır, aylar 0–11 (0-indexed) tutulur ve geçersiz sınırları kontrol etmez (new GregorianCalendar(2025, -26, 567) hata fırlatmaz!).
  * Uygulamalar: Calendar.getTimeInMillis(), before(), after(), compareTo() ve getActualMaximum(Calendar.DAY_OF_MONTH) ile yaş ve kredi kartı son kullanma tarihi kontrolleri yapılır.

### ✅ 12. Hafta: Java 8 Date-Time API, Wrapper Cache & Pass-by-Value
* **Kaynak:** DateTimeApiTest, ZonedAndInstantTest, IntegerCacheTest, StringPoolTest, PassByValueTest ✅ • 020–021
* **Özet:** LocalDate/LocalDateTime/Instant/ZonedDateTime, ChronoUnit, DateTimeFormatter ve Wrapper Cache.
  * Modern java.time Mimarisi: LocalDate, LocalTime ve LocalDateTime immutable'dır, ctor'ları private'tır, of()/now() factory metotlarıyla üretilir, aylar 1'den başlar, nanosaniye hassasiyetindedir ve toString() çıktıları ISO-8601 standardındadır.
  * Geçerlilik & Süre Hesabı: Eski sınıflardan farklı olarak geçersiz tarihlerde DateTimeException fırlatılır. ChronoUnit.DAYS.between(...) ile fark hesaplanır; DateTimeFormatter.ofPattern("dd-MM-yyyy") ile parse edilir (DateTimeParseException).
  * Ayın Son Günü (Maliyet): TemporalAdjusters.lastDayOfMonth() veya plusMonths(1).minusDays(1) yerine en düşük maliyetli yol today.withDayOfMonth(today.lengthOfMonth()) (veya YearMonth.of(y, m).atEndOfMonth()) şeklindedir.
  * Wrapper Cache & Pass-by-Value: Integer/Long -128..127 aralığını önbelleğe alır, Float/Double almaz; referanslarda içerik için .equals(), metotlarda ise referansın kopyası aktarılır.

### ✅ 13. Hafta: API/Library/Framework Ayrımı & Nested Types (Local Classes)
* **Kaynak:** NestedTypesTest.java ✅ • 022 (11.11.2025 • 00:40:45 & 00:55:09), 023 (13.11.2025 • 00:26:32)
* **Özet:** IoC kavramı, Enum ile tasarım iyileştirme, Top-level vs Nested Types, Local Classes ve Effectively Final.
  * Library vs Framework (IoC): Framework yalnızca karmaşıklığı gizlemez, kod akışını ele geçirir (Inversion of Control) ve yeri geldiğinde programcının kodunu çağırır (Spring, Android, Qt).
  * Fighter & Enum Tasarımı: Yeni yetenek eklendiğinde abilityTotal() ve abilityAverage() metotlarının değişmemesi için değerler dizide, indeksler sınıf içi private enum ABILITY içinde tutulur.
  * Local Classes & Bytecode: Hiçbir UDT içinde bildirilmeyen sınıflara top-level class denir. Blok içi local class'lar derleyicide Application.class, Application.class diye isimlendirilir ve static metotlara sahip olabilir.
  * Capture & Effectively Final: Yerel sınıfın dış blok değişkenini/parametresini kullanmasına capture denir (derleyici arka planda private final alan + ctor parametresi üretir). Yakalanan değişken effectively final olmalıdır (Java 8 öncesi final zorunluydu).

### 🔄 14. Hafta: Nested/Inner Classes & Builder Pattern (Memory Leak Tuzağı)
* **Kaynak:** 024 (18.11.2025 • 01:02:37), 025 (20.11.2025 • 00:42:24)
* **Özet:** Static nested name lookup, Fluent Builder Pattern, Inner class (a.new B()) ve Memory Leak.
  * Static Nested & Name Lookup: static iç sınıfta niteliksiz isim aramada dış sınıfla aynı isimde metot varsa (A.bar() ve A.B.bar()) içteki bar() çağrısı kendini çağırarak recursion oluşturur; dış sınıftaki için A.bar() gerekir. Nested sınıflar dış sınıfın private üyelerine erişebilir.
  * Fluent Builder Pattern: Sample.Builder ve Prompt.Builder örneklerinde dış sınıf constructor'ı private yapılır; seçenekler PromptInfo enum'ı ve m_values dizisi ile default değerler üzerinden yönetilir (Prompt.Builder.builder().setTitle(...).build()).
  * Inner Classes (non-static) & this Expression: Dışarıdan a.new B() ile yaratılır; derleyici A içine dış sınıf türünden private final alan ve ctor'a +1 parametre ekler. İsim çakışmasında dış nesne için A.this.foo() kullanılır.
  * Inner Class Bellek Sızıntısı (Memory Leak): Dış sınıf m_b = new B() ile inner'ı, inner da gizlice dış nesneyi tutarsa döngüde yaratılan dış nesnelerin hiçbiri GC tarafından toplanamaz! Çözüm: m_b = null veya domain uygunsa static nested kullanmak.

### ⬜ 15. Hafta: Anonim Sınıflar, Callback/VIP Metotlar & Timer/TimerTask
* **Kaynak:** 026 (25.11.2025 • 00:14:37 & 01:32:43)
* **Özet:** İsimsiz sınıflar (new UDT() {...}), High-order metotlar ve java.util.Timer asenkron zamanlama.
  * Anonim Sınıflar: new <UDT>([argümanlar]) { ... }; sentaksı tek adımda hem final olmayan sınıf/interface'ten türeyen isimsiz bir sınıf bildirir hem nesne yaratır. Derleyici bunları <Sınıf>, <Sınıf> diye adlandırır ve effectively final yakalama (capture) kuralı burada da geçerlidir.
  * Callback / VIP (High-Order) Metotlar: Soyut bir türden referans alıp içeride sanal metodu çağıran metotlar (Demo.doWork(A a)) işin detayını dışarıdan aldıkları için high-order metotlardır (AFactory.createA(a, b)).
  * Timer & TimerTask ile Asenkron İşler: Periyodik işleri ana akışı bloke etmeden yürütmek için java.util.Timer ve TimerTask.run() override edilerek scheduleAtFixedRate(..., 1000, 1000) kullanılır.

### ⬜ 16. Hafta: Alarm/CountDownScheduler Projeleri & TimeUnit
* **Kaynak:** 027 (02.12.2025 • 01:04:13), 028 (04.12.2025 • 00:02:31 & 01:30:39)
* **Özet:** Dijital saat, TimeUnit dönüşümleri, Alarm (Runnable vs TimerTask) ve CountDownScheduler.
  * Dijital Saat, Timeout & TimeUnit: \r ve DateTimeFormatter ile konsolda dijital saat, 2 parametreli timer.schedule(task, 5000) ile timeout ve timer.cancel() ile sonlandırma. java.util.concurrent.TimeUnit ile convert(...) / toHours(...) dönüşümleri işlenir.
  * Alarm Sınıfı & Önemli NYPT Dersi: LocalTime/LocalDateTime/LocalDate alan constructor'larla hedef zamanda callback çalıştırıp m_timer.cancel() yapan Alarm yazılır. start metodunun TimerTask (abstract sınıf) yerine Runnable (interface) almasının NYPT açısından daha profesyonel olduğu vurgulanır.
  * CountDownScheduler & CountDownSchedulerX: onTick(long remainingMs) ve onFinish() abstract şablon metotlarıyla geri sayım kütüphanesi (final start(), final cancel()) ve başlangıçta tek sefer çalışan onStart() eklenen CountDownSchedulerX yazılır.

### ⬜ 17. Hafta: Lambda İfadeleri (8 Biçim) & @FunctionalInterface
* **Kaynak:** 029 (09.12.2025 • 00:52:27)
* **Özet:** Lambda sözdizimi, Closure, Type Inference, Java 11 var parametreleri ve Functional Interface.
  * 8 Genel Biçim & Functional Interface: Lambda yalnızca bir ve yalnız bir abstract metodu olan arayüze atanabilir. Tek ifadeli (-> expr) biçimde return yazmak derleme hatasıdır; blok (-> {...}) biçiminde ise değer dönen metotta her dalda return zorunludur.
  * Closure, Bytecode & Effectively Final: Derleyicinin ürettiği koda closure denir ve genel olarak ayrı .class dosyası üretilmez. Lambda'lar da dış yerel değişkenleri/parametreleri effectively final olarak yakalar.
  * Type Inference & Java 11 var: Parametre türleri hedef arayüzden çıkarılır; açık tür yazılırsa tüm parametreler için yazılmalıdır (Java 11+ ile parametrelerde var kullanılabilir). AddOperator -> anonim sınıf -> lambda dönüşümü ve AlarmLocalTimeConstructorTest sadeleştirmesi yapılır.

### ⬜ 18. Hafta: Lambda Ambiguity, Scheduler & Method Reference (4 Tür)
* **Kaynak:** 030 (16.12.2025 • 00:09:16), 031 (18.12.2025 • 00:01:06)
* **Özet:** Overload ambiguity çözümü, Scheduler composition ve Method Reference (::) önceliği.
  * Lambda Overload Ambiguity Tuzağı: Farklı fonksiyonel arayüzlerle (IIntBinaryOperator ve IDoubleBinaryOperator) overload varsa türsüz lambda (a, b) -> ... belirsizlik hatası verir; çözüm olarak (int a, int b) -> ... şeklinde açık tür belirtilir.
  * Scheduler Sınıfı: Timer'dan türetme yapmadan composition ile fluent Scheduler (schedule(Runnable), Scheduler.of(...)) yazılır.
  * Method Reference (4 Çeşidi): (1) Static metot (Integer::sum, NumberUtil::isPrime), (2) Belirli nesnenin instance metodu (random::nextInt), (3) Türün herhangi bir nesnesinin instance metodu (Random::nextInt, String::length), (4) Constructor (IntValue::new). Öncelik: 1. MR, 2. LE, 3. Anonymous class.
  * java.util.function Grupları: Function/BiFunction (apply), Operator, Predicate (test), Consumer (accept), Supplier (get) ve Runnable.

### ⬜ 19. Hafta: @Annotation, @Target/@Retention & Logging Giriş
* **Kaynak:** 032 (23.12.2025 • 00:24:05), 033 (25.12.2025 • 00:05:17)
* **Özet:** @interface bildirimi, RetentionPolicy (RUNTIME/CLASS/SOURCE), standart annotation'lar ve JUL.
  * @interface Kuralları: Elemanlarına attribute/parameter denir; gövdesiz ve erişim belirleyicisiz metot gibi bildirilirler, default değerleri sabit ifadesi olmalıdır. Tek value attribute'unda isim yazılmayabilir; dizilerde tek elemanda {} opsiyoneldir.
  * @Target ve @Retention Politikaları: RUNTIME (bytecode'a yazılır, reflection ile okunur), CLASS (varsayılan, bytecode'a yazılır ama runtime'da okunamaz), SOURCE (bytecode'a yazılmaz).
  * Standart Annotation'lar: @FunctionalInterface (RUNTIME olmasına rağmen derleyici tek abstract metodu denetler), @Deprecated(since, forRemoval), @Override (SOURCE).
  * Logging Giriş: Logger alanları genelde static final olur. Severity hiyerarşisi (FATAL/OFF > ERROR > WARN > INFO > DEBUG > TRACE) ve harici bağımlılık gerektirmeyen java.util.logging.Logger tanıtılır.

### ⬜ 20. Hafta: Log4j2, SLF4J Facade, Logback & Lombok Giriş
* **Kaynak:** 034 (30.12.2025 • 00:00:19 & 00:55:39)
* **Özet:** log4j.xml Appenders/Filters, SLF4J cephe deseni ve Lombok annotation processor.
  * Apache Log4j2 & log4j.xml: LogManager.getLogger(...) kullanımı; resources/log4j.xml içinde Appenders (SYSTEM_OUT, SYSTEM_ERR, File), PatternLayout ve LevelRangeFilter ile INFO+ logların dosyaya/stdout'a, DEBUG logların stderr'ye yönlendirilmesi.
  * SLF4J (Simple Logging Facade for Java): Doğrudan motor değil bir facade'dır; alttaki motor (slf4j-simple, Logback veya log4j-slf4j2-impl) değişse bile LoggerFactory.getLogger(...) kodları değişmez.
  * Lombok Giriş: Build aşamasında annotationProcessorPaths üzerinden boilerplate kod üretir. SOURCE retention kullandığı için çalışma zamanı maliyeti yoktur (@Log, @Log4j2, @Slf4j).

### ⬜ 21. Hafta: Lombok Pratikleri & Reflection'a Giriş (Class<T>)
* **Kaynak:** 035 (06.01.2025 [2026] • 00:12:28 & 00:18:42)
* **Özet:** Bytecode metadata, tekil Class<T> nesneleri ve Class referansı elde etmenin 3 yolu.
  * Bytecode Metadata & Class<T>: Derleyici sınıf, alan, metot, erişim belirleyici ve tür bilgilerini bytecode'a metadata olarak yazar. Çalışma zamanında kullanılan her tür (ilkel türler ve diziler [I, [Ljava/lang/String; dahil) için JVM tekil bir Class nesnesi üretir.
  * Class Referansı Elde Etmenin 3 Yolu: (1) class expression (int.class, String.class, int[].class), (2) Class.forName("...") (sadece UDT'ler için çalışır, yoksa ClassNotFoundException), (3) obj.getClass() (dinamik türü verir; ObjectArrayGenerator).
  * İlkel Tür İstisnası: İlkel tür Class nesnesi (int.class), Class<?> yanında ilgili wrapper açılımına (Class<Integer>) da atanabilir.

### ⬜ 22. Hafta: Reflection: getDeclaredXXX, Singleton Kırma & Enum Singleton
* **Kaynak:** 036 (13.01.2026), 037 (15.01.2026)
* **Özet:** getDeclaredXXX vs getXXX farkı, setAccessible(true) ve Enum Singleton.
  * getDeclaredXXX vs getXXX: getDeclaredMethods/Fields/Constructors taban sınıflar hariç sınıfın private dahil tüm üyelerini döndürür; getMethods/... ise taban sınıf dahil yalnızca public üyeleri döndürür (yoksa length == 0 dizi).
  * Singleton Kırma Demoları: getDeclaredConstructor(int.class) + setAccessible(true) ile private ctor çağrılır; hatta getDeclaredField("ms_created").set(null, false) ile flag korumalı Singleton bile aşılır!
  * Enum Singleton & Önemli Uyarı: enum Singleton { INSTANCE; } yapısında JVM reflection ile nesne yaratımını engeller. Ancak Oğuz Hoca pratikte enum'ın reflection'dan korunmak için değil, eager Singleton'da okunabilirliği artırmak için kullanıldığını vurgular.

### ⬜ 23. Hafta: ReflectionUtil Tasarımı & Metadata Biçimlendirme
* **Kaynak:** 038 (20.01.2026 • 01:12:36), 039 (22.01.2026)
* **Özet:** ReflectionUtil utility sınıfı, callback/filter arayüzleri ve güvenli metot/alan arama.
  * ReflectionUtil Sınıfı: private constructor + UnsupportedOperationException ile utility sınıfı olarak tasarlanır; içinde @FunctionalInterface IMethodCallback, IMethodFilter, IFieldCallback, IFieldFilter tanımlanır.
  * Metadata Biçimlendirme: Modifier.toString(...), getReturnType(), getParameterTypes() ve getExceptionTypes() ile getMethodPrototypeAsString ve getFieldDeclerationAsString yazılır.
  * Güvenli Arama: doWithMethods, doWithDeclaredMethods, findMethod (önce public, bulunamazsa declared arama) ve checked exception sarmalama JUnit testleriyle doğrulanır.

### ⬜ 24. Hafta: Repeatable Annotations & Çalışma Zamanında Okuma
* **Kaynak:** 040 (28.01.2026 • 00:36:32)
* **Özet:** @Repeatable(Container.class), Target/Retention uyumu ve getDeclaredAnnotationsByType.
  * Repeatable Annotation Bildirimi: Aynı elemana birden fazla annotation eklemek için @Repeatable(Container.class) ve container içinde repeatable dizi türünden value() attribute'u tanımlanır (@Command / @Commands).
  * Target & Retention Uyum Kuralları: Container @Target kümesi repeatable'ın alt kümesi olmalıdır; pratikte (best practice) ikisinin Target ve Retention değerleri aynı tanımlanır.
  * Runtime Okuma: getDeclaredAnnotations() ve getDeclaredAnnotationsByType(Command.class) metotları ReflectionUtil.doWithDeclaredMethods ile çalışma zamanında okunur.

### ⬜ 25. Hafta: CSDFrameworkLibs & DemoRuntimePluginApp
* **Kaynak:** 041 (03.02.2026), 042 (05.02.2026)
* **Özet:** Runtime plugin mimarisi, reflection ile dinamik keşif, Lombok ve SLF4J entegrasyonu.
  * CSDFrameworkLibs & Runtime Plugin: Öğrenilen reflection ve runtime annotation mekanizmalarını birleştiren CSDFrameworkLibs ve 004-DemoRuntimePluginApp geliştirilir.
  * Dinamik Keşif & Entegrasyon: Çalışma zamanında annotation'larla işaretlenen sınıfların/metotların reflection ile keşfedilip dinamik çalıştırılması; Maven, Lombok ve SLF4J loglamanın gerçek framework yapısında konumlandırılması.

### ⬜ 26. Hafta: DemoCommandPromptApp & Command Prompt Framework
* **Kaynak:** 043 (10.02.2026 • 00:37:35), 044 (12.02.2026 • 00:18:47)
* **Özet:** Konsol tabanlı komut yorumlayıcı (CommandPrompt), komut annotation'ları ve Builder.
  * Command Prompt Framework: CSDFrameworkLibs altyapısı ile 005-DemoCommandPromptApp (CommandPrompt / CSD Menu) komut yorumlayıcı framework'ü tasarlanır.
  * Dinamik Komut Eşleştirme: Komut metotları runtime annotation'larla işaretlenip reflection ile komut adına göre çalıştırılır; 14. haftadaki ilkel Prompt/Builder yaklaşımı framework düzeyine taşınır.

### ⬜ 27. Hafta: Command Prompt Tamamlama & Reflection Performans Uyarısı
* **Kaynak:** 045 (17.02.2026), 046 (19.02.2026 • 01:02:53)
* **Özet:** Komut kayıt/hata yönetimi ve Reflection kullanımında performans uyarısı.
  * Framework Tamamlama: register, Builder ile prompt/suffix yapılandırması ve geçersiz komut (Invalid command) senaryolarının yönetimi tamamlanır.
  * Reflection Performans Uyarısı: Reflection göreli yavaş bir işlemdir; framework/plugin/komut yorumlayıcı gibi somut bir gerekçe yoksa normal çözümlerin yerine gereksiz yere kullanılmamalıdır.

### ⬜ 28. Hafta: Iterator Kalıbı, Iterable/Iterator & Optional'a Giriş
* **Kaynak:** 047 (24.02.2026 • 00:20:33), 048 (26.02.2026 • 00:25:43)
* **Özet:** Iterator Pattern, for-each arka planı, dizi tuzağı, RandomIntGenerator ve OptionalInt.
  * Iterator Kalıbı: Elemanları içeride nasıl tutulduğundan bağımsız dolaşmayı sağlar. Iterator'da hasNext() ve next() (eleman yoksa NoSuchElementException) vardır; remove() Java 8'de varsayılan olarak UnsupportedOperationException fırlatır.
  * for-each & Dizi Tuzağı: Derleyici for (T t : a) döngüsünü Iterator while döngüsüne çevirir. Kritik tuzak: Diziler sentaktik olarak for-each ile gezilebilse de Iterable arayüzünü desteklemezler.
  * Üretici Sınıflar & Optional Giriş: RandomIntGenerator, IntRange, DoubleRange Iterable olarak yazılır; findFirst(NumberUtil::isPrime) ile OptionalInt, isEmpty() (Java 11) ve ifPresentOrElse() (Java 9) gösterilir.

### ⬜ 29. Hafta: Optional Sınıfları, Nullable Kavramı & Tasarım Kuralları
* **Kaynak:** 049 (03.03.2026 • 00:15:20)
* **Özet:** Optional<T>/OptionalInt/Long/Double, güvenli akış metotları ve alan/parametre kuralları.
  * Neden Optional?: Adres anlamında null'ı değil, olmama (nullable type) kavramını temsil eder; ilkel türlerde unboxing riski ve okunabilirlik için OptionalInt, OptionalDouble, OptionalLong kullanılır.
  * Oluşturma & Güvenli Akış: Ctor'ları private'tır (empty, of, ofNullable). Boşta get() çağırmak NoSuchElementException fırlatır. orElse vs tembel çalışan orElseGet, orElseThrow, or, filter, map (EquationUtil.solveQuadraticEquation) işlenir.
  * Alan & Parametre Kuralı: Sınıf alanını Optional yapmak statik analiz uyarısı üretebilir; metot parametresi olarak Optional almak yerine metodu overload etmek (write(Point, LocalDate) ve write(Point)) çok daha okunabilir bir tasarımdır.

### ⬜ 30. Hafta: Generics: Invariance, Covariance, Contravariance & PECS
* **Kaynak:** 050 (10.03.2026 • 00:06:56)
* **Özet:** Generic invariance vs dizi covariance, ? extends, ? super ve PECS ilkesi.
  * Invariance (Varsayılan): B sınıfı A'dan türese bile ArrayList<Integer> doğrudan ArrayList<Number>'a atanamaz (buna karşılık referans dizileri covariant'tır: String[] -> Object[]).
  * Covariance (? extends) & Contravariance (? super): ? extends A read-only / read-safe yapıdır (add yapılamaz). ? super B ise writable-friendly yapıdır (ekleme yapılabilir).
  * PECS & Use-Site Variance: Producer Extends, Consumer Super kuralı NumberUtil.copy(List<? extends Number> src, List<? super Number> dest) ile kanıtlanır. Java'daki yaklaşım use-site variance olup Kotlin'deki declaration-site variance Java'da yoktur.

### ⬜ 31. Hafta: Objects Yardımcı Sınıfı & Comparable / Comparator
* **Kaynak:** 051 (17.03.2026 • 00:14:49 & 01:45:07)
* **Özet:** Objects.equals/compare/isNull/requireNonNullElseGet ve Comparable doğal sıralama.
  * Objects Sınıfı (Java 7–9): Objects.equals(a, b) (ikisi null ise true), Objects.compare(a, b, cmp), Predicate method reference'ı için eklenen isNull/nonNull, requireNonNull(ref, Supplier<String>) ve Java 9 requireNonNullElse / requireNonNullElseGet(ref, Random::new).
  * Comparable vs Comparator: Doğal sıralama (natural ordering) için sınıfın Comparable<T> implemente etmesi bir convention'dır (Fraction.compareTo, sarmalayıcılar, String, enum); farklı sıralama kriterleri için fonksiyonel Comparator kullanılır.

### ⬜ 32. Hafta: Collection Sözleşmesi, List, Vector, Stack & LinkedList
* **Kaynak:** 052 (24.03.2026), 053 (26.03.2026 • 00:01:37)
* **Özet:** Collection<E>, Vector vs ArrayList, Stack adapter sınıfı ve LinkedList O(1)/O(n) analizi.
  * Collection Sözleşmesi: add() dönüşü algoritmaya bağlıdır (ArrayList daima true, HashSet tekrarda false). contains ve remove, null aranmıyorsa equals çağırır.
  * Vector & Stack: Zorunlu olmadıkça Vector yerine ArrayList kullanılmalıdır. Stack, Vector'dan türemiş bir adapter collection class'tır (push, pop, peek -> boşsa EmptyStackException, search -> 1-tabanlı); Vector gibi kullanılması tasarım açısından anlamsızdır.
  * LinkedList Gerçeği: Peş peşe bellek gerektirmediği için fragmentation'dan kaçar; indeks erişimi O(n), baş/son ekleme O(1)'dir. Ancak JavaSE LinkedList'te düğüme (node) doğrudan erişilemediği için index ile araya ekleme de O(n) maliyetlidir.

### ⬜ 33. Hafta: @SuppressWarnings (JLS) & Queue Arayüzü (FIFO)
* **Kaynak:** 054 (02.04.2026), 055 (07.04.2026)
* **Özet:** @SuppressWarnings destekli türleri, unchecked uyarısı ve Queue metot çiftleri.
  * @SuppressWarnings & JLS: Yalnızca unchecked, deprecation, removal ve preview uyarıları desteklenir. A<T> (güvensiz dışarıdan Object[]) vs B<T> ((T[]) new Object[size]) ile programcının kesin emin olmadan unchecked bastırmaması gerektiği vurgulanır.
  * Queue (FIFO) Metot Çiftleri: Baştan silme maliyetli olduğu için ArrayList/Vector Queue'yu implemente etmez. İstisna fırlatanlar: add (IllegalStateException), element, remove (NoSuchElementException) vs Özel değer dönenler: offer (false), peek, poll (null).

### ⬜ 34. Hafta: PriorityQueue & Comparator ile Önceliklendirme
* **Kaynak:** 056 (09.04.2026 • 00:00:00 & 00:33:23)
* **Özet:** PriorityQueue çalışma mantığı, ClassCastException ve DeviceData öncelik demosu.
  * PriorityQueue<T>: Öncelikli elemanları kuyruğun başına çeker. Varsayılan olarak elemanların Comparable olmasını bekler (değilse eklemede ClassCastException fırlatır) veya Comparator<T> callback'i ile özelleştirilir.
  * Uygulama Senaryoları: Banka müşteri öncelikleri, işletim sistemlerinde process management ve CountDownScheduler + DeviceDataSource üzerinden cihaz verilerini önceliğe göre çekme demosu.

### ⬜ 35. Hafta: Deque Arayüzü, ArrayDeque vs LinkedList
* **Kaynak:** 057 (16.04.2026)
* **Özet:** Çift uçlu kuyruk (Deque), ArrayDeque O(1) büyütme ve CSDQueue/CSDMinStack çalışmaları.
  * Deque (Double-Ended Queue): Hem baştan hem sondan ekleme/çıkarma yapabildiği için hem FIFO hem LIFO olarak kullanılır (addFirst/offerFirst, removeLast/pollLast).
  * ArrayDeque<E> vs LinkedList<E>: ArrayDeque baştan ve sondan capacity ile amortized O(1) büyür; ancak List arayüzünü implemente etmez ve remove/contains/iterator işlemleri O(n)'dir. CSDMinStack ve CSDBoundedQueue çalışmaları verilir.

### ⬜ 36. Hafta: Hashing (Hash Tabloları), Separate Chaining & Open Addressing
* **Kaynak:** 058 (28.04.2026 • 01:10:46), 059 (30.04.2026 • 01:39:00)
* **Özet:** Hash fonksiyonu özellikleri, Separate Chaining (Knuth kuralı) ve Open Addressing.
  * Hash Fonksiyonu: İndeksli arama ile doğrusal aramanın orta noktasıdır; hızlı olmalı ve anahtarları tabloya yansız/dengeli dağıtmalıdır.
  * Separate Chaining: Dizi elemanları (bucket) bağlı listelerin head referansını tutar. Knuth'a göre ortalama liste boyu 10'u geçmezse çok etkindir (Linux kernel buffer/dentry/inode cache).
  * Open Addressing: Tüm elemanlar tabloda tutulur (linear, quadratic, double probing). Linear probing'de ilk boş hücrede eleman yok denilip durulur; tablo yeterince geniş tutulmazsa performans hızla düşer.

### ✅ 37. Hafta: equals() ve hashCode() Sözleşmesi & Objects.hash
* **Kaynak:** HashCodeEqualsContractTest.java ✅ • 060 (05.05.2026 • 00:00:44 & 00:44:46)
* **Özet:** Value class'larda equals/hashCode birlikteliği, Objects.hash vs Objects.hashCode.
  * equals & hashCode Birlikteliği: Object.hashCode() varsayılan olarak bellek adresine göre değer üretir. Value/data class'larda (Complex, Fraction, Point, Circle) equals override ediliyorsa kesinlikle hashCode da override edilmelidir (tersi de geçerlidir).
  * Objects.hash vs Objects.hashCode: Birden fazla alan varsa varargs alan Objects.hash(...), tek bir alan varsa doküman önerisi gereği Objects.hashCode(m_r) kullanılmalıdır.

### ⬜ 38. Hafta: Set Arayüzü, TreeSet, NavigableSet & HashSet
* **Kaynak:** 061 (12.05.2026), 062 (17.05.2026)
* **Özet:** TreeSet sıralama zorunluluğu, Comparator.nullsFirst ve NavigableSet metotları.
  * Set & TreeSet<E>: Eleman tekrarı yoktur. TreeSet doğal sıralı tutar; Comparable değilse ClassCastException fırlatır. null eklenirse exception oluşur; çözüm Comparator.nullsFirst(...) / nullsLast(...).
  * NavigableSet & HashSet: TreeSet NavigableSet üzerinden floor, ceiling, subSet, headSet, tailSet sunar (NumericLottery). HashSet sıra garantisi vermez, null kabul eder ve hız odaklıdır.

### ⬜ 39. Hafta: HashSet areAllDistinct & Map Arayüzüne Giriş
* **Kaynak:** 063 (24.05.2026 • 00:01:05 & 00:28:41)
* **Özet:** Tekillik kontrolü (areAllDistinct) ve Map (Dictionary) hiyerarşisi.
  * areAllDistinct Çalışmaları: HashSet.add'in tekrarda false dönmesinden yararlanılarak StringUtil.areAllDistinct, ArrayUtil.areAllDistinct ve CollectionUtil.areAllDistinct (new HashSet<>(c).size() == c.size()) yazılır.
  * Map<K, V> Giriş: Collection'dan türetilmez (dictionary). Anahtarlar arka planda Set mantığıyla tekil tutulduğu için anahtar türünde equals ve hashCode kritiktir.

### ⬜ 40. Hafta: Map Uygulamaları (TreeMap/HashMap) & Javadoc
* **Kaynak:** 064 (02.06.2026), 065 (04.06.2026)
* **Özet:** put/get null tuzağı (containsKey), NavigableMap Score ve javadoc etiketleri.
  * put/get null Tuzağı: Değer olarak null tutulabiliyorsa get(k) veya put dönüşüne bakarak anahtarın yokluğu anlaşılamaz; mutlaka containsKey(k) kontrolü yapılmalıdır (CarInfo plaka-tarih demosu).
  * NavigableMap & Anagram: Score enum'ında TreeMap.floorKey(grade) ile not aralığı bulma, StringMap<V> ve HashMap<Character, Integer> ile areAllAnagram.
  * Javadoc: javadoc -d doc *.java, HTML etiketleri (<ul>, <pre>), {@link}, {@code}, {@inheritDoc} ve @apiNote/@implSpec.

### ⬜ 41. Hafta: Javadoc Detayları, Wildcards & Stream API Öncesi Hazırlık
* **Kaynak:** 066 (09.06.2026), 067 (16.06.2026)
* **Özet:** HTML Javadoc üretimi, Iterable birleştirme, DTO hazırlığı ve Comparator lambda pratikleri.
  * Kütüphane Belgeleme: İyi bir kütüphane geliştiricisinin CollectionUtil gibi sınıflarda sözleşme (contract) ve HTML etiketli Javadoc açıklamalarını eksiksiz yazması gerekir.
  * Koleksiyon & DTO Hazırlığı: ? extends / ? super, ArrayList vs LinkedList farkları, TreeSet(Comparator) ve katmanlar arası veri taşımada DTO kavramına ön hazırlık.

### ⬜ 42. Hafta: Stream API'ye Giriş, Pipeline Mimarisi & Lazy Evaluation
* **Kaynak:** 068 (23.06.2026 • 00:50:00 & 01:18:13)
* **Özet:** java.util.stream mantığı, Intermediate vs Terminal işlemler ve Lazy Evaluation.
  * Stream Kavramı: I/O stream'lerinden farklıdır; veri tutmazlar, kaynağı değiştirmezler (immutable bakış), AutoCloseable türevli BaseStream'den gelirler.
  * Intermediate vs Terminal & Lazy Evaluation: Ara işlemlere geçilen callback'ler ara işlem çağrıldığında değil, yalnızca zincirin sonuna bir terminal operation eklendiğinde çalışır! Terminal işlemi sonrası stream kapanır ve aynı referansla ikinci pipeline kurulamaz.

### ⬜ 43. Hafta: filter, forEach, ProductFactory & StaffFactory
* **Kaynak:** 069 (02.07.2026), 070 (07.07.2026)
* **Özet:** Pipeline sınıflandırması, BigDecimal.compareTo ile aralık sorguları ve LocalDate parse.
  * Pipeline Sınıflandırması: Static stream dönen = başlatıcı, non-static stream dönen = intermediate, stream dönmeyen = terminal.
  * ProductFactory & StaffFactory: BigDecimal.compareTo ile maliyet aralığı ve LocalDate.parse ile doğum tarihi aralığı sorguları. Tek filter içinde && yerine art arda .filter(...) zincirlemenin okunabilirliği artırdığı gösterilir.

### ⬜ 44. Hafta: DayOfWeek Enumu ile Stream Filtreleme & Doğrulama
* **Kaynak:** 071 (09.07.2026 • 00:01:17 & 00:02:45)
* **Özet:** DayOfWeek.valueOf, 3 harfli gün kısaltmaları ve anyMatch ön hazırlığı.
  * DayOfWeek.valueOf & Kısaltmalar: Tam gün adları DayOfWeek.valueOf ile eşlenir (geçersizde IllegalArgumentException); 3 harfli kısaltmalar (SUN, MON) için isValid kontrolü yapılır.
  * Geliştirme Notu: isValid döngüsünün ilerideki anyMatch metoduyla doğrudan Stream API içinde çok daha yalın yazılabileceği işaret edilir.

### ⬜ 45. Hafta: map, mapToDouble & DTO Pattern'i
* **Kaynak:** 072 (14.07.2026), 073 (16.07.2026 • 00:28:18 & 00:49:33)
* **Özet:** 1-1 dönüşüm (mapping), Data Transfer Object kavramı ve Stream projeksiyonları.
  * map & mapToXXX: Function alarak elemanları başka bir türe 1-1 dönüştürür (map(StaffInfo::getName), mapToDouble(StaffInfo::getAge)).
  * DTO (Data Transfer Object): İş kuralı barındırmayan veri taşıma nesneleridir. Tüm entity'yi taşımak yerine map(s -> new StaffNameAgeDTO(...)) ile yalnızca gereken alanlar projekte edilir.

### ⬜ 46. Hafta: Files, DirectoryStream & Files.walk ile Dizin Kopyalama
* **Kaynak:** 074 (21.07.2026 • 01:14:33), 075 (23.07.2026 • 00:00:30)
* **Özet:** FilenameFilter, DirectoryStream try-with-resources tuzağı ve Files.walk + relativize.
  * listFiles & DirectoryStream Tuzağı: File.listFiles'ta Objects.requireNonNull uyarısı. DirectoryStream isminde Stream geçse de Java 8 Stream API değildir; Closeable olduğu için mutlaka try-with-resources içinde açılmalıdır.
  * Files.walk: destPath.resolve(srcPath.relativize(p)) kalıbıyla kaynak dizin ağacı hedefe birebir kopyalanır.

### ⬜ 47. Hafta: Files.walkFileTree, FileVisitor & count Optimizasyonu
* **Kaynak:** 076 (30.07.2026 • 00:33:16), 077 (31.07.2026)
* **Özet:** FileVisitor callback'leri, dizin silme (postVisitDirectory) ve count() + peek tuzağı.
  * walkFileTree & FileVisitor: preVisitDirectory, visitFile, visitFileFailed, postVisitDirectory. Dizin silme gibi çıkışta (postVisitDirectory) işlem gerektiren senaryolarda walkFileTree kullanılır.
  * count() Optimizasyon Tuzağı: Kaynak boyutu önceden biliniyorsa (List, dizi) count() ara peek işlemini hiç çalıştırmadan sonucu doğrudan döndürebilir!

### ⬜ 48. Hafta: anyMatch, allMatch, noneMatch, peek & Short-Circuiting
* **Kaynak:** 078 (04.08.2026), 079 (06.08.2026 • 00:21:43)
* **Özet:** Short-circuiting terminal işlemler ve debug amaçlı peek kullanımı.
  * Short-Circuiting Terminal İşlemler: anyMatch ilk true'da, allMatch ve noneMatch ise koşulu bozan ilk elemanda akışı durdurup hemen boolean döner.
  * Okunabilirlik & peek: Üçü mantıken birbirine çevrilebilse de okunabilirlik için en doğal olan seçilir; peek(Consumer) temel olarak loglama/debug içindir.

### ⬜ 49. Hafta: takeWhile, Sonsuz Stream'ler (generate/limit) & findFirst/findAny
* **Kaynak:** 080 (12.08.2026 • 01:15:02), 081 (13.08.2026)
* **Özet:** while karşılığı takeWhile, generate + limit ve findFirst sonsuz döngü uyarısı.
  * takeWhile & generate: Koşul sağlandığı sürece alıp ilk false'da akışı kesen takeWhile (while döngüsü karşılığı) ve Stream.generate(Supplier) + limit(n).
  * findFirst vs findAny: Her ikisi de short-circuiting olup Optional döner. Sonsuz generate stream'inde aranan eleman yoksa findFirst sonsuza kadar bekler; mutlaka limit(n) gerekir. findAny aynı sonucu garanti etmez.

### ⬜ 50. Hafta: reduce, sum, range/rangeClosed & iterate (2/3 Parametreli)
* **Kaynak:** 082 (20.08.2026), 083 (25.08.2026)
* **Özet:** Identity'li/identity'siz reduce, IntStream.sum, rangeClosed ve Java 9 iterate.
  * reduce & sum: Tek parametreli reduce(BinaryOperator) Optional, identity alan 2 parametreli overload doğrudan değer döner. sum() metodu reduce(0, sum) eşdeğeridir.
  * rangeClosed & iterate: rangeClosed [a, b] kapalı aralık üretir. Java 9 üç parametreli iterate(seed, pred, next) doğrudan for döngüsünün fonksiyonel karşılığıdır.

### ⬜ 51. Hafta: Stream ile Byte Dosya I/O, toArray & ClassCastException
* **Kaynak:** 084 (01.09.2026 • 00:29:54), 085 (02.09.2026)
* **Özet:** FileInputStream chunk okuma, toArray(String[]::new) ve heterojen Object[] süzme.
  * Byte Chunk Okuma: FileInputStream + IntStream.generate(() -> fis.read(buf)).takeWhile(r -> r != -1) ile bloklar halinde okuma.
  * toArray() & ClassCastException Tuzağı: Stream<T>.toArray() Object[] döner ve bunu (String[]) cast etmek her zaman ClassCastException fırlatır! Doğru yol: toArray(String[]::new).

### ⬜ 52. Hafta: ordered/unordered Stream, distinct() & sorted()
* **Kaynak:** 086 (07.09.2026), 087 (09.09.2026), 088 (10.09.2026)
* **Özet:** Sıra garantisi, stable distinct(), Comparator ile sorted() ve NumericLottery.
  * ordered vs unordered & distinct(): List sıralı, HashSet sırasızdır (unordered() ile bilerek sırasız yapılabilir). distinct() equals/hashCode kullanır ve ordered stream'de ilk karşılaşılanı korur (stable).
  * sorted() & NumericLottery: Parametresiz sorted() için elemanlar Comparable olmalıdır. ints(1, 50).distinct().limit(6).sorted() ile sayısal loto örneği.

### ⬜ 53. Hafta: collect, Collectors (toList/toSet/toMap) & flatMap (1-N)
* **Kaynak:** 089 (14.09.2026), 090 (16.09.2026 • 01:00:43), 091 (17.09.2026)
* **Özet:** toList vs Stream.toList(), toMap çakışma merge fonksiyonu ve flatMap düzleştirme.
  * toList() vs Stream.toList(): Collectors.toList() mutable/immutable garantisi vermez; toUnmodifiableList() null kabul etmez; Java 16+ için Stream.toList() tercih edilir.
  * toMap Çakışması & flatMap: 2 parametreli toMap'te aynı anahtarda IllegalStateException fırlatılır (çözüm 3. parametre BinaryOperator merge function). flatMap 1-N dönüşüm yaparak iç içe akışları düzleştirir.

### ⬜ 54. Hafta: Collectors.toCollection ile Somut Koleksiyon Belirleme
* **Kaynak:** 092 (21.09.2026)
* **Özet:** toCollection(ArrayList::new / LinkedList::new / HashSet::new) ile mutable hedef.
  * Hedef Koleksiyon Seçimi: toList()/toSet() hangi somut sınıfın döneceğini garanti etmez; belirli veya sonradan mutasyon yapılacak bir koleksiyon isteniyorsa Collectors.toCollection(ArrayList::new) (veya LinkedList::new, HashSet::new) kullanılır.

### ⬜ 55. Hafta: boxed(), summaryStatistics() & Collectors.joining
* **Kaynak:** 093 (28.09.2026), 094 (29.09.2026), 095 (30.09.2026)
* **Özet:** mapToObj yerine boxed(), IntSummaryStatistics ve joining(',', '[[ ', ' ]]').
  * boxed() & summaryStatistics(): Primitif stream'den kutulama için mapToObj(p -> p) yerine doğrudan boxed() kullanılır. summaryStatistics() tek geçişte min/max/avg/sum/count verir.
  * joining & Homework-004: joining(", ", "[[ ", " ]]") overload'ları ve Homework-004'ün döngüsüz tamamen Stream API ile çözümü.

### ⬜ 56. Hafta: Collectors.partitioningBy (Tek ve İki Parametreli)
* **Kaynak:** 096 (06.10.2026 • 00:02:10), 097 (11.10.2026)
* **Özet:** Map<Boolean, List<T>> ikili bölümleme ve alt collector (counting, toUnmodifiableSet).
  * partitioningBy(Predicate): Elemanları boolean koşula göre Map<Boolean, List<T>> içinde true/false olarak iki gruba ayırır (geçen/kalan öğrenci, yaş eşiği, kâr eşiği).
  * İki Parametreli Overload: 2. parametre olarak counting() veya toUnmodifiableSet() verilerek alt gruplar özelleştirilir.

### ⬜ 57. Hafta: Collectors.groupingBy & Mutlak Değerlendirme (Score)
* **Kaynak:** 098 (13.10.2026 • 00:05:24 & 02:47:45)
* **Özet:** groupingBy 3 overload, TreeMap fabrikası ve Score enumu ilk tasarımı.
  * groupingBy 3 Overload: Tek parametreli Map<K, List<T>> üretir; 2 parametreli alt collector alır; 3 parametreli overload ise TreeMap::new gibi özel Map fabrikası alır.
  * Score Enum: AA–FF not aralıklarını Arrays.stream(values()).filter(...) ile bulma ve geçersiz notta IllegalArgumentException fırlatma.

### ⬜ 58. Hafta: NavigableMap Optimizasyonu, StreamSupport & DirectoryList
* **Kaynak:** 099 (19.10.2026), 100 (20.10.2026), 101 (22.10.2026)
* **Özet:** TreeMap.floorKey ile O(log n) Score, Iterable <-> Stream dönüşümleri.
  * O(log n) Score Optimizasyonu: Her sorguda stream kurmak yerine static blokta doldurulan NavigableMap<Integer, Score> (TreeMap) üzerinde floorKey(grade) ile ek nesne üretmeden harf notu bulunur.
  * Iterable <-> Stream & DirectoryList: StreamSupport.stream(iterable.spliterator(), false) ve tersi için stream::iterator method reference'ı; DirectoryList'in 3 farklı yolla yazımı.

### ⬜ 59. Hafta: Collectors.teeing (Java 12), collectingAndThen & flatMapping
* **Kaynak:** 102 (27.10.2026 • 00:11:51), 103 (30.10.2026)
* **Özet:** Tek geçişte çift Collector (teeing), sonuç dönüştürme ve grup içi düzleştirme.
  * Collectors.teeing (Java 12): Tek bir stream geçişi üzerinde aynı anda iki farklı Collector (ör. maxBy + minBy) çalıştırıp sonuçlarını BiFunction ile MinMaxProductDTO'da birleştirir.
  * collectingAndThen & flatMapping (Java 9): Collector sonucunu son fonksiyondan geçirir (Optional::orElseThrow, Double::intValue); flatMapping ise groupingBy içinde alt akışları düzleştirir.

### ⬜ 60. Hafta: Parallel Streams & Paralel Akış Kuralları
* **Kaynak:** 104 (09.11.2026), 105 (10.11.2026), 106 (11.11.2026)
* **Özet:** parallelStream(), forEach vs forEachOrdered ve ForkJoinPool koordinasyon maliyeti.
  * Paralel Akış Kuralları: parallel() / parallelStream() çok çekirdekli işlemcilerde çalışır; reduce/collect işlemleri associative ve stateless olmalıdır. forEach vs forEachOrdered farkı vurgulanır.
  * Performans Uyarısı: Küçük veri setlerinde thread/ForkJoinPool koordinasyon maliyeti seri akıştan daha yavaş olabilir; paylaşılabilen mutable durumlardan kaçınılmalıdır.

### ⬜ 61. Hafta: Concurrency: Thread, Callable, Lock & Proje Disiplini
* **Kaynak:** 107 (16.11.2026 • 01:06:18 & 01:12:01)
* **Özet:** Multithreading temelleri, race condition, Lock/senkronizasyon ve modüler Git/Maven akışı.
  * Yarış Durumu (Race Condition) & Lock: Birden fazla thread'in aynı paylaşılan kaynağa erişiminde oluşan yarış durumlarını önlemek için Lock ve senkronizasyon mekanizmaları gerekir.
  * Callable & Proje Disiplini: Değer döndüren asenkron görevlerde Callable; ders içinde branch, pull, commit ve Maven entegrasyonu ile gerçek proje disiplini pekiştirilir.

### ⬜ Dosyalar Serisi (29 Video): Java File I/O, NIO.2, Charset, DataStream & Buffered I/O
* **Kaynak:** Dosyalar 01–31 (18.03.2026 – 26.11.2026)
* **Özet:** File/NIO Path, FileInputStream/OutputStream, StandardCharsets, DataOutputStream.writeUTF, Serialization ve Virtual Threads.
  * File & NIO.2 (Ders 01–10): File.delete() dolu dizini silemez; Path.of, Files.copy, Files.move, Files.newDirectoryStream, Files.walk ve Files.walkFileTree ile dizin yedekleme ve özyinelemeli silme.
  * Byte Akışları & Charset (Ders 11–22): FileInputStream/OutputStream mutlaka try-with-resources ile kapatılır ve read(buf) != -1 ile okunur. İşletim sisteminin varsayılan charset'ine güvenmek bozulmaya yol açar; StandardCharsets.UTF_8 ve ByteBuffer kullanılır.
  * DataStream, Buffered I/O & Virtual Threads (Ders 23–31): DataOutputStream.writeUTF Modified UTF-8 yazar (sonu EOFException). FileReader yerine Charset alan InputStreamReader + BufferedReader.readLine() tercih edilir; ayrıca Serialization, Executors ve Java 21 Virtual Threads işlenir.

