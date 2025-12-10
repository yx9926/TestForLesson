package com.company.hr.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.company.hr.dto.PublicChangeDTO;
import com.company.hr.dto.PublicChangeQueryDTO;
import com.company.hr.entity.PersonnelChange;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PersonnelChangeMapper extends BaseMapper<PersonnelChange> {

    /**
     * 查询人事变动公示列表
     */
    IPage<PublicChangeDTO> selectPublicChanges(IPage<PublicChangeDTO> page, @Param("query") PublicChangeQueryDTO query);
}