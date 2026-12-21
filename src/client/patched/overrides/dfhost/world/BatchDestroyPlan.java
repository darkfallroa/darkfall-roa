// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.world;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Locale;

public final class BatchDestroyPlan {
    public static final int MAX = 2000;

    public static String fingerprint(long[] lArray) {
        if (lArray == null || lArray.length < 1 || lArray.length > 2000) {
            throw new IllegalArgumentException("Invalid batch size.");
        }
        long[] lArray2 = (long[])lArray.clone();
        int n = 0;
        while (n < lArray2.length) {
            int n2 = n++;
            lArray2[n2] = lArray2[n2] & 0xFFFFFFFFFFFFL;
        }
        Arrays.sort(lArray2);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            for (int i = 0; i < lArray2.length; ++i) {
                if (lArray2[i] == 0L || i > 0 && lArray2[i] == lArray2[i - 1]) {
                    throw new IllegalArgumentException("Invalid or duplicate batch item.");
                }
                for (int j = 56; j >= 0; j -= 8) {
                    messageDigest.update((byte)(lArray2[i] >>> j));
                }
            }
            StringBuilder stringBuilder = new StringBuilder(64);
            for (byte by : messageDigest.digest()) {
                stringBuilder.append(String.format(Locale.ROOT, "%02x", by & 0xFF));
            }
            return stringBuilder.toString();
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            throw new IllegalStateException(noSuchAlgorithmException);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static int execute(long[] lArray, int n, String string, Backend backend) {
        if (lArray == null || lArray.length != n || !BatchDestroyPlan.fingerprint(lArray).equals(string)) {
            throw new IllegalArgumentException("The matching items changed. Confirm the batch again.");
        }
        for (long l : lArray) {
            backend.validate(l);
        }
        if (!backend.lock()) {
            throw new IllegalArgumentException("These items are currently in use.");
        }
        int n2 = 0;
        try {
            for (long l : lArray) {
                backend.remove(l);
                ++n2;
            }
            int n3 = n2;
            return n3;
        }
        finally {
            backend.unlock();
        }
    }

    private BatchDestroyPlan() {
    }

    public static interface Backend {
        public void validate(long var1);

        public boolean lock();

        public void remove(long var1);

        public void unlock();
    }
}

