package com.qst.medical.model;
//用于登入成功时返回前端的账号信息，其中包括realname和utype
public class AccountInfoModel {
    private String realname;
    private String utype;

    public String getRealname() {
        return realname;
    }
    public void setRealname(String realname) {
        this.realname = realname;
    }
    public String getUtype() {
        return utype;
    }
    public void setUtype(String utype) {
        this.utype = utype;
    }
}
