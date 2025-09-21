x = 10

def f():
    print(f"Valor de x em f(): {x}")

def g():
    x = 20  
    print(f"Valor de x local em g(): {x}")
    f()  

print(f"Valor global de x: {x}")
g()
print(f"Valor global de x após g(): {x}")