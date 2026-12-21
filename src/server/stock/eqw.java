// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class eqw {
    private int fxE;
    private int fxF;
    private short[] fxG;
    private final String fxH;
    private float fxI;
    private int fxJ;
    private int fxK;
    private float fxL;
    private boolean nP;
    private float fxM;
    private float fxN;
    private float fxO;

    public eqw(String string) {
        this.fxH = string.toLowerCase() + "_hmp";
        this.aHt();
    }

    public float n(float f2, float f3) {
        return this.aL(this.fJ(f2), this.fK(f3));
    }

    public float aL(int n2, int n3) {
        if (n2 < 0 || n3 < 0 || n2 >= this.fxJ || n3 >= this.fxJ) {
            return -3.4028235E38f;
        }
        short s2 = this.fxG[this.fxJ * n3 + n2];
        if (s2 == Short.MIN_VALUE) {
            return -3.4028235E38f;
        }
        return ((float)s2 + 32767.0f) * (this.fxO / 65534.0f) + this.fxM;
    }

    public float c(SFVector2 sFVector2) {
        return this.n(sFVector2.x, sFVector2.y);
    }

    public float aT(SFVector3 sFVector3) {
        return this.n(sFVector3.x, sFVector3.z);
    }

    public float o(float f2, float f3) {
        float f4 = (f2 - (float)this.fxE) / this.fxI;
        float f5 = (f3 - (float)this.fxF) / this.fxI;
        int n2 = Math.round((float)Math.floor(f4));
        int n3 = Math.round((float)Math.floor(f5));
        int n4 = Math.round((float)Math.ceil(f4));
        int n5 = Math.round((float)Math.ceil(f5));
        int n6 = Math.round((float)Math.ceil(f4));
        int n7 = Math.round((float)Math.floor(f5));
        int n8 = Math.round((float)Math.floor(f4));
        int n9 = Math.round((float)Math.ceil(f5));
        float f6 = this.aL(n2, n3);
        float f7 = this.aL(n4, n5);
        float f8 = this.aL(n6, n7);
        float f9 = this.aL(n8, n9);
        if (f6 == -3.4028235E38f || f7 == -3.4028235E38f || f8 == -3.4028235E38f || f9 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        float f10 = f4 - (float)Math.floor(f4);
        float f11 = f5 - (float)Math.floor(f5);
        return (f6 *= (1.0f - f10) * (1.0f - f11)) + (f7 *= f10 * f11) + (f8 *= f10 * (1.0f - f11)) + (f9 *= (1.0f - f10) * f11);
    }

    public float d(SFVector2 sFVector2) {
        return this.o(sFVector2.x, sFVector2.y);
    }

    public float aU(SFVector3 sFVector3) {
        return this.o(sFVector3.x, sFVector3.z);
    }

    public int aHl() {
        return this.fxE;
    }

    public int aHm() {
        return this.fxF;
    }

    public short[] aHn() {
        return this.fxG;
    }

    public String aHo() {
        return this.fxH;
    }

    public float aHp() {
        return this.fxI;
    }

    public int aHq() {
        return this.fxK;
    }

    public float g(SFVector3 sFVector3, float f2) {
        int n2 = this.fJ(sFVector3.x - f2);
        int n3 = this.fK(sFVector3.z - f2);
        int n4 = this.fJ(sFVector3.x + f2);
        int n5 = this.fK(sFVector3.z + f2);
        float f3 = -3.4028235E38f;
        for (int i2 = n3; i2 <= n5; ++i2) {
            for (int i3 = n2; i3 <= n4; ++i3) {
                float f4 = this.aL(i3, i2);
                if (!(f4 > f3)) continue;
                f3 = f4;
            }
        }
        return f3;
    }

    public float h(SFVector3 sFVector3, SFVector3 sFVector32) {
        int n2 = this.fJ(sFVector3.x);
        int n3 = this.fK(sFVector3.z);
        int n4 = this.fJ(sFVector32.x);
        int n5 = this.fK(sFVector32.z);
        float f2 = -3.4028235E38f;
        int n6 = n4 - n2;
        int n7 = n5 - n3;
        int n8 = Math.abs(n6) < Math.abs(n7) ? Math.abs(n7) + 1 : Math.abs(n6) + 1;
        for (int i2 = 0; i2 < n8; ++i2) {
            int n9 = n2 + i2 * n6 / n8;
            int n10 = n3 + i2 * n7 / n8;
            float f3 = this.aL(n9, n10);
            if (!(f3 > f2)) continue;
            f2 = f3;
        }
        return f2;
    }

    public float aHr() {
        return this.fxL;
    }

    public boolean isLoaded() {
        return this.nP;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Deprecated
    private void aHs() {
        FileInputStream fileInputStream = null;
        FilterInputStream filterInputStream = null;
        try {
            fileInputStream = new FileInputStream(hip.igT + "pathgraphs/" + this.fxH);
            filterInputStream = new DataInputStream(fileInputStream);
            this.fxE = ((DataInputStream)filterInputStream).readInt();
            this.fxF = ((DataInputStream)filterInputStream).readInt();
            this.fxK = ((DataInputStream)filterInputStream).readInt();
            this.fxJ = ((DataInputStream)filterInputStream).readInt();
            this.fxI = Float.intBitsToFloat(((DataInputStream)filterInputStream).readInt());
            this.fxL = Float.intBitsToFloat(((DataInputStream)filterInputStream).readInt());
            this.fxG = new short[this.fxK];
            for (int i2 = 0; i2 < this.fxK; ++i2) {
                this.fxG[i2] = ((DataInputStream)filterInputStream).readShort();
            }
            this.nP = true;
        }
        catch (EOFException eOFException) {
            hpf.aP.error("Data corruption in HeightMap file " + this.fxH);
        }
        catch (FileNotFoundException fileNotFoundException) {
            hpf.aP.error("HeightMap file " + this.fxH + " does not exists.");
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        finally {
            if (filterInputStream != null) {
                try {
                    filterInputStream.close();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aHt() {
        FileInputStream fileInputStream = null;
        try {
            int n2 = 32;
            fileInputStream = new FileInputStream(hip.igT + "pathgraphs/" + this.fxH);
            FileChannel fileChannel = fileInputStream.getChannel();
            MappedByteBuffer mappedByteBuffer = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0L, fileChannel.size());
            byte[] byArray = new byte[n2];
            mappedByteBuffer.get(byArray, 0, n2);
            this.fxE = this.a(byArray, 0);
            this.fxF = this.a(byArray, 4);
            this.fxK = this.a(byArray, 8);
            this.fxJ = this.a(byArray, 12);
            this.fxI = Float.intBitsToFloat(this.a(byArray, 16));
            this.fxL = Float.intBitsToFloat(this.a(byArray, 20));
            this.fxM = Float.intBitsToFloat(this.a(byArray, 24));
            this.fxN = Float.intBitsToFloat(this.a(byArray, 28));
            n2 = this.fxK * 2;
            if (mappedByteBuffer.remaining() < n2) {
                throw new EOFException("Data corruption in HeightMap file " + this.fxH);
            }
            byArray = new byte[n2];
            mappedByteBuffer.get(byArray, 0, n2);
            int n3 = 0;
            this.fxO = this.fxN - this.fxM;
            this.fxG = new short[this.fxK];
            for (int i2 = 0; i2 < byArray.length; i2 += 2) {
                this.fxG[n3++] = eqw.b(byArray, i2);
            }
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                    this.nP = true;
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
    }

    private int a(byte[] byArray, int n2) {
        int n3 = 0;
        for (int i2 = 0; i2 < 4; ++i2) {
            int n4 = (3 - i2) * 8;
            n3 += (byArray[i2 + n2] & 0xFF) << n4;
        }
        return n3;
    }

    private static short b(byte[] byArray, int n2) {
        short s2 = 0;
        for (int i2 = 0; i2 < 2; ++i2) {
            int n3 = (1 - i2) * 8;
            s2 = (short)(s2 + ((byArray[i2 + n2] & 0xFF) << n3));
        }
        return s2;
    }

    private int fJ(float f2) {
        return Math.round((f2 - (float)this.fxE) / this.fxI);
    }

    private int fK(float f2) {
        return Math.round((f2 - (float)this.fxF) / this.fxI);
    }
}

