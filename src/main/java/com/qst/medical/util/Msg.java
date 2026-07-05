package com.qst.medical.util;


import java.util.HashMap;
import java.util.Map;

/**用于封装返回结果，其中包括了响应状态码和响应消息
*响应成功的标识和响应数据
*并实现了创建成功、失败响应以及添加响应数据等方法
*/
public class Msg {
    /**响应状态码*/
    private Integer code;
    /**响应消息*/
    private String message;
    /**响应是否成功的标识*/
    private Boolean success;
    /**响应数据*/
    private Map<String, Object> data = new HashMap<>();

    //get/set方法以及其他方法
    public Msg() {
    }
    public Integer getCode(){
        return code;
    }
    public void setCode(Integer code) {
        this.code = code;
    }
    public String getMessage(){
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public Boolean getSuccess(){
        return success;
    }
    public void setSuccess(Boolean success) {
        this.success = success;
    }
    public Map<String, Object> getData(){
        return data;
    }
    public void setData(Map<String, Object> data) {
        this.data = data;
    }
    public static Msg success(){
        Msg msg = new Msg();
        msg.setCode(20000);
        msg.setMessage("响应成功");
        msg.setSuccess(true);
        return msg;
    }
    public static Msg fail(){
        Msg msg = new Msg();
        msg.setCode(10000);
        msg.setMessage("响应失败");
        msg.setSuccess(false);
        return msg;
    }
    public Msg data(String key, Object value){
        this.data.put(key, value);
        return this;
    }
    public Msg code(Integer code){
        this.code = code;
        return this;
    }
    public Msg mess(String str){
        this.setMessage(str);
        return this;
    }
}
