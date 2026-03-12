package photomanger.demo.service;

import photomanger.demo.model.FileData;
import photomanger.demo.repository.FileRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class FileService {

    private final FileRepository repository;

    public FileService(FileRepository repository) {
        this.repository = repository;
    }

    public FileData uploadFile(MultipartFile file) throws IOException {

        FileData data = new FileData();

        data.setName(file.getOriginalFilename());
        data.setType(file.getContentType());
        data.setData(file.getBytes());

        return repository.save(data);
    }

    public List<FileData> getAllFiles() {
        return repository.findAll();
    }

    public FileData getFile(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteFile(Long id) {
        repository.deleteById(id);
    }
}