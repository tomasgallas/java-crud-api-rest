package com.apirest.tomas.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.apirest.tomas.Repositories.BusquedaRepository;
import com.apirest.tomas.Entities.Busqueda;


@RestController
@RequestMapping("/busquedas")
public class BusquedaController {
    @Autowired      //decorado p inyectar una instancia de nuestro repositorio
    private BusquedaRepository busquedaRepository;

    @GetMapping     //get all
    public List<Busqueda> getAllBusquedas(){
        return busquedaRepository.findAll();
    }

    @GetMapping ("/{id}")   //get by id
    public Busqueda getBusquedaById(@PathVariable Long id){
        return busquedaRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("No se encontro la busqueda con el ID: "+id));
    }

    @PostMapping
    public Busqueda createBusqueda(@RequestBody Busqueda busqueda){
        return busquedaRepository.save(busqueda);
    }

    @PutMapping ("/{id}")
    public Busqueda updateBusqueda (@PathVariable Long id, @RequestBody Busqueda detallesbusqueda){
        Busqueda busqueda= busquedaRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("No se encontro la busqueda con el ID: "+id));
        busqueda.setTitulo(detallesbusqueda.getTitulo());
        busqueda.setDiagnostico(detallesbusqueda.getDiagnostico());
        busqueda.setRequisitos(detallesbusqueda.getRequisitos());
        busqueda.setTurno(detallesbusqueda.getTurno());
        busqueda.setColegio(detallesbusqueda.getColegio());
        busqueda.setPago(detallesbusqueda.getPago());

        return busquedaRepository.save(busqueda);
    }

    @DeleteMapping ("/{id}")
    public String deleteBusqueda(@PathVariable Long id){
        Busqueda busqueda= busquedaRepository.findById(id)
        .orElseThrow(()-> new RuntimeException("No se encontro la busqueda con el ID: "+id));
        busquedaRepository.delete(busqueda);
        return "El producto con el ID: " + id + " fue eliminado correctamente";
     }
}
