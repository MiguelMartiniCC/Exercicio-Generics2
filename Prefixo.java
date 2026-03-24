package so.ifsc.Lista.Ex1;

public class Prefixo implements Processador<String>{

    @Override
    public String processador(String dado) {

        return "Cliente: "+ dado;
    }
}
