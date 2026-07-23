package com.sagar.SecurityProject1.service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtTokenService {
	
	
	 private String secretKey;
	 public JwtTokenService() {
		 this.secretKey=getThesecretKey();
			 
		 }
		 
	 
	
	private String getThesecretKey() {
		
		try {
			KeyGenerator key =KeyGenerator.getInstance("HmacSHA256");
			SecretKey secret = key.generateKey();
			return Base64.getEncoder().encodeToString(secret.getEncoded());
		}
		catch(Exception e) {
			throw new RuntimeException("error genreting key");
			
		}
	}

	public String generateToken(String name ) {
		Map<String , Object> claims= new HashMap<String, Object>();
		return Jwts.builder()
				.setClaims(claims)
				.setSubject(name)
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis()+180000))
				.signWith(getKey(),SignatureAlgorithm.HS256).compact();
		
		
	}

	private Key getKey() {
		
		byte []b = Decoders.BASE64.decode(secretKey);
	
		return Keys.hmacShaKeyFor(b);
	}



	public String extractUserName(String token) {
		
	
		return extractClaim(token,Claims::getSubject);
	}
	
	



	private <T> T extractClaim(String token,Function<Claims,T> claimResolver) {
		System.out.println("Token in extrect claim"+token);
		final Claims claims=extractAllClaims(token);
		System.out.println("claims"+claims);
		return claimResolver.apply(claims);
		
		
		
	}



	private Claims extractAllClaims(String token) {
		System.out.println("token is extract all claims "+token);
		return Jwts.parserBuilder()
				.setSigningKey(getKey())
				.build()
				.parseClaimsJws(token).getBody();
				
			
	}

	public Boolean validateToken(String token, UserDetails userDetails) {
		final String userName=extractUserName(token);
		
			return (userName.equals(userDetails.getUsername())&& !isTokenExpired(token));
		}



		private boolean isTokenExpired(String token) {
		System.out.println("token is ex");
			return extractExpiration(token).before(new Date());
		}

		private Date extractExpiration(String token) {
		
			return extractClaim(token,Claims::getExpiration);
		}


}
