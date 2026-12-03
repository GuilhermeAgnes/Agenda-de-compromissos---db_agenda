package interfaces;

import entidades.Compromisso;
import java.util.List;

public interface ICRUDcompromisso {
    Compromisso inserir(Compromisso cp);
    Compromisso alterar(Compromisso cp);
    void deletar(int id);
    Compromisso consultar(int id);
    List<Compromisso> consultar();
}
