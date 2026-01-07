package org.example.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Dev {
    private String nome;
    private List<Conteudo> conteudosInscritos = new ArrayList<>();
    private List<Conteudo> conteudosConcluidos = new ArrayList<>();

    public Dev(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getConteudosInscritos() {
        return listarConteudosInscritos();
    }


    public String getConteudosConcluidos() {
        return listarConteudosConcluidos();
    }



    public void inscreverNoBootcamp(Bootcamp bootcamp) {
        this.conteudosInscritos.addAll(bootcamp.getConteudos());
        bootcamp.getDevsInscritos().add(this);
    }

    public void avancarConteudo(Conteudo conteudo) {
        if (conteudosConcluidos.contains(conteudo)) {
            System.out.println("Conteúdo já foi concluído: " + conteudo.getTitulo());
        } else if (conteudosInscritos.contains(conteudo)) {
            this.conteudosConcluidos.add(conteudo);
            this.conteudosInscritos.remove(conteudo);
        } else {
            System.out.println("Conteúdo não encontrado entre os inscritos: " + conteudo.getTitulo());
        }
    }

    public double calcularTotalXp() {
        return conteudosConcluidos.stream()
                .mapToDouble(Conteudo::calcularXp)
                .sum();
    }

    private String listarConteudosInscritos() {
        StringBuilder sb = new StringBuilder();

        sb.append("Conteúdos Inscritos de ").append(nome).append(":\n");
        for (Conteudo conteudo : conteudosInscritos) {
            sb.append("- ").append(conteudo.getTitulo()).append("\n");
        }
        return sb.toString();
    }

    private String listarConteudosConcluidos() {
        StringBuilder sb = new StringBuilder();

        sb.append("Conteúdos Concluidos de ").append(nome).append(":\n");
        for (Conteudo conteudo : conteudosConcluidos) {
            sb.append("- ").append(conteudo.getTitulo()).append("\n");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Dev dev = (Dev) o;
        return Objects.equals(nome, dev.nome) && Objects.equals(conteudosInscritos, dev.conteudosInscritos) && Objects.equals(conteudosConcluidos, dev.conteudosConcluidos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, conteudosInscritos, conteudosConcluidos);
    }

    @Override
    public String toString() {
        return "Dev: \n" +
                "nome: " + nome + '\n' +
                listarConteudosInscritos() +
                listarConteudosConcluidos();
    }
}
