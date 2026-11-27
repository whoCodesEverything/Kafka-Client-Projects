# Kafka Client Projects (Producer & Consumer)

Bu depo, Apache Kafka ve ZooKeeper üzerinde çalışan Maven tabanlı **Producer** ve **Consumer** istemci projelerini içerir.

## Proje Yapısı
- `producer/` — Kafka topic'ine mesaj gönderen Maven projesi
- `consumer/` — Kafka topic'inden mesaj okuyan Maven projesi

## Çalıştırma Adımları

### 1. ZooKeeper ve Kafka Sunucusunu Başlatma
Terminal üzerinden sırasıyla önce ZooKeeper'ı, ardından Kafka broker'ı ayağa kaldırın:

```bash
# 1. ZooKeeper
bin/windows/zookeeper-server-start.bat config/zookeeper.properties

# 2. Kafka Broker
bin/windows/kafka-server-start.bat config/server.properties

4. Maven Bağımlılıklarını İndirme ve Derleme
--mvn clean compile
5. Producer ve Consumer Uygulamalarını Çalıştırma
  5.1) Önce Consumer uygulamasını çalıştırıp topic'i dinlemeye başlayın.

  5.2) Ardından Producer uygulamasını çalıştırarak mesaj gönderin ve Consumer terminalinde/konsolunda gelen mesajları doğrulayın.
