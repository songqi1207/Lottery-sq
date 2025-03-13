package com.songqi.lottery.rpc.res;

import com.songqi.lottery.rpc.dto.ActivityDto;
import com.songqi.lottery.common.Result;
import lombok.Data;

import java.io.Serializable;

/**
 * Date:2025/3/13
 * Author：songqi
 * Description:活动响应结果
 */
@Data
public class ActivityRes implements Serializable {
    private Result result;
    private ActivityDto activity;

    public ActivityRes(Result result) {
        this.result = result;
    }

    public ActivityRes(Result result, ActivityDto activity) {
        this.result = result;
        this.activity = activity;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    public ActivityDto getActivity() {
        return activity;
    }

    public void setActivity(ActivityDto activity) {
        this.activity = activity;
    }

}
