package org.sarquamon.javademos.threadsDemo.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ThreadsDemoRepository extends CrudRepository<String, String> {

}
