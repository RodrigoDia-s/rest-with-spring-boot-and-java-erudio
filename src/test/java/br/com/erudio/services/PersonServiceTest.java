package br.com.erudio.services;

import br.com.erudio.data.vo.v1.PersonVO;
import br.com.erudio.exceptions.RequiredObjectIsNullException;
import br.com.erudio.model.Person;
import br.com.erudio.repository.PersonRepository;
import br.com.erudio.unittests.mapper.MockPerson;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
class PersonServiceTest {

    MockPerson input;
    @InjectMocks
    private PersonService service;
    @Mock
    PersonRepository personRepository;

    @BeforeEach
    void setUp() {
        input = new MockPerson();
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void findById() throws Exception {
        Person entity = input.mockEntity();
        entity.setId(1L);
        PersonVO vo = input.mockVO();
        vo.setId(1L);

        when(personRepository.findById(1L)).thenReturn(Optional.of(entity));

        var result = service.findById(1L);

        assertNotNull(result);
        assertEquals(vo.getId(), result.getId());
        assertEquals(vo.getFirstName(), result.getFirstName());
        assertEquals(vo.getLastName(), result.getLastName());
    }

    @Test
    void createPerson() throws Exception {
        Person persisted = input.mockEntity();
        persisted.setId(0L);
        PersonVO vo = input.mockVO(0);

        when(personRepository.save(any(Person.class))).thenReturn(persisted);

        var result = service.createPerson(vo);

        assertNotNull(result);
        assertEquals(vo.getId(), result.getId());
        assertEquals(vo.getFirstName(), result.getFirstName());
        assertEquals(vo.getLastName(), result.getLastName());
    }

    @Test
    void createPersonException() {
        Exception exception = assertThrows(RequiredObjectIsNullException.class,
                () -> service.createPerson(null));

        assertEquals("It is not allowed to persist a null object!", exception.getMessage());

    }

    @Test
    void updatePerson() throws Exception {
        Person entity = input.mockEntity();
        entity.setId(1L);
        PersonVO vo = input.mockVO();
        vo.setId(1L);

        when(personRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(personRepository.save(any(Person.class))).thenReturn(entity);

        var result = service.updatePerson(vo);

        assertNotNull(result);
        assertEquals(vo.getId(), result.getId());
        assertEquals(vo.getFirstName(), result.getFirstName());
        assertEquals(vo.getLastName(), result.getLastName());
    }

    @Test
    void updatePersonException() {
        Exception exception = assertThrows(RequiredObjectIsNullException.class,
                () -> service.updatePerson(null));

        assertEquals("It is not allowed to persist a null object!", exception.getMessage());
    }

    @Test
    void deletePerson() throws Exception {
        Person entity = input.mockEntity();
        entity.setId(1L);

        when(personRepository.findById(1L)).thenReturn(Optional.of(entity)).thenReturn(Optional.empty());

        service.deletePerson(1L);

        var result = personRepository.findById(1L);
        assertTrue(result.isEmpty());
    }


    @Test
    void findAll() {
        var list = input.mockEntityList();
        when(personRepository.findAll()).thenReturn(list);

        var result = service.findAll();

        assertNotNull(result);
        assertEquals(14, result.size());
        assertEquals("First Name Test0", result.get(0).getFirstName());
        assertEquals("First Name Test1", result.get(1).getFirstName());
        assertEquals("First Name Test2", result.get(2).getFirstName());
    }
}