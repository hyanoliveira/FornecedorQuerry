package com.hyan.prjCadFornecedor.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entiites.Produtos;
import com.hyan.prjCadFornecedor.entities.Fornecedor;
import com.hyan.prjCadFornecedor.repository.FornecedorRepository;

@Service
public class FornecedorService {

	private final FornecedorRepository fornecedorRepository;

	@Autowired
	public FornecedorService(FornecedorRepository fornecedorRepository) {
		this.fornecedorRepository = fornecedorRepository;
	}

	// função para salvar os produtos no banco
	public Fornecedor salvarFornecedor(Fornecedor fornecedor) {
		return fornecedorRepository.save(fornecedor);
	}

	// buscar produto pelo id
	public Fornecedor getFornecedorById(Long id) {
		return fornecedorRepository.findById(id).orElse(null);
	}

	// buscar todos os produtos
	public List<Fornecedor> getAllFornecedor() {
		return fornecedorRepository.findAll();

	}

	// excluir os produtos na tabela
	public void deletarFornecedor(Long id) {
		fornecedorRepository.deleteById(id);
	}

	public Fornecedor updateFornecedor(Long id, Fornecedor fornecedorAtualizado) {
		// produto a ser atualizado pelo id
		Optional<Fornecedor> fornecedorOptional = fornecedorRepository.findById(id);
		if(fornecedorOptional.isPresent()) {
			//atualizo
			Fornecedor fornecedor = fornecedorOptional.get();
			fornecedor.setRazaoSocial(fornecedorAtualizado.getRazaoSocial());
			fornecedor.setNomeFantasia(fornecedorAtualizado.getNomeFantasia());
			fornecedor.setCnpj(fornecedorAtualizado.getCnpj());
			fornecedor.setEndereco(fornecedorAtualizado.getEndereco());
			fornecedor.setTelefone(fornecedorAtualizado.getTelefone());
			fornecedor.setEmail(fornecedorAtualizado.getEmail());
			fornecedor.setInscricaoEstadual(fornecedorAtualizado.getInscricaoEstadual());
			
			return fornecedorRepository.save(fornecedor);
		}else {
			return null;
		}
	}
	
	
	public List<Fornecedor> buscaPorRazaoSocial(String razaoSocial){
		return fornecedorRepository.findByrazaoSocial(razaoSocial);
	}
	public List<Fornecedor> buscaPorNomeFantasia(String nomeFantasia){
		return fornecedorRepository.findBynomeFantasia(nomeFantasia);
	}
	public List<Fornecedor> buscaPorCnpj(String cnpj){
		return fornecedorRepository.findByCnpj(cnpj);
	}
	public List<Fornecedor> buscaPorEndereco(String endereco){
		return fornecedorRepository.findByEndereco(endereco);
	}
	public List<Fornecedor> buscaPorTelefone(String telefone){
		return fornecedorRepository.findByTelefone(telefone);
	}
	public List<Fornecedor> buscaPorInscricaoEstadual(String inscricaoEstadual){
		return fornecedorRepository.findByInscricaoEstadual(inscricaoEstadual);
	}
}
