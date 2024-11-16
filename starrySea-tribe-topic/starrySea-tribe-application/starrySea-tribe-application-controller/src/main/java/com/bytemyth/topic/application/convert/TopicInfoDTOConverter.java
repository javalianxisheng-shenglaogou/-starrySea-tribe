package com.bytemyth.topic.application.convert;

import com.bytemyth.topic.application.dto.TopicAnswerDTO;
import com.bytemyth.topic.application.dto.TopicInfoDTO;
import com.bytemyth.topic.application.dto.TopicInfoDetailDTO;
import com.bytemyth.topic.application.dto.TopicInfoPageDTO;
import com.bytemyth.topic.common.entity.PageResult;
import com.bytemyth.topic.domain.entity.TopicAnswerBo;
import com.bytemyth.topic.domain.entity.TopicInfoBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface TopicInfoDTOConverter {
    TopicInfoDTOConverter INSTANCE = Mappers.getMapper(TopicInfoDTOConverter.class);

    TopicInfoDTO covertBoToDTO(TopicInfoBo topicInfoBo);
    TopicInfoBo covertDTOToBo(TopicInfoDTO dto);
    List<TopicInfoDTO> covertBoListToDTOList(List<TopicInfoBo> topicInfoBoList);
    PageResult<TopicInfoPageDTO> covertBoListToDTOPage(PageResult<TopicInfoBo> topicInfoBoPage);
    PageResult<TopicInfoDetailDTO> covertBoListToDetailDTO(PageResult<TopicInfoBo> topicInfoBoPage);
}
