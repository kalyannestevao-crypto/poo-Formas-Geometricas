package FormasGeometricas;

//Toda classe terá atributos e métodos 
//Atributos são as caracteristicas (varlávois) 
//metodos sáo as agões (funções) 
//lassificamos esses métodos de acordo com 
//as suas caracteristicas: 
//Método Construtor: Quando for instanciado um novo objeto, ele sera 'construido' conforml 
//definido no método construtor (imagine esse método como a 'fábrico' da sua classe) 
//Métodos get e set: 
//get (pegar) -> utilizado para ver qual o valor atual do atributo. 
//set (colocar) -> insere/altera o valor do atributo
//Métodos 'próprlos'; Métodos que crlamos para dor mais acões para nossa classe.

public class Quadrado {

    // Atributos

    double lado;
    double area;
    double perimetro;

    // Método Construtor
    Quadrado(double lado) {
        this.lado = lado;
        this.area = lado * lado;
        this.perimetro = 4 * lado;
        // 'this.lado' não será esquecido
        //
    }

    // Métodos próprios

    void ImprimirLado() {
        System.out.println("O lado do quadrado é: " + lado);
        System.out.println("Área do quadrado é: " + area);
        System.out.println("Perímetro do quadrado é: " + perimetro);
    }

    void CalcularArea() {
        area = lado * lado;
    }

    void CalcularPerimetro() {
        perimetro = 4 * lado;
    }

}
