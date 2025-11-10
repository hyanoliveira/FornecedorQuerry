package com.hyan.prjCadFornecedor.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hyan.prjCadFornecedor.entities.Fornecedor;
import com.hyan.prjCadFornecedor.service.FornecedorService;


@RestController
@RequestMapping("/fornecedor")
public class FornecedorControllers {

	private FornecedorService fornecedorService;

	@Autowired
	public void FornecedorController(FornecedorService fornecedorService) {
		this.fornecedorService = fornecedorService;
	}

	@PostMapping
	public Fornecedor criarProduto(@RequestBody Fornecedor fornecedor) {
		return fornecedorService.salvarFornecedor(fornecedor);
	}

	@GetMapping("/{id}")
	public Fornecedor buscaFornecedorPorId(@PathVariable Long Id) {
		return fornecedorService.getFornecedorById(Id);
	}

	@GetMapping
	public List<Fornecedor> ListarFornecedor() {
		return fornecedorService.getAllFornecedor();
	}

	@DeleteMapping("/{id}")
	public void deleFornecedor(@PathVariable Long id) {
		fornecedorService.deletarFornecedor(id);
	
	}

	public ResponseEntity<Fornecedor> atualizaFornecedor(@PathVariable Long id, @RequestBody Fornecedor fornecedor) {
		Fornecedor atualizado = fornecedorService.updateFornecedor(id, fornecedor);
		if (atualizado != null) {
			return ResponseEntity.ok(atualizado);
		} else {
			return ResponseEntity.notFound().build();
		}

	}
	
	@GetMapping("/razaoSocial/{razaoSocial}")
	public List<Fornecedor> buscaPorRazaoSocial(@PathVariable String razaoSocial){
		return fornecedorService.buscaPorRazaoSocial(razaoSocial);
	}
	@GetMapping("/nomeFantasia/{nomeFantasia}")
	public List<Fornecedor> buscaPorNomeFantasia(@PathVariable String nomeFantasia){
		return fornecedorService.buscaPorNomeFantasia(nomeFantasia);
	}
	@GetMapping("/cnpj/{cnpj}")
	public List<Fornecedor> buscaPorCnpj(@PathVariable String cnpj){
		return fornecedorService.buscaPorCnpj(cnpj);
	}
	@GetMapping("/endereco/{endereco}")
	public List<Fornecedor> buscaPorEndereco(@PathVariable String endereco){
		return fornecedorService.buscaPorEndereco(endereco);
	}
	@GetMapping("/telefone/{telefone}")
	public List<Fornecedor> buscaPorTelefone(@PathVariable String telefone){
		return fornecedorService.buscaPorTelefone(telefone);
	}
	@GetMapping("/inscricaoEstadual/{inscricaoEstadual}")
	public List<Fornecedor> buscaPorInscricaoEstadual(@PathVariable String inscricaoEstadual){
		return fornecedorService.buscaPorInscricaoEstadual(inscricaoEstadual);
	}
	
}