package org.example.services.modules.brands;

import org.example.services.kernel.ApiResponse;
import org.example.services.modules.brands.dtos.BasicBrandDataDTO;
import org.example.services.modules.brands.utils.BrandUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.logging.SimpleFormatter;

@Service
public class BrandService {

    private final BrandRepository brandRepository;

    public BrandService(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Transactional(readOnly = true)
    public ResponseEntity<ApiResponse> findAllBrands(){
        ApiResponse response = new ApiResponse(
                "Operacion exitosa",
                BrandUtils.entityListToDTOLIst(brandRepository.findAll()),
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, response.getStatus());
    }

    @Transactional(readOnly = true)
    public ResponseEntity<ApiResponse> findBrandById(Long id){

        ApiResponse response;
        Brand found = brandRepository.findById(id).orElse(null);

        if(found != null){
            response = new ApiResponse("Operacion exitosa", found, HttpStatus.OK);
        }else{
            response = new ApiResponse("Recurso no encontrado", true, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(response, response.getStatus());
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<ApiResponse> saveBrand(BasicBrandDataDTO dto){

        ApiResponse response;

        try{
            SimpleDateFormat sdf = new SimpleDateFormat("",new Locale("es", "MX"));
            Brand b = new Brand(dto.getName(), dto.getDescription(), dto.getRegistryDate());
            brandRepository.save(b);

            response = new ApiResponse("Operacion exitosa", b, HttpStatus.CREATED);

        }catch(Exception ex){
            ex.printStackTrace();
            response = new ApiResponse("No se hizo el registro", true, HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(response, response.getStatus());
    }


    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<ApiResponse> updateBrand(BasicBrandDataDTO dto){ // <-- Cambio 1: Ahora devuelve ApiResponse
        ApiResponse response = null;

        try{
            Brand found = brandRepository.findById(dto.getId()).orElse(null);
            if(found != null){
                brandRepository.save(BrandUtils.covertDTOToEntity(dto, found));
                response = new ApiResponse("Operacion exitosa", HttpStatus.OK);
            } else {
                // Nota: Cambié el mensaje aquí para que tenga más sentido si no se encuentra
                response = new ApiResponse("Marca no encontrada", HttpStatus.NOT_FOUND);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            response = new ApiResponse("Error interno", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<>(response, response.getStatus()); // <-- Cambio 2: Solo retornas el ApiResponse
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<ApiResponse> delateBrand(BasicBrandDataDTO dto){ // <-- Cambio 1: Ahora devuelve ApiResponse
        ApiResponse response = null;

        try{
            Brand found = brandRepository.findById(dto.getId()).orElse(null);
            if(found != null){
                brandRepository.save(BrandUtils.covertDTOToEntity(dto, found));
                response = new ApiResponse("Operacion exitosa", HttpStatus.OK);
            } else {
                // Nota: Cambié el mensaje aquí para que tenga más sentido si no se encuentra
                response = new ApiResponse("Marca no encontrada", HttpStatus.NOT_FOUND);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            response = new ApiResponse("Error interno", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<>(response, response.getStatus()); // <-- Cambio 2: Solo retornas el ApiResponse
    }




}