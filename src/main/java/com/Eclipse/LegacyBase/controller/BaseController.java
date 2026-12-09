package com.Eclipse.LegacyBase.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.Eclipse.LegacyBase.domain.BaseDTO;
import com.Eclipse.LegacyBase.service.BaseService;

@Controller
public class BaseController {
	
	private static final Logger logger = LoggerFactory.getLogger(BaseController.class);
	
	@Autowired
	private BaseService baseService;

	@RequestMapping(value = "/test", method = RequestMethod.GET)
	public String home(Locale locale, Model model) {
		BaseDTO testDto = new BaseDTO();
		testDto.setId("test");
		testDto = baseService.getUserInfo(testDto);		
		
		return "home";
	}
	
	@RequestMapping(value = "/test2", method = RequestMethod.GET)
	public String home2(Locale locale, Model model) {
	    BaseDTO testDto = new BaseDTO();

	    Connection conn = null; // DB 연결 객체
	    PreparedStatement pstmt = null;  // SQL 작성 및 파라미터 설정
	    ResultSet rs = null; // Select 결과 저장

	    try {
	        // DB 연결, DriverManager : DB 연결 관리
	        conn = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3306/legacy_base?serverTimezone=UTC&characterEncoding=UTF-8",
	            "root",
	            "1234"
	        );

	        // SQL 작성
	        String sql = "SELECT * FROM login_info WHERE id = ?";

	        pstmt = conn.prepareStatement(sql);
	        pstmt.setString(1, "test");

	        // SQL 실행
	        rs = pstmt.executeQuery();

	        // 조회 결과 DTO에 저장, rs.next로 한 줄 씩 확인
	        if (rs.next()) {
	            testDto.setId(rs.getString("id"));
	            testDto.setPw(rs.getString("pw"));
	            testDto.setName(rs.getString("name"));
	            testDto.setPhone(rs.getString("phone"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();

	    } finally {

	        try {
	            if (rs != null) rs.close();
	            if (pstmt != null) pstmt.close();
	            if (conn != null) conn.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    return "home";
	}
	
}