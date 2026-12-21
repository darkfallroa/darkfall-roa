// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import spenefett.util.SFVector3;

public class lpp {
    private int lqv = -1;
    private float[][] lqw = new float[1024][];

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static lpp rY(String string) {
        lpp lpp2 = new lpp();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(string));
            try {
                String string2 = bufferedReader.readLine();
                assert (string2.length() > 0);
                int n2 = Integer.parseInt(string2);
                lpp2.Lz(n2);
                for (int i2 = 0; i2 < 1024; ++i2) {
                    string2 = bufferedReader.readLine();
                    assert (string2.length() > 0);
                    int n3 = Integer.parseInt(string2);
                    assert (n3 == 0 || n3 == n2 * n2);
                    if (n3 <= 0) continue;
                    float[] fArray = new float[n3];
                    for (int i3 = 0; i3 < n3; ++i3) {
                        string2 = bufferedReader.readLine();
                        assert (string2.length() > 0);
                        fArray[i3] = Float.parseFloat(string2);
                    }
                    lpp2.a(i2, fArray);
                }
            }
            finally {
                bufferedReader.close();
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
        return lpp2;
    }

    public void Lz(int n2) {
        this.lqv = n2;
    }

    public void a(int n2, float[] fArray) {
        this.lqw[n2] = fArray;
    }

    public float I(float f2, float f3) {
        o o2 = this.J(f2, f3);
        int n2 = this.cp(o2.getX(), o2.getY());
        if (this.lqw[n2] == null) {
            return 215.0f;
        }
        SFVector3 sFVector3 = this.cq(o2.getX(), o2.getY());
        float f4 = (f2 - sFVector3.x) / 1024.0f;
        float f5 = (f3 - sFVector3.z) / 1024.0f;
        assert (this.lqv > 0);
        int n3 = (int)((float)this.lqv * f4);
        int n4 = (int)((float)this.lqv * f5);
        return this.lqw[n2][n3 * this.lqv + n4];
    }

    private o J(float f2, float f3) {
        int n2 = (int)((f2 + 16384.0f) / 1024.0f);
        int n3 = (int)((f3 + 16384.0f) / 1024.0f);
        assert (f2 >= -16384.0f && f2 < 16384.0f);
        assert (f3 >= -16384.0f && f3 < 16384.0f);
        assert (n2 >= 0 && n2 <= 31);
        assert (n3 >= 0 && n3 <= 31);
        return new o(n2, n3);
    }

    private int cp(int n2, int n3) {
        return 32 * n2 + (31 - n3);
    }

    private SFVector3 cq(int n2, int n3) {
        assert (n2 >= 0 && n2 <= 31);
        float f2 = (float)(n2 - 16) * 1024.0f;
        assert (n3 >= 0 && n3 <= 31);
        float f3 = (float)(n3 - 16) * 1024.0f;
        return new SFVector3(f2, 0.0f, f3);
    }
}

