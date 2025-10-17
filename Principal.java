package FormasGeometricas;

/*Criar classes para representar as seguintes formas geométricas: Círculo, Retângulo e Triângulo.
*insiria os atibutos e metodos apropriados para cada forma.*/

public class Principal {
    public static void main(String[] args) {
        Quadrado q1 = new Quadrado(4);
        q1.ImprimirLado();
        q1.CalcularArea();
        q1.CalcularPerimetro();
    }
}
