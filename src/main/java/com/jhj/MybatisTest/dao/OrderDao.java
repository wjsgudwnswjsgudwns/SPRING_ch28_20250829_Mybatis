package com.jhj.MybatisTest.dao;

import java.util.List;

import com.jhj.MybatisTest.dto.UserOrderDto;

public interface OrderDao {

	public List<UserOrderDto> userOrderListDao(String userid); // 한 명의 유저가 주문한 리스트
}
