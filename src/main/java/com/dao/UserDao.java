package com.dao;

import javax.security.auth.Destroyable;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class UserDao implements InitializingBean,DisposableBean
{
	
//	public void init()
//	{
//		System.out.println("Getting DB Connection");
//	}
	
	public void getData()
	{
		System.out.println("Getting The Data From The DB");
	}
	
	public void destroy()
	{
		System.out.println("Destroye The DB Connection");
	}

	@Override
	public void afterPropertiesSet() throws Exception 
	{
		System.out.println("Getting DB Connection");
		
	}

}
