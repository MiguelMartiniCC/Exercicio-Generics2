package so.ifsc.Lista.Ex1;

import java.util.ArrayList;
import java.util.List;

public class Pipeline <T>{
    private List<Processador<T>> etapa = new ArrayList<>();

    public void adicionarEtapa(Processador<T> etapa){
        this.etapa.add(etapa);
    }

    public T executarEtapas(T entrada){
        T resultado = entrada;

        for(Processador<T> etapa: this.etapa){
            resultado = etapa.processador(resultado);
        }
        return resultado;
    }
}
