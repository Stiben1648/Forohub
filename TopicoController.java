package com.example.forum.controller;

import com.example.forum.model.Topico;
import com.example.forum.repository.TopicoRepository;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

private final TopicoRepository repository;

public TopicoController(TopicoRepository repository){
this.repository=repository;
}

@PostMapping
public Topico crear(@RequestBody Topico topico){

topico.setFechaCreacion(LocalDateTime.now());

return repository.save(topico);
}

@GetMapping
public List<Topico> listar(){
return repository.findAll();
}

@GetMapping("/{id}")
public Topico detalle(@PathVariable Long id){
return repository.findById(id).orElse(null);
}

@PutMapping("/{id}")
public Topico actualizar(@PathVariable Long id,@RequestBody Topico datos){

Topico topico=repository.findById(id).orElseThrow();

topico.setTitulo(datos.getTitulo());
topico.setMensaje(datos.getMensaje());
topico.setStatus(datos.getStatus());

return repository.save(topico);
}

@DeleteMapping("/{id}")
public void eliminar(@PathVariable Long id){
repository.deleteById(id);
}

}