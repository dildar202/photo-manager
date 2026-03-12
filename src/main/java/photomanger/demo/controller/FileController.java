package photomanger.demo.controller;

import photomanger.demo.model.FileData;
import photomanger.demo.service.FileService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;

import java.io.IOException;

@Controller
public class FileController {

    private final FileService service;

    public FileController(FileService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("files", service.getAllFiles());
        return "index";
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) throws IOException {
        service.uploadFile(file);
        return "redirect:/";
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> download(@PathVariable Long id) {

        FileData file = service.getFile(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + file.getName() + "\"")
                .body(file.getData());
    }

    @GetMapping("/view/{id}")
    public ResponseEntity<byte[]> view(@PathVariable Long id) {

        FileData file = service.getFile(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, file.getType())
                .body(file.getData());
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        service.deleteFile(id);

        return "redirect:/";
    }
}