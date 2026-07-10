package com.qst.medical.model;

import com.qst.medical.domain.Doctor;
//医师数据模型类继承Doctor类，用于返回前端数据
public class DoctorModel extends Doctor {
    private String treatType;//诊治类型名称
    private String doctorLevel;//医师级别名称
    public String getTreatType() {
        return treatType;
    }
    public void setTreatType(String treatType) {
        this.treatType = treatType;
    }
    public String getDoctorLevel() {
        return doctorLevel;
    }
    public void setDoctorLevel(String doctorLevel) {
        this.doctorLevel = doctorLevel;
    }
}
