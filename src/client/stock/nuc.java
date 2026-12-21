// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import spenefett.util.SFVector3;

public class nuc {
    private int bvsl = -1;
    private float[][] bvsm = new float[1024][];

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static nuc but(String string) {
        nuc nuc2 = new nuc();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(string));){
            String string2 = bufferedReader.readLine();
            assert (string2.length() > 0);
            int n = Integer.parseInt(string2);
            nuc2.ebj(n);
            for (int i = 0; i < 1024; ++i) {
                string2 = bufferedReader.readLine();
                assert (string2.length() > 0);
                int n2 = Integer.parseInt(string2);
                assert (n2 == 0 || n2 == n * n);
                if (n2 <= 0) continue;
                float[] fArray = new float[n2];
                for (int j = 0; j < n2; ++j) {
                    string2 = bufferedReader.readLine();
                    assert (string2.length() > 0);
                    fArray[j] = Float.parseFloat(string2);
                }
                nuc2.aaa(i, fArray);
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
        return nuc2;
    }

    public void ebj(int n) {
        this.bvsl = n;
    }

    public void aaa(int n, float[] fArray) {
        this.bvsm[n] = fArray;
    }

    public float abz(float f, float f2) {
        ngk ngk2 = this.aca(f, f2);
        int n = this.akf(ngk2.qdc(), ngk2.qdd());
        if (this.bvsm[n] == null) {
            return 214.0f;
        }
        SFVector3 sFVector3 = this.akg(ngk2.qdc(), ngk2.qdd());
        float f3 = (f - sFVector3.x) / 1024.0f;
        float f4 = (f2 - sFVector3.z) / 1024.0f;
        assert (this.bvsl > 0);
        int n2 = (int)((float)this.bvsl * f3);
        int n3 = (int)((float)this.bvsl * f4);
        return this.bvsm[n][n2 * this.bvsl + n3];
    }

    private ngk aca(float f, float f2) {
        int n = (int)((f + 16384.0f) / 1024.0f);
        int n2 = (int)((f2 + 16384.0f) / 1024.0f);
        assert (f >= -16384.0f && f < 16384.0f);
        assert (f2 >= -16384.0f && f2 < 16384.0f);
        assert (n >= 0 && n <= 31);
        assert (n2 >= 0 && n2 <= 31);
        return new ngk(n, n2);
    }

    private int akf(int n, int n2) {
        return 32 * n + (31 - n2);
    }

    private SFVector3 akg(int n, int n2) {
        assert (n >= 0 && n <= 31);
        float f = (float)(n - 16) * 1024.0f;
        assert (n2 >= 0 && n2 <= 31);
        float f2 = (float)(n2 - 16) * 1024.0f;
        return new SFVector3(f, 0.0f, f2);
    }
}

