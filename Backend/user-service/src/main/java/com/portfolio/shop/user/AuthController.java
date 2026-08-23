package com.portfolio.shop.user;
import jakarta.validation.Valid; import jakarta.validation.constraints.*; import java.util.Map; import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/api/auth")
class AuthController {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 AuthController(UserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 record RegisterRequest(@NotBlank String name,@Email @NotBlank String email,@Size(min=8) String password){}
 record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
 record AuthResponse(String token,Long id,String name,String email,String role){}
 @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED) AuthResponse register(@Valid @RequestBody RegisterRequest r){String email=r.email().toLowerCase();if(users.existsByEmail(email))throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered");UserAccount u=users.save(new UserAccount(r.name(),email,encoder.encode(r.password())));return response(u);}
 @PostMapping("/login") AuthResponse login(@Valid @RequestBody LoginRequest r){UserAccount u=users.findByEmail(r.email().toLowerCase()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials"));if(!encoder.matches(r.password(),u.getPassword()))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials");return response(u);}
 private AuthResponse response(UserAccount u){return new AuthResponse(jwt.issue(u),u.getId(),u.getName(),u.getEmail(),u.getRole());}
}
