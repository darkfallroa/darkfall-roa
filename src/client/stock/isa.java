// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;

public class isa
extends kvo {
    public final SFPoint artd;
    public final ndc arte;
    public final nkh ctwf;

    public isa(kbr kbr2, int n, int n2, SFSize sFSize, ndc ndc2, SFPoint sFPoint, SFVector2 sFVector2) {
        this(kbr2, new SFPoint(n, n2), sFSize, ndc2, irm.aaa(kbr2, ndc2, sFPoint), sFPoint, sFVector2);
    }

    private isa(kbr kbr2, SFPoint sFPoint, SFSize sFSize, ndc ndc2, nkh nkh2, SFPoint sFPoint2, SFVector2 sFVector2) {
        super(kbr2, null, sFPoint, sFSize, nkh2);
        this.artd = sFPoint2;
        this.arte = ndc2;
        this.ctwf = nkh2;
        this.abi(sFVector2.x, sFVector2.y);
    }
}

