// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public final class spq {
    public static final int cyuj = 70;
    public static final float cyuk = 1024.0f;
    public static final float cyul = 512.0f;
    public static final float cyum = 14.6285715f;
    private static final int cyun = 1162692179;
    private static final int cyuo = 76;
    private static final int cyup = 56;
    private static final int cyuq = 40;
    private final byte[] cyur;
    private final int cyus;
    private final int cyut;
    private final int cyuu;
    private final int cyuv;
    private final int cyuw;
    private final int cyux;
    private final int[] cyuy;
    private final int[] cyuz;

    private spq(byte[] byArray) {
        int n;
        int n2;
        this.cyur = byArray;
        ByteBuffer byteBuffer = ByteBuffer.wrap(byArray).order(ByteOrder.LITTLE_ENDIAN);
        if (byArray.length < 40 || byteBuffer.getInt(0) != 1162692179) {
            throw new IOException("not an .sfm - wrong magic");
        }
        this.cyus = byteBuffer.getInt(8);
        this.cyut = byteBuffer.getInt(12);
        int n3 = byteBuffer.getInt(16);
        this.cyuu = byteBuffer.getInt(24);
        int n4 = byteBuffer.getInt(28);
        int n5 = byteBuffer.getInt(36);
        int n6 = 40;
        this.cyuy = new int[n5];
        for (n2 = 0; n2 < n5; ++n2) {
            this.cyuy[n2] = n6;
            n = byteBuffer.getInt(n6);
            n6 += 76;
            for (int i = 0; i < n; ++i) {
                n6 += 4 + byteBuffer.getInt(n6);
            }
        }
        this.cyuw = n6 + n3 * 8;
        this.cyuv = n4 == 32 ? 4 : 2;
        this.cyux = this.cyuw + this.cyus * this.cyuu;
        n2 = this.cyux + this.cyut * this.cyuv;
        if (n2 != byArray.length) {
            throw new IOException("parsed to " + n2 + " bytes but the file is " + byArray.length);
        }
        this.cyuz = new int[this.cyut];
        for (n = 0; n < this.cyut; ++n) {
            this.cyuz[n] = this.cyuv == 4 ? byteBuffer.getInt(this.cyux + n * 4) : byteBuffer.getShort(this.cyux + n * 2) & 0xFFFF;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static spq aap(File file) {
        try (RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");){
            byte[] byArray = new byte[(int)randomAccessFile.length()];
            randomAccessFile.readFully(byArray);
            spq spq2 = new spq(byArray);
            return spq2;
        }
    }

    public int yub() {
        return this.cyut / 3;
    }

    private float fss(int n) {
        return ByteBuffer.wrap(this.cyur).order(ByteOrder.LITTLE_ENDIAN).getFloat(this.cyuw + n * this.cyuu);
    }

    private float fst(int n) {
        return ByteBuffer.wrap(this.cyur).order(ByteOrder.LITTLE_ENDIAN).getFloat(this.cyuw + n * this.cyuu + 8);
    }

    private int fsu(int n) {
        int n2 = Integer.MAX_VALUE;
        int n3 = Integer.MAX_VALUE;
        int n4 = Integer.MIN_VALUE;
        int n5 = Integer.MIN_VALUE;
        for (int i = 0; i < 3; ++i) {
            int n6 = this.cyuz[n * 3 + i];
            int n7 = Math.round((this.fss(n6) + 512.0f) / 14.6285715f);
            int n8 = Math.round((this.fst(n6) + 512.0f) / 14.6285715f);
            n2 = Math.min(n2, n7);
            n3 = Math.min(n3, n8);
            n4 = Math.max(n4, n7);
            n5 = Math.max(n5, n8);
        }
        if (n4 - n2 > 1 || n5 - n3 > 1) {
            return -1;
        }
        if (n2 < 0 || n3 < 0 || n2 >= 70 || n3 >= 70) {
            return -1;
        }
        return n2 * 70 + n3;
    }

    public boolean[][] yuc() {
        boolean[][] blArray = new boolean[70][70];
        for (int i = 0; i < this.yub(); ++i) {
            int n = this.fsu(i);
            if (n < 0) continue;
            blArray[n / 70][n % 70] = true;
        }
        return blArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void aaa(File file, boolean[][] blArray) {
        int n;
        int n2;
        int[] nArray = new int[this.cyus];
        Arrays.fill(nArray, -1);
        byte[] byArray = new byte[this.cyus * this.cyuu];
        int n3 = 0;
        int[] nArray2 = new int[this.cyut];
        int n4 = 0;
        for (int i = 0; i < this.yub(); ++i) {
            int n5 = this.fsu(i);
            if (n5 < 0 || !blArray[n5 / 70][n5 % 70]) continue;
            for (n2 = 0; n2 < 3; ++n2) {
                n = this.cyuz[i * 3 + n2];
                if (nArray[n] < 0) {
                    System.arraycopy(this.cyur, this.cyuw + n * this.cyuu, byArray, n3 * this.cyuu, this.cyuu);
                    nArray[n] = n3++;
                }
                nArray2[n4] = nArray[n];
                ++n4;
            }
        }
        if (n4 == 0) {
            throw new IOException("the mask keeps no quads at all - refusing to write an empty plane");
        }
        if (this.cyuv == 2 && n3 > 65535) {
            throw new IOException(n3 + " vertices will not fit 16-bit indices");
        }
        byte[] byArray2 = new byte[this.cyuw];
        System.arraycopy(this.cyur, 0, byArray2, 0, this.cyuw);
        ByteBuffer byteBuffer = ByteBuffer.wrap(byArray2).order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.putInt(8, n3);
        byteBuffer.putInt(12, n4);
        for (n2 = 0; n2 < this.cyuy.length; ++n2) {
            n = this.cyuy[n2] + 56;
            byteBuffer.putInt(n + 4, 0);
            byteBuffer.putInt(n + 8, n4 / 3);
            byteBuffer.putInt(n + 12, 0);
            byteBuffer.putInt(n + 16, n3);
        }
        ByteBuffer byteBuffer2 = ByteBuffer.allocate(n4 * this.cyuv).order(ByteOrder.LITTLE_ENDIAN);
        for (n = 0; n < n4; ++n) {
            if (this.cyuv == 4) {
                byteBuffer2.putInt(nArray2[n]);
                continue;
            }
            byteBuffer2.putShort((short)nArray2[n]);
        }
        try (FileOutputStream fileOutputStream = new FileOutputStream(file);){
            ((OutputStream)fileOutputStream).write(byArray2);
            ((OutputStream)fileOutputStream).write(byArray, 0, n3 * this.cyuu);
            ((OutputStream)fileOutputStream).write(byteBuffer2.array());
        }
    }

    public static float fsv(int n) {
        return -512.0f + ((float)n + 0.5f) * 14.6285715f;
    }

    public static float fsw(int n) {
        return -512.0f + ((float)n + 0.5f) * 14.6285715f;
    }
}

