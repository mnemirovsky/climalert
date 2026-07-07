package ar.edu.utn.frba.ddsi.climalert.models.entities.alertas;

import java.util.List;

public interface AlertaGenerica {
    public List<String> escribirDestinatarios();
    public String escribirAsunto();
    public String escribirMensaje();
}
