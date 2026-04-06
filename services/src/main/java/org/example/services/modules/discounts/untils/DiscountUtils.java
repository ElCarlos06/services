package org.example.services.modules.discounts.untils;

import org.example.services.kernel.BaseEntity;
import org.example.services.modules.discounts.Discount;
import org.example.services.modules.discounts.dtos.BasicDiscountDataDTO;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DiscountUtils {

    public static BasicDiscountDataDTO converEntityToDTO(Discount d){
        return new BasicDiscountDataDTO(
                d.getId(),
                d.getCode(),
                d.getDiscount(),
                d.isActive() ? "Porcentaje" : "cantidad",
                d.isActive()

        );
    }

    public static List<BasicDiscountDataDTO> converEntityListToDTO(List<Discount> list ){
        List<BasicDiscountDataDTO> dtoList = new ArrayList<>();

        for (Discount d: list){
            dtoList.add(converEntityToDTO(d));
        }
        return dtoList;
    }


    public static Discount converDTOToEntity(BasicDiscountDataDTO dto, Discount found){
        Discount d = new Discount();

        d.setDiscount(dto.getDiscount());
        d.setType(dto.getType().equalsIgnoreCase("Porcentaje"));
        if(dto != null){
            d.setId(dto.getId());
            d.setCode(found.getCode());
            d.setProduct(found.getProduct());
        }
        return d;
    }

    public static String generateCode(Discount d){
        LocalDateTime now = LocalDateTime.now();
        final String PREFIX = "Mena";
        return PREFIX + (now.getYear()) + "_" +
                String.format("%02d%02d%02d%02d%02d",
                        now.getMonthValue() ,
                        now.getDayOfMonth() ,
                        now.getHour() ,
                        now.getMinute() ,
                        now.getSecond()
                );
    }


}
