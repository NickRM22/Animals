public class Animal {
    protected String nome;
    protected int idade;
    protected Habitat habitat;

    public Animal(String nome, int idade, String tipo, double area) {
        this.nome = nome;
        this.idade = idade;
        this.habitat = new Habitat(tipo,area);
    }
    public void emitirSom(){
        System.out.println("Som");
}
    public String getInfo(){
        return "Animal: " + nome + "\nIdade: " + idade + "\nHabitat: " + habitat.getDescricao();
    }
}
