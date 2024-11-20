package com.bytemyth.topic.infra.basic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bytemyth.topic.infra.basic.entity.TopicLiked;
import com.bytemyth.topic.infra.basic.service.TopicLikedService;
import com.bytemyth.topic.infra.basic.mapper.TopicLikedDao;
import org.springframework.stereotype.Service;

/**
* @author LittleBear
* @description 针对表【topic_liked(题目点赞表)】的数据库操作Service实现
* @createDate 2024-11-13 12:51:37
*/
@Service
public class TopicLikedServiceImpl extends ServiceImpl<TopicLikedDao, TopicLiked>
implements TopicLikedService{

}
