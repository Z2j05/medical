package com.qst.medical.param;

import com.qst.medical.domain.Doctor;
//医师查询参数类继承Doctor类，用于接收前端数据和查询条件
public class DoctorParam extends Doctor {
    private String pwd;//新增医师的密码
    public String getPwd() {
        return pwd;
    }
    public void setPwd(String pwd) {
        this.pwd = pwd;
    }
}
