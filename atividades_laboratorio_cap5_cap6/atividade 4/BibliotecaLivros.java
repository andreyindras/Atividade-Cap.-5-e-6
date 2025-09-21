public class BibliotecaLivros {
    public static void main(String[] args) {

        ArrayList<Livro> biblioteca = new ArrayList<>();
        
        biblioteca.add(new Livro("1984", "George Orwell", 1949));
        biblioteca.add(new Livro("Dom Casmurro", "Machado de Assis", 1899));
        biblioteca.add(new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943));
       
        System.out.println("Títulos dos livros na biblioteca:");
        for(Livro livro : biblioteca) {
            System.out.println("- " + livro.getTitulo());
        }
        
        System.out.println("\nInformações completas:");
        for(Livro livro : biblioteca) {
            System.out.println(livro);
        }
    }
}