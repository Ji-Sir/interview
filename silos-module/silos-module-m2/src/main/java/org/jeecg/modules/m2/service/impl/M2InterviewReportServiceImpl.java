package org.jeecg.modules.m2.service.impl;

import org.jeecg.modules.m2.entity.M2InterviewReport;
import org.jeecg.modules.m2.mapper.M2InterviewReportMapper;
import org.jeecg.modules.m2.service.IM2InterviewReportService;
import org.springframework.stereotype.Service;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Description: m2面试报告
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Service
public class M2InterviewReportServiceImpl extends ServiceImpl<M2InterviewReportMapper, M2InterviewReport> implements IM2InterviewReportService {
	
	@Autowired
	private M2InterviewReportMapper m2InterviewReportMapper;
	
	@Override
	public List<M2InterviewReport> selectByMainId(String mainId) {
		return m2InterviewReportMapper.selectByMainId(mainId);
	}
}
