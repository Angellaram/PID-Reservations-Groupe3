
package be.icc.bxl.reservations.category.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import be.icc.bxl.reservations.category.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
