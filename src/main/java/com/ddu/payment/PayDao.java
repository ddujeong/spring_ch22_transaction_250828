package com.ddu.payment;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PayDao {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	// 결제 내역 DB에 저장하는 메서드
	public void insertPayment(int productid, int quantity, int payamount) {
		String sql = "INSERT INTO payment(productid,quantity, payamount) VALUES(?,?,?)";
		
		jdbcTemplate.update(sql,productid, quantity, payamount );
	}
	// 결제 내역에 따라 재고 차감하는 메서드 저장하는 메서드
	public void reduceStock(int productid, int quantity) {
		String sql = "UPDATE product SET pstock= pstock - ? WHERE productid=?";
			
		int result = jdbcTemplate.update(sql,quantity, productid );
		// 값을 받아서 예외처리를 하기 위해서 (업데이트가 완료된 레코드 수가 반환 , 실패->0 성공->1)
		if(result == 0) {
			throw new RuntimeException("상품 재고 수량 에러!");
		}
	} 
	
}
