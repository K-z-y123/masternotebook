package org.example.helloworld.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseModel {
    //响应状态码
    private int code;//-1:请求失败 1;请求成功 -9:token过期
    private String message;;//告诉前台出了什么问题
    private Object data;//响应的数据内容
}
