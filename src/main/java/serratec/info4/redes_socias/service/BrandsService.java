package serratec.info4.redes_socias.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import serratec.info4.redes_socias.dto.BrandsRequestDTO;
import serratec.info4.redes_socias.dto.BrandsResponseDTO;
import serratec.info4.redes_socias.dto.BrandsStatusDTO;
import serratec.info4.redes_socias.entity.Brands;
import serratec.info4.redes_socias.entity.Customer;
import serratec.info4.redes_socias.entity.Influencer;
import serratec.info4.redes_socias.exception.BrandsDuplicateException;
import serratec.info4.redes_socias.exception.BrandsNotFoundException;
import serratec.info4.redes_socias.exception.CustomerNotFoundException;
import serratec.info4.redes_socias.repository.BrandsRepository;
import serratec.info4.redes_socias.repository.CustomerRepository;
import serratec.info4.redes_socias.repository.InfluencerRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class BrandsService {

    @Autowired
    private BrandsRepository brandsRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private InfluencerRepository influencerRepository;

    public ResponseEntity<List<BrandsResponseDTO>> getAllBrands() {
        List<Brands> brandsList = brandsRepository.findAll();
        List<BrandsResponseDTO> brandsResponseDTO = new ArrayList<>();

        for (Brands brands : brandsList) {
            brandsResponseDTO.add(new BrandsResponseDTO( brands));
        }
        return ResponseEntity.ok().body(brandsResponseDTO);
    }

    public ResponseEntity<BrandsResponseDTO> getBrands(Long id) {
        Optional<Brands> brandsOptional = brandsRepository.findById(id);

        if (!brandsOptional.isPresent()){
            throw new BrandsNotFoundException("A marca informada não existe!");
        }

    return ResponseEntity.ok().body(new BrandsResponseDTO( brandsOptional.get()));
    }

    public ResponseEntity<List<BrandsResponseDTO>> getAllBrandsCustomer(Long customerId){
        List<Brands> brandsList = brandsRepository.findBrandsByCustomer_Id(customerId);
        Optional<Customer>  optionalCustomer = customerRepository.findById(customerId);
        List<BrandsResponseDTO> brandsResponseDTOList = new ArrayList<>();

        if (!optionalCustomer.isPresent()) {
            throw new CustomerNotFoundException("Cliente informado não esta cadastrado!");
        }
        if (brandsList.isEmpty()) {
            throw new BrandsNotFoundException("Nenhuma marca vinculada a este cliente");
        }

        for (Brands brands: brandsList) {
            brandsResponseDTOList.add(new BrandsResponseDTO(brands));
        }
        return ResponseEntity.ok().body(brandsResponseDTOList);
    }

    public ResponseEntity<List<BrandsResponseDTO>> getAllBrandsInfluencer(Long influencerId){
        List<Brands> brandsList = brandsRepository.findBrandsByInfluencer(influencerId);
        Optional<Influencer>  optionalInfluencer = influencerRepository.findById(influencerId);
        List<BrandsResponseDTO> brandsResponseDTOList = new ArrayList<>();

        if (!optionalInfluencer.isPresent()) {
            throw new CustomerNotFoundException("Influencer informado não esta cadastrado!");
        }
        if (brandsList.isEmpty()) {
            throw new BrandsNotFoundException("Nenhuma marca vinculada a este cliente");
        }

        for (Brands brands: brandsList) {
            brandsResponseDTOList.add(new BrandsResponseDTO(brands));
        }
        return ResponseEntity.ok().body(brandsResponseDTOList);
    }

    @Transactional
    public BrandsResponseDTO registerBrands(BrandsRequestDTO brandsRequestDTO){
        Optional<Brands> optionalBrands = brandsRepository.findBrandsByCnpj(brandsRequestDTO.getCnpj());
        Optional<Customer> optionalCustomer = customerRepository.findById(brandsRequestDTO.getCustomer().getId());

        if (optionalBrands.isPresent()) {
            throw new BrandsDuplicateException("Esta marca ja está cadastrada!");
        }

        if(!optionalCustomer.isPresent()) {
            throw new CustomerNotFoundException("Cliente informado não existe!");
        }

        brandsRequestDTO.setCnpj(brandsRequestDTO.getCnpj().replaceAll("[^0-9]", ""));
        brandsRequestDTO.setContato(brandsRequestDTO.getContato().replaceAll("[^0-9]",""));

        if (brandsRequestDTO.getContato().length() > 11 && brandsRequestDTO.getContato().startsWith("55")) {
            brandsRequestDTO.setContato(brandsRequestDTO.getContato().substring(2)); // Remove os 2 primeiros caracteres
        }

        if (brandsRequestDTO.getContato().length()  < 10 || brandsRequestDTO.getContato().length()  > 11) {
            throw new RuntimeException("Telefone inválido! Deve conter DDD + Número (10 ou 11 dígitos).");
        }
        Brands brands = new Brands();
        brands.setNomeFantasia(brandsRequestDTO.getNomeFantasia());
        brands.setRazaoSocial(brandsRequestDTO.getRazaoSocial());
        brands.setContato(brandsRequestDTO.getContato());
        brands.setCnpj(brandsRequestDTO.getCnpj());
        brands.setSegmento(brandsRequestDTO.getSegmento());
        brands.setStatus(brandsRequestDTO.getStatus());
        brands.setCustomer(brandsRequestDTO.getCustomer());
        brands.setDataCriacao(LocalDate.now());
        brandsRepository.save(brands);
        return new BrandsResponseDTO(brands);

    }

    @Transactional
    public ResponseEntity<BrandsResponseDTO> updateBrands(BrandsRequestDTO brandsRequestDTO, Long id){

        Optional<Brands> optionalBrands = brandsRepository.findById(id);

        if (!optionalBrands.isPresent()) {
            throw new BrandsDuplicateException("Esta marca não está cadastrada!");
        }

        brandsRequestDTO.setCnpj(brandsRequestDTO.getCnpj().replaceAll("[^0-9]", ""));
        brandsRequestDTO.setContato(brandsRequestDTO.getContato().replaceAll("[^0-9]",""));

        if (brandsRequestDTO.getContato().length() > 11 && brandsRequestDTO.getContato().startsWith("55")) {
            brandsRequestDTO.setContato(brandsRequestDTO.getContato().substring(2)); // Remove os 2 primeiros caracteres
        }

        if (brandsRequestDTO.getContato().length()  < 10 || brandsRequestDTO.getContato().length()  > 11) {
            throw new RuntimeException("Telefone inválido! Deve conter DDD + Número (10 ou 11 dígitos).");
        }

        Brands brands = optionalBrands.get();

        brands.setNomeFantasia(brandsRequestDTO.getNomeFantasia());
        brands.setRazaoSocial(brandsRequestDTO.getRazaoSocial());
        brands.setContato(brandsRequestDTO.getContato());
        brands.setCnpj(brandsRequestDTO.getCnpj());
        brands.setSegmento(brandsRequestDTO.getSegmento());
        brands.setStatus(brandsRequestDTO.getStatus());
        brands.setCustomer(brandsRequestDTO.getCustomer());

        brandsRepository.save(brands);

        return ResponseEntity.ok().body(new BrandsResponseDTO(brands));
    }
    @Transactional
    public ResponseEntity<BrandsResponseDTO> updateStatusBrands(BrandsStatusDTO brandsStatusDTO,Long id) {
        Optional<Brands> brandsOptional = brandsRepository.findById(id);

        if(!brandsOptional.isPresent()) {
            throw new BrandsNotFoundException("A marca informada não existe");
        }

        Brands brands = brandsOptional.get();
        brands.setStatus(brandsStatusDTO.getStatus());
        brandsRepository.save(brands);
        return ResponseEntity.ok().body(new BrandsResponseDTO(brands));
    }

    @Transactional
    public ResponseEntity<Void> deleteBrands(Long id) {
        Optional<Brands> optionalBrands = brandsRepository.findById(id);

        if (!optionalBrands.isPresent()) {
            throw new BrandsDuplicateException("Esta marca não está cadastrada!");
        }

        brandsRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
