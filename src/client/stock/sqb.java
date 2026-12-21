// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public final class sqb {
    public static final float cywb = 214.83762f;
    private static final int cywc = 1163150931;
    private static final int cywd = 32;
    private static final int cywe = 512;
    private final float[] cywf = new float[262144];
    private final boolean[] cywg = new boolean[262144];
    private float MinHeight = Float.MAX_VALUE;
    private float qgl = -3.4028235E38f;

    private sqb(byte[] byArray) {
        int n;
        ByteBuffer byteBuffer = ByteBuffer.wrap(byArray).order(ByteOrder.LITTLE_ENDIAN);
        if (byArray.length < 24 || byteBuffer.getInt(0) != 1163150931) {
            throw new IOException("not a .ter - wrong magic");
        }
        int n2 = byteBuffer.getInt(8);
        int n3 = byteBuffer.getInt(12);
        int n4 = byteBuffer.getInt(16);
        int n5 = byteBuffer.getInt(20);
        int n6 = 24;
        for (n = 0; n < n4; ++n) {
            n6 += 4 + 4 * byteBuffer.getInt(n6);
        }
        n = (n6 += n4 * n5 * 16) + n2 * 32 + n3 * 4;
        if (n != byArray.length) {
            throw new IOException("parsed to " + n + " bytes but the file is " + byArray.length);
        }
        Arrays.fill(this.cywf, Float.NaN);
        for (int i = 0; i < n2; ++i) {
            int n7 = n6 + i * 32;
            float f = byteBuffer.getFloat(n7);
            float f2 = byteBuffer.getFloat(n7 + 4);
            float f3 = byteBuffer.getFloat(n7 + 8);
            float f4 = byteBuffer.getFloat(n7 + 16);
            int n8 = sqb.eqj((int)((f + 512.0f) / 1024.0f * 512.0f));
            int n9 = sqb.eqj((int)((f3 + 512.0f) / 1024.0f * 512.0f));
            int n10 = n9 * 512 + n8;
            if (Float.isNaN(this.cywf[n10]) || f2 > this.cywf[n10]) {
                this.cywf[n10] = f2;
            }
            if (f4 < -0.3f) {
                this.cywg[n10] = true;
            }
            if (f2 < this.MinHeight) {
                this.MinHeight = f2;
            }
            if (!(f2 > this.qgl)) continue;
            this.qgl = f2;
        }
    }

    private static int eqj(int n) {
        if (n < 0) {
            return 0;
        }
        if (n >= 512) {
            return 511;
        }
        return n;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static sqb aaq(File file) {
        try (RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");){
            byte[] byArray = new byte[(int)randomAccessFile.length()];
            randomAccessFile.readFully(byArray);
            sqb sqb2 = new sqb(byArray);
            return sqb2;
        }
    }

    public float getMinHeight() {
        return this.MinHeight;
    }

    public float yuh() {
        return this.qgl;
    }

    public boolean asf(int n, int n2) {
        return this.aar(n, n2, false);
    }

    public boolean asg(int n, int n2) {
        return this.aar(n, n2, true);
    }

    private boolean aar(int n, int n2, boolean bl) {
        int n3 = sqb.eqj((int)((float)n * 14.6285715f / 1024.0f * 512.0f));
        int n4 = sqb.eqj((int)((float)(n + 1) * 14.6285715f / 1024.0f * 512.0f));
        int n5 = sqb.eqj((int)((float)n2 * 14.6285715f / 1024.0f * 512.0f));
        int n6 = sqb.eqj((int)((float)(n2 + 1) * 14.6285715f / 1024.0f * 512.0f));
        for (int i = n5; i <= n6; ++i) {
            for (int j = n3; j <= n4; ++j) {
                float f;
                int n7 = i * 512 + j;
                if (!(bl ? this.cywg[n7] : !Float.isNaN(f = this.cywf[n7]) && f < 214.83762f)) continue;
                return true;
            }
        }
        return false;
    }

    public BufferedImage yui() {
        BufferedImage bufferedImage = new BufferedImage(512, 512, 1);
        float f = Math.max(1.0f, this.qgl - 214.83762f);
        float f2 = Math.max(1.0f, 214.83762f - this.MinHeight);
        for (int i = 0; i < 512; ++i) {
            for (int j = 0; j < 512; ++j) {
                float f3;
                int n;
                int n2;
                int n3;
                float f4 = this.cywf[i * 512 + j];
                if (Float.isNaN(f4)) {
                    n3 = 24;
                    n2 = 24;
                    n = 32;
                } else if (f4 < 214.83762f) {
                    f3 = Math.min(1.0f, (214.83762f - f4) / f2);
                    n3 = (int)(20.0f + 30.0f * (1.0f - f3));
                    n2 = (int)(60.0f + 70.0f * (1.0f - f3));
                    n = (int)(110.0f + 90.0f * (1.0f - f3));
                } else {
                    f3 = Math.min(1.0f, (f4 - 214.83762f) / f);
                    n3 = (int)(70.0f + 150.0f * f3);
                    n2 = (int)(95.0f + 125.0f * f3);
                    n = (int)(60.0f + 90.0f * f3);
                }
                if (j > 0 && i > 0) {
                    f3 = this.cywf[i * 512 + j];
                    float f5 = this.cywf[i * 512 + j - 1];
                    float f6 = this.cywf[(i - 1) * 512 + j];
                    if (!(Float.isNaN(f3) || Float.isNaN(f5) || Float.isNaN(f6))) {
                        float f7 = (f3 - f5 + (f3 - f6)) * 4.0f;
                        int n4 = (int)Math.max(-45.0f, Math.min(45.0f, f7));
                        n3 += n4;
                        n2 += n4;
                        n += n4;
                    }
                }
                bufferedImage.setRGB(j, i, sqb.fsz(n3) << 16 | sqb.fsz(n2) << 8 | sqb.fsz(n));
            }
        }
        return bufferedImage;
    }

    private static int fsz(int n) {
        if (n < 0) {
            return 0;
        }
        if (n > 255) {
            return 255;
        }
        return n;
    }
}

