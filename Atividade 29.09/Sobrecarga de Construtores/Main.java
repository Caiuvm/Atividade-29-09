public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("Alice no País das Maravilhas", "Lewis Carroll", 130);

        Livro livro2 = new Livro("Pai Rico, Pai Pobre");

        livro1.exibirInfo();
        livro2.exibirInfo();
    }
}