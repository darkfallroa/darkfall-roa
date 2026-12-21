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
import spenefett.gui.framework.SFComponent;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFCursor;
import spenefett.util.SFSize;
import spenefett.util.jni.SFJNIUtils;

public abstract class lhy
extends kbr {
    private static final float bcbr = 1.0f;
    private static final float bcbs = 0.001f;
    private static final boolean bcbt = false;
    private static final Map bcbu = lhy.pye();
    public final lhs bcbv;
    private final lhr bcbw;
    public final lid bcbx;
    public final ekn bcby = new ekn();
    private final ndk bcbz = new lhz(this);
    private final ndk bcca = new lia(this);
    private final ndk bccb = new lib(this);
    private final ndf bccc = new lic(this);
    boolean amkw;
    boolean axly;
    final Set bccd = EnumSet.noneOf(SFKeyModifier.class);
    int bcce;
    int bccf;
    lni bccg;

    public lhy(lhs lhs2, kby kby2, lid lid2, SFSize sFSize) {
        super(lhs2.bcal, lhs2.bcam, lhs2.bcba, kby2, sFSize);
        this.bcbv = lhs2;
        this.bcbx = lid2;
        this.bcbw = new lhr(this, 10);
        this.amkw = true;
        this.bal(true);
    }

    public final lhn aaf(kbp kbp2) {
        return this.bcbw.aae(kbp2);
    }

    public final lni pyc() {
        return this.bccg;
    }

    public final String aad(kbp kbp2, String string, boolean bl, int n, boolean bl2) {
        assert (this.amkw);
        List list = this.aab(kbp2, string, bl, n, bl2);
        return this.aab(list, bl2);
    }

    @Override
    protected void lxh() {
        assert (this.amkw);
        this.bcbw.dispose();
        this.bal(false);
        super.lxh();
        this.amkw = false;
    }

    @Override
    protected boolean aaw(Set set2) {
        return this.bccd.containsAll(set2);
    }

    @Override
    protected final void aab(njs njs2) {
        assert (this.amkw);
        this.bcbv.aac(njs2);
    }

    @Override
    protected SFSize aac(kbp kbp2, String string) {
        assert (this.amkw);
        if (string != null && string.length() == 0) {
            return SFSize.btwg;
        }
        return SFJNIUtils.bvkt.getSinglelineTextSize(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd, string);
    }

    @Override
    protected SFSize aac(kbp kbp2, String string, boolean bl, int n, boolean bl2) {
        assert (this.amkw);
        if (string.length() == 0) {
            return new SFSize(SFSize.btwg);
        }
        int n2 = 3072;
        if (bl) {
            n2 |= 0x10;
        }
        return SFJNIUtils.bvkt.getMultilineTextSize(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd, string, n, n2);
    }

    @Override
    protected final void pan() {
        assert (this.amkw);
        this.axly = true;
    }

    @Override
    protected final kae pao() {
        assert (this.amkw);
        return new lih(this);
    }

    @Override
    protected final kaf pap() {
        assert (this.amkw);
        return new lij(this);
    }

    @Override
    protected final void paq() {
        SFCursor sFCursor = this.ozz();
        this.bcbv.aae(sFCursor);
    }

    @Override
    protected final double par() {
        return this.bcbv.pxy();
    }

    @Override
    protected final int pas() {
        return this.bcbv.pxz();
    }

    @Override
    protected void paz() {
        super.paz();
        this.bcbv.bcaq.bgw(this.ozq() != null);
    }

    protected void pyd() {
        this.aal(this.bcbv.bcaq.pwr().getSize());
    }

    int aae(SFComponent sFComponent, int n) {
        return 0;
    }

    float aab(SFComponent sFComponent, float f) {
        assert (this.amkw);
        if (sFComponent instanceof kuo) {
            kuo kuo2 = (kuo)sFComponent;
            Object object = kuo2.poe();
            object.atm(f);
            f += 0.001f;
        }
        if (sFComponent instanceof kay) {
            for (Object object : ((kay)sFComponent).oxp()) {
                f = this.aab((SFComponent)object, f);
            }
        }
        return f;
    }

    private static Map pye() {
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

    void abs(int n, boolean bl) {
        SFKeyModifier sFKeyModifier = (SFKeyModifier)((Object)bcbu.get(new Integer(n)));
        if (sFKeyModifier == null) {
            return;
        }
        assert (sFKeyModifier != SFKeyModifier.Shift && sFKeyModifier != SFKeyModifier.Ctrl && sFKeyModifier != SFKeyModifier.Alt);
        boolean bl2 = this.bccd.contains((Object)SFKeyModifier.Shift);
        this.aaa(sFKeyModifier, bl);
        if (this.bccd.contains((Object)SFKeyModifier.Shift) != bl2) {
            this.yoo();
        }
    }

    private void aaa(SFKeyModifier sFKeyModifier, boolean bl) {
        if (this.bccd.contains((Object)sFKeyModifier) == bl) {
            return;
        }
        if (bl) {
            this.bccd.add(sFKeyModifier);
        } else {
            this.bccd.remove((Object)sFKeyModifier);
        }
        this.aaa(SFKeyModifier.Shift, this.bccd.contains((Object)SFKeyModifier.LeftShift) || this.bccd.contains((Object)SFKeyModifier.RightShift));
        this.aaa(SFKeyModifier.Ctrl, this.bccd.contains((Object)SFKeyModifier.LeftCtrl) || this.bccd.contains((Object)SFKeyModifier.RightCtrl));
        this.aaa(SFKeyModifier.Alt, this.bccd.contains((Object)SFKeyModifier.LeftAlt) || this.bccd.contains((Object)SFKeyModifier.RightAlt));
    }

    private void bal(boolean bl) {
        this.bcbx.pyh().aaa(bl, this.bcbz);
        this.bcbv.bcaq.pwv().aaa(bl, this.bcca);
        this.bcbv.bcaq.pws().aaa(bl, this.bccb);
        this.bcbv.bcay.aaa(bl, this.bccc);
    }

    static /* synthetic */ void aaa(lhy lhy2) {
        lhy2.pba();
    }

    static /* synthetic */ jzt aab(lhy lhy2) {
        return lhy2.alok;
    }

    static /* synthetic */ jzt aac(lhy lhy2) {
        return lhy2.alok;
    }
}

