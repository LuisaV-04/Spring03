package com.projetojpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetojpa.entity.Cliente;
import com.projetojpa.repository.ClienteRepository;

@Service
public class ClienteService {
	private final ClienteRepository ClienteRepository;

	@Autowired
	public ClienteService(ClienteRepository clienteRepository) {
		this.ClienteRepository = clienteRepository;
	}

	public Cliente saveCliente(Cliente cliente) {
		return ClienteRepository.save(cliente);
	}

	public Cliente getClienteById(Long id) {
		return ClienteRepository.findById(id).orElse(null);
	}

	public List<Cliente> getAllCliente() {
		return ClienteRepository.findAll();
	}

	public void deleteCliente(Long id) {
		ClienteRepository.deleteById(id);
	}
}
