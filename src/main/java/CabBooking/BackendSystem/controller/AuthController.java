package CabBooking.BackendSystem.controller;

import CabBooking.BackendSystem.config.JwtUtil;
import CabBooking.BackendSystem.domain.UserRole;
import CabBooking.BackendSystem.exception.UserException;
import CabBooking.BackendSystem.modal.Driver;
import CabBooking.BackendSystem.modal.User;
import CabBooking.BackendSystem.repository.DriverRepository;
import CabBooking.BackendSystem.repository.UserRepository;
import CabBooking.BackendSystem.request.DriverSignupRequest;
import CabBooking.BackendSystem.request.LoginRequest;
import CabBooking.BackendSystem.request.SignupRequest;
import CabBooking.BackendSystem.response.JwtResponse;
import CabBooking.BackendSystem.service.CustomUserDetailsService;
import CabBooking.BackendSystem.service.DriverService;
import io.jsonwebtoken.Jwt;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private UserRepository userRepository;
    private DriverRepository driverRepository;
    private PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;
    private CustomUserDetailsService customUserDetailsService;
    private DriverService driverService;

    public AuthController(UserRepository userRepository, DriverRepository driverRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil, DriverService driverService, CustomUserDetailsService customUserDetailsService) {
        this.userRepository = userRepository;
        this.driverRepository = driverRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.driverService = driverService;
        this.customUserDetailsService = customUserDetailsService;
    }

    @PostMapping("/user/signup")
    public ResponseEntity<JwtResponse> signupHandler(@RequestBody SignupRequest req) throws UserException {

        String email = req.getEmail();
        String fullName = req.getFullName();
        String mobile = req.getMobile();
        String password = req.getPassword();

        User user = userRepository.findByEmail(email);
        if(user!=null){
            throw new UserException("User Already Exist with this Email : "+ email);
        }
        String encodedPassword = passwordEncoder.encode(password);

        User createdUser = new User();
        createdUser.setEmail(email);
        createdUser.setPassword(encodedPassword);
        createdUser.setFullName(fullName);
        createdUser.setMobile(mobile);
        createdUser.setRole(UserRole.USER);

        User savedUser = userRepository.save(createdUser);
        Authentication authentication = new UsernamePasswordAuthenticationToken(savedUser.getEmail(), savedUser.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtUtil.generateJwtToken(authentication);
        JwtResponse jwtResponse = new JwtResponse();
        jwtResponse.setJwt(jwt);
        jwtResponse.setAuthenticated(true);
        jwtResponse.setError(false);
        jwtResponse.setErrorDetails(null);
        jwtResponse.setType(UserRole.USER);
        jwtResponse.setMessage("Account Created Successfully: " + savedUser.getFullName());

        return new ResponseEntity<JwtResponse>(jwtResponse, HttpStatus.OK);
    }

    @PostMapping("/driver/signup")
    public ResponseEntity<JwtResponse> driverSignup(@RequestBody DriverSignupRequest driverSignupRequest){
        Driver driver = driverRepository.findByEmail(driverSignupRequest.getEmail());
        JwtResponse jwtResponse = new JwtResponse();

        if(driver!=null){
            jwtResponse.setAuthenticated(false);
            jwtResponse.setErrorDetails("Email is already used with another account");
            jwtResponse.setError(true);

            return new ResponseEntity<JwtResponse>(jwtResponse,HttpStatus.BAD_REQUEST);
        }

        Driver createdDriver = driverService.registerDriver(driverSignupRequest);
        Authentication authentication = new UsernamePasswordAuthenticationToken(createdDriver.getEmail(),createdDriver.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtUtil.generateJwtToken(authentication);
        jwtResponse.setJwt(jwt);
        jwtResponse.setAuthenticated(true);
        jwtResponse.setError(false);
        jwtResponse.setErrorDetails(null);
        jwtResponse.setType(UserRole.DRIVER);
        jwtResponse.setMessage("Account Created Successfully: " + createdDriver.getName());

        return new ResponseEntity<JwtResponse>(jwtResponse,HttpStatus.ACCEPTED);
    }

    @PostMapping("/signin")
    public ResponseEntity<JwtResponse>signin(@RequestBody LoginRequest req){
        String username = req.getEmail();
        String password = req.getPassword();

        Authentication authentication = authenticate(password,username);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtUtil.generateJwtToken(authentication);
        JwtResponse jwtResponse = new JwtResponse();
        jwtResponse.setJwt(jwt);
        jwtResponse.setAuthenticated(true);
        jwtResponse.setError(false);
        jwtResponse.setErrorDetails(null);
        jwtResponse.setType(UserRole.USER);
        jwtResponse.setMessage("Account Login successfully");

        return new ResponseEntity<JwtResponse>(jwtResponse,HttpStatus.ACCEPTED);
    }

    private Authentication authenticate(String passowrd, String username){
        UserDetails userDetails = customUserDetailsService.loadUserByUsername(username);
        if(userDetails == null){
            throw new BadCredentialsException("Invalid username or password from authenticate method");
        }
        if(!passwordEncoder.matches(passowrd,userDetails.getPassword())){
            throw new BadCredentialsException("Invalid username or password");
        }
        return new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
    }
}
