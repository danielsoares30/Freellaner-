package br.com.freellaner.login.DAO;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import br.com.freellaner.login.model.login;

public interface InterfaceLogin extends CrudRepository<login, Integer>{
    public Optional<login> findByEmail(String email);
}
