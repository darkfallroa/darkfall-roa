// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.MemoryImageSource;
import java.io.InputStream;

public class lqm {
    int beji;
    int bejj;
    short bejk;
    int bejl;
    byte[] bejm;
    byte[] bejn;
    byte[] bejo;
    int bejp;
    byte[] bejq;

    public void aaa(InputStream inputStream) {
        long l;
        int n = 0;
        int n2 = this.aac(inputStream);
        this.aab(inputStream);
        this.aac(inputStream);
        this.aac(inputStream);
        int n3 = this.aab(inputStream);
        n += 20;
        if (n2 != 19778) {
            throw new Exception("Not a BMP file");
        }
        this.aab(inputStream);
        this.beji = this.aab(inputStream);
        this.bejj = this.aab(inputStream);
        this.aac(inputStream);
        this.bejk = this.aac(inputStream);
        int n4 = this.aab(inputStream);
        int n5 = this.aab(inputStream);
        this.aab(inputStream);
        this.aab(inputStream);
        int n6 = this.aab(inputStream);
        this.aab(inputStream);
        n += 44;
        switch (this.bejk) {
            case 1: 
            case 4: 
            case 8: 
            case 24: {
                break;
            }
            default: {
                throw new Exception("Unsupported bits-per-pixel value");
            }
        }
        if (n4 != 0) {
            throw new Exception("Compression not supported");
        }
        this.bejl = (this.beji * this.bejk + 31) / 32 * 4;
        int n7 = n5 != 0 ? n5 : this.bejl * this.bejj;
        n2 = n6 != 0 ? n6 : (this.bejk < 16 ? 1 << this.bejk : 0);
        this.bejp = n2;
        if (this.bejp > 0) {
            this.bejm = new byte[this.bejp];
            this.bejn = new byte[this.bejp];
            this.bejo = new byte[this.bejp];
            for (n4 = 0; n4 < this.bejp; ++n4) {
                this.bejo[n4] = (byte)inputStream.read();
                this.bejn[n4] = (byte)inputStream.read();
                this.bejm[n4] = (byte)inputStream.read();
                inputStream.read();
                n += 4;
            }
        }
        if ((l = (long)(n3 - n)) > 0L) {
            inputStream.skip(l);
            n = (int)((long)n + l);
        }
        this.bejq = new byte[n7];
        int n8 = inputStream.read(this.bejq, 0, n7);
        if (n8 < n7) {
            throw new Exception("short read: " + n8 + " out of " + n7 + " bytes");
        }
    }

    public MemoryImageSource qlp() {
        ColorModel colorModel = this.bejp > 0 ? new IndexColorModel((int)this.bejk, this.bejp, this.bejm, this.bejn, this.bejo) : ColorModel.getRGBdefault();
        if (this.bejk > 8) {
            int[] nArray = new int[this.beji * this.bejj];
            int n = 0;
            int n2 = (this.bejj - 1) * this.beji;
            for (int i = this.bejj - 1; i >= 0; --i) {
                this.aaa(n, nArray, n2, this.beji);
                n += this.bejl;
                n2 -= this.beji;
            }
            return new MemoryImageSource(this.beji, this.bejj, colorModel, nArray, 0, this.beji);
        }
        byte[] byArray = new byte[this.beji * this.bejj];
        int n = 0;
        int n3 = (this.bejj - 1) * this.beji;
        for (int i = this.bejj - 1; i >= 0; --i) {
            this.aaa(n, this.bejk, byArray, n3, this.beji);
            n += this.bejl;
            n3 -= this.beji;
        }
        return new MemoryImageSource(this.beji, this.bejj, colorModel, byArray, 0, this.beji);
    }

    public int ovt() {
        return this.beji;
    }

    public int ovu() {
        return this.bejj;
    }

    public int qlq() {
        return this.bejk;
    }

    public byte[] qlr() {
        return this.bejq;
    }

    public nei qls() {
        return new nei(this.beji, this.bejj, this.bejq);
    }

    private int aab(InputStream inputStream) {
        int n = inputStream.read();
        int n2 = inputStream.read();
        int n3 = inputStream.read();
        int n4 = inputStream.read();
        return (n4 << 24) + (n3 << 16) + (n2 << 8) + (n << 0);
    }

    private short aac(InputStream inputStream) {
        int n = inputStream.read();
        int n2 = inputStream.read();
        return (short)((n2 << 8) + n);
    }

    private void aaa(int n, int[] nArray, int n2, int n3) {
        int n4 = n2;
        int n5 = n;
        int n6 = 255;
        for (int i = 0; i < n3; ++i) {
            int n7 = this.bejq[n5++] & n6;
            int n8 = (this.bejq[n5++] & n6) << 8;
            int n9 = (this.bejq[n5++] & n6) << 16;
            nArray[n4] = 0xFF000000 | n7 | n8 | n9;
            ++n4;
        }
    }

    private void aaa(int n, int n2, byte[] byArray, int n3, int n4) {
        int n5 = n3;
        int n6 = n;
        int n7 = 0;
        int n8 = 0;
        switch (n2) {
            case 1: {
                n7 = 1;
                n8 = 8;
                break;
            }
            case 4: {
                n7 = 15;
                n8 = 2;
                break;
            }
            case 8: {
                n7 = -1;
                n8 = 1;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        int n9 = 0;
        while (true) {
            int n10 = 8 - n2;
            for (int i = 0; i < n8; ++i) {
                byte by = this.bejq[n6];
                by = (byte)(by >> n10);
                byArray[n5] = (byte)(by & n7);
                ++n5;
                if (++n9 == n4) {
                    return;
                }
                n10 -= n2;
            }
            ++n6;
        }
    }
}

