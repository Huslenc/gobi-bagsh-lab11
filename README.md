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
