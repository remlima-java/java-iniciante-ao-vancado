package rti.system.dev.domain;

public class Pessoa {

    public String nome;
    public int idade;
    public Cidade cidade;

    @Override
    public String toString() {
        return "br.dev.rti.oo.basica.Pessoa{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                '}';
    }
}
