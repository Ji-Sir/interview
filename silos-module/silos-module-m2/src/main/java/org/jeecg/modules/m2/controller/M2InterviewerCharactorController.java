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
import org.jeecg.modules.m2.entity.M2InterviewerCharactor;
import org.jeecg.modules.m2.service.IM2InterviewerCharactorService;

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
 * @Description: m2虚拟面试官性格
 * @Author: jeecg-boot
 * @Date:   2025-07-25
 * @Version: V1.0
 */
@Tag(name="m2虚拟面试官性格")
@RestController
@RequestMapping("/m2/m2InterviewerCharactor")
@Slf4j
public class M2InterviewerCharactorController extends JeecgController<M2InterviewerCharactor, IM2InterviewerCharactorService> {
	@Autowired
	private IM2InterviewerCharactorService m2InterviewerCharactorService;
	
	/**
	 * 分页列表查询
	 *
	 * @param m2InterviewerCharactor
	 * @param pageNo
	 * @param pageSize
	 * @param req
	 * @return
	 */
	//@AutoLog(value = "m2虚拟面试官性格-分页列表查询")
	@Operation(summary="m2虚拟面试官性格-分页列表查询")
	@GetMapping(value = "/list")
	public Result<IPage<M2InterviewerCharactor>> queryPageList(M2InterviewerCharactor m2InterviewerCharactor,
								   @RequestParam(name="pageNo", defaultValue="1") Integer pageNo,
								   @RequestParam(name="pageSize", defaultValue="10") Integer pageSize,
								   HttpServletRequest req) {
        QueryWrapper<M2InterviewerCharactor> queryWrapper = QueryGenerator.initQueryWrapper(m2InterviewerCharactor, req.getParameterMap());
		Page<M2InterviewerCharactor> page = new Page<M2InterviewerCharactor>(pageNo, pageSize);
		IPage<M2InterviewerCharactor> pageList = m2InterviewerCharactorService.page(page, queryWrapper);
		return Result.OK(pageList);
	}
	
	/**
	 *   添加
	 *
	 * @param m2InterviewerCharactor
	 * @return
	 */
	@AutoLog(value = "m2虚拟面试官性格-添加")
	@Operation(summary="m2虚拟面试官性格-添加")
	@RequiresPermissions("m2:m2_interviewer_charactor:add")
	@PostMapping(value = "/add")
	public Result<String> add(@RequestBody M2InterviewerCharactor m2InterviewerCharactor) {
		m2InterviewerCharactorService.save(m2InterviewerCharactor);
		return Result.OK("添加成功！");
	}
	
	/**
	 *  编辑
	 *
	 * @param m2InterviewerCharactor
	 * @return
	 */
	@AutoLog(value = "m2虚拟面试官性格-编辑")
	@Operation(summary="m2虚拟面试官性格-编辑")
	@RequiresPermissions("m2:m2_interviewer_charactor:edit")
	@RequestMapping(value = "/edit", method = {RequestMethod.PUT,RequestMethod.POST})
	public Result<String> edit(@RequestBody M2InterviewerCharactor m2InterviewerCharactor) {
		m2InterviewerCharactorService.updateById(m2InterviewerCharactor);
		return Result.OK("编辑成功!");
	}
	
	/**
	 *   通过id删除
	 *
	 * @param id
	 * @return
	 */
	@AutoLog(value = "m2虚拟面试官性格-通过id删除")
	@Operation(summary="m2虚拟面试官性格-通过id删除")
	@RequiresPermissions("m2:m2_interviewer_charactor:delete")
	@DeleteMapping(value = "/delete")
	public Result<String> delete(@RequestParam(name="id",required=true) String id) {
		m2InterviewerCharactorService.removeById(id);
		return Result.OK("删除成功!");
	}
	
	/**
	 *  批量删除
	 *
	 * @param ids
	 * @return
	 */
	@AutoLog(value = "m2虚拟面试官性格-批量删除")
	@Operation(summary="m2虚拟面试官性格-批量删除")
	@RequiresPermissions("m2:m2_interviewer_charactor:deleteBatch")
	@DeleteMapping(value = "/deleteBatch")
	public Result<String> deleteBatch(@RequestParam(name="ids",required=true) String ids) {
		this.m2InterviewerCharactorService.removeByIds(Arrays.asList(ids.split(",")));
		return Result.OK("批量删除成功!");
	}
	
	/**
	 * 通过id查询
	 *
	 * @param id
	 * @return
	 */
	//@AutoLog(value = "m2虚拟面试官性格-通过id查询")
	@Operation(summary="m2虚拟面试官性格-通过id查询")
	@GetMapping(value = "/queryById")
	public Result<M2InterviewerCharactor> queryById(@RequestParam(name="id",required=true) String id) {
		M2InterviewerCharactor m2InterviewerCharactor = m2InterviewerCharactorService.getById(id);
		if(m2InterviewerCharactor==null) {
			return Result.error("未找到对应数据");
		}
		return Result.OK(m2InterviewerCharactor);
	}

    /**
    * 导出excel
    *
    * @param request
    * @param m2InterviewerCharactor
    */
    @RequiresPermissions("m2:m2_interviewer_charactor:exportXls")
    @RequestMapping(value = "/exportXls")
    public ModelAndView exportXls(HttpServletRequest request, M2InterviewerCharactor m2InterviewerCharactor) {
        return super.exportXls(request, m2InterviewerCharactor, M2InterviewerCharactor.class, "m2虚拟面试官性格");
    }

    /**
      * 通过excel导入数据
    *
    * @param request
    * @param response
    * @return
    */
    @RequiresPermissions("m2:m2_interviewer_charactor:importExcel")
    @RequestMapping(value = "/importExcel", method = RequestMethod.POST)
    public Result<?> importExcel(HttpServletRequest request, HttpServletResponse response) {
        return super.importExcel(request, response, M2InterviewerCharactor.class);
    }

}
