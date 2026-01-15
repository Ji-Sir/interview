package org.jeecg.modules.m2.service;

import org.jeecg.modules.m2.entity.M2InterviewerCharactor;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * @Description: m2虚拟面试官性格
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
public interface IM2InterviewerCharactorService extends IService<M2InterviewerCharactor> {

	/**
	 * 通过主表id查询子表数据
	 *
	 * @param mainId 主表id
	 * @return List<M2InterviewerCharactor>
	 */
	public List<M2InterviewerCharactor> selectByMainId(String mainId);
}
