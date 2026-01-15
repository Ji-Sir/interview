package org.jeecg.modules.m2.vo;

import java.util.List;
import org.jeecg.modules.m2.entity.M2UserApplications;
import org.jeecg.modules.m2.entity.M2UserResume;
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
 * @Description: m2用户申请表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Data
@Schema(description="m2用户申请表")
public class M2UserApplicationsPage {

	/**主键*/
	@Schema(description = "主键")
    private java.lang.String id;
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

	@ExcelCollection(name="m2用户简历表")
	@Schema(description = "m2用户简历表")
	private List<M2UserResume> m2UserResumeList;

}
