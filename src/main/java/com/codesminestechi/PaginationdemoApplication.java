package com.codesminestechi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.codesminestechi.service.EmpService;

@SpringBootApplication
public class PaginationdemoApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx =SpringApplication.run(PaginationdemoApplication.class, args);
		EmpService serv=ctx.getBean(EmpService.class);
		//serv.saveEmployess();
		//serv.getEmployeeData(0,3);
		serv.getEmployeeByPaginationAndSorting(0, 3, "name");
	}

}
