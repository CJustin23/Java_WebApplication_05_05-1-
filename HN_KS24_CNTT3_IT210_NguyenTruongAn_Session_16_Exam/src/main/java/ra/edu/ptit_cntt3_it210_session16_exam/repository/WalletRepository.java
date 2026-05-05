package ra.edu.ptit_cntt3_it210_session16_exam.repository;

import ra.edu.ptit_cntt3_it210_session16_exam.model.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {
}