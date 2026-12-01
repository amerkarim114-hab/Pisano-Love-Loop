# Pisano Love Loop. Author: Amer Karim
def pisano(m: int) -> int:
    a = 0
    b = 1
    n = 0
    while n < 100000:
        t = (a + b) % m
        a = b
        b = t
        n = n + 1
        if a == 0 and b == 1:
            return n
    return 0

def seq(m: int, k: int) -> str:
    a = 0
    b = 1
    o = ""
    for i in range(k):
        o = o + str(a) + " "
        t = (a + b) % m
        a = b
        b = t
    return o

def main():
    o = ""
    for m in range(2, 14):
        o = o + str(m) + ":" + str(pisano(m)) + " "
    print(o)
    print(seq(10, 20))

main()
