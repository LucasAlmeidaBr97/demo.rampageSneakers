package br.com.rampageSneakers.demo.rampageSneakers.user;

import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.com.rampageSneakers.demo.rampageSneakers.config.PasswordEncryption;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class UserService implements UserDetailsService {

    private final UserRepository repository;

    private final ModelMapper modelMapper;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        return repository.findByLogin(login);
    }

    public UserDataRegistration createUser(UserDataRegistration dto) {
        User user = modelMapper.map(dto, User.class);
        String encryptedPassword = PasswordEncryption.encryptPassword(user.getPassword()); 
        user.setPassword(encryptedPassword); 
        repository.save(user);
        return modelMapper.map(user, UserDataRegistration.class);
    }

}
