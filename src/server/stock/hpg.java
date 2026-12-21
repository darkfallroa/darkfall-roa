// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.MemoryImageSource;
import java.io.InputStream;

public class hpg {
    int width;
    int height;
    short bitsPerPixel;
    int iun;
    byte[] iuo;
    byte[] iup;
    byte[] iuq;
    int iur;
    byte[] ius;

    public void read(InputStream inputStream) {
        long l2;
        int n2 = 0;
        int n3 = this.b(inputStream);
        this.readInt(inputStream);
        this.b(inputStream);
        this.b(inputStream);
        int n4 = this.readInt(inputStream);
        n2 += 20;
        if (n3 != 19778) {
            throw new Exception("Not a BMP file");
        }
        this.readInt(inputStream);
        this.width = this.readInt(inputStream);
        this.height = this.readInt(inputStream);
        this.b(inputStream);
        this.bitsPerPixel = this.b(inputStream);
        int n5 = this.readInt(inputStream);
        int n6 = this.readInt(inputStream);
        this.readInt(inputStream);
        this.readInt(inputStream);
        int n7 = this.readInt(inputStream);
        this.readInt(inputStream);
        n2 += 44;
        switch (this.bitsPerPixel) {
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
        if (n5 != 0) {
            throw new Exception("Compression not supported");
        }
        this.iun = (this.width * this.bitsPerPixel + 31) / 32 * 4;
        int n8 = n6 != 0 ? n6 : this.iun * this.height;
        n3 = n7 != 0 ? n7 : (this.bitsPerPixel < 16 ? 1 << this.bitsPerPixel : 0);
        this.iur = n3;
        if (this.iur > 0) {
            this.iuo = new byte[this.iur];
            this.iup = new byte[this.iur];
            this.iuq = new byte[this.iur];
            for (n5 = 0; n5 < this.iur; ++n5) {
                this.iuq[n5] = (byte)inputStream.read();
                this.iup[n5] = (byte)inputStream.read();
                this.iuo[n5] = (byte)inputStream.read();
                inputStream.read();
                n2 += 4;
            }
        }
        if ((l2 = (long)(n4 - n2)) > 0L) {
            inputStream.skip(l2);
            n2 = (int)((long)n2 + l2);
        }
        this.ius = new byte[n8];
        int n9 = inputStream.read(this.ius, 0, n8);
        if (n9 < n8) {
            throw new Exception("short read: " + n9 + " out of " + n8 + " bytes");
        }
    }

    public MemoryImageSource btW() {
        ColorModel colorModel = this.iur > 0 ? new IndexColorModel((int)this.bitsPerPixel, this.iur, this.iuo, this.iup, this.iuq) : ColorModel.getRGBdefault();
        if (this.bitsPerPixel > 8) {
            int[] nArray = new int[this.width * this.height];
            int n2 = 0;
            int n3 = (this.height - 1) * this.width;
            for (int i2 = this.height - 1; i2 >= 0; --i2) {
                this.a(n2, nArray, n3, this.width);
                n2 += this.iun;
                n3 -= this.width;
            }
            return new MemoryImageSource(this.width, this.height, colorModel, nArray, 0, this.width);
        }
        byte[] byArray = new byte[this.width * this.height];
        int n4 = 0;
        int n5 = (this.height - 1) * this.width;
        for (int i3 = this.height - 1; i3 >= 0; --i3) {
            this.a(n4, this.bitsPerPixel, byArray, n5, this.width);
            n4 += this.iun;
            n5 -= this.width;
        }
        return new MemoryImageSource(this.width, this.height, colorModel, byArray, 0, this.width);
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int btX() {
        return this.bitsPerPixel;
    }

    public byte[] btY() {
        return this.ius;
    }

    public kyi btZ() {
        return new kyi(this.width, this.height, this.ius);
    }

    private int readInt(InputStream inputStream) {
        int n2 = inputStream.read();
        int n3 = inputStream.read();
        int n4 = inputStream.read();
        int n5 = inputStream.read();
        return (n5 << 24) + (n4 << 16) + (n3 << 8) + (n2 << 0);
    }

    private short b(InputStream inputStream) {
        int n2 = inputStream.read();
        int n3 = inputStream.read();
        return (short)((n3 << 8) + n2);
    }

    private void a(int n2, int[] nArray, int n3, int n4) {
        int n5 = n3;
        int n6 = n2;
        int n7 = 255;
        for (int i2 = 0; i2 < n4; ++i2) {
            int n8 = this.ius[n6++] & n7;
            int n9 = (this.ius[n6++] & n7) << 8;
            int n10 = (this.ius[n6++] & n7) << 16;
            nArray[n5] = 0xFF000000 | n8 | n9 | n10;
            ++n5;
        }
    }

    private void a(int n2, int n3, byte[] byArray, int n4, int n5) {
        int n6 = n4;
        int n7 = n2;
        int n8 = 0;
        int n9 = 0;
        switch (n3) {
            case 1: {
                n8 = 1;
                n9 = 8;
                break;
            }
            case 4: {
                n8 = 15;
                n9 = 2;
                break;
            }
            case 8: {
                n8 = -1;
                n9 = 1;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        int n10 = 0;
        while (true) {
            int n11 = 8 - n3;
            for (int i2 = 0; i2 < n9; ++i2) {
                byte by2 = this.ius[n7];
                by2 = (byte)(by2 >> n11);
                byArray[n6] = (byte)(by2 & n8);
                ++n6;
                if (++n10 == n5) {
                    return;
                }
                n11 -= n3;
            }
            ++n7;
        }
    }
}

