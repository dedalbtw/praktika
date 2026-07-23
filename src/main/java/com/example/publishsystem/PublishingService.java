package com.example.publishsystem;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PublishingService {



    private final PublicationRepository repository;

    public PublishingService(PublicationRepository repository) {
        this.repository = repository;
    }

    public Publication getPublicationByID(Long ID) {

       PublicationEntity publicationEntity = repository.findById(ID)
                .orElseThrow(()-> new EntityNotFoundException("Publication with ID " + ID + " does not exist"));

        return toDomainPublication(publicationEntity);
    }

    public List<Publication> getAllPublications(){

        List<PublicationEntity> allEntities = repository.findAll();

        return allEntities.stream()
                .map(this::toDomainPublication
                ).toList();
    }

    public Publication createPublication(Publication publication) {
        if(publication.ID() != null){
            throw new IllegalArgumentException("Publication with ID " + publication.ID() + " already exists");
        }

        var newPublication = new PublicationEntity(
                null,
                publication.userID(),
                publication.creationDate(),
                publication.category(),
                publication.name(),
                publication.description(),
                publication.price(),
                PublicationStatus.ACTIVE
        );

        var savedEntity = repository.save(newPublication);

        return toDomainPublication(savedEntity);
    }


    public Publication updatePublication(Long ID, Publication publication) {


        if(!repository.existsById(ID)){
            throw new EntityNotFoundException("Publication with ID " + ID + " does not exist");
        }

        var publicationEntity = repository.findById(ID)
                .orElseThrow(() ->
                        new EntityNotFoundException("Publication with ID " + ID + " does not exist"));;

        if(publicationEntity.getStatus()==PublicationStatus.INACTIVEBYADMIN){
            throw new IllegalStateException("Cannot modify");
        }

        var publicationToUpdate = new PublicationEntity(
                publicationEntity.getId(),
                publication.userID(),
                publication.creationDate(),
                publication.category(),
                publication.name(),
                publication.description(),
                publication.price(),
                PublicationStatus.ACTIVE
        );

        var updatedPublication = repository.save(publicationToUpdate);
        return toDomainPublication(updatedPublication);
    }


    public void deletePublication(Long ID) {
        if(!repository.existsById(ID)) {
            throw new EntityNotFoundException("Publication with ID " + ID + " does not exist");
        }
        repository.deleteById(ID);
    }


    public Publication approvePublication(Long ID) {

        var publicationEntity = repository.findById(ID)
                .orElseThrow(() ->
                        new EntityNotFoundException("Publication with ID " + ID + " does not exist"));


        if(publicationEntity.getStatus()!=PublicationStatus.INACTIVE){
            throw new IllegalStateException("Cannot modify");
        }

        var isPublicationValid = IsPublicationValid(publicationEntity);
        if(!isPublicationValid){
            throw new IllegalStateException("Cannot modify");
        }

        publicationEntity.setStatus(PublicationStatus.ACTIVE);
        repository.save(publicationEntity);

        return toDomainPublication(publicationEntity);
    }

    private boolean IsPublicationValid(
            PublicationEntity publicationEntity
    ){
        var allPublications = repository.findAll();
        for(PublicationEntity existingPublication: allPublications){
            continue;
        }
        return true;
    }


    private Publication toDomainPublication(
            PublicationEntity publication
    ){
        return new Publication(
                publication.getId(),
                publication.getUserID(),
                publication.getCreationDate(),
                publication.getCategory(),
                publication.getName(),
                publication.getDescription(),
                publication.getPrice(),
                publication.getStatus()
        );
    }
}
