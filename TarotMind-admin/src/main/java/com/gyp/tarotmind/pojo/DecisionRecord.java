package com.gyp.tarotmind.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("decision_record")
@Schema(description = "AI决策分析记录")
public class DecisionRecord {

    @TableId(type = IdType.AUTO)
    @Schema(description = "决策记录ID")
    private Long id;

    @Schema(description = "所属会话ID")
    private Long conversationId;

    @Schema(description = "用户ID")
    private Long userId;

    @Schema(description = "使用的牌阵ID")
    private Long spreadId;

    @Schema(description = "用户提问内容")
    private String question;

    @Schema(description = "AI分析结果")
    private String aiAnswer;

    @Schema(description = "决策结果（建议进行/不建议/谨慎考虑）")
    private String decisionResult;

    @Schema(description = "AI分析置信度（0-100）")
    private Integer confidenceScore;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
