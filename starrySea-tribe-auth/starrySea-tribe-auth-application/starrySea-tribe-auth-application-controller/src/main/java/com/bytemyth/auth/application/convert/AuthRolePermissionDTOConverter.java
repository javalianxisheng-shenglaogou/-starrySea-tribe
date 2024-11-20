package com.bytemyth.auth.application.convert;

import com.bytemyth.auth.application.dto.AuthRolePermissionDTO;
import com.bytemyth.domain.entity.AuthPermissionBO;
import com.bytemyth.domain.entity.AuthRolePermissionBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/*
 * 权限dto转换器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 23:07
 **/
@Mapper
public interface AuthRolePermissionDTOConverter {

    AuthRolePermissionDTOConverter INSTANCE = Mappers.getMapper(AuthRolePermissionDTOConverter.class);

    AuthRolePermissionBO convertDTOToBO(AuthRolePermissionDTO authRolePermissionDTO);

}
