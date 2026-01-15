package org.jeecg.modules.m2.controller;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.m2.entity.M2UserResume;
import org.jeecg.modules.m2.service.IM2DocumentExtractorService;
import org.jeecg.modules.m2.service.IM2UserResumeService;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;

import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.base.controller.JeecgController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import com.alibaba.fastjson.JSON;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.apache.shiro.authz.annotation.RequiresPermissions;

 /**
 * @Description: m2用户简历表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Tag(name="m2用户简历表")
@RestController
@RequestMapping("/m2/m2UserResume")
@Slf4j
public class M2UserResumeController extends JeecgController<M2UserResume, IM2UserResumeService> {
	@Autowired
	private IM2UserResumeService m2UserResumeService;
	@Autowired
	private IM2DocumentExtractorService m2DocumentExtractorService;
	@Value("${jeecg.path.upload}")
	private String uploadPath;
	
	/**
	 * 分页列表查询
	 *
	 * @param m2UserResume
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "m2用户简历表-分页列表查询")
	@Operation(summary="m2用户简历表-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<M2UserResume>> queryPageList(M2UserResume m2UserResume,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<M2UserResume> queryWrapper = QueryGenerator.initQueryWrapper(m2UserResume, req.getParameterMap());
		Page<M2UserResume> page = new Page<M2UserResume>(pageNo, pageSize);
		IPage<M2UserResume> pageList = m2UserResumeService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param m2UserResume
	 * @return
	 */
	@AutoLog(value = "m2用户简历表-添加")
	@Operation(summary="m2用户简历表-添加")
	@RequiresPermissions("m2:m2_user_resume:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody M2UserResume m2UserResume) {
		m2UserResumeService.save(m2UserResume);
		return Result.OK("添加成功！");
	}

	 /**
	  * 获取简历文本
	  *
	  * @param id 简历id
	  * @return 简历文本
	  */
	 @Operation(summary="m2用户简历表-获取简历文本")
	 @GetMapping(value = "/getResumeText")
	 public Result<String> getResumeText(@RequestParam(name="id",required=true) String id) {
		 M2UserResume m2UserResume = m2UserResumeService.getById(id);
		 String resumeText = m2DocumentExtractorService.extractDocument(uploadPath + File.separator + m2UserResume.getResumeFile());
		 return Result.OK(resumeText);
	 }
	
	/**
	 *  编辑
	 *
	 * @param m2UserResume
	 * @return
	 */
	@AutoLog(value = "m2用户简历表-编辑")
	@Operation(summary="m2用户简历表-编辑")
	@RequiresPermissions("m2:m2_user_resume:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody M2UserResume m2UserResume) {
		m2UserResumeService.updateById(m2UserResume);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "m2用户简历表-通过id删除")
	@Operation(summary="m2用户简历表-通过id删除")
	@RequiresPermissions("m2:m2_user_resume:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		m2UserResumeService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "m2用户简历表-批量删除")
	@Operation(summary="m2用户简历表-批量删除")
	@RequiresPermissions("m2:m2_user_resume:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.m2UserResumeService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "m2用户简历表-通过id查询")
	@Operation(summary="m2用户简历表-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<M2UserResume> queryById(@RequestParam(name="id",required=true) String id) {
		M2UserResume m2UserResume = m2UserResumeService.getById(id);
		if(m2UserResume==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(m2UserResume);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param m2UserResume
    */
    @RequiresPermissions("m2:m2_user_resume:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, M2UserResume m2UserResume) {
        return super.exportXls(request, m2UserResume, M2UserResume.class, "m2用户简历表");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("m2:m2_user_resume:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, M2UserResume.class);
    }

}
