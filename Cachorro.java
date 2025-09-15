public class Cachorro extends Animal{

    private String raca;

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public Cachorro (String nome, String raca) {
        super(nome);
        this.raca = raca;

    }

    }

