package so.ifsc.Lista.Ex1;

public class ConverterMaiusculo implements Processador<String>{

    @Override
    public String processador(String dado) {
        return dado.toUpperCase();
    }
}
