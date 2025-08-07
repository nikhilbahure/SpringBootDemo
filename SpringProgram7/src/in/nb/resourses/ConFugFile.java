package in.nb.resourses;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.nb.beans.Address;
import in.nb.beans.Student;

@Configuration
public class ConFugFile {
    
	  @Bean
	  public Address adrObj() {
		  
		  Address adr =new Address();
		  adr.setHouseno(134);
		  adr.setCity("Pune");
		  adr.setPin(233223);
		  return adr;
	  }
	  
	  @Bean
	  public Student stdObj() {
		  
		  Student std =new Student();
		  
		  std.setName("Nikhl");
		  std.setRollno(32);
		  //std.setAddress(adrObj());
		  
		  return std;
	  }
}
