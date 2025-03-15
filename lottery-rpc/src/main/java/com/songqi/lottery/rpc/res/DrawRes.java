package com.songqi.lottery.rpc.res;

import com.songqi.lottery.common.Result;
import com.songqi.lottery.rpc.dto.AwardDTO;

import java.io.Serializable;

/**
 * Date:2025/3/16
 * Author：songqi
 * Description: 抽奖结果
 */
public class DrawRes extends Result implements Serializable {

    private AwardDTO awardDTO;

    public DrawRes(String code, String info) {
        super(code, info);
    }

    public AwardDTO getAwardDTO() {
        return awardDTO;
    }

    public void setAwardDTO(AwardDTO awardDTO) {
        this.awardDTO = awardDTO;
    }

}
