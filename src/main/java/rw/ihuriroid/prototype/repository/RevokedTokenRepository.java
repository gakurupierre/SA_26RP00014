
package rw.ihuriroid.prototype.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import rw.ihuriroid.prototype.entity.RevokedToken;

public interface RevokedTokenRepository
        extends JpaRepository<RevokedToken, Long> {

    boolean existsByTokenId(String tokenId);
}
