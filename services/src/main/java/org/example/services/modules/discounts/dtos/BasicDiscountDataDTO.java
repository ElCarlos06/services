package org.example.services.modules.discounts.dtos;

public class BasicDiscountDataDTO {
    private Long id;
    private String code;
    private double discount;
    private String type;
    private boolean active;

    public BasicDiscountDataDTO() {
    }

    public BasicDiscountDataDTO(Long id, String code, double discount, String type, boolean active) {
        this.id = id;
        this.code = code;
        this.discount = discount;
        this.type = type;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
