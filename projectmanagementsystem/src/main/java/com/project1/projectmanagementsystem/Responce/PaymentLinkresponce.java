package com.project1.projectmanagementsystem.Responce;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentLinkresponce {

    private String payment_link_url;

    private String payment_link_id;

}
