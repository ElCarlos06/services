package org.example.services.modules.brands.dtos;


public class BasicBrandDataDTO {
    private  long id;
    private String name;
    private String description;
    private String registryDate;

    public BasicBrandDataDTO() {
    }
    public BasicBrandDataDTO(String name, String description, String registryDate) {
        this.name = name;
        this.description = description;
        this.registryDate = registryDate;
    }

    public BasicBrandDataDTO(long id, String name, String description, String registryDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.registryDate = registryDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRegistryDate() {
        return registryDate;
    }

    public void setRegistryDate(String registryDate) {
        this.registryDate = registryDate;
    }
}
