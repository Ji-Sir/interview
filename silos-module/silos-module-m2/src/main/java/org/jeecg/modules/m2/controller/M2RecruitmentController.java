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
import org.jeecg.modules.m2.entity.M2InterviewerCharactor;
import org.jeecg.modules.m2.entity.M2Recruitment;
import org.jeecg.modules.m2.vo.M2RecruitmentPage;
import org.jeecg.modules.m2.service.IM2RecruitmentService;
import org.jeecg.modules.m2.service.IM2InterviewerCharactorService;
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
 * @Description: m2岗位招募表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Tag(name="m2岗位招募表")
@RestController
@RequestMapping("/m2/m2Recruitment")
@Slf4j
public class M2RecruitmentController {
	@Autowired
	private IM2RecruitmentService m2RecruitmentService;
	@Autowired
	private IM2InterviewerCharactorService m2InterviewerCharactorService;
	
	/**
	 * 分页列表查询
	 *
	 * @param m2Recruitment
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "m2岗位招募表-分页列表查询")
	@Operation(summary="m2岗位招募表-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<M2Recruitment>> queryPageList(M2Recruitment m2Recruitment,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<M2Recruitment> queryWrapper = QueryGenerator.initQueryWrapper(m2Recruitment, req.getParameterMap());
		Page<M2Recruitment> page = new Page<M2Recruitment>(pageNo, pageSize);
		IPage<M2Recruitment> pageList = m2RecruitmentService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param m2RecruitmentPage
	 * @return
	 */
	@AutoLog(value = "m2岗位招募表-添加")
	@Operation(summary="m2岗位招募表-添加")
    @RequiresPermissions("m2:m2_recruitment:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody M2RecruitmentPage m2RecruitmentPage) {
		M2Recruitment m2Recruitment = new M2Recruitment();
		BeanUtils.copyProperties(m2RecruitmentPage, m2Recruitment);
		m2RecruitmentService.saveMain(m2Recruitment, m2RecruitmentPage.getM2InterviewerCharactorList());
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param m2RecruitmentPage
	 * @return
	 */
	@AutoLog(value = "m2岗位招募表-编辑")
	@Operation(summary="m2岗位招募表-编辑")
    @RequiresPermissions("m2:m2_recruitment:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody M2RecruitmentPage m2RecruitmentPage) {
		M2Recruitment m2Recruitment = new M2Recruitment();
		BeanUtils.copyProperties(m2RecruitmentPage, m2Recruitment);
		M2Recruitment m2RecruitmentEntity = m2RecruitmentService.getById(m2Recruitment.getId());
		if(m2RecruitmentEntity==null) {
			return Result.error("未找到对应数据");
		}
		m2RecruitmentService.updateMain(m2Recruitment, m2RecruitmentPage.getM2InterviewerCharactorList());
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "m2岗位招募表-通过id删除")
	@Operation(summary="m2岗位招募表-通过id删除")
    @RequiresPermissions("m2:m2_recruitment:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		m2RecruitmentService.delMain(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "m2岗位招募表-批量删除")
	@Operation(summary="m2岗位招募表-批量删除")
    @RequiresPermissions("m2:m2_recruitment:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.m2RecruitmentService.delBatchMain(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "m2岗位招募表-通过id查询")
	@Operation(summary="m2岗位招募表-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<M2Recruitment> queryById(@RequestParam(name="id",required=true) String id) {
		M2Recruitment m2Recruitment = m2RecruitmentService.getById(id);
		if(m2Recruitment==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(m2Recruitment);

	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "m2虚拟面试官性格通过主表ID查询")
	@Operation(summary="m2虚拟面试官性格主表ID查询")
	@GetMapping(value = "/queryM2InterviewerCharactorByMainId")
	public Result<List<M2InterviewerCharactor>> queryM2InterviewerCharactorListByMainId(@RequestParam(name="id",required=true) String id) {
		List<M2InterviewerCharactor> m2InterviewerCharactorList = m2InterviewerCharactorService.selectByMainId(id);
		return Result.OK(m2InterviewerCharactorList);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param m2Recruitment
    */
    @RequiresPermissions("m2:m2_recruitment:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, M2Recruitment m2Recruitment) {
      // Step.1 组装查询条件查询数据
      QueryWrapper<M2Recruitment> queryWrapper = QueryGenerator.initQueryWrapper(m2Recruitment, request.getParameterMap());
      LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();

      //配置选中数据查询条件
      String selections = request.getParameter("selections");
      if(oConvertUtils.isNotEmpty(selections)) {
         List<String> selectionList = Arrays.asList(selections.split(","));
         queryWrapper.in("id",selectionList);
      }
      //Step.2 获取导出数据
      List<M2Recruitment> m2RecruitmentList = m2RecruitmentService.list(queryWrapper);

      // Step.3 组装pageList
      List<M2RecruitmentPage> pageList = new ArrayList<M2RecruitmentPage>();
      for (M2Recruitment main : m2RecruitmentList) {
          M2RecruitmentPage vo = new M2RecruitmentPage();
          BeanUtils.copyProperties(main, vo);
          List<M2InterviewerCharactor> m2InterviewerCharactorList = m2InterviewerCharactorService.selectByMainId(main.getId());
          vo.setM2InterviewerCharactorList(m2InterviewerCharactorList);
          pageList.add(vo);
      }

      // Step.4 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      mv.addObject(NormalExcelConstants.FILE_NAME, "m2岗位招募表列表");
      mv.addObject(NormalExcelConstants.CLASS, M2RecruitmentPage.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("m2岗位招募表数据", "导出人:"+sysUser.getRealname(), "m2岗位招募表"));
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
    @RequiresPermissions("m2:m2_recruitment:importExcel")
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
              List<M2RecruitmentPage> list = ExcelImportUtil.importExcel(file.getInputStream(), M2RecruitmentPage.class, params);
              for (M2RecruitmentPage page : list) {
                  M2Recruitment po = new M2Recruitment();
                  BeanUtils.copyProperties(page, po);
                  m2RecruitmentService.saveMain(po, page.getM2InterviewerCharactorList());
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
