// C++ code
// Example 1

#define LED_RED 11
#define LED_ORANGE 7
#define LED_GREEN 3

void setup() {
  pinMode(LED_RED, OUTPUT);
  pinMode(LED_ORANGE, OUTPUT);
  pinMode(LED_GREEN, OUTPUT);
}

void red() {
  digitalWrite(LED_GREEN, LOW);
  digitalWrite(LED_RED, HIGH);
  delay(1000 * 6);
}

void orange() {
  digitalWrite(LED_RED, LOW);
  digitalWrite(LED_ORANGE, HIGH);
  delay(1000 * 2);
}

void green() {
  digitalWrite(LED_ORANGE, LOW);
  digitalWrite(LED_GREEN, HIGH);
  delay(1000 * 4);
}

void loop() {
  red();
  orange();
  green();
}
