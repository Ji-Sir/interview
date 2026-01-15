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

import org.jeecg.modules.m2.entity.*;
import org.jeecg.modules.m2.service.*;
import org.jeecg.modules.m2.vo.M2RecruitmentPage;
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
import org.jeecg.modules.m2.vo.M2UserApplicationsPage;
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
 * @Description: m2用户申请表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Tag(name="m2用户申请表")
@RestController
@RequestMapping("/m2/m2UserApplications")
@Slf4j
public class M2UserApplicationsController {

	@Autowired
	private IM2UserApplicationsService m2UserApplicationsService;
	@Autowired
	private IM2UserResumeService m2UserResumeService;
	@Autowired
	private IM2RecruitmentService m2RecruitmentService;
	@Autowired
	private IM2CompanyService m2CompanyService;
	@Autowired
	private IM2InterviewerCharactorService m2InterviewerCharactorService;
	
	/**
	 * 分页列表查询
	 *
	 * @param m2UserApplications
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "m2用户申请表-分页列表查询")
	@Operation(summary="m2用户申请表-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<M2UserApplications>> queryPageList(M2UserApplications m2UserApplications,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<M2UserApplications> queryWrapper = QueryGenerator.initQueryWrapper(m2UserApplications, req.getParameterMap());
		Page<M2UserApplications> page = new Page<M2UserApplications>(pageNo, pageSize);
		IPage<M2UserApplications> pageList = m2UserApplicationsService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param m2UserApplicationsPage
	 * @return
	 */
	@AutoLog(value = "m2用户申请表-添加")
	@Operation(summary="m2用户申请表-添加")
    @RequiresPermissions("m2:m2_user_applications:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody M2UserApplicationsPage m2UserApplicationsPage) {
		if(m2UserApplicationsPage.getUserId()==null || m2UserApplicationsPage.getUserId().equals("")){
			LoginUser loginUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();
			m2UserApplicationsPage.setUserId(loginUser.getId());
		}
		M2UserApplications m2UserApplications = new M2UserApplications();
		BeanUtils.copyProperties(m2UserApplicationsPage, m2UserApplications);
		m2UserApplicationsService.saveMain(m2UserApplications, m2UserApplicationsPage.getM2UserResumeList());
		return Result.OK("添加成功！");
	}

	 /**
	  * 拉取
	  *
	  */
	 @GetMapping(value = "/fetch")
	 public Result<List<M2RecruitmentPage>> fetch() {
		 LoginUser loginUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();
		 String userId = loginUser.getId();
		 QueryWrapper<M2UserApplications> queryWrapper = new QueryWrapper<>();
		 queryWrapper.eq("user_id", userId);
		 List<M2UserApplications> m2UserApplicationsList = m2UserApplicationsService.list(queryWrapper);
		 List<String> recruitmentIdList = m2UserApplicationsList.stream().map(M2UserApplications::getRecruitmentId).collect(Collectors.toList());
		 QueryWrapper<M2Recruitment> queryWrapper1 = new QueryWrapper<>();
		 queryWrapper1.in("id", recruitmentIdList);
		 List<M2Recruitment> m2RecruitmentList = m2RecruitmentService.list(queryWrapper1);
		 List<M2RecruitmentPage> m2RecruitmentPageList = new ArrayList<>();
		 for (M2Recruitment m2Recruitment : m2RecruitmentList) {
			 M2RecruitmentPage m2RecruitmentPage = new M2RecruitmentPage();
			 BeanUtils.copyProperties(m2Recruitment, m2RecruitmentPage);
			 QueryWrapper<M2Company>  queryWrapper2 = new QueryWrapper<>();
			 queryWrapper2.eq("id", m2Recruitment.getCompanyId());
			 M2Company m2Company = m2CompanyService.getOne(queryWrapper2);
			 m2RecruitmentPage.setCompany(m2Company);
			 QueryWrapper<M2InterviewerCharactor>  queryWrapper3 = new QueryWrapper<>();
			 queryWrapper3.eq("recruitment_id", m2Recruitment.getId());
			 List<M2InterviewerCharactor> m2InterviewerCharactorList = m2InterviewerCharactorService.list(queryWrapper3);
			 m2RecruitmentPage.setM2InterviewerCharactorList(m2InterviewerCharactorList);
			 m2RecruitmentPageList.add(m2RecruitmentPage);
		 }
		 return Result.OK(m2RecruitmentPageList);
	 }
	
	/**
	 *  编辑
	 *
	 * @param m2UserApplicationsPage
	 * @return
	 */
	@AutoLog(value = "m2用户申请表-编辑")
	@Operation(summary="m2用户申请表-编辑")
    @RequiresPermissions("m2:m2_user_applications:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody M2UserApplicationsPage m2UserApplicationsPage) {
		M2UserApplications m2UserApplications = new M2UserApplications();
		BeanUtils.copyProperties(m2UserApplicationsPage, m2UserApplications);
		M2UserApplications m2UserApplicationsEntity = m2UserApplicationsService.getById(m2UserApplications.getId());
		if(m2UserApplicationsEntity==null) {
			return Result.error("未找到对应数据");
		}
		m2UserApplicationsService.updateMain(m2UserApplications, m2UserApplicationsPage.getM2UserResumeList());
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "m2用户申请表-通过id删除")
	@Operation(summary="m2用户申请表-通过id删除")
    @RequiresPermissions("m2:m2_user_applications:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		m2UserApplicationsService.delMain(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "m2用户申请表-批量删除")
	@Operation(summary="m2用户申请表-批量删除")
    @RequiresPermissions("m2:m2_user_applications:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.m2UserApplicationsService.delBatchMain(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功！");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "m2用户申请表-通过id查询")
	@Operation(summary="m2用户申请表-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<M2UserApplications> queryById(@RequestParam(name="id",required=true) String id) {
		M2UserApplications m2UserApplications = m2UserApplicationsService.getById(id);
		if(m2UserApplications==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(m2UserApplications);

	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "m2用户简历表通过主表ID查询")
	@Operation(summary="m2用户简历表主表ID查询")
	@GetMapping(value = "/queryM2UserResumeByMainId")
	public Result<List<M2UserResume>> queryM2UserResumeListByMainId(@RequestParam(name="id",required=true) String id) {
		List<M2UserResume> m2UserResumeList = m2UserResumeService.selectByMainId(id);
		return Result.OK(m2UserResumeList);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param m2UserApplications
    */
    @RequiresPermissions("m2:m2_user_applications:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, M2UserApplications m2UserApplications) {
      // Step.1 组装查询条件查询数据
      QueryWrapper<M2UserApplications> queryWrapper = QueryGenerator.initQueryWrapper(m2UserApplications, request.getParameterMap());
      LoginUser sysUser = (LoginUser) SecurityUtils.getSubject().getPrincipal();

      //配置选中数据查询条件
      String selections = request.getParameter("selections");
      if(oConvertUtils.isNotEmpty(selections)) {
         List<String> selectionList = Arrays.asList(selections.split(","));
         queryWrapper.in("id",selectionList);
      }
      //Step.2 获取导出数据
      List<M2UserApplications> m2UserApplicationsList = m2UserApplicationsService.list(queryWrapper);

      // Step.3 组装pageList
      List<M2UserApplicationsPage> pageList = new ArrayList<M2UserApplicationsPage>();
      for (M2UserApplications main : m2UserApplicationsList) {
          M2UserApplicationsPage vo = new M2UserApplicationsPage();
          BeanUtils.copyProperties(main, vo);
          List<M2UserResume> m2UserResumeList = m2UserResumeService.selectByMainId(main.getId());
          vo.setM2UserResumeList(m2UserResumeList);
          pageList.add(vo);
      }

      // Step.4 AutoPoi 导出Excel
      ModelAndView mv = new ModelAndView(new JeecgEntityExcelView());
      mv.addObject(NormalExcelConstants.FILE_NAME, "m2用户申请表列表");
      mv.addObject(NormalExcelConstants.CLASS, M2UserApplicationsPage.class);
      mv.addObject(NormalExcelConstants.PARAMS, new ExportParams("m2用户申请表数据", "导出人:"+sysUser.getRealname(), "m2用户申请表"));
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
    @RequiresPermissions("m2:m2_user_applications:importExcel")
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
              List<M2UserApplicationsPage> list = ExcelImportUtil.importExcel(file.getInputStream(), M2UserApplicationsPage.class, params);
              for (M2UserApplicationsPage page : list) {
                  M2UserApplications po = new M2UserApplications();
                  BeanUtils.copyProperties(page, po);
                  m2UserApplicationsService.saveMain(po, page.getM2UserResumeList());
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
