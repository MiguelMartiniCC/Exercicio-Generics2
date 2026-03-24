package so.ifsc.Lista.Ex1;

public class RemoverEspacos implements Processador<String>{

    @Override
    public String processador(String dado) {
        return dado.trim();
    }
}