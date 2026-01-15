package org.jeecg.modules.m2.mapper;

import java.util.List;
import org.jeecg.modules.m2.entity.M2InterviewReport;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Description: m2面试报告
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
public interface M2InterviewReportMapper extends BaseMapper<M2InterviewReport> {

	/**
	 * 通过主表id删除子表数据
	 *
	 * @param mainId 主表id
	 * @return boolean
	 */
	public boolean deleteByMainId(@Param("mainId") String mainId);

  /**
   * 通过主表id查询子表数据
   *
   * @param mainId 主表id
   * @return List<M2InterviewReport>
   */
	public List<M2InterviewReport> selectByMainId(@Param("mainId") String mainId);
}
