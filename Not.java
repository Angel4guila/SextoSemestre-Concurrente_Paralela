import Jpmi.*;

public class Not implements Proceso{
    CanalSimple in,out;
    Integer valor;

    public Not(CanalSimple in, CanalSimple out){
        this.in = in;
        this.out = out;
        valor = null;
    }
    
    @Override
    public void run(){
        valor =(Integer)in.receive();

        if(valor == 1)
            valor = 0;
        else valor = 1;

        out.send(valor);
    }
}