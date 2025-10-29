import Clases.OperacionesArismeticas;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.import Clases.Operaciones;
public class Main {
    public static void main(String[] args) {

        OperacionesArismeticas oa = new OperacionesArismeticas();

        oa.suma(10, 5);
        oa.resta(20, 7);
        oa.multiplicacion(6, 4);
        oa.division(20f, 4f);
        oa.potencia(2,5);}
}