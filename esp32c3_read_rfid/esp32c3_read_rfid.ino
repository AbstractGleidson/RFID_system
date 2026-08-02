#include <SPI.h>
#include <MFRC522.h>    
#include <HTTPClient.h>
#include <WiFi.h>
#include "pinout.h"
#include "env_variables.h"

// Definição do leitor RFID
MFRC522 mfrc522(SS_PIN, RST_PIN);

void setup() {
  Serial.begin(115200);

  // Configuração do Buzzer
  pinMode(BUZZER_PIN, OUTPUT);
  digitalWrite(BUZZER_PIN, LOW);

  // Inicializa a conexão Wi-Fi
  wifi_connect();

  // Inicia comunicação SPI para o leitor RFID
  SPI.begin(SCK_PIN, MISO_PIN, MOSI_PIN, SS_PIN);
  
  // Inicializa o leitor RFID
  mfrc522.PCD_Init();

  Serial.println();
  Serial.println("=========== LEITOR PRONTO ==========");
  Serial.println("          Aproxime a Tag");
  Serial.println("====================================");
}

void loop() {
  // Verifica a presença de tags
  if (!mfrc522.PICC_IsNewCardPresent()) {
    return;
  }

  // Seleciona uma tag
  if (!mfrc522.PICC_ReadCardSerial()) {
    return;
  }

  String card_code = "";

  // Decodifica o código da tag em hexadecimal
  for (byte i = 0; i < mfrc522.uid.size; i++) {
    card_code.concat(String(mfrc522.uid.uidByte[i]));
    card_code.concat(String(mfrc522.uid.uidByte[i], HEX));
  }
  card_code.toUpperCase(); 
  
  Serial.print(F("Tag Lida:"));
  Serial.println(card_code);
  
  // verifica conexao
  if (WiFi.status() == WL_CONNECTED) {
    HTTPClient http;

    // url de uso de um tickte
    String request_url = String("http://") + IP + ":8080/tickets/use/" + card_code;
    
    Serial.print("Enviando requisição para: ");
    Serial.println(request_url);

    // Inicia a requisição GET
    http.begin(request_url);
    int httpCode = http.GET();

    // Verificação da resposta do servidor
    if (httpCode > 0) {
      Serial.print(" Código HTTP: ");
      Serial.println(httpCode);

      String payload = http.getString();
      Serial.print(" Resposta do Servidor: ");
      Serial.println(payload);

      // Verificação se a operação ocorreu com sucesso
      if (httpCode == HTTP_CODE_OK) 
      { 
        Serial.println(" Status: USO DE TICKET CONFIRMADO!");
        buzzer_function(1, 200, 100); // som de sucesso
      } 
      // User não encontrado
      else if (httpCode == HTTP_CODE_NOT_FOUND) 
      {
        Serial.println(" Status: Tag não cadastrada ou usuário não encontrado.");
        buzzer_function(2, 100, 100); // som de falha
      }
      // quantidade invalida de tickets 
      else if (httpCode == HTTP_CODE_BAD_REQUEST) 
      {
        Serial.println(" Status: Usuário não possui tickets disponíveis.");
        buzzer_function(3, 100, 100); // som de falha
      }
      // erros desconhecidos 
      else 
      {
        Serial.println(" Status: Erro desconhecido no servidor.");
        buzzer_function(2, 100, 100); 
      }

    }
    // erros de conexão 
    else { 
      Serial.print(" Falha na conexão HTTP. Erro: ");
      Serial.println(http.errorToString(httpCode).c_str());
      buzzer_function(2, 300, 100); // som error
    }

    http.end(); // Finaliza a conexão HTTP

  } else {
    Serial.println(" Status: Wi-Fi Desconectado.");
    buzzer_function(2, 300, 100);
  }

  // Finaliza a leitura da tag atual
  mfrc522.PICC_HaltA();
  mfrc522.PCD_StopCrypto1();

  delay(500); // Aguarda antes da próxima leitura
}