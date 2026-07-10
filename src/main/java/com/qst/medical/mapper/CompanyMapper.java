package com.qst.medical.mapper;


import com.qst.medical.domain.DrugCompany;
import com.qst.medical.entity.DrugCompanyEntity;
import org.springframework.stereotype.Component;

import java.util.List;
/*医药公司数据库操作接口
添加医药公司模型查询以及按照id查询医药公司信息
 */

/*
添加医药公司添加方法，医药公司修改方法以及医药公司删除方法
 */

@Component
public interface CompanyMapper {
    /*获取所有医药公司信息，name不为空则模糊查询*/
    List<DrugCompany> getAllCompany(String name);

    /*根据id查找一个医药公司信息*/
    DrugCompany getCompanyById(Integer id);

    /*添加一个医药公司*/
    int saveCompany(DrugCompanyEntity company);
    /*根据id删除一个医药公司*/
    int deleteCompanyById(Integer id);
    /*根据id更新一个医药公司*/
    int updateCompanyById(DrugCompany company);
}

