package com.example.Spring_Sec_Demo.Configuration;


import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.example.Spring_Sec_Demo.Service.userDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Autowired
    private userDetailsService userDetailsService;

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config){

        return config.getAuthenticationManager();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(){

        DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){


        http
            .csrf(customizer -> customizer.disable() )
            .authorizeHttpRequests(registry -> registry.
                    requestMatchers("/Register","/Login").permitAll().  //Public route which can be accessed without authentication
                    anyRequest().authenticated()
                    )
            .formLogin(Customizer.withDefaults())
            .httpBasic(Customizer.withDefaults())
            .sessionManagement(session ->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);


        return http.build();
    }








    // Hardcoding user credentials values
//    @Bean
//    public UserDetailsService userDetailsService(){
//
//        UserDetails user= User.
//                                withDefaultPasswordEncoder().
//                                username("Mahant").
//                                password("1234").
//                                roles("USER").
//                                build();
//
//        UserDetails admin=User.
//                             withDefaultPasswordEncoder().
//                             username("admin").
//                             password("root").
//                             roles("ADMIN").
//                             build();
//
//        return  new InMemoryUserDetailsManager(user,admin);
//    }


}



















// Imperative Way of Configuring
//public SecurityFilterChain getSecurityControll(HttpSecurity http){
//
//    Customizer<CsrfConfigurer<HttpSecurity>> csrf=new Customizer<CsrfConfigurer<HttpSecurity>>() {
//        @Override
//        public void customize(CsrfConfigurer<HttpSecurity> config) {
//            config.disable();
//        }
//    };
//    http.csrf(csrf);
//
//    Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry> custHttp=new Customizer<AuthorizeHttpRequestsConfigurer<org.springframework.security.config.annotation.web.builders.HttpSecurity>.AuthorizationManagerRequestMatcherRegistry>() {
//        @Override
//        public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry registry) {
//            registry.anyRequest().authenticated();
//        }
//    };
//    http.authorizeHttpRequests(custHttp);
//
//    Customizer<FormLoginConfigurer<HttpSecurity>> formLoginCustomizer= new Customizer<FormLoginConfigurer<HttpSecurity>>() {
//        @Override
//        public void customize(FormLoginConfigurer<HttpSecurity> formLogin) {
//
//        }
//    };
//
//    http.formLogin(formLoginCustomizer);
//
//    Customizer<HttpBasicConfigurer<HttpSecurity>> httpBasicCustomizer=new Customizer<HttpBasicConfigurer<HttpSecurity>>() {
//        @Override
//        public void customize(HttpBasicConfigurer<HttpSecurity> httpSecurityHttpBasicConfigurer) {
//
//        }
//    };
//
//    http.httpBasic(httpBasicCustomizer);
//  Customizer<SessionManagementConfigurer<HttpSecurity>> sessionCust=new Customizer<SessionManagementConfigurer<HttpSecurity>>() {
//    @Override
//    public void customize(SessionManagementConfigurer<HttpSecurity> httpSecuritySessionManagementConfigurer) {
//        httpSecuritySessionManagementConfigurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
//    }
//};
//        http.sessionManagement(sessionCust);



//    return http.build();
//}