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
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bfw {
    private int jcd;
    private int jce;
    private short[] jcf;
    private final String jcg;
    private float jch;
    private int jci;
    private int jcj;
    private float jck;
    private boolean jcl;
    private float jcm;
    private float jcn;
    private float jco;

    public bfw(String string) {
        this.jcg = string.toLowerCase() + "_hmp";
        this.dmg();
    }

    public float aah(float f, float f2) {
        return this.abt(this.afa(f), this.afb(f2));
    }

    public float abt(int n, int n2) {
        if (n < 0 || n2 < 0 || n >= this.jci || n2 >= this.jci) {
            return -3.4028235E38f;
        }
        short s = this.jcf[this.jci * n2 + n];
        if (s == Short.MIN_VALUE) {
            return -3.4028235E38f;
        }
        return ((float)s + 32767.0f) * (this.jco / 65534.0f) + this.jcm;
    }

    public float aad(SFVector2 sFVector2) {
        return this.aah(sFVector2.x, sFVector2.y);
    }

    public float ack(SFVector3 sFVector3) {
        return this.aah(sFVector3.x, sFVector3.z);
    }

    public float aai(float f, float f2) {
        float f3 = (f - (float)this.jcd) / this.jch;
        float f4 = (f2 - (float)this.jce) / this.jch;
        int n = Math.round((float)Math.floor(f3));
        int n2 = Math.round((float)Math.floor(f4));
        int n3 = Math.round((float)Math.ceil(f3));
        int n4 = Math.round((float)Math.ceil(f4));
        int n5 = Math.round((float)Math.ceil(f3));
        int n6 = Math.round((float)Math.floor(f4));
        int n7 = Math.round((float)Math.floor(f3));
        int n8 = Math.round((float)Math.ceil(f4));
        float f5 = this.abt(n, n2);
        float f6 = this.abt(n3, n4);
        float f7 = this.abt(n5, n6);
        float f8 = this.abt(n7, n8);
        if (f5 == -3.4028235E38f || f6 == -3.4028235E38f || f7 == -3.4028235E38f || f8 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        float f9 = f3 - (float)Math.floor(f3);
        float f10 = f4 - (float)Math.floor(f4);
        return (f5 *= (1.0f - f9) * (1.0f - f10)) + (f6 *= f9 * f10) + (f7 *= f9 * (1.0f - f10)) + (f8 *= (1.0f - f9) * f10);
    }

    public float aae(SFVector2 sFVector2) {
        return this.aai(sFVector2.x, sFVector2.y);
    }

    public float acl(SFVector3 sFVector3) {
        return this.aai(sFVector3.x, sFVector3.z);
    }

    public int dlx() {
        return this.jcd;
    }

    public int dly() {
        return this.jce;
    }

    public short[] dlz() {
        return this.jcf;
    }

    public String dma() {
        return this.jcg;
    }

    public float dmb() {
        return this.jch;
    }

    public int dmc() {
        return this.jcj;
    }

    public float aan(SFVector3 sFVector3, float f) {
        int n = this.afa(sFVector3.x - f);
        int n2 = this.afb(sFVector3.z - f);
        int n3 = this.afa(sFVector3.x + f);
        int n4 = this.afb(sFVector3.z + f);
        float f2 = -3.4028235E38f;
        for (int i = n2; i <= n4; ++i) {
            for (int j = n; j <= n3; ++j) {
                float f3 = this.abt(j, i);
                if (!(f3 > f2)) continue;
                f2 = f3;
            }
        }
        return f2;
    }

    public float aaf(SFVector3 sFVector3, SFVector3 sFVector32) {
        int n = this.afa(sFVector3.x);
        int n2 = this.afb(sFVector3.z);
        int n3 = this.afa(sFVector32.x);
        int n4 = this.afb(sFVector32.z);
        float f = -3.4028235E38f;
        int n5 = n3 - n;
        int n6 = n4 - n2;
        int n7 = Math.abs(n5) < Math.abs(n6) ? Math.abs(n6) + 1 : Math.abs(n5) + 1;
        for (int i = 0; i < n7; ++i) {
            int n8 = n + i * n5 / n7;
            int n9 = n2 + i * n6 / n7;
            float f2 = this.abt(n8, n9);
            if (!(f2 > f)) continue;
            f = f2;
        }
        return f;
    }

    public float dmd() {
        return this.jck;
    }

    public boolean dme() {
        return this.jcl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Deprecated
    private void dmf() {
        FileInputStream fileInputStream = null;
        FilterInputStream filterInputStream = null;
        try {
            fileInputStream = new FileInputStream(SFDarkfallConfig.bprh + "pathgraphs/" + this.jcg);
            filterInputStream = new DataInputStream(fileInputStream);
            this.jcd = ((DataInputStream)filterInputStream).readInt();
            this.jce = ((DataInputStream)filterInputStream).readInt();
            this.jcj = ((DataInputStream)filterInputStream).readInt();
            this.jci = ((DataInputStream)filterInputStream).readInt();
            this.jch = Float.intBitsToFloat(((DataInputStream)filterInputStream).readInt());
            this.jck = Float.intBitsToFloat(((DataInputStream)filterInputStream).readInt());
            this.jcf = new short[this.jcj];
            for (int i = 0; i < this.jcj; ++i) {
                this.jcf[i] = ((DataInputStream)filterInputStream).readShort();
            }
            this.jcl = true;
        }
        catch (EOFException eOFException) {
            SFAIConstants.jaj.bro("Data corruption in HeightMap file " + this.jcg);
        }
        catch (FileNotFoundException fileNotFoundException) {
            SFAIConstants.jaj.bro("HeightMap file " + this.jcg + " does not exists.");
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
    private void dmg() {
        FileInputStream fileInputStream = null;
        try {
            int n = 32;
            fileInputStream = new FileInputStream(SFDarkfallConfig.bprh + "pathgraphs/" + this.jcg);
            FileChannel fileChannel = fileInputStream.getChannel();
            MappedByteBuffer mappedByteBuffer = fileChannel.map(FileChannel.MapMode.READ_ONLY, 0L, fileChannel.size());
            byte[] byArray = new byte[n];
            mappedByteBuffer.get(byArray, 0, n);
            this.jcd = this.aaa(byArray, 0);
            this.jce = this.aaa(byArray, 4);
            this.jcj = this.aaa(byArray, 8);
            this.jci = this.aaa(byArray, 12);
            this.jch = Float.intBitsToFloat(this.aaa(byArray, 16));
            this.jck = Float.intBitsToFloat(this.aaa(byArray, 20));
            this.jcm = Float.intBitsToFloat(this.aaa(byArray, 24));
            this.jcn = Float.intBitsToFloat(this.aaa(byArray, 28));
            n = this.jcj * 2;
            if (mappedByteBuffer.remaining() < n) {
                throw new EOFException("Data corruption in HeightMap file " + this.jcg);
            }
            byArray = new byte[n];
            mappedByteBuffer.get(byArray, 0, n);
            int n2 = 0;
            this.jco = this.jcn - this.jcm;
            this.jcf = new short[this.jcj];
            for (int i = 0; i < byArray.length; i += 2) {
                this.jcf[n2++] = bfw.aab(byArray, i);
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
                    this.jcl = true;
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
    }

    private int aaa(byte[] byArray, int n) {
        int n2 = 0;
        for (int i = 0; i < 4; ++i) {
            int n3 = (3 - i) * 8;
            n2 += (byArray[i + n] & 0xFF) << n3;
        }
        return n2;
    }

    private static short aab(byte[] byArray, int n) {
        short s = 0;
        for (int i = 0; i < 2; ++i) {
            int n2 = (1 - i) * 8;
            s = (short)(s + ((byArray[i + n] & 0xFF) << n2));
        }
        return s;
    }

    private int afa(float f) {
        return Math.round((f - (float)this.jcd) / this.jch);
    }

    private int afb(float f) {
        return Math.round((f - (float)this.jce) / this.jch);
    }
}

