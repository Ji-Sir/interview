package org.jeecg.modules.m2.controller;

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
import org.jeecg.modules.m2.entity.M2Company;
import org.jeecg.modules.m2.service.IM2CompanyService;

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
 * @Description: m2公司表
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Tag(name="m2公司表")
@RestController
@RequestMapping("/m2/m2Company")
@Slf4j
public class M2CompanyController extends JeecgController<M2Company, IM2CompanyService> {
	@Autowired
	private IM2CompanyService m2CompanyService;
	
	/**
	 * 分页列表查询
	 *
	 * @param m2Company
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "m2公司表-分页列表查询")
	@Operation(summary="m2公司表-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<M2Company>> queryPageList(M2Company m2Company,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<M2Company> queryWrapper = QueryGenerator.initQueryWrapper(m2Company, req.getParameterMap());
		Page<M2Company> page = new Page<M2Company>(pageNo, pageSize);
		IPage<M2Company> pageList = m2CompanyService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param m2Company
	 * @return
	 */
	@AutoLog(value = "m2公司表-添加")
	@Operation(summary="m2公司表-添加")
	@RequiresPermissions("m2:m2_company:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody M2Company m2Company) {
		m2CompanyService.save(m2Company);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param m2Company
	 * @return
	 */
	@AutoLog(value = "m2公司表-编辑")
	@Operation(summary="m2公司表-编辑")
	@RequiresPermissions("m2:m2_company:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody M2Company m2Company) {
		m2CompanyService.updateById(m2Company);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "m2公司表-通过id删除")
	@Operation(summary="m2公司表-通过id删除")
	@RequiresPermissions("m2:m2_company:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		m2CompanyService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "m2公司表-批量删除")
	@Operation(summary="m2公司表-批量删除")
	@RequiresPermissions("m2:m2_company:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.m2CompanyService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "m2公司表-通过id查询")
	@Operation(summary="m2公司表-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<M2Company> queryById(@RequestParam(name="id",required=true) String id) {
		M2Company m2Company = m2CompanyService.getById(id);
		if(m2Company==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(m2Company);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param m2Company
    */
    @RequiresPermissions("m2:m2_company:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, M2Company m2Company) {
        return super.exportXls(request, m2Company, M2Company.class, "m2公司表");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("m2:m2_company:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, M2Company.class);
    }

}
