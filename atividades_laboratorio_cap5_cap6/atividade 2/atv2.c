#include <stdio.h>

void contador() {
    int a = 0;        
    static int b = 0; 
    
    a++;
    b++;
    
    printf("a (automática): %d, b (estática): %d\n", a, b);
}

int main() {
    
    printf("Primeira chamada: ");
    contador();
    
    printf("Segunda chamada: ");
    contador();
    
    printf("Terceira chamada: ");
    contador();
    
    return 0;
}