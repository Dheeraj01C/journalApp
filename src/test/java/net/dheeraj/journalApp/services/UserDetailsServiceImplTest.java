//package net.dheeraj.journalApp.services;
//
//import net.dheeraj.journalApp.Entity.User;
//import net.dheeraj.journalApp.repository.UserRepository;
//import net.dheeraj.journalApp.service.UserDetailsServiceImpl;
//import org.junit.jupiter.api.Assertions;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.ArgumentMatchers;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.ArrayList;
//
//import static org.mockito.Mockito.when;
//
//public class UserDetailsServiceImplTest {
//
//    @InjectMocks
//    private UserDetailsServiceImpl userDetailsService;
//
//    @Mock
//    private UserRepository userRepository;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    void loadUserByUsernameTest() {
//
//        User user = User.builder()
//                .userName("Ram")
//                .passWord("imrinrick")
//                .roles(new ArrayList<>())
//                .build();
//
//        when(userRepository.findByUserName(ArgumentMatchers.anyString()))
//                .thenReturn(user);
//
//        UserDetails userDetails = userDetailsService.loadUserByUsername("Ram");
//
//        Assertions.assertNotNull(userDetails);
//        Assertions.assertEquals("Ram", userDetails.getUsername());
//    }
//}