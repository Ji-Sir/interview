package org.jeecg.modules.m2.service;

import org.jeecg.modules.m2.entity.M2InterviewerCharactor;
import org.jeecg.modules.m2.entity.M2Recruitment;
import com.baomidou.mybatisplus.extension.service.IService;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * @Description: m2岗位招募表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
public interface IM2RecruitmentService extends IService<M2Recruitment> {

	/**
	 * 添加一对多
	 *
	 * @param m2Recruitment
	 * @param m2InterviewerCharactorList
	 */
	public void saveMain(M2Recruitment m2Recruitment,List<M2InterviewerCharactor> m2InterviewerCharactorList) ;
	
	/**
	 * 修改一对多
	 *
   * @param m2Recruitment
   * @param m2InterviewerCharactorList
	 */
	public void updateMain(M2Recruitment m2Recruitment,List<M2InterviewerCharactor> m2InterviewerCharactorList);
	
	/**
	 * 删除一对多
	 *
	 * @param id
	 */
	public void delMain (String id);
	
	/**
	 * 批量删除一对多
	 *
	 * @param idList
	 */
	public void delBatchMain (Collection<? extends Serializable> idList);
	
}
