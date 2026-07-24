package com.example.publishsystem.service;

import com.example.publishsystem.entity.PublicationEntity;
import com.example.publishsystem.entity.UserEntity;
import com.example.publishsystem.enums.PublicationStatus;
import com.example.publishsystem.enums.UserStatus;
import com.example.publishsystem.records.Publication;
import com.example.publishsystem.repository.PublicationRepository;
import com.example.publishsystem.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PublishingService {


    private final PublicationRepository repository;
    private final UserRepository userRepository;

    public PublishingService(PublicationRepository repository, UserRepository userRepository) {

        this.repository = repository;
        this.userRepository = userRepository;
    }

    public Publication getPublicationByID(Long ID) {

        PublicationEntity publicationEntity = repository.findById(ID)
                .orElseThrow(() -> new EntityNotFoundException("Publication with ID " + ID + " does not exist"));

        return toDomainPublication(publicationEntity);
    }

    public List<Publication> getAllPublications() {

        List<PublicationEntity> allEntities = repository.findAll();

        return allEntities.stream()
                .map(this::toDomainPublication
                ).toList();
    }

    public Publication createPublication(Publication publication) {

        UserEntity user = userRepository.findById(publication.userID())
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "User not found"
                        )
                );


        if (user.getStatus() == UserStatus.BLOCKED) {
            throw new IllegalStateException(
                    "User is blocked"
            );
        }

        if (publication.ID() != null) {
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


        if (!repository.existsById(ID)) {
            throw new EntityNotFoundException("Publication with ID " + ID + " does not exist");
        }

        var publicationEntity = repository.findById(ID)
                .orElseThrow(() ->
                        new EntityNotFoundException("Publication with ID " + ID + " does not exist"));
        ;

        if (publicationEntity.getStatus() == PublicationStatus.INACTIVEBYADMIN) {
            throw new IllegalStateException("Cannot modify");
        }

        UserEntity user = userRepository.findById(
                        publicationEntity.getUserID()
                )
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "User not found"
                        )
                );


        if (user.getStatus() == UserStatus.BLOCKED) {
            throw new IllegalStateException(
                    "User is blocked"
            );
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
        if (!repository.existsById(ID)) {
            throw new EntityNotFoundException("Publication with ID " + ID + " does not exist");
        }
        repository.deleteById(ID);
    }


    public Publication approvePublication(Long ID) {

        var publicationEntity = repository.findById(ID)
                .orElseThrow(() ->
                        new EntityNotFoundException("Publication with ID " + ID + " does not exist"));

        UserEntity user = userRepository.findById(
                        publicationEntity.getUserID()
                )
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "User not found"
                        )
                );


        if (user.getStatus() == UserStatus.BLOCKED) {
            throw new IllegalStateException(
                    "User is blocked"
            );
        }

        if (publicationEntity.getStatus() != PublicationStatus.INACTIVE) {
            throw new IllegalStateException("Cannot modify");
        }

        var isPublicationValid = IsPublicationValid(publicationEntity);
        if (!isPublicationValid) {
            throw new IllegalStateException("Cannot modify");
        }

        publicationEntity.setStatus(PublicationStatus.ACTIVE);
        repository.save(publicationEntity);

        return toDomainPublication(publicationEntity);
    }

    private boolean IsPublicationValid(
            PublicationEntity publicationEntity
    ) {
        var allPublications = repository.findAll();
        for (PublicationEntity existingPublication : allPublications) {
            continue;
        }
        return true;
    }


    private Publication toDomainPublication(
            PublicationEntity publication
    ) {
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
