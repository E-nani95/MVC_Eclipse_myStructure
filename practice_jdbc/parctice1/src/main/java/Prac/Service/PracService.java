package Prac.Service;

import org.springframework.stereotype.Service;

import Prac.Dao.PracDao;
import Prac.Dto.PracDto;

@Service
public class PracService {
	private  PracDao pracDao;

	public PracService(PracDao pracDao) {
		this.pracDao = pracDao;
	}
	
	public void insert(PracDto pracDto) {
		pracDao.Insert(pracDto);
	} 
	
	public PracDto Select(PracDto pracDto) {
		return pracDao.Select(pracDto);
	}
	
	public void delete(PracDto pracDto) {
		pracDao.Delete(pracDto);
	}
	
	public void update(PracDto pracDto) {
		pracDao.Update(pracDto);
	}
	
	

}
