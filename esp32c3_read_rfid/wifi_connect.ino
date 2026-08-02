#include "pinout.h"

// Função para conexão Wi-Fi
void wifi_connect() {
  delay(10);
  Serial.println();
  Serial.print("Conectando-se a ");
  Serial.println(SSID);

  WiFi.begin(SSID, PASSWORD);

  unsigned long start = millis();  // timeout de espera

  // tenta conectar por 10 segundos
  while (WiFi.status() != WL_CONNECTED && (millis() - start < 10000)) {
    delay(500);
    Serial.print(".");
  }

  // testa se conectou 
  if (WiFi.status() == WL_CONNECTED) {
    Serial.println("");
    Serial.println("====== Wi-Fi CONECTADO ======");
    Serial.print("Endereço IP: ");
    Serial.println(WiFi.localIP());
    Serial.println("============================");
    buzzer_function(1, 100, 100); // Som rápido indicando sucesso
    return;

  } else {
    Serial.println("");
    Serial.println("====== Falha na Conexão ======");
    buzzer_function(2, 300, 100);

    wifi_connect(); // tenta conectar de forma recursiva
  }
}