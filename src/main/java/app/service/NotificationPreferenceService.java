package app.service;

import app.model.NotificationPreference;
import app.model.NotificationType;
import app.repository.NotificationPreferenceRepository;
import app.web.dto.NotificationPreferenceRequest;
import app.web.dto.NotificationPreferenceResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static app.web.mapper.NotificationPreferenceMapper.toNotificationPreferenceResponse;

@Service
public class NotificationPreferenceService {

    private final NotificationPreferenceRepository preferenceRepository;

    public NotificationPreferenceService(NotificationPreferenceRepository preferenceRepository) {
        this.preferenceRepository = preferenceRepository;
    }


    public NotificationPreferenceResponse upsert(NotificationPreferenceRequest request) {



        Optional<NotificationPreference> optionalNotificationPreference= preferenceRepository.
                findByUserId(UUID.fromString(request.getUserId()));

        //update
        if(optionalNotificationPreference.isPresent()) {
            NotificationPreference notificationPreference = optionalNotificationPreference.get();
            notificationPreference.setEnabled(request.isNotificationEnabled());
            notificationPreference.setContactInfo(request.getContactInfo());
            notificationPreference.setUpdatedOn(LocalDateTime.now());
            NotificationPreference updatedPreference = preferenceRepository.save(notificationPreference);

            return toNotificationPreferenceResponse(updatedPreference);
        }

        //create
        NotificationPreference newPreference = NotificationPreference.builder()
                .userId(UUID.fromString(request.getUserId()))
                .enabled(request.isNotificationEnabled())
                .contactInfo(request.getContactInfo())
                .type(NotificationType.EMAIL)
                .createdOn(LocalDateTime.now())
                .updatedOn(LocalDateTime.now())
                .build();

        NotificationPreference saved = preferenceRepository.save(newPreference);
        return toNotificationPreferenceResponse(saved);

    }


    public NotificationPreference getById(UUID id) {
        return preferenceRepository.findByUserId(id)
                .orElseThrow(() -> new IllegalArgumentException("No NotificationPreference found with id: " + id));
    }
}
