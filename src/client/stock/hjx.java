// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.StringConcatFactory;
import java.util.Map;
import spenefett.util.SFSize;

class hjx {
    public final kbp alkj;
    public final int alkk;
    private final Map alkl;
    final /* synthetic */ hjw alkm;

    public hjx(hjw hjw2, kbp kbp2) {
        this.alkm = hjw2;
        this.alkj = kbp2;
        this.alkl = ner.rzt();
        this.alkk = hjw2.alkg.aaa((kbp)this.alkj, (String)"XYZpygfF").H;
    }

    public SFSize aab(char c) {
        SFSize sFSize = (SFSize)this.alkl.get(Character.valueOf(c));
        if (sFSize == null) {
            sFSize = new SFSize(this.alkm.alkg.aaa((kbp)this.alkj, (String)((Object)StringConcatFactory.makeConcatWithConstants("makeConcatWithConstants", new Object[]{"\u0001"}, (char)c))).W, this.alkk);
            this.alkl.put(Character.valueOf(c), sFSize);
        }
        return sFSize;
    }
}

