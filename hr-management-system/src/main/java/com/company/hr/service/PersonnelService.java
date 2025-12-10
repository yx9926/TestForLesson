package com.company.hr.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.company.hr.dto.PublicChangeDTO;
import com.company.hr.dto.PublicChangeQueryDTO;
import com.company.hr.entity.PersonnelChange;

public interface PersonnelService extends IService<PersonnelChange> {

    /**
     * 记录人事变动
     */
    boolean recordPersonnelChange(String personId, String changeCode, String description);

    /**
     * 获取人事变动公示列表（分页）
     */
    IPage<PublicChangeDTO> getPublicChanges(PublicChangeQueryDTO query);

    /**
     * 获取指定员工的变动历史
     */
    IPage<PublicChangeDTO> getChangeHistoryByPersonId(String personId, Integer pageNum, Integer pageSize);
}