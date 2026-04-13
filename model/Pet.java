package model;

// Rafael Pariz, Enxo Yuji, Mateus Vitalino

public class Pet {

    // 1. Atributos
    private String nome;
    private String especie;
    private int idade;
    private double peso;
    private boolean vacinado;

    // 2. Construtor com valores padrão (Default)
    public Pet() {
        this.nome = "Sem nome";
        this.especie = "Desconhecida";
        this.idade = 0;
        this.peso = 0.0;
        this.vacinado = false;
    }

    // 3. Construtor parametrizado
    public Pet(String nome, String especie, int idade, double peso, boolean vacinado) {
        this.nome = nome;
        this.especie = especie;
        this.idade = idade;
        this.peso = peso;
        this.vacinado = vacinado;
    }

    // 4. Métodos específicos (além de getters e setters)

    /**
     * Método para registrar a vacinação do pet.
     */
    public void aplicarVacina() {
        if (this.vacinado) {
            this.vacinado = true;
            System.out.println("Vacina aplicada com sucesso em " + this.nome + "!");
        } else {
            System.out.println("O pet " + this.nome + " já está vacinado.");
        }
    }

    public double calcularDosagemMedicamento() {
        double dosagemPadrao = 2.0; 
        return this.peso * dosagemPadrao;
    }

    // Getters e Setters
    public String getNome() {
         return nome;
          }
    public void setNome(String nome) {
         this.nome = nome; }

    public String getEspecie() {
         return especie; 
         }
    public void setEspecie(String especie) {
         this.especie = especie; 
         }

    public int getIdade() {
         return idade; 
         }
    public void setIdade(int idade) {
         this.idade = idade; 
         }

    public double getPeso() {
         return peso; 
         }
    public void setPeso(double peso) {
         this.peso = peso; 
         }

    public boolean isVacinado() {
         return vacinado; 
         }
    public void setVacinado(boolean vacinado) {
         this.vacinado = vacinado; 
         }

    // 5. Método toString sobrescrito para exibição dos dados
    @Override
    public String toString() {
        return String.format(
            "--- Ficha do Pet ---\n" +
            "Nome: %s\n" +
            "Espécie: %s\n" +
            "Idade: %d ano(s)\n" +
            "Peso: %.2f kg\n" +
            "Vacinado: %s\n" +
            "--------------------",
            nome, especie, idade, peso, (vacinado ? "Sim" : "Não")
        );
}