package org.example.model;

import java.time.LocalDate;

public class Mentoria extends Conteudo {
    private LocalDate data ;

    public Mentoria(String titulo, String descricao, LocalDate data) {
        super(titulo, descricao);
        this.data = data;
    }

    @Override
    public double calcularXp() {
        return XP + 20d;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }


   @Override
   public String Tostring() {
        return "Mentoria: \t" +
                "\t titulo: " + getTitulo() + '\'' +
                "\t descricao: " + getDescricao() + '\'' +
                "\t data: " + getData();
    }
}
