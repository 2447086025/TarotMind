package com.gyp.tarotmind.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("tarot_card")
@Schema(description = "塔罗牌信息")
public class TarotCard {

    @TableId(type = IdType.AUTO)
    @Schema(description = "塔罗牌ID")
    private Long id;

    @Schema(description = "中文名称")
    private String nameCn;

    @Schema(description = "英文名称")
    private String nameEn;

    @Schema(description = "牌类型（大阿尔卡纳/小阿尔卡纳）")
    private String type;

    @Schema(description = "所属牌组（权杖/圣杯/宝剑/星币）")
    private String suit;

    @Schema(description = "牌序号")
    private Integer numberNo;

    @Schema(description = "正位含义")
    private String uprightMeaning;

    @Schema(description = "逆位含义")
    private String reversedMeaning;

    @Schema(description = "关键词（逗号分隔）")
    private String keywords;

    @Schema(description = "塔罗牌图片路径")
    private String imageUrl;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
