package com.ddu.payment;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PayController {
	
	@Autowired
	PayService payService;
	
	@RequestMapping(value = "/pay")
	public String pay() {
		return "pay";
	}
	@RequestMapping(value = "/payOk")
	public String payOk(HttpServletRequest request, Model model) {
		
		int productid = Integer.parseInt(request.getParameter("productid")) ;
		int quantity =Integer.parseInt( request.getParameter("quantity"));
		
		PayDao payDao = new PayDao();
		payDao.insertPayment(productid, quantity, quantity*1000);
		payDao.reduceStock(productid, quantity);
		
		payService.processPayment(productid, quantity);
		
		return "payOk";
	}
}
