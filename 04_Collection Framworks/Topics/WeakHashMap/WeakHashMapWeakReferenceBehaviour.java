package Topics.WeakHashMap;

// Topic: WeakHashMap Weak Reference Behaviour
// Question: Demonstrate the difference between strong and weak references.

// Important Notes:
// 1. Strong references prevent collection while reachable.
// 2. Weak references do not prevent garbage collection.
// 3. WeakReference.get() returns null after collection.

import java.lang.ref.WeakReference;

public class WeakHashMapWeakReferenceBehaviour {

    public static void main(String[] args) {

        // 1. Create object
        Object object = new Object();

        // 2. Create weak reference
        WeakReference<Object> weakReference =
                new WeakReference<>(object);

        // 3. Check reference
        System.out.println("Before Null: " +
                (weakReference.get() != null));

        // 4. Remove strong reference
        object = null;

        // 5. Check weak reference
        System.out.println("After Null: " +
                (weakReference.get() != null));

        // 6. Request garbage collection
        System.gc();

        // 7. Check current state
        System.out.println("Current Reference: " +
                weakReference.get());
    }
}

/*
Expected Output:
Before Null: true

After Null: true or false
Current Reference: object reference or null

Note:
Garbage collection is not guaranteed immediately.
Output after removing the strong reference is nondeterministic.

Time Complexity: O(1) per operation
Space Complexity: O(1)
*/