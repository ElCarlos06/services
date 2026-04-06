package org.example.services.modules.discounts;

import org.example.services.kernel.ApiResponse;
import org.example.services.modules.discounts.dtos.BasicDiscountDataDTO;
import org.example.services.modules.discounts.untils.DiscountUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;

@Service
public class DiscountService {
private final DiscountRepository discountRepository;

    public DiscountService(DiscountRepository discountRepository) {
        this.discountRepository = discountRepository;
    }

    @Transactional(readOnly = true)
    public ResponseEntity<ApiResponse> findAllDiscount(){
        ApiResponse response = new ApiResponse(
                "Opreacion exitosa",
                DiscountUtils.converEntityListToDTO(discountRepository.findAll()),
                HttpStatus.OK
        );
        return  new ResponseEntity<>(response, response.getStatus());
    }


    @Transactional(readOnly = true)
    public ResponseEntity<ApiResponse> findDiscountById(Long id){
        ApiResponse response = null;
        Discount found = discountRepository.findById(id).orElse(null);

        if (found != null){
            response = new ApiResponse("Operacion exitosa", DiscountUtils.converEntityToDTO(found), HttpStatus.OK);
        }else {
            response = new ApiResponse("Operacion interrumpida", true, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(response, response.getStatus());
    }


    @Transactional(rollbackFor = { SQLException.class, Exception.class })
    public ResponseEntity<ApiResponse> saveDiscount(BasicDiscountDataDTO dto){
        ApiResponse response = null;

        try{
            Discount d = new Discount();

            d.setCode("code");
            d.setDiscount(dto.getDiscount());
            d.setType(dto.getType().equalsIgnoreCase("Porcentaje"));
            d.setActive(false);
             d = discountRepository.saveAndFlush(d);

             d.setCode(DiscountUtils.generateCode(d));
             discountRepository.save(d);
             response = new ApiResponse("operacion exitosa", HttpStatus.CREATED);
        }catch (Exception ex){
            ex.printStackTrace();
            response = new ApiResponse("Error al regidtrar", true, HttpStatus.INTERNAL_SERVER_ERROR);

        }
         return new ResponseEntity<>(response, response.getStatus());
    }
    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<ApiResponse> updateDisconut(BasicDiscountDataDTO dto){
        ApiResponse response =   null;

        try{
            Discount found = discountRepository.findById(dto.getId()).orElse(null);
            if(found != null){
                discountRepository.save(DiscountUtils.converDTOToEntity(dto, found));
                response = new ApiResponse("Operacion exitosa", HttpStatus.OK);
            }else{
                response = new ApiResponse("Recurso No encontrado", true,  HttpStatus.NOT_FOUND);
            }
        }catch (Exception ex){
            ex.printStackTrace();
            response = new ApiResponse("Error al actialisar",true, HttpStatus.INTERNAL_SERVER_ERROR);

        }
        return  new ResponseEntity<>(response, response.getStatus());
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<ApiResponse> changeDiscountStatus(BasicDiscountDataDTO dto){
        ApiResponse response =   null;

        try{
            Discount found = discountRepository.findById(dto.getId()).orElse(null);
            if(found != null){
                discountRepository.changeDiscountStatus(found.getId());
                response = new ApiResponse("Operacion exitosa", HttpStatus.OK);
            }else{
                response = new ApiResponse("Recurso No encontrado", true,  HttpStatus.NOT_FOUND);
            }
        }catch (Exception ex){
            ex.printStackTrace();
            response = new ApiResponse("Error al actialisar",true, HttpStatus.INTERNAL_SERVER_ERROR);

        }
        return  new ResponseEntity<>(response, response.getStatus());
    }


    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public ResponseEntity<ApiResponse>dalateDiscount(BasicDiscountDataDTO dto){
        ApiResponse response =   null;

        try{
            Discount found = discountRepository.findById(dto.getId()).orElse(null);
            if(found != null){
                discountRepository.deleteById(found.getId());
                response = new ApiResponse("Operacion exitosa", HttpStatus.OK);
            }else{
                response = new ApiResponse("Recurso No encontrado", true,  HttpStatus.NOT_FOUND);
            }
        }catch (Exception ex){
            ex.printStackTrace();
            response = new ApiResponse("Error al Eliminar",true, HttpStatus.INTERNAL_SERVER_ERROR);

        }
        return  new ResponseEntity<>(response, response.getStatus());
    }
}




