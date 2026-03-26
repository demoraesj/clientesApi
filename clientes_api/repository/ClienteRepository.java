package com.exercicios.clientes_api.repository;

import com.exercicios.clientes_api.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    public List<Cliente> findByEmail(String email);
    public List<Cliente> findByNome(String nome);
    public List<Cliente> findByNomeStartingWith(String nome); //parcial por nome
}
