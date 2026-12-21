// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFSize;
import spenefett.util.jni.SFJNIUtils;

public abstract class grc
extends hnf {
    private static final float hBA = 1.0f;
    private static final float hBB = 0.001f;
    private static final boolean hBC = false;
    private static final Map hBD = grc.biI();
    public final bji fbb;
    private final fld hBE;
    public final how aHz;
    public final tb aFr = new tb();
    private final hcz hBF = new jas(this);
    private final hcz hBG = new jaq(this);
    private final hcz hBH = new jar(this);
    private final aps baJ = new jam(this);
    private boolean bO;
    private boolean hBI;
    private final Set oG = EnumSet.noneOf(SFKeyModifier.class);
    private int hBJ;
    private int hBK;
    private ami hBL;

    public grc(bji bji2, fol fol2, how how2, SFSize sFSize) {
        super(bji2.JP, bji2.cvq, bji2.cvz, fol2, sFSize);
        this.fbb = bji2;
        this.aHz = how2;
        this.hBE = new fld(this, 10);
        this.bO = true;
        this.d(true);
    }

    public final dto e(dhe dhe2) {
        return this.hBE.e(dhe2);
    }

    public final ami biz() {
        return this.hBL;
    }

    public final String a(dhe dhe2, String string, boolean bl2, int n2, boolean bl3) {
        assert (this.bO);
        List list = this.d(dhe2, string, bl2, n2, bl3);
        return this.c(list, bl3);
    }

    @Override
    protected void ah() {
        assert (this.bO);
        this.hBE.dispose();
        this.d(false);
        super.ah();
        this.bO = false;
    }

    @Override
    protected boolean o(Set set) {
        return this.oG.containsAll(set);
    }

    @Override
    protected final void b(lex lex2) {
        assert (this.bO);
        this.fbb.a(lex2);
    }

    @Override
    protected SFSize a(dhe dhe2, String string) {
        assert (this.bO);
        if (string.length() == 0) {
            return SFSize.llm;
        }
        return SFJNIUtils.lsb.getSinglelineTextSize(dhe2.era, dhe2.erb, dhe2.erc, dhe2.erd, string);
    }

    @Override
    protected SFSize b(dhe dhe2, String string, boolean bl2, int n2, boolean bl3) {
        assert (this.bO);
        if (string.length() == 0) {
            return new SFSize(SFSize.llm);
        }
        string = this.a(dhe2, string, bl2, n2, bl3);
        int n3 = 3072;
        return SFJNIUtils.lsb.getMultilineTextSize(dhe2.era, dhe2.erb, dhe2.erc, dhe2.erd, string, n2, n3);
    }

    @Override
    protected final void biA() {
        assert (this.bO);
        this.hBI = true;
    }

    @Override
    protected final avs biB() {
        assert (this.bO);
        return new joy(this);
    }

    @Override
    protected final gc biC() {
        assert (this.bO);
        return new hus(this);
    }

    @Override
    protected final void biD() {
        gdn gdn2 = this.aGj();
        this.fbb.c(gdn2);
    }

    @Override
    protected final double biE() {
        return this.fbb.Oe();
    }

    @Override
    protected final int biF() {
        return this.fbb.Of();
    }

    @Override
    protected void biG() {
        super.biG();
        this.fbb.cvs.df(this.bth() != null);
    }

    protected void biH() {
        this.g(this.fbb.cvs.Se().getSize());
    }

    private int c(eqi eqi2, int n2) {
        return 0;
    }

    private float b(eqi eqi2, float f2) {
        assert (this.bO);
        if (eqi2 instanceof ifs) {
            ifs ifs2 = (ifs)eqi2;
            Object object = ifs2.eu();
            object.eN(f2);
            f2 += 0.001f;
        }
        if (eqi2 instanceof alc) {
            for (Object object : ((alc)eqi2).yk()) {
                f2 = this.b((eqi)object, f2);
            }
        }
        return f2;
    }

    private static Map biI() {
        HashMap<Integer, SFKeyModifier> hashMap = new HashMap<Integer, SFKeyModifier>();
        hashMap.put(new Integer(16), SFKeyModifier.Shift);
        hashMap.put(new Integer(17), SFKeyModifier.Ctrl);
        hashMap.put(new Integer(18), SFKeyModifier.Alt);
        hashMap.put(new Integer(160), SFKeyModifier.LeftShift);
        hashMap.put(new Integer(161), SFKeyModifier.RightShift);
        hashMap.put(new Integer(162), SFKeyModifier.LeftCtrl);
        hashMap.put(new Integer(163), SFKeyModifier.RightCtrl);
        hashMap.put(new Integer(164), SFKeyModifier.LeftAlt);
        hashMap.put(new Integer(165), SFKeyModifier.RightAlt);
        hashMap.put(new Integer(91), SFKeyModifier.LeftWin);
        hashMap.put(new Integer(92), SFKeyModifier.RightWin);
        return Collections.unmodifiableMap(hashMap);
    }

    private void z(int n2, boolean bl2) {
        SFKeyModifier sFKeyModifier = (SFKeyModifier)((Object)hBD.get(new Integer(n2)));
        if (sFKeyModifier == null) {
            return;
        }
        assert (sFKeyModifier != SFKeyModifier.Shift && sFKeyModifier != SFKeyModifier.Ctrl && sFKeyModifier != SFKeyModifier.Alt);
        this.a(sFKeyModifier, bl2);
    }

    private void a(SFKeyModifier sFKeyModifier, boolean bl2) {
        if (this.oG.contains((Object)sFKeyModifier) == bl2) {
            return;
        }
        if (bl2) {
            this.oG.add(sFKeyModifier);
        } else {
            this.oG.remove((Object)sFKeyModifier);
        }
        this.a(SFKeyModifier.Shift, this.oG.contains((Object)SFKeyModifier.LeftShift) || this.oG.contains((Object)SFKeyModifier.RightShift));
        this.a(SFKeyModifier.Ctrl, this.oG.contains((Object)SFKeyModifier.LeftCtrl) || this.oG.contains((Object)SFKeyModifier.RightCtrl));
        this.a(SFKeyModifier.Alt, this.oG.contains((Object)SFKeyModifier.LeftAlt) || this.oG.contains((Object)SFKeyModifier.RightAlt));
    }

    private void d(boolean bl2) {
        this.aHz.btM().a(bl2, this.hBF);
        this.fbb.cvs.Si().a(bl2, this.hBG);
        this.fbb.cvs.Sf().a(bl2, this.hBH);
        this.fbb.cvx.a(bl2, this.baJ);
    }

    static /* synthetic */ boolean a(grc grc2) {
        return grc2.bO;
    }

    static /* synthetic */ boolean b(grc grc2) {
        return grc2.hBI;
    }

    static /* synthetic */ float a(grc grc2, eqi eqi2, float f2) {
        return grc2.b(eqi2, f2);
    }

    static /* synthetic */ boolean a(grc grc2, boolean bl2) {
        grc2.hBI = bl2;
        return grc2.hBI;
    }

    static /* synthetic */ int a(grc grc2, eqi eqi2, int n2) {
        return grc2.c(eqi2, n2);
    }

    static /* synthetic */ void c(grc grc2) {
        grc2.aGn();
    }

    static /* synthetic */ ami a(grc grc2, ami ami2) {
        grc2.hBL = ami2;
        return grc2.hBL;
    }

    static /* synthetic */ void a(grc grc2, int n2, boolean bl2) {
        grc2.z(n2, bl2);
    }

    static /* synthetic */ Set d(grc grc2) {
        return grc2.oG;
    }

    static /* synthetic */ int e(grc grc2) {
        return grc2.hBJ;
    }

    static /* synthetic */ int f(grc grc2) {
        return grc2.hBK;
    }

    static /* synthetic */ int a(grc grc2, int n2) {
        grc2.hBJ = n2;
        return grc2.hBJ;
    }

    static /* synthetic */ int b(grc grc2, int n2) {
        grc2.hBK = n2;
        return grc2.hBK;
    }
}

