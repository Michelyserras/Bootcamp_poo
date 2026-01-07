package org.example;

import org.example.model.Bootcamp;
import org.example.model.Curso;
import org.example.model.Dev;
import org.example.model.Mentoria;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso("Java", "Aprenda mais sobre java", 4);
        Curso curso2 = new Curso("Springboot", "descubra mais sobre springboot", 5);
        Curso curso3 = new Curso("Banco de dados", "Aprenda a trabalhar com Bancos de dados Relacionais", 6);


        Mentoria mentoria1 = new Mentoria("Introdução a POO", "Mentoria sobre Programação Orientada a Objeto", java.time.LocalDate.now());

        Bootcamp bootcamp = new Bootcamp("Bootcamp Java Developer", "Descrição Bootcamp Java Developer");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(curso3);
        bootcamp.getConteudos().add(mentoria1);

        Dev devMichely = new Dev("Michely");
        devMichely.inscreverNoBootcamp(bootcamp);
        System.out.println(devMichely.getConteudosInscritos());
        devMichely.avancarConteudo(curso1);
        devMichely.avancarConteudo(mentoria1);
        System.out.println(devMichely.getConteudosInscritos());
        System.out.println(devMichely.getConteudosConcluidos());
        System.out.println("XP: " + devMichely.calcularTotalXp());

        System.out.println("-----------------------");

        Dev devJoao = new Dev("João");
        devJoao.inscreverNoBootcamp(bootcamp);
        System.out.println(devJoao.getConteudosInscritos());
        devJoao.avancarConteudo(curso1);
        devJoao.avancarConteudo(curso2);
        devJoao.avancarConteudo(curso3);
        System.out.println(devJoao.getConteudosInscritos());
        System.out.println(devJoao.getConteudosConcluidos());
        System.out.println("XP: " + devJoao.calcularTotalXp());


    }
}