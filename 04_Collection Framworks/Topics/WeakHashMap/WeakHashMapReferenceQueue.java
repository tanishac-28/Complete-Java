package Topics.WeakHashMap;

// Topic: WeakHashMap ReferenceQueue
// Question: Demonstrate how ReferenceQueue tracks collected weak references.

// Important Notes:
// 1. WeakHashMap internally uses ReferenceQueue.
// 2. Its internal queue is not directly accessible.
// 3. This practical demonstrates ReferenceQueue separately.
// 4. Enqueueing happens after the referent is collected.

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

public class WeakHashMapReferenceQueue {

    public static void main(String[] args)
            throws InterruptedException {

        // 1. Create queue
        ReferenceQueue<Object> queue = new ReferenceQueue<>();

        // 2. Create object
        Object object = new Object();

        // 3. Create weak reference
        WeakReference<Object> weakReference =
                new WeakReference<>(object, queue);

        System.out.println("Before GC: " +
                (weakReference.get() != null));

        // 4. Remove strong reference
        object = null;

        // 5. Request GC
        System.gc();

        // 6. Wait for collection
        for (int i = 0; i < 20; i++) {

            if (queue.poll() != null) {
                System.out.println("Reference Enqueued");
                break;
            }

            Thread.sleep(100);
            System.gc();
        }

        // 7. Check reference
        System.out.println("After GC: " +
                (weakReference.get() == null));
    }
}

/*
Expected Output:
Before GC: true
Reference Enqueued
After GC: true

Note:
The last two lines are not guaranteed because GC is nondeterministic.

Time Complexity: O(1) per queue operation
Space Complexity: O(1)
*/