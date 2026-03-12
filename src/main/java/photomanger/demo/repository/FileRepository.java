package photomanger.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import photomanger.demo.model.FileData;

public interface FileRepository extends JpaRepository<FileData, Long> {
}