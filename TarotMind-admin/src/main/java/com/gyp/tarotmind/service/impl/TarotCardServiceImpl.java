package com.gyp.tarotmind.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gyp.tarotmind.mapper.TarotCardMapper;
import com.gyp.tarotmind.pojo.TarotCard;
import com.gyp.tarotmind.service.TarotCardService;
import org.springframework.stereotype.Service;

@Service
public class TarotCardServiceImpl extends ServiceImpl<TarotCardMapper, TarotCard> implements TarotCardService {
}
