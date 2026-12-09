package kr.me.seesaw.core.domain.category.persistence;

import kr.me.seesaw.core.domain.category.CategoryAuthority;
import kr.me.seesaw.core.domain.category.CategoryAuthorityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class CategoryAuthorityRepositoryImpl implements CategoryAuthorityRepository {
    private final JpaCategoryAuthorityRepository repository;
    @Override public List<CategoryAuthority> findByCategoryId(String categoryId) { return repository.findByCategoryId(categoryId); }
    @Override public void deleteAll(List<CategoryAuthority> authorities) { repository.deleteAll(authorities); }
    @Override public CategoryAuthority save(CategoryAuthority authority) { return repository.save(authority); }
    @Override public void flush() { repository.flush(); }
}
