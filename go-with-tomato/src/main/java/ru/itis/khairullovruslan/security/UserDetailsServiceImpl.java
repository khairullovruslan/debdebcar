package ru.itis.khairullovruslan.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.itis.khairullovruslan.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        return userRepository.findByLogin(login)
                .map(UserDetailsImpl::new)
                .map(userDetails -> {
                    if (userDetails.getUser().getDeleted_at() != null) {
                        throw new UsernameNotFoundException("User not found: %s".formatted(login));
                    }
                    return userDetails;
                })
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found: %s".formatted(login)));
    }
}
