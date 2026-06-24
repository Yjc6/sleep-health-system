package com.sleep.helper.common;

import lombok.Data;
import java.util.List;

@Data
public class PageResult<T> {
    private Long total;
    private List<T> rows;
    private Integer pageNum;
    private Integer pageSize;

    public static <T> PageResult<T> of(Long total, List<T> rows) {
        PageResult<T> result = new PageResult<>();
        result.setTotal(total);
        result.setRows(rows);
        return result;
    }
}
