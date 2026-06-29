package com.gyp.tarotmind.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("tarot_spread")
@Schema(description = "塔罗牌阵信息")
public class TarotSpread {

    @TableId(type = IdType.AUTO)
    @Schema(description = "牌阵ID")
    private Long id;

    @Schema(description = "牌阵名称")
    private String name;

    @Schema(description = "牌阵说明")
    private String description;

    @Schema(description = "牌阵所需牌数量")
    private Integer cardCount;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
