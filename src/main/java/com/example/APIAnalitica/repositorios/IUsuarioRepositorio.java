package com.example.APIAnalitica.repositorios;

import com.example.APIAnalitica.modelos.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUsuarioRepositorio extends JpaRepository<Usuario, Integer> {
}
