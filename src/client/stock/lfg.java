// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lfg {
    public final lcp bbsv;
    public final List bbsw;
    public final ndc bbsx;
    public final SFPoint bbsy;
    public final SFColorRGBA[][] cxcw;
    static final /* synthetic */ boolean bbsz;

    public lfg(lcp lcp2, lfh[] lfhArray, nki[][] nkiArray, SFPoint sFPoint) {
        this(lcp2, lfhArray, nkiArray, sFPoint, null);
    }

    public lfg(lcp lcp2, lfh[] lfhArray, nki[][] nkiArray, SFPoint sFPoint, SFColorRGBA[][] sFColorRGBAArray) {
        if (!bbsz && lcp2 == null) {
            throw new AssertionError();
        }
        if (!bbsz && lfhArray == null) {
            throw new AssertionError();
        }
        if (!bbsz && lfhArray.length != SFDimension.ListOfValue.size()) {
            throw new AssertionError();
        }
        if (!bbsz && lfhArray[SFDimension.HORIZONTAL.ordinal()].bbta == null) {
            throw new AssertionError();
        }
        if (!bbsz && lfhArray[SFDimension.VERTICAL.ordinal()].bbta == null) {
            throw new AssertionError();
        }
        if (!bbsz && lfhArray[SFDimension.HORIZONTAL.ordinal()].bbta.length <= 0) {
            throw new AssertionError();
        }
        if (!bbsz && lfhArray[SFDimension.VERTICAL.ordinal()].bbta.length <= 0) {
            throw new AssertionError();
        }
        if (!bbsz && nkiArray == null) {
            throw new AssertionError();
        }
        if (!bbsz && nkiArray.length != lfhArray[SFDimension.VERTICAL.ordinal()].bbta.length) {
            throw new AssertionError();
        }
        if (!bbsz && nkiArray[0].length != lfhArray[SFDimension.HORIZONTAL.ordinal()].bbta.length) {
            throw new AssertionError();
        }
        if (!(bbsz || sFPoint == null || sFPoint.X >= 0 && sFPoint.X < nkiArray[0].length && sFPoint.Y >= 0 && sFPoint.Y < nkiArray.length)) {
            throw new AssertionError();
        }
        this.bbsv = lcp2;
        this.bbsw = Collections.unmodifiableList(Arrays.asList(lfhArray));
        this.bbsx = new ncs(nkiArray);
        this.bbsy = sFPoint;
        this.cxcw = sFColorRGBAArray;
    }

    public lfg(lcp lcp2, nki nki2, boolean bl) {
        this(lcp2, new lfh[]{new lfh(nki2.btyc.W), new lfh(nki2.btyc.H)}, new nki[][]{{nki2}}, bl ? SFPoint.ZERO : null);
    }

    public SFSize pvn() {
        return new SFSize(((lfh)this.bbsw.get((int)SFDimension.HORIZONTAL.ordinal())).bbta.length, ((lfh)this.bbsw.get((int)SFDimension.VERTICAL.ordinal())).bbta.length);
    }

    public SFSize pvo() {
        return new SFSize(((lfh)this.bbsw.get(SFDimension.HORIZONTAL.ordinal())).pvp(), ((lfh)this.bbsw.get(SFDimension.VERTICAL.ordinal())).pvp());
    }

    static {
        bbsz = !lff.class.desiredAssertionStatus();
    }
}

