package klu.controller;

//import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.model.Users;
import klu.model.UsersManager;

@RestController
@RequestMapping("users")

@CrossOrigin("http://localhost:8084/")
public class UsersController {
	@Autowired
	UsersManager UM;
	
	@PostMapping("signup")
	public Map<String, String> signup(@RequestBody Users U) {
		return UM.signup(U);
	}
	
	@PostMapping("signin")
	public Map<String, String> signin(@RequestBody Users U) {
		return UM.signin(U);
	}
	
	@GetMapping("uinfo")
	public Map<String, String> uinfo(@RequestHeader(name="jwttoken") String token){
		return UM.uinfo(token);
	}
	
	@GetMapping("captcha")
	public Map<String, String> captcha(){
		return UM.generateCaptcha();
//		Map<String, String> response=new HashMap<String, String>();
//		try {
//			response= UM.generateCaptcha();
//		} catch (Exception e) {
//			response.put("code", "401");
//			response.put("msg",e.getMessage());
//		}
//		return response;
	}
}
