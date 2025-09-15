import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Arraylist de String
        ArrayList<String> listaDeNomes = new ArrayList<>();

        listaDeNomes.add("Rodrigo");
        listaDeNomes.add("Maria");
        listaDeNomes.add("Nathalia");
        listaDeNomes.add("Eduarda");

        //imprimir cada elemento?
        for (String nome : listaDeNomes) {
            System.out.println(nome);

            Cachorro cachorro = new Cachorro("Montanha", "Pinscher");
            System.out.println("Nome: " + cachorro.getNome() + " - " + "Raça: " + "- " + cachorro.getRaca());
            Animal animal = (Animal) cachorro;


        }
    }
}


    //System.out.println("Nome: " + meuCachorro.getNome() + " - " + "Raça: " + "- " + meuCachorro.getRaca());
            //Animal animal = (Animal) meuCachorro;


