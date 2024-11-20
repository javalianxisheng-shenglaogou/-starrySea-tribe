package com.bytemyth.auth.application.convert;


import com.bytemyth.auth.application.dto.AuthPermissionDTO;
import com.bytemyth.domain.entity.AuthPermissionBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/*
 * 权限dto转换器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 23:06
 **/
@Mapper
public interface AuthPermissionDTOConverter {

    AuthPermissionDTOConverter INSTANCE = Mappers.getMapper(AuthPermissionDTOConverter.class);

    AuthPermissionBO convertDTOToBO(AuthPermissionDTO authPermissionDTO);

}
