package service;

import entity.computer;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import repository.computerRepository;

import java.util.List;

public class computerService {
    private computerRepository repository = new computerRepository();


    public List<computer> getComputerList() {
        return repository.getComputerList();
    }


    public void insertComputer(computer computer) {
    repository.insertComputer(computer);
    }

    public computer getFindById(Long id) {
      return   repository.getFindById(id);
    }

    public void updateComputer(computer computer) {
   repository.getUpdateComputer(computer);
    }

    public void deleteComputer(Long id) {
        repository.getDeleteComputer(id);
    }
}
