package org.jeecg.modules.m2.controller;

import java.io.UnsupportedEncodingException;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.HashMap;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.jeecg.modules.m2.service.IM2DocumentExtractorService;
import org.jeecgframework.poi.excel.ExcelImportUtil;
import org.jeecgframework.poi.excel.def.NormalExcelConstants;
import org.jeecgframework.poi.excel.entity.ExportParams;
import org.jeecgframework.poi.excel.entity.ImportParams;
import org.jeecgframework.poi.excel.view.JeecgEntityExcelView;
import org.jeecg.common.system.vo.LoginUser;
import org.apache.shiro.SecurityUtils;
import org.jeecg.common.api.vo.Result;
import org.jeecg.common.system.query.QueryGenerator;
import org.jeecg.common.system.query.QueryRuleEnum;
import org.jeecg.common.util.oConvertUtils;
import org.jeecg.modules.m2.entity.M2InterviewReport;
import org.jeecg.modules.m2.entity.M2Interview;
import org.jeecg.modules.m2.vo.M2InterviewPage;
import org.jeecg.modules.m2.service.IM2InterviewService;
import org.jeecg.modules.m2.service.IM2InterviewReportService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.alibaba.fastjson.JSON;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.jeecg.common.aspect.annotation.AutoLog;
import org.apache.shiro.authz.annotation.RequiresPermissions;


 /**
 * @Description: m2面试记录
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Tag(name="m2面试记录")
@RestController
@RequestMapping("/m2/m2Interview")
@Slf4j
public class M2InterviewController {
	@Autowired
	private IM2InterviewService m2InterviewService;
	@Autowired
	private IM2InterviewReportService m2InterviewReportService;

	 /**
	 * 分页列表查询
	 *
	 * @param m2Interview
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "m2面试记录-分页列表查询")
	@Operation(summary="m2面试记录-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<M2Interview>> queryPageList(M2Interview m2Interview,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<M2Interview> queryWrapper = QueryGenerator.initQueryWrapper(m2Interview, req.getParameterMap());
		Page<M2Interview> page = new Page<M2Interview>(pageNo, pageSize);
		IPage<M2Interview> pageList = m2InterviewService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param m2InterviewPage
	 * @return
	 */
	@AutoLog(value = "m2面试记录-添加")
	@Operation(summary="m2面试记录-添加")
    @RequiresPermissions("m2:m2_interview:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody M2InterviewPage m2InterviewPage) {
		M2Interview m2Interview = new M2Interview();
		BeanUtils.copyProperties(m2InterviewPage, m2Interview);
		m2InterviewService.saveMain(m2Interview, m2InterviewPage.getM2InterviewReportList());
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param m2InterviewPage
	 * @return
	 */
	@AutoLog(value = "m2面试记录-编辑")
	@Operation(summary="m2面试记录-编辑")
    @RequiresPermissions("m2:m2_interview:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody M2InterviewPage m2InterviewPage) {
		M2Interview m2Interview = new M2Interview();
		BeanUtils.copyProperties(m2InterviewPage, m2Interview);
		M2Interview m2InterviewEntity = m2InterviewService.getById(m2Interview.getId());
		if(m2InterviewEntity==null) {
			return Result.error("未找到对应数据");
		}
		m2InterviewService.updateMain(m2Interview, m2InterviewPage.getM2InterviewReportList());
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "m2面试记录-通过id删除")
	@Operation(summary="m2面试记录-通过id删除")
    @RequiresPermissions("m2:m2_interview:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		m2InterviewService.delMain(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "m2面试记录-批量删除")
	@Operation(summary="m2面试记录-批量删除")
    @RequiresPermissions("m2:m2_interview:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.m2InterviewService.delBatchMain(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "m2面试记录-通过id查询")
	@Operation(summary="m2面试记录-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<M2Interview> queryById(@RequestParam(name="id",required=true) String id) {
		M2Interview m2Interview = m2InterviewService.getById(id);
		if(m2Interview==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(m2Interview);

	}

	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "m2面试报告通过主表ID查询")
	@Operation(summary="m2面试报告主表ID查询")
	@GetMapping(value = "/queryM2InterviewReportByMainId")
	public Result<List<M2InterviewReport>> queryM2InterviewReportListByMainId(@RequestParam(name="id",required=true) String id) {
		List<M2InterviewReport> m2InterviewReportList = m2InterviewReportService.selectByMainId(id);
		return Result.OK(m2InterviewReportList);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param m2Interview
    */
    @RequiresPermissions("m2:m2_interview:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, M2Interview m2Interview) {
      // Step.1 组装查询条件查询数据
      QueryWrapper<M2Interview> queryWrapper = QueryGenerator.initQueryWrapper(m2Interview, request.getParameterMap());
      LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();

      //配置选中数据查询条件
      String selections = request.getParameter("selections");
      if(oConvertUtils.isNotEmpty(selections)) {
         List<String> selectionList = Arrays.asList(selections.split(","));
         queryWrapper.in("id",selectionList);
      }
      //Step.2 获取导出数据
      List<M2Interview> m2InterviewList = m2InterviewService.list(queryWrapper);

      // Step.3 组装pageList
      List<M2InterviewPage> pageList = new ArrayList<M2InterviewPage>();
      for (M2Interview main : m2InterviewList) {
          M2InterviewPage vo = new M2InterviewPage();
          BeanUtils.copyProperties(main, vo);
          List<M2InterviewReport> m2InterviewReportList = m2InterviewReportService.selectByMainId(main.getId());
          vo.setM2InterviewReportList(m2InterviewReportList);
          pageList.add(vo);
      }

      // Step.4 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      mv.addObject(NormalExcelConstants.FILE_NAME, "m2面试记录列表");
      mv.addObject(NormalExcelConstants.CLASS, M2InterviewPage.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("m2面试记录数据", "导出人:"+sysUser.getRealname(), "m2面试记录"));
      mv.addObject(NormalExcelConstants.DATA_LIST, pageList);
      return mv;
    }

    /**
    * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("m2:m2_interview:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
      MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;
      Map<String, MultipartFile> fileMap = multipartRequest.getFileMap();
      for (Map.Entry<String, MultipartFile> entity : fileMap.entrySet()) {
          // 获取上传文件对象
          MultipartFile file = entity.getValue();
          ImportParams params = new ImportParams();
          params.setTitleRows(2);
          params.setHeadRows(1);
          params.setNeedSave(true);
          try {
              List<M2InterviewPage> list = ExcelImportUtil.importExcel(file.getInputStream(), M2InterviewPage.class, params);
              for (M2InterviewPage page : list) {
                  M2Interview po = new M2Interview();
                  BeanUtils.copyProperties(page, po);
                  m2InterviewService.saveMain(po, page.getM2InterviewReportList());
              }
              return Result.OK("文件导入成功！数据行数:" + list.size());
          } catch (Exception e) {
              log.error(e.getMessage(),e);
              return Result.error("文件导入失败:"+e.getMessage());
          } finally {
              try {
                  file.getInputStream().close();
              } catch (IOException e) {
                  e.printStackTrace();
              }
          }
      }
      return Result.OK("文件导入失败！");
    }

}
