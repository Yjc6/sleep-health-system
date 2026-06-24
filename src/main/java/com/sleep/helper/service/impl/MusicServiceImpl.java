package com.sleep.helper.service.impl;

import com.sleep.helper.entity.Music;
import com.sleep.helper.mapper.MusicMapper;
import com.sleep.helper.service.MusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MusicServiceImpl implements MusicService {

    @Autowired
    private MusicMapper musicMapper;

    @Override
    public boolean add(Music music) {
        music.setPlayCount(0);
        music.setCreateTime(new Date());
        return musicMapper.insert(music) > 0;
    }

    @Override
    public boolean update(Music music) {
        return musicMapper.updateById(music) > 0;
    }

    @Override
    public boolean delete(Long musicId) {
        return musicMapper.deleteById(musicId) > 0;
    }

    @Override
    public Music getById(Long musicId) {
        return musicMapper.selectById(musicId);
    }

    @Override
    public List<Music> getAll() {
        return musicMapper.selectAll();
    }

    @Override
    public List<Music> getByCategory(String category) {
        return musicMapper.selectByCategory(category);
    }

    @Override
    public List<Music> search(String keyword) {
        return musicMapper.selectByKeyword(keyword);
    }

    @Override
    public void incrementPlayCount(Long musicId) {
        musicMapper.incrementPlayCount(musicId);
    }
}
