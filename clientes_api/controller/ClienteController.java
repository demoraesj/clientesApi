package com.exercicios.clientes_api.controller;

import com.exercicios.clientes_api.model.Cliente;
import com.exercicios.clientes_api.repository.ClienteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {
    private ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @PostMapping //cadastro ex07
    public Cliente salvar(@RequestBody Cliente cliente) {
        clienteRepository.save(cliente);
        return cliente;
    }

    @GetMapping //get geral ex08
    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    @GetMapping("{id}") //get por id ex09
    public Cliente buscarPorId(@PathVariable Long id) {
        return clienteRepository.findById(id).get();
    }

    @DeleteMapping("{id}") //delete ex10
    public String remove(@PathVariable Long id) {
        if (clienteRepository.existsById(id)) {
            clienteRepository.deleteById(id);
            return "Cliente excluido com sucesse!";
        }
        return "Id inexistente";
    }

    @GetMapping("/pornome") //ex11
    public List<Cliente> porNome(@RequestParam String nome, String email) {
        return clienteRepository.findByNome(nome);
    }

    @GetMapping("/poremail") //ex11
    public List<Cliente> porEmail(@RequestParam String email) {
        return clienteRepository.findByEmail(email);
    }

}
