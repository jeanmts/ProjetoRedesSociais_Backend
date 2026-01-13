package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import serratec.info4.redes_socias.dto.MetricsRequestDTO;
import serratec.info4.redes_socias.dto.MetricsResponseDTO;
import serratec.info4.redes_socias.entity.*;
import serratec.info4.redes_socias.exception.InfluencerException;
import serratec.info4.redes_socias.exception.MetricsNotFoundException;
import serratec.info4.redes_socias.repository.InfluencerRepository;
import serratec.info4.redes_socias.repository.MetricsRepository;


import java.util.*;

@Service
public class MetricsService {

    @Autowired
    private InfluencerRepository influencerRepository;

    @Autowired
    private MetricsRepository metricsRepository;

    public ResponseEntity<List<MetricsResponseDTO>> getAllInMetrics() {
        List<Metrics> metricsList = metricsRepository.findAll();
        List<MetricsResponseDTO> metricsResponseDTOS = new ArrayList<>();

        for (Metrics metrics: metricsList) {
            metricsResponseDTOS.add(new MetricsResponseDTO(metrics));
        }
        return ResponseEntity.ok().body(metricsResponseDTOS);
    }

    public ResponseEntity<MetricsResponseDTO> getMetrics(Long id){
        Optional<Metrics> optionalMetrics = metricsRepository.findById(id);
        if (!optionalMetrics.isPresent()) {
            throw new MetricsNotFoundException("Metricas não encontrada!");
        }
        return ResponseEntity.ok().body(new MetricsResponseDTO(optionalMetrics.get()));
    }

    public List<Metrics> getAllMetricsForInfluencer(Long id) {
        Influencer influencer = influencerRepository.findById(id)
                .orElseThrow(()-> new InfluencerException("Influencer informado não existe!"));

        return metricsRepository.findAllByInfluencer_Id(id);
    }
    @Transactional
    public MetricsResponseDTO registerMetrics(MetricsRequestDTO metricsRequestDTO) {

        Optional<Influencer> optionalInfluencer = influencerRepository.findById(metricsRequestDTO.getInfluencer().getId());

        if (!optionalInfluencer.isPresent()) {
            throw  new InfluencerException("Influenciador não encontrado!");
        }

        Influencer influencer = optionalInfluencer.get();

        Metrics metrics = new Metrics();

        metrics.setDescricao(metricsRequestDTO.getDescricao());
        metrics.setNumeroSeguidores(metricsRequestDTO.getNumeroSeguidores());
        metrics.setUrlPublicacao(metricsRequestDTO.getUrlPublicacao());


        metrics.setInfluencer(influencer);

        // Adiciona a métrica à lista do Influencer (se o relacionamento for bidirecional)
        influencer.getMetricas().add(metrics);

        metricsRepository.save(metrics);

        return new  MetricsResponseDTO(metrics);
    }


    @Transactional
    public ResponseEntity<MetricsResponseDTO> updateMetrics(MetricsRequestDTO metricsRequestDTO, Long id){
        Optional<Influencer> optionalInfluencer = influencerRepository.findById(metricsRequestDTO.getInfluencer().getId());
        Optional<Metrics> optionalMetrics = metricsRepository.findById(id);

        if (!optionalInfluencer.isPresent()) {
            throw  new InfluencerException("Influenciador não encontrado!");
        }

        if (!optionalMetrics.isPresent()) {
            throw new MetricsNotFoundException("Métrica nao encontrada!");
        }

        Metrics metrics = optionalMetrics.get();
        metrics.setId(optionalMetrics.get().getId());
        metrics.setNumeroSeguidores(metricsRequestDTO.getNumeroSeguidores());
        metrics.setUrlPublicacao(metricsRequestDTO.getUrlPublicacao());
        metrics.setDescricao(metricsRequestDTO.getDescricao());

        optionalInfluencer.get().getMetricas().add(metrics);
        optionalInfluencer.get().setId(optionalInfluencer.get().getId());

        influencerRepository.save(optionalInfluencer.get());
        metricsRepository.save(metrics);

        return ResponseEntity.ok().body(new MetricsResponseDTO(metrics));
    }

    @Transactional
    public ResponseEntity<Void> deleteMetrics(Long id) {
        Optional<Metrics> optionalMetrics = metricsRepository.findById(id);

        if (!optionalMetrics.isPresent()) {
            throw  new InfluencerException("Metrica não encontrada!");
        }
        metricsRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }


}
