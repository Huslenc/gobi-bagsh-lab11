# Лаб 11 — Mutation testing (PIT)

* Нэр: О.Хүслэн
* Оюутны код: B242270073
* Хичээл: F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест (2026)

```
$ java -version
openjdk version "21.0.13.1" 2026-11-17
OpenJDK Runtime Environment (build 21.0.13.1+2-1-deb13u1-Debian)
OpenJDK 64-Bit Server VM (build 21.0.13.1+2-1-deb13u1-Debian, mixed mode, sharing)

$ mvn -version
Apache Maven 3.9.9
Maven home: /usr/share/maven
Java version: 21.0.13.1, vendor: Debian, runtime: /usr/lib/jvm/java-21-openjdk-amd64
Default locale: en_US, platform encoding: UTF-8
OS name: "linux", version: "6.12.118+deb13-amd64", arch: "amd64", family: "unix"
```

## Эхний хэмжилт

- JaCoCo (results/jacoco-start.csv): Line 25/25 (100%), Branch 38/41 (3 missed). Зураг: `img/jacoco-start.png`
- PIT (results/pit-start.txt): `>> Generated 63 mutations Killed 17 (27%)`, Test strength 27%.

![JaCoCo](img/jacoco-start.png)

**Ажиглалт:** Line coverage 100% гэдэг нь тест бүх мөрийг ЗӨВХӨН ДАЙРСАН гэсэн үг, харин mutation coverage 27% нь кодын зан төлөвийг өөрчилсөн 63 мутантаас ердөө 17-г нь тест илрүүлсэн гэсэн үг. Зөрүү нь тестүүд `assertNotNull`, `assertTrue(муж)` гэсэн сул assertion-тай тул кодыг ажиллуулдаг ч үр дүнг нь шалгадаггүйг харуулж байна.

## A: Амьд үлдсэн мутантуудын ангилал

63 мутантаас 46 амьд үлдсэн (`target/pit-reports/mutations.xml`-ийн `status='SURVIVED'` 46 мөр).

| Мөр | Мутаци (PIT-ийн тайлбар) | Тоо | Ангилал | Арга хэмжээ |
|---|---|---|---|---|
| 20 | changed conditional boundary (`score < 0` → `<=`, `score > 100` → `>=`) | 2 | Тест дутуу | 0 ба 100 заагийн тест; бодит зан төлөв өөрчлөгдөх (0, 100 буруу алдаа шиднэ) |
| 23-26 | changed conditional boundary (`>= 90/80/70/60` → `>`) | 4 | Тест дутуу | 90/89.99, 80/79.99, 70/69.99, 60/59.99 тест; заагийн оноонд буруу дүн гарна |
| 23-26 | removed conditional (replaced comparison check with true/false) | 8 | Тест дутуу | Дүн бүрийг яг утгаар шалгана; нөхцөлгүй бол буруу үсэг буцаана |
| 23-27 | replaced return value with "" | 5 | Тест дутуу | `assertNotNull` → `assertEquals("A"...)`; хоосон мөр буцаавал тест мэдэхгүй |
| 36 | Changed switch default to be first case | 1 | Тест дутуу | F дүнтэй gpa-г яг 0.0 гэж шалгана; F нь A шиг 4 оноо нэмнэ |
| 38, 40 | Replaced double addition with subtraction (B: `+= 3`, D: `+= 1`) | 2 | Тест дутуу | B, D дүнтэй gpa-г яг утгаар шалгана |
| 44 | replaced double return with 0.0 (gpa) | 1 | Тест дутуу | gpa-г яг утгаар assertEquals; `assertTrue(0<=g<=4)` 0.0-д ч нийцдэг |
| 48 | changed conditional boundary (`gpa < 0` → `<=`, `gpa > 4` → `>=`) ба removed conditional | 3 | Тест дутуу | gpa=0, gpa=4, credits=0 хүчинтэй; gpa=-0.01, 4.01 алдаа шиднэ |
| 51 | removed conditional (`hasViolation` replaced with true/false) | 2 | Тест дутуу | Зөрчилтэй бол яг 0, зөрчилгүй бол яг дүрмийн хувь |
| 52-54 | removed conditional (replaced comparison check with true/false) | 10 | Тест дутуу | 3.8/15, 3.4/12, 3.0 дүрмийн нөхцөл бүрийг тусад нь шалгах тест |
| 52-54 | changed conditional boundary (`>=` → `>`) | 5 | Тест дутуу | gpa=3.8, 3.4, 3.0 ба credits=15, 12 яг зааг дээр тест |
| 52, 53, 54 | replaced int return with 0 | 3 | Тест дутуу | `assertEquals(100/70/50, ...)`; `assertTrue(0..100)` 0-д ч нийцдэг |

Нийт: 2+4+8+5+1+2+1+3+2+10+5+3 = 46.

**Үндэслэл:** бүх мутант бодит зан төлөвийг өөрчилдөг (буруу дүн, буруу хувь, буруу алдаа), тиймээс equivalent биш, тест дутуу. Equivalent гэж ангилсан мутант байхгүй.
## B: Хэмжилтийн явц

| Үе шат | Файл | Generated | Killed | Mutation score |
|---|---|---|---|---|
| Эхлэл | results/pit-start.txt | 63 | 17 | 27% |
| B1: assertion-ууд яг утгын | results/pit-B1.txt | 63 | 45 | 71% |
| B2: зааг утгын тестүүд | results/pit-B2.txt | 63 | 63 | 100% |

B1-д assertNotNull, assertTrue(муж) гэсэн сул шалгалтуудыг яг утгын assertEquals болгосон. B2-д 90/89.99, 80/79.99, 70/69.99, 60/59.99, 0, 100 заагууд, scholarship-ийн 3.8/15, 3.4/12, 3.0 заагууд, оролтын хязгаар (gpa 0 ба 4, credits 0), gpa-гийн бүх үсгэн дүнгийн тест нэмсэн.

Эцсийн PIT тайлан:

![PIT final](img/pit-final.png)
## C: Гар мутаци

`ScholarshipCalculator.scholarship()` доторх `gpa >= 3.8` нөхцөлийг `gpa > 3.8` болгож гараар өөрчлөөд `mvn test` ажиллуулав (results/mvn-test-manual-mutant.txt).

Унасан тест: `ScholarshipCalculatorTest.scholarship_gpa38_creditsBoundary` (мөр 105): `expected: <100> but was: <70>`. Tests run: 16, Failures: 1. Тест gpa=3.8, credits=15 үед 100 хүлээдэг боловч мутацитай код 3.8 > 3.8 худал тул 70 буцаасан. Дараа нь `git restore src/main`-ээр кодыг эх хэвэнд нь буцаасан.

**Өөрийн equivalent мутант:** `gpa()` доторх switch-ийн `default: break;` мөрийг устгах. Default салаа юу ч хийдэггүй тул F дүнтэй (A, B, C, D биш) үед `total` өөрчлөгдөхгүй байх нь устгасны дараа ч адил. Бүх оролтод хоёр хувилбарын гаралт ижил тул ямар ч тест барьж чадахгүй.

## Дүгнэлт

Line coverage нь тест кодын мөрийг ажиллуулсан эсэхийг хэмждэг бол mutation score нь тест кодын зан төлөв өөрчлөгдсөнийг илрүүлж чадаж байгааг хэмждэг. Starter тест Line 100% (25/25) байсан ч 63 мутантаас зөвхөн 17-г нь (27%) барьсан нь энэ ялгааг харуулж байна. Сул assertion нь кодыг дайрдаг боловч утгыг шалгадаггүй тул coverage өндөр байхад алдаа үлддэг. B1-д assertion-уудыг яг утгын болгоход score 71% хүртэл өссөн, B2-д зааг утгын тест нэмэхэд цааш өссөн. Заагийн мутантууд (`>=` → `>`) зөвхөн яг зааг дээрх оролтоор баригддаг. AI-гаар тест бичүүлбэл coverage өндөр, харин assertion сул байх эрсдэлтэй тул түүний гаралтыг mutation score-оор шалгах хэрэгтэй. Иймээс coverage ба mutation score-ийг хамтад нь ашиглаж, амьд үлдсэн мутант бүрийг шинжилж тест нэмэх нь чанартай тестийн багц бүтээх арга юм.
