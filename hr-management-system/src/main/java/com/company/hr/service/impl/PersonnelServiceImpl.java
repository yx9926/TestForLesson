package com.company.hr.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.company.hr.dto.PublicChangeDTO;
import com.company.hr.dto.PublicChangeQueryDTO;
import com.company.hr.entity.PersonnelChange;
import com.company.hr.mapper.PersonnelChangeMapper;
import com.company.hr.service.PersonnelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonnelServiceImpl extends ServiceImpl<PersonnelChangeMapper, PersonnelChange>
        implements PersonnelService {

    @Autowired
    private PersonnelChangeMapper personnelChangeMapper;

    @Override
    public boolean recordPersonnelChange(String personId, String changeCode, String description) {
        PersonnelChange change = new PersonnelChange();
        change.setPersonId(personId);
        change.setChangeCode(changeCode);
        change.setDescription(description);
        change.setChangeDate(new Date());
        change.setCreateTime(new Date());

        return this.save(change);
    }

    @Override
    public IPage<PublicChangeDTO> getPublicChanges(PublicChangeQueryDTO query) {
        Page<PublicChangeDTO> page = new Page<>(query.getPageNum(), query.getPageSize());
        return personnelChangeMapper.selectPublicChanges(page, query);
    }

    @Override
    public IPage<PublicChangeDTO> getChangeHistoryByPersonId(String personId, Integer pageNum, Integer pageSize) {
        // 创建分页对象
        Page<PersonnelChange> entityPage = new Page<>(pageNum, pageSize);

        // 查询指定员工的变动历史
        LambdaQueryWrapper<PersonnelChange> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PersonnelChange::getPersonId, personId)
                .orderByDesc(PersonnelChange::getChangeDate);

        // 执行查询
        IPage<PersonnelChange> changePage = this.page(entityPage, queryWrapper);

        // 转换为DTO
        Page<PublicChangeDTO> resultPage = new Page<>();
        resultPage.setCurrent(changePage.getCurrent());
        resultPage.setSize(changePage.getSize());
        resultPage.setTotal(changePage.getTotal());
        resultPage.setPages(changePage.getPages());

        // 转换记录
        List<PublicChangeDTO> records = changePage.getRecords().stream()
                .map(change -> {
                    PublicChangeDTO dto = new PublicChangeDTO();
                    dto.setId(change.getId());
                    dto.setPersonId(change.getPersonId());
                    dto.setChangeCode(change.getChangeCode());
                    dto.setDescription(change.getDescription());
                    dto.setChangeDate(change.getChangeDate());
                    dto.setCreateTime(change.getCreateTime());
                    return dto;
                })
                .collect(Collectors.toList());

        resultPage.setRecords(records);
        return resultPage;
    }
}