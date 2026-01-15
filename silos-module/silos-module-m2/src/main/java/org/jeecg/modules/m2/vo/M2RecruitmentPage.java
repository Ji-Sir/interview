package org.jeecg.modules.m2.vo;

import java.util.List;

import org.jeecg.modules.m2.entity.M2Company;
import org.jeecg.modules.m2.entity.M2Recruitment;
import org.jeecg.modules.m2.entity.M2InterviewerCharactor;
import lombok.Data;
import org.jeecgframework.poi.excel.annotation.Excel;
import org.jeecgframework.poi.excel.annotation.ExcelEntity;
import org.jeecgframework.poi.excel.annotation.ExcelCollection;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import java.util.Date;
import org.jeecg.common.aspect.annotation.Dict;
import org.jeecg.common.constant.ProvinceCityArea;
import org.jeecg.common.util.SpringContextUtils;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * @Description: m2岗位招募表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Data
@Schema(description="m2岗位招募表")
public class M2RecruitmentPage {

	/**主键*/
	@Schema(description = "主键")
    private java.lang.String id;
	/**岗位名称*/
	@Excel(name = "岗位名称", width = 15)
	@Schema(description = "岗位名称")
    private java.lang.String recruitmentName;
	/**岗位描述*/
	@Excel(name = "岗位描述", width = 15)
	@Schema(description = "岗位描述")
    private java.lang.String recruitmentDescription;
	/**所属公司id*/
	@Excel(name = "所属公司id", width = 15)
	@Schema(description = "所属公司id")
    private java.lang.String companyId;
	/**创建人*/
	@Schema(description = "创建人")
    private java.lang.String createBy;
	/**创建日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@Schema(description = "创建日期")
    private java.util.Date createTime;
	/**更新人*/
	@Schema(description = "更新人")
    private java.lang.String updateBy;
	/**更新日期*/
	@JsonFormat(timezone = "GMT+8",pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss")
	@Schema(description = "更新日期")
    private java.util.Date updateTime;
	/**所属部门*/
	@Schema(description = "所属部门")
    private java.lang.String sysOrgCode;

	@ExcelCollection(name="m2虚拟面试官性格")
	@Schema(description = "m2虚拟面试官性格")
	private List<M2InterviewerCharactor> m2InterviewerCharactorList;

	private M2Company company;

}
