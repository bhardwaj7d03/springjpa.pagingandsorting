package com.codesminestechi.service;

public interface EmpService {
	void saveEmployess();
void getEmployeeData(int pageNo,int pageSize);
void getEmployeeByPaginationAndSorting(int PageNo,int pageSize,String sortFiled);
}
