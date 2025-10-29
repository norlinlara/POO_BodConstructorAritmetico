package Clases;

public class OperacionesArismeticas {
    int suma;
    int resta;
    int multiplicacion;
    float division;
    double potencia;
    public void Operacioes(int s,int r,int m,float d,double p){
        suma=s;
        resta=r;
        multiplicacion=m;
        division=d;
        potencia=p;
    }

    public void suma(int a,int b){
        suma=a+b;
        System.out.println("Suma: "+suma);
    }
    public void resta(int a,int b){
        resta=a-b;
        System.out.println("Resta: "+resta);
    }
    public void multiplicacion(int a,int b){
        multiplicacion=a*b;
        System.out.println("Multiplicacion: "+multiplicacion);
    }
    public void division(float a,float b){
        division=a/b;
        System.out.println("Division: "+division);
    }
    public void potencia(double a,double b){
        double resultado= Math.pow(a,b);
        System.out.println("Potencia: "+potencia);}
}
