package in.spring.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.spring.entity.Election;

@Repository
public interface ElectionRepository extends JpaRepository<Election, Long> {

}
