package com.bytemyth.auth.application.convert;

import com.bytemyth.auth.entity.AuthUserDTO;
import com.bytemyth.domain.entity.AuthUserBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/*
 * 用户dto转换器
 *
 * @Param
 * @Return null
 * @Author LittleBear
 * @Date 2024/11/20 23:07
 **/
@Mapper
public interface AuthUserDTOConverter {

    AuthUserDTOConverter INSTANCE = Mappers.getMapper(AuthUserDTOConverter.class);

    AuthUserBO convertDTOToBO(AuthUserDTO authUserDTO);

    AuthUserDTO convertBOToDTO(AuthUserBO authUserBO);

    List<AuthUserDTO> convertBOToDTO(List<AuthUserBO> authUserBO);

}
