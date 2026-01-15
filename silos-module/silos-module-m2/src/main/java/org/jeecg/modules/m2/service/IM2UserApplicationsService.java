package org.jeecg.modules.m2.service;

import org.jeecg.modules.m2.entity.M2UserResume;
import org.jeecg.modules.m2.entity.M2UserApplications;
import com.baomidou.mybatisplus.extension.service.IService;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * @Description: m2用户申请表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
public interface IM2UserApplicationsService extends IService<M2UserApplications> {

	/**
	 * 添加一对多
	 *
	 * @param m2UserApplications
	 * @param m2UserResumeList
	 */
	public void saveMain(M2UserApplications m2UserApplications,List<M2UserResume> m2UserResumeList) ;
	
	/**
	 * 修改一对多
	 *
   * @param m2UserApplications
   * @param m2UserResumeList
	 */
	public void updateMain(M2UserApplications m2UserApplications,List<M2UserResume> m2UserResumeList);
	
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
