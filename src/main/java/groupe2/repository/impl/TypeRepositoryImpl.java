package groupe2.repository.impl;

import groupe2.entity.Type;
import groupe2.repository.TypeRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class TypeRepositoryImpl implements TypeRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public Type save(Type type) {
        return entityManager.merge(type);
    }

    @Override
    public List<Type> findAll() {
        return entityManager
                .createQuery("FROM Type", Type.class)
                .getResultList();
    }

    @Override
    public Type findById(Long id) {
        return entityManager.find(Type.class, id);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Type type = findById(id);
        if (type != null) {
            entityManager.remove(type);
        }
    }
}
