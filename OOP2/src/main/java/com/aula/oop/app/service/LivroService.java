package com.aula.oop.app.service;

import com.aula.oop.app.dto.LivroRequestDTO;
import com.aula.oop.app.dto.LivroResponseDTO;
import com.aula.oop.app.model.Livro;
import com.aula.oop.app.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public LivroResponseDTO cadastrar(LivroRequestDTO dto) {
        // Regra de negócio: Ano de publicação não pode ser maior que o ano atual
        int anoAtual = Year.now().getValue();
        if (dto.getAnoPublicacao() > anoAtual) {
            throw new RuntimeException("O ano de publicação não pode ser maior que o ano atual (" + anoAtual + ").");
        }

        // Regra de negócio: Código único
        if (repository.findByCodigo(dto.getCodigo()).isPresent()) {
            throw new RuntimeException("Porra esse codigo ja existe, coloca outro ai vei.");
        }

        Livro entidade = convertDTOToEntity(dto);
        Livro salvo = repository.save(entidade);
        return convertEntityToResponseDTO(salvo);
    }

    public List<LivroResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(this::convertEntityToResponseDTO)
                .toList();
    }

    public LivroResponseDTO buscarPorId(Long id) {
        Livro livro = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bota um ID valido ai meu, esse não achei: " + id));
        return convertEntityToResponseDTO(livro);
    }

    public LivroResponseDTO atualizar(Long id, LivroRequestDTO dto) {
        // Regra de negócio: Verifica se o livro existe antes de alterar
        Livro livroExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não é possível atualizar. ID de Livro não encontrado: " + id));

        // Regra de negócio: Ano de publicação não pode ser maior que o ano atual
        int anoAtual = Year.now().getValue();
        if (dto.getAnoPublicacao() > anoAtual) {
            throw new RuntimeException("Veio do futuro? Arruma esse lançamento ai (" + anoAtual + ").");
        }

        // Se mudou o código, checa se o novo já não pertence a outro livro
        if (!livroExistente.getCodigo().equals(dto.getCodigo()) &&
                repository.findByCodigo(dto.getCodigo()).isPresent()) {
            throw new RuntimeException("Esse ja existe desgraça, bota outro codigo.");
        }

        livroExistente.setTitulo(dto.getTitulo());
        livroExistente.setAutor(dto.getAutor());
        livroExistente.setCodigo(dto.getCodigo());
        livroExistente.setAnoPublicacao(dto.getAnoPublicacao());
        livroExistente.setPreco(dto.getPreco());

        Livro atualizado = repository.save(livroExistente);
        return convertEntityToResponseDTO(atualizado);
    }

    public void deletar(Long id) {
        Livro livro = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não é possível remover. ID de Livro não encontrado: " + id));
        repository.delete(livro);
    }

    // Métodos Auxiliares de Conversão
    private Livro convertDTOToEntity(LivroRequestDTO dto) {
        Livro entity = new Livro();
        entity.setTitulo(dto.getTitulo());
        entity.setAutor(dto.getAutor());
        entity.setCodigo(dto.getCodigo());
        entity.setAnoPublicacao(dto.getAnoPublicacao());
        entity.setPreco(dto.getPreco());
        return entity;
    }

    private LivroResponseDTO convertEntityToResponseDTO(Livro entity) {
        LivroResponseDTO dto = new LivroResponseDTO();
        dto.setId(entity.getId());
        dto.setTitulo(entity.getTitulo());
        dto.setAutor(entity.getAutor());
        dto.setCodigo(entity.getCodigo());
        dto.setAnoPublicacao(entity.getAnoPublicacao());
        dto.setPreco(entity.getPreco());
        return dto;
    }
}