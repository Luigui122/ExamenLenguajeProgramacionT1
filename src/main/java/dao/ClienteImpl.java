package dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import model.Cliente;


public class ClienteImpl implements ClienteDao{

	EntityManagerFactory factory;
	EntityManager em;
	
	public  ClienteImpl() {
		super();
		factory=Persistence.createEntityManagerFactory("T1");
		em=factory.createEntityManager();
		
	}
	
	@Override
	public void create(Cliente cliente) {
	
	try {
			
			em.getTransaction().begin();
			em.persist(cliente);
			em.getTransaction().commit();
			
			}
			
			catch (Exception e) {
				
			em.getTransaction().rollback();
				
			}
	}

	@Override
	public void update(Cliente cliente) {
	
	try {
			
			em.getTransaction().begin();
			em.merge(cliente);
			em.getTransaction().commit();
			
			}
			
			catch (Exception e) {
				
			em.getTransaction().rollback();
				
			}
		
		
	}

	@Override
	public void delete(Integer id) {
	try {
			
			em.getTransaction().begin();
			em.remove(id);
			em.getTransaction().commit();
			
			}
			
			catch (Exception e) {
				
			em.getTransaction().rollback();
				
			}
		
	}

	@Override
	public Cliente find(Integer id) {
		return em.find(Cliente.class,id);
	}

	@Override
	public List<Cliente> findAll() {
		Query query=em.createNamedQuery("Cliente.findAll");
		List<Cliente> lista;
		try {
			lista=query.getResultList();
		}
		
		catch (Exception e) {
			lista=null;
		}
		return lista;
	}
	
	

}
