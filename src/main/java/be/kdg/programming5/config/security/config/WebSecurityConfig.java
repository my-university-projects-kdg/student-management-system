package be.kdg.programming5.config.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@EnableAsync
@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .httpBasic()
                .authenticationEntryPoint(httpStatusEntryPoint())
                .and()
                .csrf()
                .ignoringAntMatchers("/api/courses/add").and()
                .csrf()
                .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                .and()
                .cors()
                .and()
                .authorizeHttpRequests(
                        auths ->
                                auths
                                        .antMatchers("/register", "/css/**", "/images/**", "/js/**", "/webjars/**", "#","https://icanhazdadjoke.com/").permitAll()
//                                        .regexMatchers("/courses_csv").hasRole(ApplicationUserRole.ADMIN.name())
                                        .antMatchers("/", "/courses", "/groups", "/register").permitAll()
                                        .antMatchers("/api/courses/add", "/api/courses/search").permitAll()//this is being permitted to test the client
                                        .anyRequest()
                                        .authenticated()
                )
                .formLogin()
                .loginPage("/login")
                .and()
                .logout()
                .logoutSuccessUrl("/login")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll();
        return http.build();
    }

    private HttpStatusEntryPoint httpStatusEntryPoint() {
        return new HttpStatusEntryPoint(HttpStatus.FORBIDDEN);
    }

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry
                        .addMapping("/api/courses/**")
                        .allowedOrigins("http://localhost:8080");
            }
        };
    }
}
