package so.ifsc.Lista.Ex1;

public class Main {
    public static void main(String[] args) {
        Pipeline<String> pipeline = new Pipeline<>();
        pipeline.adicionarEtapa(new ConverterMaiusculo());
        pipeline.adicionarEtapa(new RemoverEspacos());
        pipeline.adicionarEtapa(new Prefixo());

        String entrada = "   Miguel   ";

        String resultado = pipeline.executarEtapas(entrada);
        System.out.println(resultado);
    }
}
