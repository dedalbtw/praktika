package com.example.publishsystem.controller;

import com.example.publishsystem.records.Publication;
import com.example.publishsystem.service.PublishingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/publication")
public class PublishingController {

    private static final Logger log = LoggerFactory.getLogger(PublishingController.class);

    private final PublishingService publishingService;

    public PublishingController(PublishingService publishingService) {
        this.publishingService = publishingService;
    }

    @GetMapping("/{ID}")
    public Publication getPublicationByID(
            @PathVariable("ID") Long ID
    ) {
        log.info("called getPublicationByID:" + ID);
        return publishingService.getPublicationByID(ID);
    }


    @GetMapping()
    public List<Publication> getAllPublicationByID() {
        log.info("called getAllPublicationByID");
        return publishingService.getAllPublications();
    }


    @PostMapping
    public Publication createPublication(
            @RequestBody Publication publication
    ) {
        log.info("called createPublication");
        return publishingService.createPublication(publication);
    }


    @PutMapping("/{ID}")
    public Publication updatePublication(
            @PathVariable("ID") Long ID,
            @RequestBody Publication publication
    ) {
        log.info("called updatePublication");
        var updatedPublication = publishingService.updatePublication(ID, publication);
        return updatedPublication;
    }


    @DeleteMapping("/{ID}")
    public void deletePublication(
            @PathVariable("ID") Long ID
    ) {
        log.info("called deletePublication");
        try {
            publishingService.deletePublication(ID);
        } catch (NoSuchElementException e) {
            return;
        }
    }


    @PostMapping("/{ID}/approve")
    public Publication approvePublication(
            @PathVariable("ID") Long ID
    ) {
        log.info("called approvePublication");
        var publication = publishingService.approvePublication(ID);
        return publication;
    }
}
