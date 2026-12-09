package kr.me.seesaw.core.domain.category.persistence;

import kr.me.seesaw.core.domain.category.CategoryAuthority;
import org.springframework.data.repository.Repository;
import java.util.List;

interface JpaCategoryAuthorityRepository extends Repository<CategoryAuthority, String> {
    List<CategoryAuthority> findByCategoryId(String categoryId);
    void deleteAll(Iterable<? extends CategoryAuthority> authorities);
    CategoryAuthority save(CategoryAuthority authority);
    void flush();
}
