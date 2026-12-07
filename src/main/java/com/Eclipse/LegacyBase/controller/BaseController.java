package com.Eclipse.LegacyBase.controller;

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
		
		testDto.setId("test");
		
		return "home";
	}
	
}