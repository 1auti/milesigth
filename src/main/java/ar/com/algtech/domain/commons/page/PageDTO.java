package ar.com.algtech.domain.commons.page;

import lombok.Data;

import java.util.List;

@Data
public class PageDTO<T> {

    public static final String SORT_ASC = "ASC";
    public static final String SORT_DESC = "DESC";

    private List<T> content;

    private PagePageableDTO pageable;

    private long totalElements;

    private long totalPages;
    private Boolean last;

    private PageSortDTO sort;

    private Boolean first;
    private int numberOfElements;
    private int size;
    private int number;
    private Boolean empty;


}
