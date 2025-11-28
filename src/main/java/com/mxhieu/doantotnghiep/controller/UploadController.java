package com.mxhieu.doantotnghiep.controller;

import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
public class UploadController {

    /**
     * API nhận từng CHUNK từ FE gửi lên
     * FE sẽ chia file thành nhiều phần nhỏ và gửi từng phần một
     *
     * @param fileId: id duy nhất của file (FE tự tạo UUID) → dùng để gom đúng file
     * @param chunkIndex: thứ tự của chunk (0,1,2,...)
     * @param chunk: phần dữ liệu nhỏ FE upload
     */
    @PostMapping("/chunk")
    public ResponseEntity<?> uploadChunk(
            @RequestParam("fileId") String fileId,
            @RequestParam("chunkIndex") int chunkIndex,
            @RequestParam("chunk") MultipartFile chunk
    ) throws IOException {

        // Tạo thư mục tạm để chứa các chunk của file
        // Ví dụ: uploads/temp/1234-uuid/
        Path uploadTemp = Paths.get("uploads/temp/" + fileId);
        Files.createDirectories(uploadTemp);

        // Tạo file chunk với tên chunk_0, chunk_1, chunk_2,...
        Path chunkPath = uploadTemp.resolve("chunk_" + chunkIndex);

        // Ghi dữ liệu chunk vào file
        Files.write(chunkPath, chunk.getBytes());

        return ResponseEntity.ok("CHUNK RECEIVED");
    }

    /**
     * API MERGE: FE gọi API này khi đã upload xong tất cả chunk
     *
     * @param fileId: file id dùng để xác định thư mục chứa các chunk
     * @param totalChunks: tổng số chunk FE đã gửi lên
     * @param fileName: tên file gốc (vd: video.mp4)
     */
    @PostMapping("/chunk/merge")
    public ResponseEntity<?> mergeChunks(
            @RequestParam String fileId,
            @RequestParam int totalChunks,
            @RequestParam String fileName
    ) throws IOException {

        // Thư mục chứa các chunk đã upload
        Path tempDir = Paths.get("uploads/temp/" + fileId);

        // Thư mục lưu file video hoàn chỉnh sau khi merge
        Path finalDir = Paths.get("uploads/videos");
        Files.createDirectories(finalDir);

        // Đường dẫn file hoàn chỉnh
        Path mergedFile = finalDir.resolve(fileName);

        /**
         * Mở output stream để ghi toàn bộ dữ liệu vào file cuối
         * Duyệt từ chunk_0 → chunk_(totalChunks - 1)
         * Copy từng chunk vào file final
         */
        try (var output = Files.newOutputStream(mergedFile)) {
            for (int i = 0; i < totalChunks; i++) {
                Path chunk = tempDir.resolve("chunk_" + i);

                // Copy dữ liệu chunk vào file final
                Files.copy(chunk, output);
            }
        }

        // Sau khi merge xong → xóa folder temp để giải phóng dung lượng
        FileUtils.deleteDirectory(tempDir.toFile());

        return ResponseEntity.ok("MERGE SUCCESS");
    }
}
