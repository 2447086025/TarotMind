package com.gyp.tarotmind.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("draw_record")
@Schema(description = "抽牌结果记录")
public class DrawRecord {

    @TableId(type = IdType.AUTO)
    @Schema(description = "抽牌记录ID")
    private Long id;

    @Schema(description = "所属决策记录ID")
    private Long decisionId;

    @Schema(description = "抽中的塔罗牌ID")
    private Long cardId;

    @Schema(description = "牌位置（过去/现在/未来）")
    private String positionName;

    @Schema(description = "牌方向（正位/逆位）")
    private String orientation;

    @Schema(description = "显示顺序")
    private Integer sequenceNo;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
