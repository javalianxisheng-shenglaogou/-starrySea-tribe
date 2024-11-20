package com.bytemyth.auth.application.convert;

import com.bytemyth.auth.application.dto.AuthRoleDTO;
import com.bytemyth.domain.entity.AuthRoleBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/*
 * 角色dto转换器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 23:07
 **/
@Mapper
public interface AuthRoleDTOConverter {

    AuthRoleDTOConverter INSTANCE = Mappers.getMapper(AuthRoleDTOConverter.class);

    AuthRoleBO convertDTOToBO(AuthRoleDTO authRoleDTO);

}
