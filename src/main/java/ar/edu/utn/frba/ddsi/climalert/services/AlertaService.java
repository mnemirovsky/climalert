package ar.edu.utn.frba.ddsi.climalert.services;

import ar.edu.utn.frba.ddsi.climalert.models.entities.LecturaClima;
import ar.edu.utn.frba.ddsi.climalert.services.adapters.WeatherAdapter;
import ar.edu.utn.frba.ddsi.climalert.models.repositories.LecturasRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class AlertaService {
    private final RestTemplate restTemplate;
    private final EmailService emailService;
    private final LecturasRepository lecturasRepository;
    private final WeatherAdapter weatherAdapter;
    private boolean alertaActiva = false;

    public AlertaService(RestTemplate restTemplate, EmailService emailService, LecturasRepository lecturasRepository, WeatherAdapter weatherAdapter) {
        this.restTemplate = restTemplate;
        this.emailService = emailService;
        this.lecturasRepository = lecturasRepository;
        this.weatherAdapter = weatherAdapter;
    }

    @Scheduled(cron =  "0 */5 * * * *")
    public void chequearClima() {
        LecturaClima lectura = weatherAdapter.obtenerLectura("Buenos Aires");
        lecturasRepository.save(lectura);
    }

    @Scheduled(cron = "0 */1 * * * *")
    public void procesarAlerta() {

        Optional<LecturaClima> lecturaOpt = lecturasRepository.getLastLectura();

        if (lecturaOpt.isEmpty()) {
            return;
        }

        LecturaClima lectura = lecturaOpt.get();

        boolean enAlerta =
                lectura.temp_c() > 35 &&
                        lectura.humidity() > 60;

        if (enAlerta && !alertaActiva) {

            emailService.enviarAlerta(
                    List.of("admin@clima.com", "emergencias@clima.com", "meteorologia@clima.com"),
                    lectura.location(),
                    lectura.temp_c(),
                    lectura.humidity()
            );

            alertaActiva = true;
        }

        if (!enAlerta && alertaActiva) {
            alertaActiva = false;
        }
    }
    }
