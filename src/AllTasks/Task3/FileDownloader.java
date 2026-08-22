package AllTasks.Task3;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * Multi-Threaded Task Execution System for EliteTechIntern - Task 3
 * Simulates concurrent file downloading using ExecutorService and Callable tasks.
 */
public class FileDownloader {

    // Callable task representing an individual file download operation
    static class DownloadTask implements Callable<String> {
        private final String fileName;
        private final int downloadTimeMillis;

        public DownloadTask(String fileName, int downloadTimeMillis) {
            this.fileName = fileName;
            this.downloadTimeMillis = downloadTimeMillis;
        }

        @Override
        public String call() throws Exception {
            String threadName = Thread.currentThread().getName();
            System.out.printf("[%s] Starting download: %s...\n", threadName, fileName);

            // Simulate network download delay
            Thread.sleep(downloadTimeMillis);

            System.out.printf("[%s] Completed download: %s!\n", threadName, fileName);
            return String.format("File '%s' downloaded successfully (%d ms).", fileName, downloadTimeMillis);
        }
    }

    public static void main(String[] args) {
        System.out.println("   MULTI-THREADED FILE DOWNLOAD MANAGER          ");
        System.out.println("------------------------------------------------------------\n");

        // Define files to download with simulated sizes/times
        List<DownloadTask> tasks = new ArrayList<>();
        tasks.add(new DownloadTask("Document_PDF.pdf", 2500));
        tasks.add(new DownloadTask("Dataset_CSV.csv", 1500));
        tasks.add(new DownloadTask("Image_HD.png", 3000));
        tasks.add(new DownloadTask("Archive_ZIP.zip", 2000));
        tasks.add(new DownloadTask("Video_Clip.mp4", 4000));

        // Create a fixed thread pool with 3 worker threads
        int poolSize = 3;
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);

        System.out.printf("Initializing thread pool with %d active threads...\n\n", poolSize);
        long startTime = System.currentTimeMillis();

        try {
            // Submit all tasks and receive Future handles
            List<Future<String>> results = executor.invokeAll(tasks);

            System.out.println("\n--- All Downloads Processed ---\n");

            // Process results as they complete
            for (Future<String> result : results) {
                System.out.println("[SUCCESS] " + result.get());
            }

        } catch (InterruptedException | ExecutionException e) {
            System.err.println("An error occurred during task execution: " + e.getMessage());
            Thread.currentThread().interrupt();
        } finally {
            // Shutdown the executor service cleanly
            executor.shutdown();
            long totalTime = System.currentTimeMillis() - startTime;
            System.out.println("\n-------------------------------------------------------------");
            System.out.printf(" Total execution time: %.2f seconds\n", totalTime / 1000.0);
        }
    }
}