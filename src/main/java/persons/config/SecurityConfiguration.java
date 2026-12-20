package persons.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true, prePostEnabled = true)
public class SecurityConfiguration {

    @Bean
    PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    InMemoryUserDetailsManager userDetailsManager(PasswordEncoder passwordEncoder) {
        UserDetails pasha = User.withUsername("Pasha")
                .password(passwordEncoder.encode("pasha"))
                .roles("READ")
                .build();
        UserDetails sasha = User.withUsername("Sasha")
                .password(passwordEncoder.encode("sasha"))
                .roles("WRITE")
                .build();
        UserDetails gosha = User.withUsername("Gosha")
                .password(passwordEncoder.encode("gosha"))
                .roles("READ", "WRITE")
                .build();
        UserDetails olga = User.withUsername("Olga")
                .password(passwordEncoder.encode("olga"))
                .roles("DELETE")
                .build();
        return new InMemoryUserDetailsManager(pasha, sasha, gosha, olga);
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) {
        http.authorizeHttpRequests(requests -> requests
                        .requestMatchers("/persons/by-city").permitAll()
                        .anyRequest().authenticated())
                .formLogin(Customizer.withDefaults());
        return http.build();
    }
}
