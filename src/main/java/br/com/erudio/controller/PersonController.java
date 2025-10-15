package br.com.erudio.controller;

import br.com.erudio.data.vo.v1.PersonVO;
import br.com.erudio.data.vo.v2.PersonVOV2;
import br.com.erudio.services.PersonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static br.com.erudio.util.MediaType.APPLICATION_JSON;
import static br.com.erudio.util.MediaType.APPLICATION_XML;
import static br.com.erudio.util.MediaType.MEDIA_TYPE_YML;

@RestController
@RequestMapping("/api/person/v1")
@Tag(name = "People", description = "Endpoints for Managing People")
public class PersonController {

    @Autowired
    private PersonService personService;

    @GetMapping(value = "/{id}", produces = {APPLICATION_JSON, APPLICATION_XML, MEDIA_TYPE_YML})
    @Operation(summary = "Finds a Person", description = "Finds a Person",
        tags = {"People"},
        responses = {
            @ApiResponse(description = "Success", responseCode = "200",
                content = @Content(schema = @Schema(implementation = PersonVO.class))
            ),
            @ApiResponse(description = "No Content", responseCode = "204", content = @Content),
            @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
            @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
            @ApiResponse(description = "Not Found", responseCode = "404", content = @Content),
            @ApiResponse(description = "Internal Error", responseCode = "500", content = @Content),
        }
    )
    public PersonVO findById(@PathVariable(value = "id") Long id) throws Exception {
        return personService.findById(id);
    }

    @GetMapping(value = "/findAll", produces = {APPLICATION_JSON, APPLICATION_XML, MEDIA_TYPE_YML})
    @Operation(summary = "Finds all People", description = "Finds all People",
        tags = {"People"},
        responses = {
            @ApiResponse(description = "Success", responseCode = "200",
                content = {
                    @Content(
                        mediaType = "application/json",
                        array = @ArraySchema(schema = @Schema(implementation = PersonVO.class))
                    )
                }),
            @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
            @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
            @ApiResponse(description = "Not Found", responseCode = "404", content = @Content),
            @ApiResponse(description = "Internal Error", responseCode = "500", content = @Content),
        }
    )
    public List<PersonVO> findAll() throws Exception {
        return personService.findAll();
    }

    @PostMapping(value = "/create", produces = {APPLICATION_JSON, APPLICATION_XML, MEDIA_TYPE_YML}, consumes = {APPLICATION_JSON, APPLICATION_XML, MEDIA_TYPE_YML})
    @Operation(summary = "Adds a new Person",
        description = "Adds a new Person by passing in a JSON, XML or YML representation of the person!",
        tags = {"People"},
        responses = {
            @ApiResponse(description = "Success", responseCode = "200",
                content = @Content(schema = @Schema(implementation = PersonVO.class))
            ),
            @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
            @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
            @ApiResponse(description = "Internal Error", responseCode = "500", content = @Content),
        }
    )
    public PersonVO create(@RequestBody PersonVO person) throws Exception {
        return personService.createPerson(person);
    }

    @PostMapping(value = "/create/v2", produces = {APPLICATION_JSON, APPLICATION_XML, MEDIA_TYPE_YML}, consumes = {APPLICATION_JSON, APPLICATION_XML, MEDIA_TYPE_YML})
    @Operation(summary = "Adds a new Person V2",
        description = "Adds a new Person V2 by passing in a JSON, XML or YML representation of the person!",
        tags = {"People"},
        responses = {
            @ApiResponse(description = "Success", responseCode = "200",
                content = @Content(schema = @Schema(implementation = PersonVOV2.class))
            ),
            @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
            @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
            @ApiResponse(description = "Internal Error", responseCode = "500", content = @Content),
        }
    )
    public PersonVOV2 createV2(@RequestBody PersonVOV2 person) {
        return personService.createPersonV2(person);
    }

    @PutMapping(value = "/update", produces = {APPLICATION_JSON, APPLICATION_XML, MEDIA_TYPE_YML}, consumes = {APPLICATION_JSON, APPLICATION_XML, MEDIA_TYPE_YML})
    @Operation(summary = "Updates a Person",
        description = "Updates a Person by passing in a JSON, XML or YML representation of the person!",
        tags = {"People"},
        responses = {
            @ApiResponse(description = "Updated", responseCode = "200",
                content = @Content(schema = @Schema(implementation = PersonVO.class))
            ),
            @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
            @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
            @ApiResponse(description = "Not Found", responseCode = "404", content = @Content),
            @ApiResponse(description = "Internal Error", responseCode = "500", content = @Content),
        }
    )
    public PersonVO update(@RequestBody PersonVO person) throws Exception {
        return personService.updatePerson(person);
    }

    @DeleteMapping(value = "/delete/{id}")
    @Operation(summary = "Deletes a Person",
        description = "Deletes a Person by passing in a JSON, XML or YML representation of the person!",
        tags = {"People"},
        responses = {
            @ApiResponse(description = "No Content", responseCode = "204", content = @Content),
            @ApiResponse(description = "Bad Request", responseCode = "400", content = @Content),
            @ApiResponse(description = "Unauthorized", responseCode = "401", content = @Content),
            @ApiResponse(description = "Not Found", responseCode = "404", content = @Content),
            @ApiResponse(description = "Internal Error", responseCode = "500", content = @Content),
        }
    )
    public ResponseEntity<Object> delete(@PathVariable(value = "id") Long id) {
        personService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }
}
