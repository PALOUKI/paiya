package com.nitch_corp.paiya.Events.Application.mappers;


import com.nitch_corp.paiya.Events.Application.dtos.response.PurchasedTicketResponse;
import com.nitch_corp.paiya.Events.domain.model.PurchasedTicket;
import io.jsonwebtoken.lang.Assert;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PurchasedTicketMapper {


    public PurchasedTicketResponse toResponse(PurchasedTicket entity){
        Assert.notNull(entity , "entity null  to PurchasedTicket mapper");


        return PurchasedTicketResponse.builder()
                .ticketTrackingId(entity.getTicketTrackingId())
                .eventTrackingId(entity.getTicketTrackingId())
                .buyerName(entity.getBuyer().getFirstName() + " " + entity.getBuyer().getLastName())
                .prixUnitaire(entity.getTicketTemplate().getPrice())
                .eventTrackingId(entity.getTicketTemplate().getEvent().getTrackingId())
                .nombreTicketAchete(entity.getNumberOfTicketsBought())
                .prixTotal(entity.getTicketTemplate().getPrice() * entity.getNumberOfTicketsBought())
                .type(entity.getTicketTemplate().getType().toString())
                .qrCodeUrl(entity.getQrCodeUrl())
                .voucherCode(entity.getVoucherCode())
                .status(entity.getStatus().name())

                .build();
    }


        public List<PurchasedTicketResponse> toResponseList(List<PurchasedTicket> list){
            Assert.notNull(list  , "list null  to PurchasedTicket list in his mapper");


            return  list.stream()
                    .map(this::toResponse)
                    .toList() ;
        }


}
