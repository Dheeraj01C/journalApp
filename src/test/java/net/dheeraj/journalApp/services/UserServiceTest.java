//package net.dheeraj.journalApp.services;
//
//
//import net.dheeraj.journalApp.repository.UserRepository;
//import org.junit.jupiter.api.*;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.CsvFileSource;
//import org.junit.jupiter.params.provider.CsvSource;
//import org.junit.jupiter.params.provider.ValueSource;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Bean;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//public class UserServiceTest {
//
//    @Autowired
//    private UserRepository userRepository;
//
//   // @BeforeAll
//    @AfterEach
//    @BeforeEach
//    void setUp(){
//
//    }
//
//
//    @ParameterizedTest
//    @ValueSource(strings = {
//            "Ram",
//            "Dheeraj",
//            "Vipul",
//            "Ajay",
//            "Abhishek"
//    })
//
//
//    //@Disabled
//
//    public void testFindByUserName(String name) {//Unit testing me different diff edge case and input dete haii or fir test krte haii
//        assertNotNull(userRepository.findByUserName(name));
//
//
//    }
//
//    //test driven development
//    @ParameterizedTest
//    @CsvSource({
//            "1,1,2",
//            "2,10,12",
//            "3,3,9"
//    })
//    public void test(int a, int b, int expected) {
//        assertEquals(expected, a + b, "Failed for:" + a);
//    }
//
//
//}
