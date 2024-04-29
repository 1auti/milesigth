 package ar.com.algtech.domain.commons.page;

import lombok.Data;

@Data
public class PagePageableDTO {

    private PageSortDTO sort;
    private int pageNumber;
    private int pageSize;
    private int offset;
    private Boolean paged;
    private Boolean unpaged;

}
