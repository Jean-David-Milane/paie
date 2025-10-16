package payroll;

 public class EmployeNotFoundException extends RuntimeException {
     EmployeNotFoundException(Long id){
         super("Employe not found with id " + id);
     }
}
