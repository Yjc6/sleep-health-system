package com.sleep.helper.mapper;

import com.sleep.helper.entity.Music;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface MusicMapper {

    int insert(Music music);

    int updateById(Music music);

    int deleteById(@Param("musicId") Long musicId);

    Music selectById(@Param("musicId") Long musicId);

    List<Music> selectAll();

    List<Music> selectByCategory(@Param("category") String category);

    List<Music> selectByKeyword(@Param("keyword") String keyword);

    int incrementPlayCount(@Param("musicId") Long musicId);
}
