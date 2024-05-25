package br.com.fiap.gestaoderesiduos.service;

import br.com.fiap.gestaoderesiduos.dto.UsuarioCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.UsuarioExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Usuario;
import br.com.fiap.gestaoderesiduos.repository.UsuarioRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private final UsuarioRepository repository;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioExibicaoDto gravar(UsuarioCadastroDto usuarioCadastroDto) {
        Usuario usuario = new Usuario();
        BeanUtils.copyProperties(usuarioCadastroDto, usuario);
        usuario.setSenha(passwordEncoder.encode(usuarioCadastroDto.senha()));

        return new UsuarioExibicaoDto(repository.save(usuario));

    }

    public Page<UsuarioExibicaoDto> listarTodosOsUsuarios(Pageable paginacao) {
        return repository
                .findAll(paginacao)
                .map(UsuarioExibicaoDto::new);
    }

}