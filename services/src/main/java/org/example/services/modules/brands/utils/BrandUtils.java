package org.example.services.modules.brands.utils;

import org.example.services.modules.brands.Brand;
import org.example.services.modules.brands.dtos.BasicBrandDataDTO;

import java.util.ArrayList;
import java.util.List;

public class BrandUtils {

    public static BasicBrandDataDTO entityBrandToDTO(Brand b){
        return new BasicBrandDataDTO(
                b.getId(),
                b.getName(),
                b.getDescription(),
                b.getRegistryDate()
        );
    }

    public static List<BasicBrandDataDTO>  entityListToDTOLIst(List<Brand> l){
        List<BasicBrandDataDTO> list = new ArrayList<>();

        for(Brand b: l){
            list.add(entityBrandToDTO(b));
        }

        return list;

    }
    public static Brand covertDTOToEntity(BasicBrandDataDTO dto, Brand found) {
        Brand b = new Brand();

        // Agrega la información básica de la entidad
        b.setName(dto.getName());
        b.setDescription(dto.getDescription());
        b.setRegistryDate(dto.getRegistryDate());

        // Validamos que el ID no sea nulo antes de setearlo
        if (dto.getId() != null) {
            b.setId(dto.getId());
        }

        // Para evitar un NullPointerException, verificamos que 'found' también exista
        if (dto.getId() != null && found != null) {
            b.setProducts(found.getProducts());
        }

        return b;
    }

}
