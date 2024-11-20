package com.bytemyth.domain.convert;

import com.bytemyth.auth.infra.basic.entity.AuthPermission;
import com.bytemyth.domain.entity.AuthPermissionBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/*
 * 权限bo转换器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 22:42
 **/
@Mapper
public interface AuthPermissionBOConverter {

    AuthPermissionBOConverter INSTANCE = Mappers.getMapper(AuthPermissionBOConverter.class);

    AuthPermission convertBOToEntity(AuthPermissionBO authPermissionBO);

}
