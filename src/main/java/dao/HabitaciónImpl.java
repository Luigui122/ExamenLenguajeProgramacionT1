package dao;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import model.Habitación;


public class HabitaciónImpl implements HabitaciónDao {

	EntityManagerFactory factory;
	EntityManager em;
	
	 public HabitaciónImpl() {
			super();
			factory=Persistence.createEntityManagerFactory("T1");
			em=factory.createEntityManager();
			
	}
		
	
	@Override
	public void create(Habitación habitación) {
	
		try {
			
			em.getTransaction().begin();
			em.persist(habitación);
			em.getTransaction().commit();
			
			}
			
			catch (Exception e) {
				
			em.getTransaction().rollback();
				
			}
			
		
	}

	@Override
	public void update(Habitación habitación) {
	
	try {
			
			em.getTransaction().begin();
			em.merge(habitación);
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
	public Habitación find(Integer id) {
		
		return em.find(Habitación.class,id);
	}

	@Override
	public List<Habitación> findAll() {
		
		
		Query query=em.createNamedQuery("Rol.Habitación");
		List<Habitación> lista;
		try {
			lista=query.getResultList();
		}
		
		catch (Exception e) {
			lista=null;
		}
		return lista;
	}
	}
	
	
	


