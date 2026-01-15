package org.jeecg.modules.m2.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;
import org.jeecg.common.constant.ProvinceCityArea;
import org.jeecg.common.util.SpringContextUtils;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecg.common.aspect.annotation.Dict;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @Description: m2面试记录
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Schema(description="m2面试记录")
@Data
@TableName("m2_interview")
public class M2Interview implements Serializable {
    private static final long serialVersionUID = 1L;

	/**主键*/
	@TableId(type = IdType.ASSIGN_ID)
    @Schema(description = "主键")
    private java.lang.String id;
	/**岗位id*/
	@Excel(name = "岗位id", width = 15)
    @Schema(description = "岗位id")
    private java.lang.String recruitmentId;
	/**应聘id*/
	@Excel(name = "应聘id", width = 15)
    @Schema(description = "应聘id")
    private java.lang.String applicationId;
	/**虚拟面试官id*/
	@Excel(name = "虚拟面试官id", width = 15)
    @Schema(description = "虚拟面试官id")
    private java.lang.String interviewerId;
	/**报告id*/
	@Excel(name = "报告id", width = 15)
    @Schema(description = "报告id")
    private java.lang.String reportId;
	/**面试状态*/
	@Excel(name = "面试状态", width = 15)
    @Schema(description = "面试状态")
    private java.lang.String interviewState;
	/**面试归档数据文件*/
	@Excel(name = "面试归档数据文件", width = 15)
    @Schema(description = "面试归档数据文件")
    private java.lang.String interviewAchievementFile;
	/**面试归档文件密码*/
	@Excel(name = "面试归档文件密码", width = 15)
    @Schema(description = "面试归档文件密码")
    private java.lang.String interviewAchievementPasswd;
	/**面试日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @Schema(description = "面试日期")
    private java.util.Date createTime;
}
