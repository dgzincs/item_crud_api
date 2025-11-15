package com.projetopoo.item_crud_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.projetopoo.item_crud_api.Item.*;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
}
