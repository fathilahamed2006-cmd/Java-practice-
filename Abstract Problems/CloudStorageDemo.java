abstract class CloudFile {
    String fileName;
    double storageSize;
    static final double MAX_FILE_SIZE = 1000;
    CloudFile(String fileName, double storageSize) {
        this.fileName = fileName;
        this.storageSize = storageSize;
    }
    abstract double calculateStorageCost();
    void validateFile() {
        System.out.println("File Name: " + fileName);

        if (storageSize <= MAX_FILE_SIZE) {
            System.out.println("File Validation Successful");
        } else {
            System.out.println("File Size Exceeded");
        }
    }
}
class ImageFile extends CloudFile {
    ImageFile(String name, double size) {
        super(name, size);
    }
    @Override
    double calculateStorageCost() {
        return storageSize * 2;
    }
}
class VideoFile extends CloudFile {
    VideoFile(String name, double size) {
        super(name, size);
    }
    @Override
    double calculateStorageCost() {
        return storageSize * 5;
    }
}
class DocumentFile extends CloudFile {
    DocumentFile(String name, double size) {
        super(name, size);
    }
    @Override
    double calculateStorageCost() {
        return storageSize * 1;
    }
}
public class CloudStorageDemo {
    public static void main(String[] args) {
        ImageFile image = new ImageFile("photo.jpg", 100);
        System.out.println("IMAGE FILE");
        image.validateFile();
        System.out.println("Storage Cost: " + image.calculateStorageCost());
        System.out.println();
        VideoFile video = new VideoFile("movie.mp4", 200);
        System.out.println("VIDEO FILE");
        video.validateFile();
        System.out.println("Storage Cost: " + video.calculateStorageCost());
        System.out.println();
        DocumentFile document = new DocumentFile("notes.pdf", 50);
        System.out.println("DOCUMENT FILE");
        document.validateFile();
        System.out.println("Storage Cost: " + document.calculateStorageCost());
    }
}
