package com.sleep.helper.service;

import com.sleep.helper.entity.Music;

import java.util.List;

public interface MusicService {

    boolean add(Music music);

    boolean update(Music music);

    boolean delete(Long musicId);

    Music getById(Long musicId);

    List<Music> getAll();

    List<Music> getByCategory(String category);

    List<Music> search(String keyword);

    void incrementPlayCount(Long musicId);
}
