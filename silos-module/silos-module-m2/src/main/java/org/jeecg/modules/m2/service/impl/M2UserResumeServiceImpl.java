package org.jeecg.modules.m2.service.impl;

import org.jeecg.modules.m2.entity.M2UserResume;
import org.jeecg.modules.m2.mapper.M2UserResumeMapper;
import org.jeecg.modules.m2.service.IM2UserResumeService;
import org.springframework.stereotype.Service;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Description: m2用户简历表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Service
public class M2UserResumeServiceImpl extends ServiceImpl<M2UserResumeMapper, M2UserResume> implements IM2UserResumeService {
	
	@Autowired
	private M2UserResumeMapper m2UserResumeMapper;
	
	@Override
	public List<M2UserResume> selectByMainId(String mainId) {
		return m2UserResumeMapper.selectByMainId(mainId);
	}
}
