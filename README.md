# EventManagementSystem CRUD
Eventastic – Ein im 3. Semester entwickeltes Eventmanagement-System im Team. Enthält Login/Registrierung, Rollen- &amp; Profilverwaltung, Event- und Buchungsfunktionen (inkl. QR-Code Check-In/Out &amp; Deposit-Zahlung) mit Spring Boot, Spring Security und PostgreSQL (Docker).

Das gesamte Projekt wurde in einem einzigen Commit auf GitHub hochgeladen, da es sich um ein Schulprojekt handelte. Ursprünglich lag der vollständige Verlauf in Azure DevOps, wurde aber nicht rechtzeitig auf GitHub gespiegelt.

## Beispiel-User für das Projekt

| Name/Email            | Password   | Rechte              |
|------------------------|------------|---------------------|
| eventorganizer@eo.com | Reader@123 | Event Organizer     |
| bofo@bf.com           | Reader@123 | Back + Front Office |
| customer@cu.com       | Reader@123 | Customer            |


# Getting Started

## Setup Instructions
1. Open the project root folder in your terminal.
2. Run the following command to start the necessary services:
   ```sh
   docker-compose up
   ```
3. Set the required environment variables:
   ```sh
   PUBLIC_KEY=-----BEGIN PUBLIC KEY----- MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAk0gs+MRueNH7ZGWFW5or WUwpvrxirG3LbhefYThzR7l5LPAzW0VwRd93ToMHtYkyR5AQjHJSj7/GZssVGQ3k E6BKrY5dRJ1487QmOTj9PCRA4baL7MSYR+FgsLuVgN8y9TY13LVm8cykIbTDdBHi H/syGeit0vQCWdEcaLpo4jUyn+psE0JK9eSgbgOQLps25KKlu5PX8NTTu9r7NP0v jcS/0QsOKTWwoObD4Udx3xs2RHl2w4w5t8KixFjG2td0rG4piaqUwt73IuEeJJmq uu7pEicYy0IzhG8SysUoMQOaPvxY91hdWSgHA+gxzhPvdDmzgJBK5ycoOJuQIeWr oQIDAQAB -----END PUBLIC KEY-----;
   PRIVATE_KEY=-----BEGIN PRIVATE KEY----- MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCTSCz4xG540ftk ZYVbmitZTCm+vGKsbctuF59hOHNHuXks8DNbRXBF33dOgwe1iTJHkBCMclKPv8Zm yxUZDeQToEqtjl1EnXjztCY5OP08JEDhtovsxJhH4WCwu5WA3zL1NjXctWbxzKQh tMN0EeIf+zIZ6K3S9AJZ0RxoumjiNTKf6mwTQkr15KBuA5AumzbkoqW7k9fw1NO7 2vs0/S+NxL/RCw4pNbCg5sPhR3HfGzZEeXbDjDm3wqLEWMba13SsbimJqpTC3vci 4R4kmaq67ukSJxjLQjOEbxLKxSgxA5o+/Fj3WF1ZKAcD6DHOE+90ObOAkErnJyg4 m5Ah5auhAgMBAAECggEAAuYmzHbBXet0MVO2PklYlRdksvZuUsqOeIpKftVnn3/N HM9Vk3RYc2ekp4z4t+ANd08kpD8T1PSHaTqSHb4iQSikj6n/t/wJh3KCVhoDEg38 oPTA6FYuUSvkhVYL6U97Z0w73y5K6nOGv4sZVc2MT+jX4Z6s3TwkV7RABOe2bM1r emtllGewNx8vuyoYp56/q9NYVKqBmg8vyEDUmX7ZOq1sHz7wXm2FWzMrs/DoCyYM QfI9Bdr5uqNxZiLVwuEOoRHtTEnkwjZVwbWYDx+k1TWrGCtVewEqVBLuPGcw6R4W /N2dDvPuAXxq6UaxEHpslAeQQ7xL2KBKQWamtLyT4QKBgQDrX29UuzpuURzOYpmp ivHl41pnjy4QnL85/CVCMd7ZAnDGxe+Loc7XnOs93Djm22QPIubnVDKTqck4fXNS WGdk3217WgDYEdKjI+6fQyWtmzJ7qp8l4+FuOCxh3VJ0sWvSTcTwVdb/zIMpjs9O 0+z45U/Apu4iUIJudr/KPWEynQKBgQCgMG5j/BholpxjoxA80p0nN3SqILitavK0 c8fPkhybTUhN2OM6BaM4INoBPBrZlvJonuTsSnBauGiKHMdPp5V3w13g8k3YdBsF AQ+D5eC/b2nP3h5xco+8t5ICbJHLpeTCMjBHk2ry5kJa8Db7v+jWUcNkGwKwJRpu AsUg53Ab1QKBgQCnhBWlVVeBuiLpVE2O1//PoJ7wA3xCgHys1SLjWMEE6/K91ZPm afPfiqP2M+0fiNdO2oVB8K/KXlWC6e4QljCIH2g5GVZucUjbqTAkk1KWm1UzpLx9 6BDCNCKKSE1uFfPqCkV203EgPzq+chBjRvtqLTI0p9nl/CzIV6WqV0L9FQKBgGcd BdIikmuwl1ajvm4IfNSjo9tnWLl4oGZ8KOB6gyOM6cACnrHYsyoMK4ij8fyiZ8Pk lCNt/0jGb7SHtdyWWWZQQfvsvSNaCZJ9DkmvDa7svsXpitsoDVJDMB+TV34peUlw GRfZ0vwsMAZtnlcLP4vF8epcYKyWFZ8+9TmrAMVJAoGAD5vQKD0ydGNdjYLfmiwy nXimsLkiYbUTHqpZh9/GaMtuJ1P1aZdzrV230DbPowPXAZgg5q0SzF0Mcxuqqm67 BMnGpGe+yK1vDYksURmZWQ+6FP0tQOc8Ug/xg0ikCi5rTiCNCSa6V/cgMPVNN36x Nd+1qRiy/A2Imufoind9v30= -----END PRIVATE KEY-----
   ```
   
4. If you come to experience errors while running tests ensure you use JDK 21 and if it still does not work go to the test application properties then edit the specified field:
    ```
    /src/test/resources/application-test.properties
   spring.datasource.url=jdbc:postgresql://localhost:5433/postgres-test-db
   # Change this line to ->
   spring.datasource.url=jdbc:postgresql://localhost:5432/postgres

    ```



