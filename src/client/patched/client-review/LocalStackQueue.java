import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public final class LocalStackQueue {
    private static final long MERGE_INTERVAL_MS = 150L;
    private static final long SAME_TARGET_GRACE_MS = 320L;
    private final ArrayDeque<Object[]> waiting = new ArrayDeque();
    private final Set<Object> sources = new HashSet<Object>();
    private final HashMap<Object, Long> projected = new HashMap();
    private Object lastSource;
    private Object lastTarget;
    private long lastSend;
    private long nextSend;

    public boolean add(Object object, Object object2, Backend backend) {
        if (!(object != null && object2 != null && this.waiting.size() + this.sources.size() < 4000 && backend.present(object) && backend.present(object2) && backend.compatible(object, object2))) {
            return false;
        }
        Object object3 = backend.key(object);
        if (object3 == null || object3.equals(backend.key(object2)) || !this.sources.add(object3)) {
            return false;
        }
        this.waiting.add(new Object[]{object, object2});
        return true;
    }

    public int size() {
        return this.waiting.size();
    }

    public void clear() {
        this.waiting.clear();
        this.sources.clear();
        this.projected.clear();
        this.lastSource = null;
        this.lastTarget = null;
        this.nextSend = 0L;
    }

    public void tick(long l, Backend backend) {
        if (l < this.nextSend) {
            return;
        }
        while (!this.waiting.isEmpty()) {
            Object[] objectArray = this.waiting.peek();
            if (!(backend.present(objectArray[0]) && backend.present(objectArray[1]) && backend.compatible(objectArray[0], objectArray[1]))) {
                this.waiting.remove();
                continue;
            }
            int n = backend.quantity(objectArray[0]);
            int n2 = backend.quantity(objectArray[1]);
            Object object = backend.key(objectArray[1]);
            if (object.equals(this.lastTarget) && l - this.lastSend < 320L && backend.present(this.lastSource)) {
                return;
            }
            this.waiting.remove();
            long l2 = (long)n + Math.max((long)n2, this.projected.getOrDefault(object, 0L));
            if (n <= 0 || n2 <= 0 || l2 > Integer.MAX_VALUE) continue;
            this.projected.put(object, l2);
            this.lastSource = objectArray[0];
            this.lastTarget = object;
            this.lastSend = l;
            this.nextSend = l + 150L;
            try {
                backend.merge(objectArray[0], objectArray[1]);
            }
            catch (RuntimeException runtimeException) {
                this.clear();
                backend.stopped("Stack merge could not be sent: " + runtimeException);
            }
            return;
        }
        if (this.lastSource == null || l - this.lastSend >= 320L || !backend.present(this.lastSource)) {
            this.clear();
        }
    }

    public static interface Backend {
        public Object key(Object var1);

        public boolean present(Object var1);

        public int quantity(Object var1);

        public boolean compatible(Object var1, Object var2);

        public void merge(Object var1, Object var2);

        public void stopped(String var1);
    }
}
