package com.hyan.prjCadFornecedor.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hyan.prjCadFornecedor.entities.Fornecedor;
import com.hyan.prjCadFornecedor.entities.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {

	List<Fornecedor> findByrazaoSocial(String razaoSocial);
	List<Fornecedor> findBynomeFantasia(String nomeFantasia);
	List<Fornecedor> findByCnpj(String cnpj);
	List<Fornecedor> findByEndereco(String endereco);
	List<Fornecedor> findByTelefone(String telefone);
	List<Fornecedor> findByInscricaoEstadual(String inscricaoEstadual);
}
