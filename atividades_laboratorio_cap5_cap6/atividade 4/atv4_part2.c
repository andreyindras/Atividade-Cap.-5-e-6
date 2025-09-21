#include <stdio.h>

struct Livro {
    char titulo[50];
    char autor[50];
    int anoPublicacao;
};

int main() {
    struct Livro livro1 = {"O Hobbit", "J.R.R. Tolkien", 1937};

    printf("Titulo: %s\n", livro1.titulo);
    return 0;
}
