# Payment Service — ADR-006, №9

Java 21 / Spring Boot / Maven. Бұл бұрынғы жобаның нақты архиві емес, берілген сипаттама бойынша жасалған оқу нұсқасы. Нақты ақша аудармайды. Деректер жадта сақталады; өндірістік Rolling Update үшін ортақ тұрақты деректер қоры қажет.

## IntelliJ
ZIP архивін ашып, pom.xml орналасқан папканы Open арқылы ашыңыз. JDK 21 таңдаңыз. Maven құралымен clean және verify іске қосыңыз. PaymentApplication класын Run жасаңыз. Порт: 8081.

PowerShell мысалы:
```powershell
Invoke-RestMethod -Method Post -Uri http://localhost:8081/payments -ContentType 'application/json' -Body '{"orderId":1,"amount":5000}'
Invoke-RestMethod http://localhost:8081/api/v1/payments/1
Invoke-RestMethod http://localhost:8081/api/v2/payments/1
Invoke-RestMethod http://localhost:8081/actuator/health
```

## GitHub: бастапқы және PATCH коммитін бөлек жасау
Архивте дайын қауіпсіздік түзетуі бар. Бастапқы v1.2.0 оқу күйін жасау үшін алдымен төмендегі файлдарды уақытша жобадан тыс жерге көшіріңіз: `.github/workflows/ci.yml`, `src/test/java/com/example/payment/SecurityConfigurationTest.java`. `pom.xml` нұсқасын 1.2.0 етіп өзгертіңіз. `application.properties` ішіндегі төрт `server.error.include-*` жолын уақытша алып тастаңыз (Spring Boot әдепкілері қауіпсіз болуы мүмкін, сондықтан бұл нақты осалдық дәлелі емес; PATCH нақты қауіпсіздік конфигурациясын бекітеді). Бастапқы нұсқаны жария серверде іске қоспаңыз.

```powershell
git init
git branch -M main
git add .
git commit -m "chore: initial payment service"
git tag v1.2.0
git remote add origin https://github.com/USERNAME/PaymentService-ADR006.git
git push -u origin main
git push origin v1.2.0
git switch -c ci-versioning
```

Сақталған екі файлды және төрт қауіпсіздік параметрін орнына қайтарыңыз, pom.xml нұсқасын 1.2.1 етіңіз. IntelliJ Maven verify немесе `mvn clean verify` (Maven PATH-та болса) орындаңыз.

```powershell
git add .
git commit -m "fix(security): sanitize error details"
git push -u origin ci-versioning
```

GitHub → Pull requests → New pull request → main ← ci-versioning. Actions нәтижесін, SemVer v1.2.1 логын және payment-service-v1.2.1.jar артефактісін скриншотқа түсіріңіз. Репозиторийді Private етіп құрыңыз. Нақты PR/CI бұл архивте орындалмаған.
