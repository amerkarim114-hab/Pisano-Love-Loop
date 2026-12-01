// Pisano Love Loop. Author: Amer Karim
#include <iostream>
#include <string>
#include <vector>

long long pisano(long long m) {
  long long a = 0;
  long long b = 1;
  long long n = 0;
  while ((n < 100000)) {
    long long t = ((a + b)%m);
    a = b;
    b = t;
    n = (n + 1);
    if (((a == 0) && (b == 1))) {
      return n;
    }
  }
  return 0;
}
std::string seq(long long m, long long k) {
  long long a = 0;
  long long b = 1;
  std::string o = "";
  for (long long i = 0; i < k; i++) {
    o = ((o + std::to_string(a)) + " ");
    long long t = ((a + b)%m);
    a = b;
    b = t;
  }
  return o;
}
int main() {
  std::string o = "";
  for (long long m = 2; m < 14; m++) {
    o = ((((o + std::to_string(m)) + ":") + std::to_string(pisano(m))) + " ");
  }
  std::cout << o << "\n";
  std::cout << seq(10, 20) << "\n";
  return 0;
}
