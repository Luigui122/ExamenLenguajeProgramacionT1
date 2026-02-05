package dao;

import java.util.List;

import model.Habitación;

public interface HabitaciónDao {

	public void create(Habitación habitación);
	public void update(Habitación habitación);
	public void delete(Integer id);
	public Habitación find(Integer id);
	public List<Habitación> findAll();
}
