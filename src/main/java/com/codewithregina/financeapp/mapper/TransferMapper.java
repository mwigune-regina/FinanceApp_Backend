package com.codewithregina.financeapp.mapper;

import com.codewithregina.financeapp.dtos.TransferRequestDTO;
import com.codewithregina.financeapp.dtos.TransferResponseDTO;
import com.codewithregina.financeapp.entity.TransferEntity;
import com.codewithregina.financeapp.entity.TransferType;

import java.math.BigDecimal;

public class TransferMapper {

    public static TransferEntity toEntity(TransferRequestDTO dto) {
        TransferEntity entity = new TransferEntity();
        
        entity.setAmount(dto.getAmount());
        entity.setMerchant(dto.getMerchant());
        entity.setDescription(dto.getDescription());

        if (dto.getType() != null && !dto.getType().isEmpty()) {
            entity.setType(TransferType.valueOf(dto.getType().toUpperCase()));
        }

        return entity;
    }

    public static TransferResponseDTO toDto(TransferEntity entity) {
        TransferResponseDTO dto = new TransferResponseDTO();

        dto.setId(entity.getId());
        
        dto.setAmount(entity.getAmount());
        dto.setMerchant(entity.getMerchant());
        dto.setDescription(entity.getDescription());

        if (entity.getType() != null) {
            dto.setType(entity.getType().name());
        }

        return dto;
    }
}