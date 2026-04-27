package com.demo.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAUtil {
	private static EntityManagerFactory factory;   //declaration
	private static EntityManager entity;
	
	static {                                       //initialization
		factory=Persistence.createEntityManagerFactory("keerthi");
	}
	
	public static EntityManager getEntityManager()
	{
		if(entity==null || !entity.isOpen())
		{
			entity=factory.createEntityManager();
		}
		return entity;
	}
	
	
	//static block, main method, instance method,instcnae block 
}
