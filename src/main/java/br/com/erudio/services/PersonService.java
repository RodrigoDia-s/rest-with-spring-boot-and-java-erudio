package br.com.erudio.services;

import br.com.erudio.controller.PersonController;
import br.com.erudio.data.vo.v2.PersonVOV2;
import br.com.erudio.exceptions.RequiredObjectIsNullException;
import br.com.erudio.exceptions.ResourceNotFoundException;
import br.com.erudio.data.vo.v1.PersonVO;
import br.com.erudio.mapper.Mapper;
import br.com.erudio.repository.PersonRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
public class PersonService {

    private Logger logger = Logger.getLogger(PersonService.class.getName());

    @Autowired
    PersonRepository personRepository;

    public PersonVO findById(Long id) throws Exception {
        logger.info("Finding new person");

        var entity = personRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("No records found for this ID"));
        var dto = Mapper.parseObject(entity, PersonVO.class);
        hateOasMethod(dto);
        return dto;
    }

    public List<PersonVO> findAll() {
        logger.info("Finding all people");
        var dto = Mapper.parseListObject(personRepository.findAll(), PersonVO.class);
        dto.forEach(person -> {
            try {
                hateOasMethod(person);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        return dto;
    }

    public PersonVO createPerson(PersonVO person) throws Exception {
        if (person == null) throw new RequiredObjectIsNullException();
        logger.info("Creating a person");
        var entity = Mapper.parseObject(person, br.com.erudio.model.Person.class);
        var dto =  Mapper.parseObject(personRepository.save(entity), PersonVO.class);
        hateOasMethod(person);
        return dto;
    }

    public PersonVO updatePerson(PersonVO person) throws Exception {
        if (person == null) throw new RequiredObjectIsNullException();
        logger.info("Updating a person");
        var entity = personRepository.findById(person.getId()).orElseThrow(()
                -> new ResourceNotFoundException("No records found for this ID"));

        entity.setLastName(person.getLastName());
        entity.setFirstName(person.getFirstName());
        entity.setAddress(person.getAddress());
        entity.setGender(person.getGender());

        var entity2 = Mapper.parseObject(person, br.com.erudio.model.Person.class);
        var dto = Mapper.parseObject(personRepository.save(entity2), PersonVO.class);
        hateOasMethod(person);
        return dto;
    }


    public void deletePerson(Long id) {
        var entity = personRepository.findById(id).orElseThrow(()
                -> new ResourceNotFoundException("No records found for this ID"));
        personRepository.delete(entity);
    }

    public PersonVOV2 createPersonV2(PersonVOV2 person) {
        if (person == null) throw new RequiredObjectIsNullException();
        logger.info("Creating a person V2");
        ModelMapper mapper = new ModelMapper();
        var entity = Mapper.parseObject(person, br.com.erudio.model.Person.class);
        return mapper.map(personRepository.save(entity), PersonVOV2.class);
    }

    private static void hateOasMethod(PersonVO dto) throws Exception  {
        dto.add(linkTo(methodOn(PersonController.class).findById(dto.getId())).withSelfRel().withType("GET"));
        dto.add(linkTo(methodOn(PersonController.class).findAll()).withRel("People").withType("GET"));
        dto.add(linkTo(methodOn(PersonController.class).create(dto)).withRel("Create").withType("POST"));
        dto.add(linkTo(methodOn(PersonController.class).update(dto)).withRel("Update").withType("PUT"));
        dto.add(linkTo(methodOn(PersonController.class).delete(dto.getId())).withRel("Delete").withType("DELETE"));
        dto.add(linkTo(methodOn(PersonController.class).createV2(new PersonVOV2())).withRel("Create V2").withType("POST"));
    }
}
