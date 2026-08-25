package com.nitch_corp.paiya.shared.securite.securiteconfig.UserDetailsconf;


import com.nitch_corp.paiya.shared.securite.user.entities.User;
import com.nitch_corp.paiya.shared.securite.user.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserServicesSecure implements UserDetailsService {
    private final UserRepository userRepository;

    public UserServicesSecure(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User Not Found with email: " + email));

        return UserDetailsImpl.build(user);
    }
}
