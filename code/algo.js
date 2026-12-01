// Pisano Love Loop. Author: Amer Karim
function pisano(m) {
  let a = 0;
  let b = 1;
  let n = 0;
  while ((n < 100000)) {
    let t = ((a + b)%m);
    a = b;
    b = t;
    n = (n + 1);
    if (((a == 0) && (b == 1))) {
      return n;
    }
  }
  return 0;
}
function seq(m, k) {
  let a = 0;
  let b = 1;
  let o = "";
  for (let i = 0; i < k; i++) {
    o = ((o + String(a)) + " ");
    let t = ((a + b)%m);
    a = b;
    b = t;
  }
  return o;
}
function main() {
  let o = "";
  for (let m = 2; m < 14; m++) {
    o = ((((o + String(m)) + ":") + String(pisano(m))) + " ");
  }
  console.log(o);
  console.log(seq(10, 20));
}
main();
