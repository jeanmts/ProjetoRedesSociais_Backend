package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import serratec.info4.redes_socias.entity.Engagement;
import serratec.info4.redes_socias.entity.Image;
import serratec.info4.redes_socias.exception.EngagementNotFoundException;
import serratec.info4.redes_socias.repository.EngagementRepository;
import serratec.info4.redes_socias.repository.ImageRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ImageService {

    @Autowired
    private ImageRepository imageRepository;

    @Autowired
    public EngagementRepository engagementRepository;

    public ResponseEntity<List<Image>> getAllImage() {
        return ResponseEntity.ok().body(imageRepository.findAll());
    }

    public ResponseEntity<List<Image>> getAllImageEngagement(Long id) {
        Optional<Engagement> optionalEngagement = engagementRepository.findById(id);

        if(!optionalEngagement.isPresent()) {
            throw new EngagementNotFoundException("O engajamento informado não existe");
        }

        Engagement engagement = optionalEngagement.get();
        engagement.setId(id);

        Optional<List<Image>> optionalImageList = imageRepository.findByEngagement(engagement);
        return ResponseEntity.ok().body(optionalImageList.get());
    }

    public ResponseEntity<List<Image>> UploadImage(Engagement engagement, List<MultipartFile> files) throws IOException {

        List<Image> imagesToSave = new ArrayList<>();

        for (MultipartFile file : files) {

            if (file.isEmpty()) {
                continue;
            }

            Image newImage = new Image();
            newImage.setDados(file.getBytes());
            newImage.setNome(file.getOriginalFilename());
            newImage.setTipo(file.getContentType());
            newImage.setEngagement(engagement);

            imagesToSave.add(newImage);
            engagement.getImages().add(newImage);
        }


        List<Image> savedImages = imageRepository.saveAll(imagesToSave);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedImages);
    }

}
