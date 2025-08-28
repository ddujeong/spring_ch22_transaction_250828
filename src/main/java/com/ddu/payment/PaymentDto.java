package com.ddu.payment;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDto {
	
	private int pid;
	private int productid;
	private int quantity;
	private int payamount;
	
}
