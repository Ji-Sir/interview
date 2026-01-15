package org.jeecg.modules.m2.entity;

import java.io.Serializable;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableField;
import org.jeecg.common.constant.ProvinceCityArea;
import org.jeecg.common.util.SpringContextUtils;
import org.jeecg.common.system.base.entity.JeecgEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import org.jeecgframework.poi.excel.annotation.Excel;
import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.UnsupportedEncodingException;

/**
 * @Description: m2用户简历表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Schema(description="m2用户简历表")
@Data
@TableName("m2_user_resume")
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class M2UserResume extends JeecgEntity {
    private static final long serialVersionUID = 1L;
	/**简历文件原名*/
	@Excel(name = "简历文件原名", width = 15)
    @Schema(description = "简历文件原名")
    private java.lang.String resumeName;
	/**简历文件名*/
	@Excel(name = "简历文件名", width = 15)
    @Schema(description = "简历文件名")
    private java.lang.String resumeFile;
	/**简历审核状态*/
	@Excel(name = "简历审核状态", width = 15)
    @Schema(description = "简历审核状态")
    private java.lang.String resumeState;
	/**登录用户ID*/
    @Excel(name = "登录用户ID", width = 15)
    @Schema(description = "登录用户ID")
    @TableField("login_user_id")
    private java.lang.String loginUserId;
    /**应聘id*/
    @Schema(description = "应聘id")
    private java.lang.String applicationId;
    
    // 基本信息
    /**姓名*/
    @Excel(name = "姓名", width = 15)
    @Schema(description = "姓名")
    private java.lang.String fullName;
    /**性别*/
    @Excel(name = "性别", width = 15)
    @Schema(description = "性别")
    private java.lang.String gender;
    /**出生日期*/
    @Excel(name = "出生日期", width = 15, format = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "出生日期")
    private Date birthDate;
    /**电话*/
    @Excel(name = "电话", width = 15)
    @Schema(description = "电话")
    private java.lang.String phone;
    /**邮箱*/
    @Excel(name = "邮箱", width = 15)
    @Schema(description = "邮箱")
    private java.lang.String email;
    /**地址*/
    @Excel(name = "地址", width = 15)
    @Schema(description = "地址")
    private java.lang.String address;
    /**头像*/
    @Schema(description = "头像")
    private java.lang.String avatar;

    // 教育背景
    /**最高学历*/
    @Excel(name = "最高学历", width = 15)
    @Schema(description = "最高学历")
    private java.lang.String education;
    /**毕业院校*/
    @Excel(name = "毕业院校", width = 15)
    @Schema(description = "毕业院校")
    private java.lang.String school;
    /**专业*/
    @Excel(name = "专业", width = 15)
    @Schema(description = "专业")
    private java.lang.String major;
    /**毕业时间*/
    @Excel(name = "毕业时间", width = 15, format = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "毕业时间")
    private Date graduationDate;
    /**GPA*/
    @Excel(name = "GPA", width = 15)
    @Schema(description = "GPA")
    private java.lang.String gpa;

    // 工作经验
    /**工作经验（年数）*/
    @Excel(name = "工作经验", width = 15)
    @Schema(description = "工作经验（年数）")
    private java.lang.String workExperience;
    /**当前职位*/
    @Excel(name = "当前职位", width = 15)
    @Schema(description = "当前职位")
    private java.lang.String currentPosition;
    /**当前公司*/
    @Excel(name = "当前公司", width = 15)
    @Schema(description = "当前公司")
    private java.lang.String currentCompany;
    /**工作历史（JSON格式）*/
    @Schema(description = "工作历史（JSON格式）")
    private java.lang.String workHistory;

    // 技能专长
    /**技术栈*/
    @Excel(name = "技术栈", width = 15)
    @Schema(description = "技术栈")
    private java.lang.String techStack;
    /**人工智能相关技能*/
    @Schema(description = "人工智能相关技能")
    private java.lang.String aiSkills;
    /**大数据相关技能*/
    @Schema(description = "大数据相关技能")
    private java.lang.String dataSkills;
    /**物联网相关技能*/
    @Schema(description = "物联网相关技能")
    private java.lang.String iotSkills;
    /**智能系统相关技能*/
    @Schema(description = "智能系统相关技能")
    private java.lang.String systemSkills;
    /**编程语言*/
    @Schema(description = "编程语言")
    private java.lang.String programmingLanguages;
    /**框架技术*/
    @Schema(description = "框架技术")
    private java.lang.String frameworks;
    /**数据库技能*/
    @Schema(description = "数据库技能")
    @TableField("databases_skill")
    private java.lang.String databasesSkill;
    
    /**是否公开*/
    @Schema(description = "是否公开")
    @TableField("is_public")
    private java.lang.Integer isPublic;
    /**云平台经验*/
    @Schema(description = "云平台经验")
    private java.lang.String cloudPlatforms;

    // 项目经历
    /**项目经历（JSON格式）*/
    @Schema(description = "项目经历（JSON格式）")
    private java.lang.String projectExperience;
    /**GitHub链接*/
    @Schema(description = "GitHub链接")
    private java.lang.String githubUrl;
    /**作品集链接*/
    @Schema(description = "作品集链接")
    private java.lang.String portfolioUrl;

    // 证书和认证
    /**证书认证（JSON格式）*/
    @Schema(description = "证书认证（JSON格式）")
    private java.lang.String certifications;

    // 个人评价
    /**自我介绍*/
    @Schema(description = "自我介绍")
    private java.lang.String selfIntroduction;
    /**职业目标*/
    @Schema(description = "职业目标")
    private java.lang.String careerObjective;
    /**期望薪资*/
    @Schema(description = "期望薪资")
    private java.lang.String expectedSalary;
    /**可入职时间*/
    @Excel(name = "可入职时间", width = 15, format = "yyyy-MM-dd")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "可入职时间")
    private Date availableDate;

    // 语言能力
    /**语言能力（JSON格式）*/
    @Schema(description = "语言能力（JSON格式）")
    private java.lang.String languages;


}
