package org.jeecg.modules.m2.vo;

import java.util.List;
import org.jeecg.modules.m2.entity.M2Interview;
import org.jeecg.modules.m2.entity.M2InterviewReport;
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
 * @Description: m2面试记录
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Data
@Schema(description="m2面试记录")
public class M2InterviewPage {

	/**主键*/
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

	@ExcelCollection(name="m2面试报告")
	@Schema(description = "m2面试报告")
	private List<M2InterviewReport> m2InterviewReportList;

}
