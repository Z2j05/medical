package com.qst.medical.controller;


import com.github.pagehelper.PageInfo;
import com.qst.medical.service.CompanyService;
import com.qst.medical.util.Msg;
import com.qst.medical.domain.DrugCompany;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Api(tags = "医药公司信息控制器")
@RestController
@RequestMapping("/api/companys")
@CrossOrigin
public class CompanyController {
    @Autowired
    private CompanyService companyService;
    /**
     * 获取所有医药公司信息并分页，name不为空则模糊查询
     *      * @param name 公司名称
     *      * @param pn 页码
     *      * @param size 每页数量
     *      * @return 分页信息
     */
    @GetMapping(value = {"/{pn}/{size}",""})
    public Msg getCompanyWithPage(@PathVariable(value = "pn",required = false) Integer pn, @PathVariable(value = "size",required = false) Integer size, @RequestParam(required = false) String name){
        PageInfo<DrugCompany> info = companyService.getCompanyWithPage(pn, size, name);
        if(info != null){
            return Msg.success().data("pageInfo",info);
        }
        return Msg.fail();
    }


    /**
     * 根据id查找一个医药公司信息
     * @param id 公司ID
     * @return 医药公司信息
     */
    @GetMapping("{id}")
    public Msg getCompanyById(@PathVariable("id") Integer id){
        Msg msg = companyService.getCompanyById(id);
        return msg;
    }
}
