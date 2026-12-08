package com.codesminestechi.serviceimpln;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.codesminestechi.entities.Myemployee;
import com.codesminestechi.repo.EmpRepo;
import com.codesminestechi.service.EmpService;

@Service
public class EmpServiceimpl implements EmpService {

    @Autowired
    private EmpRepo repo;

    @Override
    public void saveEmployees() {
        List<Myemployee> emps = Arrays.asList(
                new Myemployee("ajgit", "pqune", 152),
                new Myemployee("ajggit", "pune", 1872),
                new Myemployee("ajhit", "pwune", 109872),
                new Myemployee("ajgit", "puhne", 1982),
                new Myemployee("ajgyit", "puhene", 13332),
                new Myemployee("ajfgit", "pupone", 1576809772),
                new Myemployee("aewjit", "punlkke", 1092),
                new Myemployee("ajuikit", "pwrune", 19782),
                new Myemployee("ajytit", "poiuune", 176782),
                new Myemployee("ajuyit", "pupone", 19562),
                new Myemployee("ajqgit", "pupzcvvnne", 1876772)
        );
        repo.saveAll(emps);
    }

    @Override
    public void getEmployeeData(int pageNo, int pageSize) {
        Pageable pageable = PageRequest.of(pageNo, pageSize);
        Page<Myemployee> page = repo.findAll(pageable);
        System.out.println("page information...");
        System.out.println("total pages " + page.getTotalPages());
        System.out.println("Page number " + page.getNumber());
        System.out.println("total elements " + page.getTotalElements());
        List<Myemployee> emp = page.getContent();
        emp.forEach(e -> System.out.println(e.getName()));
    }
    @Override
    public void getEmployeeByPaginationAndSorting(int pageNo,int pageSize,String columName) {
    	Pageable Pageable = PageRequest.of(pageNo, pageSize,Sort.by(columName).ascending());
    	Page<Myemployee> page= repo.findAll(Pageable);
    	List<Myemployee> emp=page.getContent();
    	emp.forEach(e -> System.out.println(e.getName()+" " +e.getCity()));
    }
}