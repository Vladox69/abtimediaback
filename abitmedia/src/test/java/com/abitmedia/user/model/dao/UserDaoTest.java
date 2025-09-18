package com.abitmedia.user.model.dao;

import com.abitmedia.user.model.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class UserDaoTest {

    @Autowired
    UserDao userDao;
    @Autowired
    TestEntityManager testEntityManager;

    @BeforeEach
    void setUp() {
        User user = User
                .builder()
                .name("Vladimir Aguacunchi")
                .email("vladimirtest@gmail.com")
                .password("123456")
                .build();
        testEntityManager.persistAndFlush(user);
    }

    @Test
    @DisplayName("findUserByEmail: return existing user")
    public void findUserByEmailFound(){
        User user = userDao.findByEmail("vladimirtest@gmail.com");
        assertEquals("vladimirtest@gmail.com", user.getEmail());
    }

    @Test
    @DisplayName("findUserByEmail: return null")
    public void findUserByEmailNotFound(){
        User user = userDao.findByEmail("marcelotest@gmail.com");
        assertEquals(user,null);
    }

    @Test
    @DisplayName("existsByEmail: true when user whit email exist")
    void existsByEmailTrue() {
        assertTrue(userDao.existsByEmail("vladimirtest@gmail.com"));
    }

    @Test
    @DisplayName("existsByEmail: false when user whit email does not exist")
    void existsByEmailFalse() {
        assertFalse(userDao.existsByEmail("marcelotest@gmail.com"));
    }

    @Test
    @DisplayName("throws DataIntegrityViolationException when saving a user with duplicate email")
    void uniqueEmailConstraint() {
        User duplicate = User.builder()
                .name("Vladimir Aguacunchi")
                .email("vladimirtest@gmail.com")
                .password("123456")
                .build();
        assertThrows(org.springframework.dao.DataIntegrityViolationException.class, () -> {
            userDao.saveAndFlush(duplicate);
        });
    }

}