package com.gian.carrasco.smart.job.application.service;

import com.gian.carrasco.smart.job.application.exception.UserExistsException;
import com.gian.carrasco.smart.job.application.port.out.UserRepository;
import com.gian.carrasco.smart.job.domain.model.User;
import java.util.Optional;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
class UseServiceTest {
 private static final String TEST_EMAIL = "temporalEmail@hotmail.com";
 private static final String TEST_TOKEN = "abcde";
 private @InjectMocks UserService service;
 private @Mock UserRepository repository;

 @Nested
 class Create {
  @Test
  void whenEmailExists() {
   //GIVEN
   var existsEmail = true;
   doReturn(existsEmail).when(repository).existsByEmail(any());

   var model = new User();
   model.setEmail(TEST_EMAIL);

   //WHEN
   var expectedException = UserExistsException.class;

   //THEN
   assertThrows(expectedException, () -> service.create(model));
  }

  @Test
  void whenEmailIsNew() {
   //GIVEN
   var modelRs = new User();
   modelRs.setEmail(TEST_EMAIL);
   modelRs.setToken(TEST_TOKEN);

   var creationResponse = Optional.of(modelRs);

   var existsEmail = false;
   doReturn(existsEmail).when(repository).existsByEmail(any());
   doReturn(TEST_TOKEN).when(repository).generateTokenByEmail(any());
   doReturn(creationResponse).when(repository).create(any());

   var modelRq = new User();
   modelRq.setEmail(TEST_EMAIL);

   //WHEN
   var response = service.create(modelRq);

   //THEN
   assertTrue(response.isPresent());
   assertEquals(TEST_EMAIL, response.get().getEmail());
   assertEquals(TEST_TOKEN, response.get().getToken());
  }
 }
}