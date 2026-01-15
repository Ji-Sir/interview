package org.jeecg.modules.m2.service;

import org.jeecg.modules.m2.entity.M2InterviewReport;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * @Description: m2面试报告
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
public interface IM2InterviewReportService extends IService<M2InterviewReport> {

	/**
	 * 通过主表id查询子表数据
	 *
	 * @param mainId 主表id
	 * @return List<M2InterviewReport>
	 */
	public List<M2InterviewReport> selectByMainId(String mainId);
}
