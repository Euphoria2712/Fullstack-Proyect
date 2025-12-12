package com.example.microservice_contacto.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.microservice_contacto.model.EstadoContacto;
import com.example.microservice_contacto.model.contacto;
import com.example.microservice_contacto.repository.contactoRepository;

@Service
public class contactoService {

    @Autowired
    private contactoRepository contactoRepository;

    public List<contacto> obtenerTodosLosContactos() {
        return contactoRepository.findAll();
    }

    public contacto obtenerContactoPorId(Long id) {
        return contactoRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Contaco no encontrado con ID: "+ id));
    }

    public contacto crearContacto(contacto nuevoContacto){
        if(nuevoContacto.getNombre() == null || nuevoContacto.getNombre().trim().isEmpty()){
            throw new RuntimeException("El nombre no puede estar vacío");
        }
        if(nuevoContacto.getEmail() == null || nuevoContacto.getEmail().trim().isEmpty()){
            throw new RuntimeException("El email no puede estar vacío");
        }
        if(nuevoContacto.getMensaje() == null || nuevoContacto.getMensaje().trim().isEmpty()){
            throw new RuntimeException("El mensaje es obligatorio");
        }

        nuevoContacto.setEstado(EstadoContacto.EN_PROCESO);
        nuevoContacto.setFechaEnvio(LocalDateTime.now());
        nuevoContacto.setLeido(false);

        return contactoRepository.save(nuevoContacto);
    }

    public contacto actualizarContacto(Long id, contacto contactoActualizado){
        contacto contactoExistente = obtenerContactoPorId(id);

        contactoExistente.setEstado(contactoActualizado.getEstado());
        contactoExistente.setRespuesta(contactoActualizado.getRespuesta());
        contactoExistente.setFechaSolucion(LocalDateTime.now());
        contactoExistente.setLeido(contactoActualizado.isLeido());

        return contactoRepository.save(contactoExistente);
    }

    public void eliminarContacto(Long id){
        contacto contactoExistente = obtenerContactoPorId(id);
        contactoRepository.delete(contactoExistente);
    }

    public contacto marcarComoLeido(Long id){
        contacto contactoExistente = obtenerContactoPorId(id);
        contactoExistente.setLeido(true);
        return contactoRepository.save(contactoExistente);
    }

    public contacto marcarComoNoLeido(Long id){
        contacto contactoExistente = obtenerContactoPorId(id);
        contactoExistente.setLeido(false);
        return contactoRepository.save(contactoExistente);
    }  

    public contacto marcarComoSolucionado(Long id, String respuesta){
        contacto contactoExistente = obtenerContactoPorId(id);
        contactoExistente.setEstado(EstadoContacto.SOLUCIONADO);
        contactoExistente.setRespuesta(respuesta);
        contactoExistente.setFechaSolucion(LocalDateTime.now());
        contactoExistente.setLeido(true);
        return contactoRepository.save(contactoExistente);
    }

    public contacto marcarComoEnProceso(Long id){
        contacto contactoExistente = obtenerContactoPorId(id);
        contactoExistente.setEstado(EstadoContacto.EN_PROCESO);
        return contactoRepository.save(contactoExistente);
    }

    public List<contacto> obtenerContactosPorEstado(EstadoContacto estado){
        return contactoRepository.findByEstado(estado);
    }

    public List<contacto> obtenerContactoEnProceso(){
        return contactoRepository.findByEstadoOrderByFechaEnvioDesc(EstadoContacto.EN_PROCESO);
    }

    public List<contacto> obtenerContactoSolucionados(){
        return contactoRepository.findByEstadoOrderByFechaEnvioDesc(EstadoContacto.SOLUCIONADO);
    }

    public List<contacto> obtenerContactoPorEmail(String email){
        return contactoRepository.findByEmail(email);
    }

    public List<contacto> obtenerContactosNoLeidos(){
        return contactoRepository.findByLeidoFalse();
    }

    public List<contacto> obtenerContactosLeidos(){
        return contactoRepository.findByLeidoTrue();
    }

    public contacto responderContacto(Long id, String respuesta){
        contacto contactoExistente = obtenerContactoPorId(id);
        contactoExistente.setRespuesta(respuesta);
        contactoExistente.setEstado(EstadoContacto.SOLUCIONADO);
        contactoExistente.setFechaSolucion(LocalDateTime.now());
        contactoExistente.setLeido(true);
        return contactoRepository.save(contactoExistente);
    }
    
}
