package payroll;




import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeController {
     private final EmployeRepository repository;

     public EmployeController(EmployeRepository repository) {
         this.repository = repository;
     }

     @GetMapping("/employes")
     List<Employe> all() {
         return repository.findAll();
     }

     @PostMapping("/employes/{id}")
    Employe newEmploye(@RequestBody Employe newEmploye) {
        return repository.save(newEmploye);
    }

    @GetMapping("/employes/{id}")
    Employe one(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeNotFoundException(id));
    }
    @PutMapping("/employes/{id}")
    Employe replaceEmploye(@RequestBody Employe newEmploye, @PathVariable Long id) {
        return repository.findById(id)
                .map(employe -> {
                    employe.setName(newEmploye.getName());
                    employe.setRole(newEmploye.getRole());
                    return repository.save(employe);
                })
                .orElseGet(() -> {
                    newEmploye.setId(id);
                    return repository.save(newEmploye);
                });
    }
    @DeleteMapping("/employes/{id}")
    void deleteEmploye(@PathVariable Long id) {
        repository.deleteById(id);
    }

}
