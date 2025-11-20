package rti.system.dev;

import rti.system.dev.domain.Bairro;
import rti.system.dev.domain.Cidade;
import rti.system.dev.domain.Pessoa;
import rti.system.dev.domain.Rua;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Pessoa rafael = new Pessoa();

        rafael.nome = "Rafael";
        rafael.idade = 35;

        Cidade cidade = new Cidade();
        cidade.nome = "São José dos campos - SP";

        ArrayList<Bairro> bairros = new ArrayList<>();
        ArrayList<Rua> ruas = new ArrayList<>();

        Bairro bairro = new Bairro();
        Bairro bairro2 = new Bairro();
        bairro2.nome = "Dom Pedro 1";
        bairro.nome = "Aquarius";
        Rua rua = new Rua();
        rua.nome = "Das pescadas";
        ruas.add(rua);

        bairros.add(bairro);
        bairros.add(bairro2);
        bairro.ruas = ruas;
        cidade.bairros = bairros;

        rafael.cidade = cidade;

        System.out.println("Nome: " + rafael.nome + " mora em: " + rafael.cidade.nome + " no bairro: " + rafael.cidade.bairros.get(0) + " e: " + rafael.cidade.bairros.get(1) + " rua: " + rafael.cidade.bairros.getFirst().ruas.getFirst());
    }
}