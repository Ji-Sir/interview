package org.jeecg.modules.m2.service.impl;

import org.jeecg.modules.m2.entity.M2Recruitment;
import org.jeecg.modules.m2.entity.M2InterviewerCharactor;
import org.jeecg.modules.m2.mapper.M2InterviewerCharactorMapper;
import org.jeecg.modules.m2.mapper.M2RecruitmentMapper;
import org.jeecg.modules.m2.service.IM2RecruitmentService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import java.io.Serializable;
import java.util.List;
import java.util.Collection;

/**
 * @Description: m2岗位招募表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Service
public class M2RecruitmentServiceImpl extends ServiceImpl<M2RecruitmentMapper, M2Recruitment> implements IM2RecruitmentService {

	@Autowired
	private M2RecruitmentMapper m2RecruitmentMapper;
	@Autowired
	private M2InterviewerCharactorMapper m2InterviewerCharactorMapper;
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public void saveMain(M2Recruitment m2Recruitment, List<M2InterviewerCharactor> m2InterviewerCharactorList) {
		m2RecruitmentMapper.insert(m2Recruitment);
		if(m2InterviewerCharactorList!=null && m2InterviewerCharactorList.size()>0) {
			for(M2InterviewerCharactor entity:m2InterviewerCharactorList) {
				//外键设置
				entity.setRecruitmentId(m2Recruitment.getId());
				m2InterviewerCharactorMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void updateMain(M2Recruitment m2Recruitment,List<M2InterviewerCharactor> m2InterviewerCharactorList) {
		m2RecruitmentMapper.updateById(m2Recruitment);
		
		//1.先删除子表数据
		m2InterviewerCharactorMapper.deleteByMainId(m2Recruitment.getId());
		
		//2.子表数据重新插入
		if(m2InterviewerCharactorList!=null && m2InterviewerCharactorList.size()>0) {
			for(M2InterviewerCharactor entity:m2InterviewerCharactorList) {
				//外键设置
				entity.setRecruitmentId(m2Recruitment.getId());
				m2InterviewerCharactorMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delMain(String id) {
		m2InterviewerCharactorMapper.deleteByMainId(id);
		m2RecruitmentMapper.deleteById(id);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delBatchMain(Collection<? extends Serializable> idList) {
		for(Serializable id:idList) {
			m2InterviewerCharactorMapper.deleteByMainId(id.toString());
			m2RecruitmentMapper.deleteById(id);
		}
	}
	
}
