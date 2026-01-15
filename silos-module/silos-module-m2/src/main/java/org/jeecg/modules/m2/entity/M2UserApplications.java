package org.jeecg.modules.m2.entity;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import org.jeecg.common.constant.ProvinceCityArea;
import org.jeecg.common.util.SpringContextUtils;
import org.jeecg.common.system.base.entity.JeecgEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecg.common.aspect.annotation.Dict;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @Description: m2用户申请表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Schema(description="m2用户申请表")
@Data
@TableName("m2_user_applications")
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class M2UserApplications extends JeecgEntity {
    private static final long serialVersionUID = 1L;

	/**用户id*/
	@Excel(name = "用户id", width = 15)
    @Schema(description = "用户id")
    private java.lang.String userId;
	/**应聘岗位id*/
	@Excel(name = "应聘岗位id", width = 15)
    @Schema(description = "应聘岗位id")
    private java.lang.String recruitmentId;
	/**面试记录id*/
	@Excel(name = "面试记录id", width = 15)
    @Schema(description = "面试记录id")
    private java.lang.String interviewId;
    /**用户简历文件名*/
    @Excel(name = "用户简历文件名", width = 15)
    @Schema(description = "用户简历文件名")
    @TableField(value = "user_resume_id", exist = true)
    private java.lang.String userResumeFile;
    /**申请状态*/
    @Excel(name = "申请状态", width = 15, dicCode = "application_status")
    @Dict(dicCode = "application_status")
    @Schema(description = "申请状态: pending-待审核, reviewing-审核中, interview_scheduled-面试已安排, interviewed-已面试, passed-通过, rejected-未通过")
    @TableField(value = "application_state", exist = true)
    private java.lang.String applicationState;
    /**面试时间*/
    @Excel(name = "面试时间", width = 20, format = "yyyy-MM-dd HH:mm:ss")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "面试时间")
    @TableField(value = "interview_time", exist = true)
    private Date interviewTime;
    /**面试结果*/
    @Schema(description = "面试结果")
    @TableField(value = "interview_result", exist = true)
    private java.lang.String interviewResult;
    /**HR备注*/
    @Schema(description = "HR备注")
    @TableField(value = "hr_notes", exist = true)
    private java.lang.String hrNotes;
    /**申请结果通知状态*/
    @Schema(description = "申请结果通知状态: unnotified-未通知, notified-已通知")
    @TableField(value = "notification_status", exist = true)
    private java.lang.String notificationStatus;


}
