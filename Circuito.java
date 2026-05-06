import Jpmi.*;
public class Circuito{

    public static void main(String args[]){

        System.out.println("====Tabla de Verdad====");
        System.out.println("|A|B|C|Resultado");
        System.out.println("----------------");

        for(int A = 0 ; A <= 1; A++){
            for(int B = 0; B <= 1; B++){
                for(int C = 0; C <= 1; C++){

                    CanalSimple a= new CanalSimple();
                    CanalSimple b= new CanalSimple();
                    CanalSimple c= new CanalSimple();
                    CanalSimple d1= new CanalSimple();
                    CanalSimple d2= new CanalSimple();
                    CanalSimple e= new CanalSimple();
                    CanalSimple f= new CanalSimple();
                    CanalSimple z= new CanalSimple();

                    Paralelo par = new Paralelo(new Proceso[]{
                        new Alimentador(A,B,C,a,b,c),
                        new And_S2(a,b,d1,d2),
                        new Or(d1,c,f),
                        new Not(d2,e),
                        new And(e,f,z),
                        new Display(z)

                    });
                    par.run();


                }

            }

        }



    }
    
}
