import Jpmi.*;

public class And_S2 implements Proceso{
    CanalSimple In1;
    CanalSimple In2;
    CanalSimple out1;
    CanalSimple out2;
    Integer valor1;
    Integer valor2;
    Integer valor3;

    public And_S2(CanalSimple In1, CanalSimple In2, CanalSimple out1, CanalSimple out2){
        this.In1 = In1;
        this.In2 = In2;
        this.out1 = out1;
        this.out2 = out2;
        valor1=valor2=valor3=null;

    }

    @Override
    public void run(){
        Lee l1= new Lee(In1);
        Lee l2= new Lee(In2);

        Paralelo par = new Paralelo(new Proceso[]{l1,l2});
        par.run();


        valor1=(Integer)l1.getValor();
        valor2=(Integer)l2.getValor();

        if((valor1 == 1) && (valor2==1))
            valor3=1;
        else valor3=0;

        out1.send(valor3);
        out2.send(valor3);
    }
    
}
