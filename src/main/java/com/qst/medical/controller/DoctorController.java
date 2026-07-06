package com.qst.medical.controller;


//实现医师查询接口以及医师级别和诊治类型接口


import com.qst.medical.param.DoctorParam;
import com.qst.medical.service.DoctorService;
import com.qst.medical.util.Msg;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.security.RolesAllowed;

@Api(tags = "医师控制器类")
@RestController
@RequestMapping("/api/doctors")
@CrossOrigin

public class DoctorController {
    @Autowired
    private DoctorService doctorService;
    @RolesAllowed({"1","2"})
    @GetMapping(value = " ")
    public Msg getDoctorWithPage(DoctorParam param) {
        Msg doctorWithPage = doctorService.getDoctorWithPage(param);
        return doctorWithPage;
    }
    @RolesAllowed({"1","2"})
    @GetMapping("/info")
    public Msg getLevelAndType() {
        Msg levelAndType = doctorService.getLevelAndType();
        return levelAndType;
    }


    //实现医师添加、修改、删除以及重置密码接口
    @RolesAllowed({"1","2"})
    @PostMapping(value = " ")
    public Msg saveDoctor(@RequestBody @Validated DoctorParam param) {
        return doctorService.saveDoctor(param);
    }

    @RolesAllowed({"1"})
    @PutMapping("/{id}")
    public Msg updateDoctor(@PathVariable("id") Long id, @RequestBody DoctorParam param) {
        return doctorService.updateDoctor(id, param);
    }

    @RolesAllowed({"1"})
    @DeleteMapping("/delete/{id}")
    public Msg deleteDoctor(@PathVariable("id") Long id) {
        return doctorService.deleteDoctorById(id);
    }

    @RolesAllowed({"1"})
    @PutMapping("/reset/{id}")
    public Msg resetPwd(@PathVariable Long id) {
        return doctorService.resetPwd(id);
    }
}
