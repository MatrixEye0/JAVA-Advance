
import java.util.*;

public class LRUPageReplacement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of pages: ");
        int n = sc.nextInt();

        int[] pages = new int[n];

        System.out.println("Enter page reference string:");
        for (int i = 0; i < n; i++) {
            pages[i] = sc.nextInt();
        }

        System.out.print("Enter number of frames: ");
        int capacity = sc.nextInt();

        ArrayList<Integer> frames = new ArrayList<>();

        int pageFaults = 0;
        int pageHits = 0;

        for (int page : pages) {

            // Check whether page is already present
            if (frames.contains(page)) {

                pageHits++;

                // Remove page from old position
                frames.remove(Integer.valueOf(page));

                // Add it as most recently used
                frames.add(page);

                System.out.println(page + " -> HIT  " + frames);

            } else {

                pageFaults++;

                // If frames are full, remove LRU page
                if (frames.size() == capacity) {
                    frames.remove(0);
                }

                // Add new page
                frames.add(page);

                System.out.println(page + " -> FAULT " + frames);
            }
        }

        System.out.println("\nTotal Page Faults: " + pageFaults);
        System.out.println("Total Page Hits: " + pageHits);

        sc.close();
    }
}
