package org.example.model;

public class Curso extends Conteudo{
    private int cargaHoraria;

    public Curso(String titulo, String descricao, int cargaHoraria) {
        super(titulo, descricao);
        this.cargaHoraria = cargaHoraria;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public double calcularXp() {
        return XP * cargaHoraria;
    }

    @Override
    public String Tostring() {
        return "Curso: \t" +
                "\t titulo: " + getTitulo() + '\'' +
                "\t descricao: " + getDescricao() + '\'' +
                "\t cargaHoraria: " + getDescricao();
    }


}
