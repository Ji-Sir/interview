package org.jeecg.modules.m2.service.impl;

import org.jeecg.modules.m2.entity.M2InterviewerCharactor;
import org.jeecg.modules.m2.mapper.M2InterviewerCharactorMapper;
import org.jeecg.modules.m2.service.IM2InterviewerCharactorService;
import org.springframework.stereotype.Service;
import java.util.List;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * @Description: m2虚拟面试官性格
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Service
public class M2InterviewerCharactorServiceImpl extends ServiceImpl<M2InterviewerCharactorMapper, M2InterviewerCharactor> implements IM2InterviewerCharactorService {
	
	@Autowired
	private M2InterviewerCharactorMapper m2InterviewerCharactorMapper;
	
	@Override
	public List<M2InterviewerCharactor> selectByMainId(String mainId) {
		return m2InterviewerCharactorMapper.selectByMainId(mainId);
	}
}
