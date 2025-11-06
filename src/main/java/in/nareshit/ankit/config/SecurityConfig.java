package in.nareshit.ankit.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import in.nareshit.ankit.constants.UserRoles;

@EnableWebSecurity
@Configuration
public class SecurityConfig  extends WebSecurityConfigurerAdapter{
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	@Autowired
	private UserDetailsService userDetailsService;


	protected void configure(HttpSecurity http) throws Exception {
          http.authorizeRequests()
          .antMatchers("/patient/register","/patient/save").permitAll()
          .antMatchers("/appointment/register","/appointment/save","/appointment/all").hasAuthority(UserRoles.ADMIN.name())
          .antMatchers("/appointment/view","/appointment/viewSlot").hasAuthority(UserRoles.PATIENT.name())
          .antMatchers("/slots/book").hasAuthority(UserRoles.PATIENT.name())
          .antMatchers("/slots/book,/slots/cancel").hasAuthority(UserRoles.PATIENT.name())
           .antMatchers("/slots/all,/slots/accept,/slots/reject").hasAuthority(UserRoles.ADMIN.name())
         .antMatchers("/doctor/**").hasAuthority(UserRoles.ADMIN.name())
          .antMatchers("/spec/**").hasAuthority(UserRoles.ADMIN.name())
          .antMatchers("/user/login","/login").permitAll() 
          
           .anyRequest().authenticated()
	       .and()
	       .formLogin()
	       .loginPage("/user/login")
          .loginProcessingUrl("/login")
	      .defaultSuccessUrl("/user/setup",true)
	       .failureUrl("/user/login?error=true")
	       .and()
	       .logout()
	       .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
	       .logoutSuccessUrl("/user/login?logout=true");
          
     }

/*@SuppressWarnings("deprecation")
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

	http.authorizeRequests()
    .requestMatchers("/patient/register","/patient/save").permitAll()
    .requestMatchers("/patient/all").hasAuthority(UserRoles.ADMIN.name())
    .requestMatchers("/doctor/**").hasAuthority(UserRoles.ADMIN.name())
    //.antMatchers("/spec/**").hasAuthority(UserRoles.ADMIN.name())
   .anyRequest().authenticated()
    .and()
    .formLogin()
    .defaultSuccessUrl("/spec/all",true)
    .and()
     .logout();
     return http.build();
	}*/

/*@Bean
AuthenticationManager authenticationManager(AuthenticationManagerBuilder builder) throws Exception {
    return builder.userDetailsService(userDetailsService).
	  passwordEncoder(passwordEncoder).and().build();
}*/
@Override
protected void configure(AuthenticationManagerBuilder auth) throws Exception {
auth.userDetailsService(userDetailsService)
.passwordEncoder(passwordEncoder);


	
	
}



}
