package org.jeecg.modules.m2.service;

import org.jeecg.modules.m2.entity.M2UserResume;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * @Description: m2用户简历表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
public interface IM2UserResumeService extends IService<M2UserResume> {

	/**
	 * 通过主表id查询子表数据
	 *
	 * @param mainId 主表id
	 * @return List<M2UserResume>
	 */
	public List<M2UserResume> selectByMainId(String mainId);
}
