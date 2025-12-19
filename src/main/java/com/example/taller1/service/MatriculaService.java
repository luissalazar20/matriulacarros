package com.example.taller1.service;

import com.example.taller1.entity.Matricula;
import com.example.taller1.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MatriculaService {

    @Autowired
    private MatriculaRepository matriculaRepository;

    public List<Matricula> mostrarMatriculas() {
        return matriculaRepository.findAll();
    }

    public Optional<Matricula> buscarMatriculaById(Long id) {
        return matriculaRepository.findById(id);
    }

    public List<Matricula> buscarMatriculaPorMarca(String marca) {
        return (marca == null || marca.isEmpty()) ?
                matriculaRepository.findAll() :
                matriculaRepository.findByMarcaContainingIgnoreCase(marca);
    }

    public void guardarMatricula(Matricula matricula) {
        matriculaRepository.save(matricula);
    }

    public void eliminarMatricula(Long id) {
        matriculaRepository.deleteById(id);
    }
}