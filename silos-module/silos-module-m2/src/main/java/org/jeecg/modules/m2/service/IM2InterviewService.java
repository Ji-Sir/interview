package org.jeecg.modules.m2.service;

import org.jeecg.modules.m2.entity.M2InterviewReport;
import org.jeecg.modules.m2.entity.M2Interview;
import com.baomidou.mybatisplus.extension.service.IService;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;

/**
 * @Description: m2面试记录
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
public interface IM2InterviewService extends IService<M2Interview> {

	/**
	 * 添加一对多
	 *
	 * @param m2Interview
	 * @param m2InterviewReportList
	 */
	public void saveMain(M2Interview m2Interview,List<M2InterviewReport> m2InterviewReportList) ;
	
	/**
	 * 修改一对多
	 *
   * @param m2Interview
   * @param m2InterviewReportList
	 */
	public void updateMain(M2Interview m2Interview,List<M2InterviewReport> m2InterviewReportList);
	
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
