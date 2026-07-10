package com.qst.medical.entity;

import com.qst.medical.domain.DrugCompany;
//医药公司数据模型，用于对数据库操作
public class DrugCompanyEntity extends DrugCompany {
    private Long total;//插入储存返回插入后的总记录数

    public Long getTotal(){
        return total;
    }

    public void setTotal(Long total){
        this.total = total;
    }
}
