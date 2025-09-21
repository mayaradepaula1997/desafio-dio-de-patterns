package com.estudo.desafio.dio_design_patterns.service;


import com.estudo.desafio.dio_design_patterns.model.Cliente;
import com.estudo.desafio.dio_design_patterns.model.Endereco;
import com.estudo.desafio.dio_design_patterns.repository.ClienteRepository;
import com.estudo.desafio.dio_design_patterns.repository.EnderecoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClienteServiceImpl implements  ClienteService{

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private ViaCepService viaCepService;

    @Override
    public Iterable<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        Optional<Cliente> clienteOptional = clienteRepository.findById(id);
        return clienteOptional.get();
    }

    @Override
    public void inserir(Cliente cliente) {

        String cep = cliente.getEndereco().getCep(); //verificar se o endereço do cliente já existe pelo cep

        Endereco endereco = enderecoRepository.findById(cep).orElseGet(()-> {  //caso não exista, integrar com o ViaCEP e persistir o retorno
            Endereco novoEndereco = viaCepService.consultarCep(cep);
            enderecoRepository.save(novoEndereco);
            return novoEndereco;
        });
        cliente.setEndereco(endereco);  //inserir cliente, vinculando o endereço (novo ou existente)

        clienteRepository.save(cliente);


    }

    @Override
    public void atualizar(Long id, Cliente cliente) {

        Optional<Cliente> clienteBd = clienteRepository.findById(id);

        if (clienteBd.isPresent()){

            String cep = cliente.getEndereco().getCep(); //verificar se o endereço do cliente já existe pelo cep

            Endereco endereco = enderecoRepository.findById(cep).orElseGet(()-> {  //caso não exista, integrar com o ViaCEP e persistir o retorno
                Endereco novoEndereco = viaCepService.consultarCep(cep);
                enderecoRepository.save(novoEndereco);
                return novoEndereco;
            });
            cliente.setEndereco(endereco);  //inserir cliente, vinculando o endereço (novo ou existente)

            clienteRepository.save(cliente);

        }
    }

    //TANTO PARA O MÉTODO "INSERIR E ATUALIZAR" PODERIA TER CRIADO UM MÉTODO, MAS PARA APRENDIZADO PREFERIR DEIXAR ASSIM



    @Override
    public void deletar(Long id) {
        clienteRepository.deleteById(id);

    }
}
