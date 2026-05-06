import Jpmi.*;
public class Display implements Proceso{

    CanalSimple in;
    Integer  valor;

    public Display(CanalSimple in){
        this.in=in;
        valor=null;
    }

    public void run(){
        valor= (Integer)in.receive();

        if(valor == 1)
            System.out.println(" 1");
        else System.out.println(" 0");

    }
    
}
