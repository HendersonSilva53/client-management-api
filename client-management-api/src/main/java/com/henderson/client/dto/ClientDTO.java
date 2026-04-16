package com.henderson.client.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.henderson.client.entities.Client;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@JsonPropertyOrder({"id", "name", "cpf", "income", "birthDate", "children"})
public class ClientDTO {

    private Long id;

    @Size(min = 5, max = 80, message = "Nome precisa ter de 5 a 80 caracteres")
    @NotBlank(message = "Campo requerido")
    private String name;

    @NotBlank(message = "CPF é obrigatório")
    @Size(min = 11,max = 11, message = "CPF deve conter 11 digitos")
    private String cpf;

    @PositiveOrZero(message = "O valor deve ser positivo ou 0")
    private Double income;

    @PastOrPresent(message = "Não pode ser data futura")
    private LocalDate birthDate;

    @PositiveOrZero(message = "O valor deve ser positivo ou 0")
    private Integer children;

    public ClientDTO(){
    }

    public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children){
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }

    public ClientDTO(Client entity){
        id = entity.getId();
        name = entity.getName();
        cpf = entity.getCpf();
        income = entity.getIncome();
        birthDate = entity.getBirthDate();
        children = entity.getChildren();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Double getIncome() {
        return income;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer getChildren() {
        return children;
    }
}
