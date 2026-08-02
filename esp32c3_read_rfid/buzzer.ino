#include "pinout.h"

// Função para saída sonora
void buzzer_function(int cycles, int high_signal, int low_signal) {
  for (int i = 0; i < cycles; i++) {
    digitalWrite(BUZZER_PIN, HIGH);
    delay(high_signal);
    digitalWrite(BUZZER_PIN, LOW);
    
    if (i < cycles - 1) {
      delay(low_signal);
    }
  }
}