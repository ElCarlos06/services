package org.example.services.modules.brands;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import org.example.services.kernel.BaseEntity;
import org.example.services.modules.products.Product;

import java.util.List;

@Entity
@Table(name = "brand")
public class Brand extends BaseEntity {

    @Column(name = "name",nullable = false)
    private  String name;
    @Column(name = "registry_date", nullable = false)
    private  String registryDate;

    @Column(name = "description", columnDefinition = "TEXT")
    private  String description;

    @OneToMany(mappedBy = "brand")
    @JsonIgnore
    private List<Product> products;

    public Brand() {

    }

    public Brand(String name, String registryDate, String description) {
        this.name = name;
        this.registryDate = registryDate;
        this.description = description;
    }

    public Brand(Long id, String name, String description, String registryDate, List<Product> products) {
        super(id);
        this.name = name;
        this.description = description;
        this.registryDate = registryDate;
        this.products = products;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegistryDate() {
        return registryDate;
    }

    public void setRegistryDate(String registryDate) {
        this.registryDate = registryDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public Brand(String name, String registryDate, String description, List<Product> products) {
        this.name = name;
        this.registryDate = registryDate;
        this.description = description;
        this.products = products;
    }
}
