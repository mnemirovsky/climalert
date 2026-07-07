package ar.edu.utn.frba.ddsi.climalert.models.entities.alertas;

import lombok.Getter;

import java.util.List;

@Getter
public class AlertaClima implements AlertaGenerica {
    private List<String> destinatarios;
    private String ciudad;
    private Float temperatura;
    private Integer humedad;

    public AlertaClima(List<String> destinatarios, String ciudad, Float temperatura, Integer humedad) {
        this.destinatarios = destinatarios;
        this.ciudad = ciudad;
        this.temperatura = temperatura;
        this.humedad = humedad;
    }
    @Override
    public List<String> escribirDestinatarios() {
        return destinatarios;
    }

    @Override
    public String escribirAsunto() {
        return "⚠️ Alerta meteorológica - Condiciones críticas detectadas en " + this.ciudad;
    }
    @Override
    public String escribirMensaje() {
        return """
            Se ha detectado una condición meteorológica que supera los umbrales configurados para la generación de alertas.

            Detalle de la lectura:

            Ciudad: %s
            Temperatura: %.1f °C
            Humedad: %d%%

            Esta notificación fue generada automáticamente porque la temperatura es superior a 35 °C y la humedad supera el 60%%.

            Si las condiciones persisten, no se enviarán nuevas notificaciones hasta que el estado de alerta finalice y vuelva a producirse una nueva transición a estado de alerta.

            --
            Sistema de Monitoreo Meteorológico
            """.formatted(this.ciudad, this.temperatura, this.humedad);
    }
}
