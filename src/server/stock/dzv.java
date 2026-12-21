// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFSize;

class dzv {
    public final dhe axJ;
    public final int eNE;
    private final Map eNF;
    final /* synthetic */ af eNG;

    public dzv(af af2, dhe dhe2) {
        this.eNG = af2;
        this.axJ = dhe2;
        this.eNF = kvs.cgJ();
        this.eNE = af2.aK.b((dhe)this.axJ, (String)"XYZpygfF").H;
    }

    public SFSize b(char c2) {
        SFSize sFSize = (SFSize)this.eNF.get(Character.valueOf(c2));
        if (sFSize == null) {
            sFSize = new SFSize(this.eNG.aK.b((dhe)this.axJ, (String)new StringBuilder().append((String)"").append((char)c2).toString()).W, this.eNE);
            this.eNF.put(Character.valueOf(c2), sFSize);
        }
        return sFSize;
    }
}

