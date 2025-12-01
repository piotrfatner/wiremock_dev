# WireMock Mock Server dla trading-system

## Opis
Ten serwis służy do lokalnego mockowania zewnętrznego API GPW w ramach projektu Trading System. 
Dzięki temu główny serwis może korzystać z endpointów GPW (/tickers, /orders, /order/{id}, /prices/current) bez potrzeby dostępu do rzeczywistej giełdy.

## Jak uruchomić
1. mvn clean install
2. java -jar target/wiremock-dev-0.0.1-SNAPSHOT.jar
   lub  
   docker build -t wiremock-dev .
   docker run -p 9000:9000 wiremock-dev