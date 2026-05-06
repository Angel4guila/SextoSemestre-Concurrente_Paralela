import Jpmi.*;
public class Alimentador implements Proceso{
    CanalSimple canalOutA; //BIT A
    CanalSimple canalOutB; //BIT B
    CanalSimple canalOutC; //BIT C
    Integer valorA;
    Integer valorB;
    Integer valorC;

    public Alimentador(Integer valorA,Integer valorB, Integer valorC,CanalSimple canalOutA, CanalSimple canalOutB, CanalSimple canalOutC){
        this.canalOutA= canalOutA;
        this.canalOutB= canalOutB;
        this.canalOutC= canalOutC;
        this.valorA=valorA;
        this.valorB=valorB;
        this.valorC=valorC;
    }

    public void run(){

        if(valorA==0) System.out.print(" 0");
        else System.out.print(" 1");

        if(valorB==0) System.out.print(" 0");
        else System.out.print(" 1");

        if(valorC==0) System.out.print(" 0");
        else System.out.print(" 1");

        Paralelo par= new Paralelo(new Proceso[]{
            new Escribe(valorA,canalOutA),
            new Escribe(valorB,canalOutB),
            new Escribe(valorC,canalOutC),

        });

        par.run();
    }
    
}
