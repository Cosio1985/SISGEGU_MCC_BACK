package com.mcc_tectijuana.sisgedu.sisgedu_backend.service;

import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.DeportistaApoyo;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.entity.Resultados;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.event.IncentivoOtorgadoEvent;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.DeportistaApoyoRepository;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.repository.ResultadosRepository;
import com.mcc_tectijuana.sisgedu.sisgedu_backend.strategy.IncentivoStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher; // <--- 1. IMPORT NECESARIO
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class DeportistaApoyoService {

    @Autowired
    private DeportistaApoyoRepository deportistaApoyoRepository;

    @Autowired
    private ResultadosRepository resultadosRepository;

    @Autowired
    private Map<String, IncentivoStrategy> estrategias;

    // 2. INYECCIÓN DEL PUBLICADOR DE EVENTOS
    @Autowired
    private ApplicationEventPublisher eventPublisher; // <--- CORRECCIÓN: Faltaba declarar esto

    public List<DeportistaApoyo> findAll() { return deportistaApoyoRepository.findAll(); }
    public Optional<DeportistaApoyo> findById(Integer id) { return deportistaApoyoRepository.findById(id); }
    public DeportistaApoyo save(DeportistaApoyo da) { return deportistaApoyoRepository.save(da); }
    public void deleteById(Integer id) { deportistaApoyoRepository.deleteById(id); }

    public DeportistaApoyo otorgarIncentivoAutomatico(Integer resultadoId) {

        // 1. Buscamos el resultado
        Resultados resultado = resultadosRepository.findById(resultadoId)
                .orElseThrow(() -> new RuntimeException("Resultado no encontrado"));

        // 2. Seleccionamos la Estrategia
        IncentivoStrategy estrategia = null;

        switch (resultado.getPosicion()) {
            case 1: estrategia = estrategias.get("Oro"); break;
            case 2: estrategia = estrategias.get("Plata"); break;
            case 3: estrategia = estrategias.get("Bronce"); break;
            default: throw new RuntimeException("Esta posición no amerita incentivo automático.");
        }

        // 3. Calculamos monto
        BigDecimal montoCalculado = estrategia.calcularMonto();

        // 4. Preparamos el objeto a guardar
        DeportistaApoyo apoyo = new DeportistaApoyo();
        apoyo.setMonto(montoCalculado.intValue());
        apoyo.setFechaOtorgamiento(new Date());

        // 5. GUARDAMOS PRIMERO (Para asegurar que se registró en BD antes de enviar correo)
        DeportistaApoyo apoyoGuardado = deportistaApoyoRepository.save(apoyo); // <--- CORRECCIÓN

        // 6. PREPARAMOS LOS DATOS PARA EL CORREO (Faltaba esto)
        String emailDelAtleta = "correo_fallback@ejemplo.com"; // Valor por defecto

        // Intentamos obtener el email real del deportista si existe la relación
        if (resultado.getDeportista() != null && resultado.getDeportista().getEmail() != null) {
            emailDelAtleta = resultado.getDeportista().getEmail();
        }

        String mensaje = "Hola, se te ha otorgado un incentivo de $" + apoyoGuardado.getMonto() +
                " por tu resultado en la competencia: " +
                (resultado.getCompetencia() != null ? resultado.getCompetencia().getDescripcion() : "Competencia");

        // 7. PUBLICAMOS EL EVENTO (Ahora sí existen las variables)
        eventPublisher.publishEvent(new IncentivoOtorgadoEvent(this, mensaje, emailDelAtleta));

        return apoyoGuardado;
    }
}