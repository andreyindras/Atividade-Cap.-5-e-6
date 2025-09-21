num = 10
print(f"num inicial: {num} (tipo: {type(num).__name__})")

num = "dez"
print(f"num após atribuição: {num} (tipo: {type(num).__name__})")

try:
    resultado = num + 5
    print(f"num + 5 = {resultado}")
except TypeError as e:
    print(f"Erro ao tentar num + 5: {e}")


num = 10
print(f"num + 5 = {num + 5}")