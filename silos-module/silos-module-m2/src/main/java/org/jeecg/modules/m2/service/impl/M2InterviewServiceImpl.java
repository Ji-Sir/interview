package org.jeecg.modules.m2.service.impl;

import org.jeecg.modules.m2.entity.M2Interview;
import org.jeecg.modules.m2.entity.M2InterviewReport;
import org.jeecg.modules.m2.mapper.M2InterviewReportMapper;
import org.jeecg.modules.m2.mapper.M2InterviewMapper;
import org.jeecg.modules.m2.service.IM2InterviewService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import java.io.Serializable;
import java.util.List;
import java.util.Collection;

/**
 * @Description: m2面试记录
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Service
public class M2InterviewServiceImpl extends ServiceImpl<M2InterviewMapper, M2Interview> implements IM2InterviewService {

	@Autowired
	private M2InterviewMapper m2InterviewMapper;
	@Autowired
	private M2InterviewReportMapper m2InterviewReportMapper;
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public void saveMain(M2Interview m2Interview, List<M2InterviewReport> m2InterviewReportList) {
		m2InterviewMapper.insert(m2Interview);
		if(m2InterviewReportList!=null && m2InterviewReportList.size()>0) {
			for(M2InterviewReport entity:m2InterviewReportList) {
				//外键设置
				entity.setInterviewId(m2Interview.getId());
				m2InterviewReportMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void updateMain(M2Interview m2Interview,List<M2InterviewReport> m2InterviewReportList) {
		m2InterviewMapper.updateById(m2Interview);
		
		//1.先删除子表数据
		m2InterviewReportMapper.deleteByMainId(m2Interview.getId());
		
		//2.子表数据重新插入
		if(m2InterviewReportList!=null && m2InterviewReportList.size()>0) {
			for(M2InterviewReport entity:m2InterviewReportList) {
				//外键设置
				entity.setInterviewId(m2Interview.getId());
				m2InterviewReportMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delMain(String id) {
		m2InterviewReportMapper.deleteByMainId(id);
		m2InterviewMapper.deleteById(id);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delBatchMain(Collection<? extends Serializable> idList) {
		for(Serializable id:idList) {
			m2InterviewReportMapper.deleteByMainId(id.toString());
			m2InterviewMapper.deleteById(id);
		}
	}
	
}
