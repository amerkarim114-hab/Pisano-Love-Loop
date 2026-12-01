// Pisano Love Loop. Author: Amer Karim
package main

import (
	"fmt"
	"strconv"
)

func fill(a []int, v int) []int {
	for i := range a {
		a[i] = v
	}
	return a
}

func pisano(m int) int {
  a := 0
  b := 1
  n := 0
  for (n < 100000) {
    t := ((a + b)%m)
    a = b
    b = t
    n = (n + 1)
    if ((a == 0) && (b == 1)) {
      return n
    }
  }
  return 0
}
func seq(m int, k int) string {
  a := 0
  b := 1
  o := ""
  for i := 0; i < k; i++ {
    o = ((o + strconv.Itoa(a)) + " ")
    t := ((a + b)%m)
    a = b
    b = t
  }
  return o
}
func main() {
  o := ""
  for m := 2; m < 14; m++ {
    o = ((((o + strconv.Itoa(m)) + ":") + strconv.Itoa(pisano(m))) + " ")
  }
  fmt.Println(o)
  fmt.Println(seq(10, 20))
}

var _ = strconv.Itoa
