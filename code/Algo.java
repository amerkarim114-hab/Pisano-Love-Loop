// Pisano Love Loop. Author: Amer Karim
public class Main {
static long[] fillj(long[] a, long v) { java.util.Arrays.fill(a, v); return a; }
static long pisano(long m) {
  long a = 0L;
  long b = 1L;
  long n = 0L;
  while ((n < 100000L)) {
    long t = ((a + b)%m);
    a = b;
    b = t;
    n = (n + 1L);
    if (((a == 0L) && (b == 1L))) {
      return n;
    }
  }
  return 0L;
}
static String seq(long m, long k) {
  long a = 0L;
  long b = 1L;
  String o = "";
  for (long i = 0; i < k; i++) {
    o = ((o + String.valueOf(a)) + " ");
    long t = ((a + b)%m);
    a = b;
    b = t;
  }
  return o;
}
public static void main(String[] args) {
  String o = "";
  for (long m = 2L; m < 14L; m++) {
    o = ((((o + String.valueOf(m)) + ":") + String.valueOf(pisano(m))) + " ");
  }
  System.out.println(o);
  System.out.println(seq(10L, 20L));
}
}
