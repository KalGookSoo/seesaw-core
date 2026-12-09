package kr.me.seesaw.core.domain.category;

import java.util.List;

public interface CategoryAuthorityRepository {
    List<CategoryAuthority> findByCategoryId(String categoryId);
    void deleteAll(List<CategoryAuthority> authorities);
    CategoryAuthority save(CategoryAuthority authority);
    void flush();
}
