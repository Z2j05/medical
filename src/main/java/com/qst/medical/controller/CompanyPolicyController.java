package com.qst.medical.controller;


import com.qst.medical.param.CompanyPolicyParam;
import com.qst.medical.service.CompanyPolicyService;
import com.qst.medical.util.Msg;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//实现分页查询医药公司信息接口
@Api(tags = "医药公司政策控制接口")
@RestController
@RequestMapping("/api/company_policys")
@CrossOrigin
public class CompanyPolicyController {
    @Autowired
    private CompanyPolicyService companyPolicyService;
    /**
     * 分页、关键字查询医药公司政策
     * @param param
     * @return
     */
    @GetMapping(value = "")
    public Msg getAllPolicyWithPage(CompanyPolicyParam param) {
        return companyPolicyService.getAllPolicyWithPage(param);
    }
}
