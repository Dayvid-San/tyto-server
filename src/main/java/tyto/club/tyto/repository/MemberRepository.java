package tyto.club.tyto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tyto.club.tyto.model.Member;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByIdDiscord(String idDiscord);
}
