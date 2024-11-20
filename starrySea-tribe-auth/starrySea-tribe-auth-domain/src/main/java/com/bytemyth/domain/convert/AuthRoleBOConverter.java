package com.bytemyth.domain.convert;


import com.bytemyth.auth.infra.basic.entity.AuthRole;
import com.bytemyth.domain.entity.AuthRoleBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/*
 * 角色bo转换器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 22:42
 **/
@Mapper
public interface AuthRoleBOConverter {

    AuthRoleBOConverter INSTANCE = Mappers.getMapper(AuthRoleBOConverter.class);

    AuthRole convertBOToEntity(AuthRoleBO authRoleBO);

}
