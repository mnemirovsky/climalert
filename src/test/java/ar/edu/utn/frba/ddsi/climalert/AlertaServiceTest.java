package ar.edu.utn.frba.ddsi.climalert;

import ar.edu.utn.frba.ddsi.climalert.models.entities.LecturaClima;
import ar.edu.utn.frba.ddsi.climalert.services.adapters.WeatherAdapter;
import ar.edu.utn.frba.ddsi.climalert.models.repositories.LecturasRepository;
import ar.edu.utn.frba.ddsi.climalert.services.AlertaService;
import ar.edu.utn.frba.ddsi.climalert.services.EmailService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlertaServiceTest {

    @Mock
    private WeatherAdapter weatherAdapter;

    @Mock
    private EmailService emailService;

    @Mock
    private LecturasRepository lecturasRepository;

    @InjectMocks
    private AlertaService alertaService;


    @Test
    void deberiaGuardarUnaLectura() {

        LecturaClima lectura = new LecturaClima(
                36F,
                70,
                "Buenos Aires",
                LocalDateTime.now()
        );

        when(weatherAdapter.obtenerLectura("Buenos Aires"))
                .thenReturn(lectura);

        alertaService.chequearClima();

        verify(lecturasRepository).save(lectura);
    }

    @Test
    void noHaceNadaSiNoHayLecturas() {

        when(lecturasRepository.getLastLectura())
                .thenReturn(Optional.empty());

        alertaService.procesarAlerta();

        verify(emailService, never()).enviarAlerta(
                anyList(),
                anyString(),
                anyFloat(),
                anyInt());

        verifyNoMoreInteractions(emailService);
    }

    @Test
    void enviaMailCuandoComienzaUnaAlerta() {

        LecturaClima lectura = new LecturaClima(
                36F,
                70,
                "Buenos Aires",
                LocalDateTime.now()
        );

        when(lecturasRepository.getLastLectura())
                .thenReturn(Optional.of(lectura));

        alertaService.procesarAlerta();

        verify(emailService).enviarAlerta(
                List.of("pruebaclimalertmatias@gmail.com"),
                "Buenos Aires",
                36F,
                70
        );
    }

    @Test
    void noEnviaDosVecesLaMismaAlerta() {

        LecturaClima lectura = new LecturaClima(
                36F,
                70,
                "Buenos Aires",
                LocalDateTime.now()
        );

        when(lecturasRepository.getLastLectura())
                .thenReturn(Optional.of(lectura));

        alertaService.procesarAlerta();

        alertaService.procesarAlerta();

        verify(emailService, times(1))
                .enviarAlerta(
                        anyList(),
                        anyString(),
                        anyFloat(),
                        anyInt());
    }

    @Test
    void desactivaLaAlertaCuandoLaTemperaturaBaja() {

        LecturaClima alerta = new LecturaClima(
                36F,
                70,
                "Buenos Aires",
                LocalDateTime.now()
        );

        LecturaClima normal = new LecturaClima(
                20F,
                40,
                "Buenos Aires",
                LocalDateTime.now()
        );

        when(lecturasRepository.getLastLectura())
                .thenReturn(Optional.of(alerta));

        alertaService.procesarAlerta();

        when(lecturasRepository.getLastLectura())
                .thenReturn(Optional.of(normal));

        alertaService.procesarAlerta();

        verify(emailService, times(1))
                .enviarAlerta(
                        anyList(),
                        anyString(),
                        anyFloat(),
                        anyInt());
    }

    @Test
    void enviaOtraAlertaCuandoElEstadoVuelveACambiar() {

        LecturaClima alerta1 = new LecturaClima(
                36F,
                70,
                "Buenos Aires",
                LocalDateTime.now()
        );

        LecturaClima normal = new LecturaClima(
                20F,
                40,
                "Buenos Aires",
                LocalDateTime.now().plusMinutes(5)
        );

        LecturaClima alerta2 = new LecturaClima(
                38F,
                80,
                "Buenos Aires",
                LocalDateTime.now().plusMinutes(10)
        );

        when(lecturasRepository.getLastLectura())
                .thenReturn(Optional.of(alerta1));

        alertaService.procesarAlerta();

        when(lecturasRepository.getLastLectura())
                .thenReturn(Optional.of(normal));

        alertaService.procesarAlerta();

        when(lecturasRepository.getLastLectura())
                .thenReturn(Optional.of(alerta2));

        alertaService.procesarAlerta();

        verify(emailService, times(2))
                .enviarAlerta(
                        anyList(),
                        anyString(),
                        anyFloat(),
                        anyInt());
    }
}