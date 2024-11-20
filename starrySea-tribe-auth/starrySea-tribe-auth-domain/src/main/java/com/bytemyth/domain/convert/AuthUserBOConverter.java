package com.bytemyth.domain.convert;


import com.bytemyth.auth.infra.basic.entity.AuthUser;
import com.bytemyth.domain.entity.AuthUserBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/*
 * 用户bo转换器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 22:42
 **/
@Mapper
public interface AuthUserBOConverter {

    AuthUserBOConverter INSTANCE = Mappers.getMapper(AuthUserBOConverter.class);

    AuthUser convertBOToEntity(AuthUserBO authUserBO);

    AuthUserBO convertEntityToBO(AuthUser authUser);

    List<AuthUserBO> convertEntityToBO(List<AuthUser> authUserList);

}
