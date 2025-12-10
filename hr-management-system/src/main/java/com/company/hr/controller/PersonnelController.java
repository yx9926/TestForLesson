package com.company.hr.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.company.hr.dto.PublicChangeDTO;
import com.company.hr.dto.PublicChangeQueryDTO;
import com.company.hr.entity.PersonnelChange;
import com.company.hr.service.PersonnelService;
import com.company.hr.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/personnel")
public class PersonnelController {

    @Autowired
    private PersonnelService personnelService;

    /**
     * 记录人事变动
     */
    @PostMapping("/change")
    public Result<Boolean> recordChange(@RequestBody PersonnelChange change) {
        try {
            boolean success = personnelService.recordPersonnelChange(
                    change.getPersonId(),
                    change.getChangeCode(),
                    change.getDescription()
            );
            return success ? Result.success("记录成功") : Result.error("记录失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取人事变动公示列表
     */
    @GetMapping("/public/list")
    public Result<IPage<PublicChangeDTO>> getPublicChanges(PublicChangeQueryDTO query) {
        try {
            IPage<PublicChangeDTO> page = personnelService.getPublicChanges(query);
            return Result.success(page);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取指定员工的人事变动历史
     */
    @GetMapping("/history/{personId}")
    public Result<IPage<PublicChangeDTO>> getChangeHistory(
            @PathVariable String personId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            IPage<PublicChangeDTO> page = personnelService.getChangeHistoryByPersonId(personId, pageNum, pageSize);
            return Result.success(page);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取最新的人事变动（用于首页展示）
     */
    @GetMapping("/public/latest")
    public Result<IPage<PublicChangeDTO>> getLatestChanges(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "5") Integer pageSize) {
        try {
            PublicChangeQueryDTO query = new PublicChangeQueryDTO();
            query.setPageNum(pageNum);
            query.setPageSize(pageSize);

            IPage<PublicChangeDTO> page = personnelService.getPublicChanges(query);
            return Result.success(page);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 根据ID获取人事变动详情
     */
    @GetMapping("/{id}")
    public Result<PersonnelChange> getChangeDetail(@PathVariable Long id) {
        try {
            PersonnelChange change = personnelService.getById(id);
            if (change == null) {
                return Result.error("记录不存在");
            }

            return Result.success(change);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}