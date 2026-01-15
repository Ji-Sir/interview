package org.jeecg.modules.m2.service.impl;

import org.jeecg.modules.m2.entity.M2UserApplications;
import org.jeecg.modules.m2.entity.M2UserResume;
import org.jeecg.modules.m2.mapper.M2UserResumeMapper;
import org.jeecg.modules.m2.mapper.M2UserApplicationsMapper;
import org.jeecg.modules.m2.service.IM2UserApplicationsService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import java.io.Serializable;
import java.util.List;
import java.util.Collection;

/**
 * @Description: m2用户申请表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Service
public class M2UserApplicationsServiceImpl extends ServiceImpl<M2UserApplicationsMapper, M2UserApplications> implements IM2UserApplicationsService {

	@Autowired
	private M2UserApplicationsMapper m2UserApplicationsMapper;
	@Autowired
	private M2UserResumeMapper m2UserResumeMapper;
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public void saveMain(M2UserApplications m2UserApplications, List<M2UserResume> m2UserResumeList) {
		m2UserApplicationsMapper.insert(m2UserApplications);
		if(m2UserResumeList!=null && m2UserResumeList.size()>0) {
			for(M2UserResume entity:m2UserResumeList) {
				//外键设置
				entity.setApplicationId(m2UserApplications.getId());
				m2UserResumeMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void updateMain(M2UserApplications m2UserApplications,List<M2UserResume> m2UserResumeList) {
		m2UserApplicationsMapper.updateById(m2UserApplications);
		
		//1.先删除子表数据
		m2UserResumeMapper.deleteByMainId(m2UserApplications.getId());
		
		//2.子表数据重新插入
		if(m2UserResumeList!=null && m2UserResumeList.size()>0) {
			for(M2UserResume entity:m2UserResumeList) {
				//外键设置
				entity.setApplicationId(m2UserApplications.getId());
				m2UserResumeMapper.insert(entity);
			}
		}
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delMain(String id) {
		m2UserResumeMapper.deleteByMainId(id);
		m2UserApplicationsMapper.deleteById(id);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public void delBatchMain(Collection<? extends Serializable> idList) {
		for(Serializable id:idList) {
			m2UserResumeMapper.deleteByMainId(id.toString());
			m2UserApplicationsMapper.deleteById(id);
		}
	}
	
}
