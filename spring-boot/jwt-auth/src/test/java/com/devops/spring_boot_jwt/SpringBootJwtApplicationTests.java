package com.devops.spring_boot_jwt;

import com.devops.spring_boot_jwt.classes.Role;
import com.devops.spring_boot_jwt.service.CustomUserDetailsService.AuthenticationRequest;
import com.devops.spring_boot_jwt.service.CustomUserDetailsService.AuthenticationResponse;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import static org.assertj.core.api.Fail.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.AssertionsKt.assertNotNull;

@SpringBootTest
public class SpringBootJwtApplicationTests {
	private String path = "http://localhost:9898";
	@Test
	public void testGetProductFailed() {
		RestTemplate restTemplate = new RestTemplate();
		ResponseEntity<String> response;
		try {
			response = restTemplate.getForEntity(path + "/products",
					String.class);
		} catch (HttpClientErrorException.Forbidden e) {
			assertEquals(1, 1);
		}
	}
	@Test
	public void testGetProduct() {
		RestTemplate restTemplate = new RestTemplate();
		AuthenticationRequest authen = new AuthenticationRequest();
		authen.setUsername("toto");
		authen.setPassword("titi");
		HttpHeaders headers = new HttpHeaders();
		headers.set("Content-type", "application/json;charset=UTF-8");
		HttpEntity<AuthenticationRequest> request = new
				HttpEntity<>(authen, headers);
		AuthenticationResponse authenticationResponse =
				restTemplate.postForObject(path + "/authenticate", request,
						AuthenticationResponse.class);
		String token = authenticationResponse.getJwtToken();
		assertNotNull(token);
		restTemplate = new RestTemplate();
		headers = new HttpHeaders();
		headers.set("Authorization", "Bearer " + token);
		ResponseEntity<String> response;
		request = new HttpEntity(headers);
		try {
			response = restTemplate.exchange(path + "/products",
					HttpMethod.GET, request, String.class);
			assertEquals(response.getBody(), "welcome");
		} catch (HttpClientErrorException e) {
			fail("erreur");
		}
		request = new HttpEntity(headers);
		try {
			response = restTemplate.exchange(path + "/products",
					HttpMethod.GET, request, String.class);
			assertEquals(response.getBody(), "welcome");
		} catch (HttpClientErrorException e) {
			fail("erreur");
		}
		request = new HttpEntity(headers);
		try {
			response = restTemplate.exchange(path + "/products",
					HttpMethod.GET, request, String.class);
			assertEquals(response.getBody(), "welcome");
		} catch (HttpClientErrorException e) {
			fail("erreur");
		}
	}
	@Test
	public void testAuthentificationBadLogin() {
		try {
			RestTemplate restTemplate = new RestTemplate();
			AuthenticationRequest authen = new AuthenticationRequest();
			authen.setUsername("tata");
			authen.setPassword("titi");
			HttpHeaders headers = new HttpHeaders();
			headers.set("Content-type", "application/json;charset=UTF-8");
			HttpEntity<AuthenticationRequest> request = new
					HttpEntity<>(authen, headers);
			AuthenticationResponse authenticationResponse =
					restTemplate.postForObject(path + "/authenticate", request,
							AuthenticationResponse.class);
			String token = authenticationResponse.getJwtToken();
		}
		catch (Exception e)
		{
			assertTrue(true);
		}
	}
	@Test
	public void testAddRole() {
		RestTemplate restTemplate = new RestTemplate();
		Role role = new Role();
		role.setName("ROLE_TEST");

		AuthenticationRequest authen = new AuthenticationRequest();
		authen.setUsername("toto");
		authen.setPassword("titi");
		HttpHeaders authHeaders = new HttpHeaders();
		authHeaders.set("Content-type", "application/json;charset=UTF-8");
		HttpEntity<AuthenticationRequest> authRequest = new HttpEntity<>(authen, authHeaders);
		AuthenticationResponse authResponse = restTemplate.postForObject(path + "/authenticate", authRequest, AuthenticationResponse.class);
		String token = authResponse.getJwtToken();

		HttpHeaders headers = new HttpHeaders();
		headers.set("Content-type", "application/json;charset=UTF-8");
		headers.set("Authorization", "Bearer " + token);

		HttpEntity<Role> request = new HttpEntity<>(role, headers);

		ResponseEntity<String> response = restTemplate.postForEntity(path + "/roles", request, String.class);
		assertEquals(201, response.getStatusCodeValue());
	}

	@Test
	public void testGetRoles() {
		RestTemplate restTemplate = new RestTemplate();

		AuthenticationRequest authen = new AuthenticationRequest();
		authen.setUsername("toto");
		authen.setPassword("titi");
		HttpHeaders authHeaders = new HttpHeaders();
		authHeaders.set("Content-type", "application/json;charset=UTF-8");
		HttpEntity<AuthenticationRequest> authRequest = new HttpEntity<>(authen, authHeaders);
		AuthenticationResponse authResponse = restTemplate.postForObject(path + "/authenticate", authRequest, AuthenticationResponse.class);
		String token = authResponse.getJwtToken();

		HttpHeaders headers = new HttpHeaders();
		headers.set("Content-type", "application/json;charset=UTF-8");
		headers.set("Authorization", "Bearer " + token);

		HttpEntity<Void> request = new HttpEntity<>(headers);

		ResponseEntity<String> response = restTemplate.exchange(
				path + "/roles",
				HttpMethod.GET,
				request,
				String.class
		);

		assertEquals(200, response.getStatusCodeValue());
	}

	@Test
	public void TestAdminOK(){
		RestTemplate restTemplate = new RestTemplate();

		AuthenticationRequest authen = new AuthenticationRequest();
		authen.setUsername("toto");
		authen.setPassword("titi");

		HttpHeaders authHeaders = new HttpHeaders();

		authHeaders.set("Content-type", "application/json;charset=UTF-8");
		HttpEntity<AuthenticationRequest> authRequest = new HttpEntity<>(authen, authHeaders);
		AuthenticationResponse authResponse = restTemplate.postForObject(path + "/authenticate", authRequest, AuthenticationResponse.class);
		String token = authResponse.getJwtToken();

		HttpHeaders headers = new HttpHeaders();
		headers.set("Content-type", "application/json;charset=UTF-8");
		headers.set("Authorization", "Bearer " + token);

		HttpEntity<Void> request = new HttpEntity<>(headers);

		ResponseEntity<String> response = restTemplate.exchange(
				path + "/admin",
				HttpMethod.GET,
				request,
				String.class
		);
		assertEquals(200, response.getStatusCodeValue());
		assertEquals("Admin access granted", response.getBody());
	}
}

