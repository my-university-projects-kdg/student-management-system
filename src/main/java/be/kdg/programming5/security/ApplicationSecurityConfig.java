package be.kdg.programming5.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;

import static be.kdg.programming5.security.ApplicationUserPermission.COURSE_WRITE;
import static be.kdg.programming5.security.ApplicationUserRole.ADMIN;
import static be.kdg.programming5.security.ApplicationUserRole.STUDENT;


@Configuration
@EnableWebSecurity
public class ApplicationSecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
//                .csrf()
//                .csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
//                .and()
//                .httpBasic()
//                .authenticationEntryPoint(httpStatusEntryPoint())
//                .and()
//                .csrf().disable()
//                .authorizeHttpRequests()
//                .antMatchers("/register", ",/css/**", "/js/**", "/webjars/**").permitAll()
////                .antMatchers("/students/**").hasRole(STUDENT.name())
////                .antMatchers(HttpMethod.POST, "/management/api/**").hasAuthority(COURSE_WRITE.getPermission())
////                .antMatchers(HttpMethod.PUT, "/management/api/**").hasAuthority(COURSE_WRITE.getPermission())
////                .antMatchers(HttpMethod.DELETE, "/management/api/**").hasAuthority(COURSE_WRITE.getPermission())
////                .antMatchers(HttpMethod.GET, "/management/api/**").hasRole(ADMIN.name())
////                .antMatchers("/", "/courses" ,"/groups").permitAll()
////                .antMatchers(HttpMethod.GET, "/api/**").permitAll()
//                .anyRequest()
//                .authenticated()
//                .and()
//                .formLogin()
//                .loginPage("/login")
//                .permitAll();
                .csrf().disable()
                .httpBasic()
                .authenticationEntryPoint(httpStatusEntryPoint())
                .and()
                .authorizeHttpRequests(
                        auths ->
                                auths
                                        .antMatchers("/register", ",/css/**", "/js/**", "/webjars/**").permitAll()
                                        .antMatchers("/","/courses","/groups", "/register")
                                        .permitAll()
                                        .anyRequest()
                                        .authenticated())
                .formLogin()
                .loginPage("/login")
                .permitAll()
                .and()
                .logout()
                .permitAll();
//
        return http.build();
    }

//    @Bean
//    public WebSecurityCustomizer webSecurityCustomizer() {
//        return (web) -> web.ignoring().antMatchers("/js/**", "/css/**", "/webjars/**");
//    }


    private HttpStatusEntryPoint httpStatusEntryPoint() {
        return new HttpStatusEntryPoint(HttpStatus.FORBIDDEN);
    }
}

