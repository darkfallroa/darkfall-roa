// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iwe
extends kay {
    private final iln asjm;
    private final List asjn = ner.rzj();
    final ldl asjo;
    public final SFGuiDarkfall asjp;
    int arxl;
    public static final int asjq = 5;
    public static final int asjr = 0;
    public static final int asjs = iwd.asjc.btxx.H;
    public static final int asjt = iwd.asjc.btxx.W;
    public static final int asju = 5 + asjs + 0;
    private final ndk asjv = new iwf(this);
    private final ndk asjw = new iwg(this);
    private final ndk asjx = new iwh(this);
    private final ndk asjy = new iwi(this);
    private final ndk asjz = new iwj(this);

    @Override
    public boolean cww(int n) {
        this.czp(this.arxl + asju * -n);
        return true;
    }

    public iwe(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ilv[] ilvArray, iln iln2) {
        super(kbr2, string, sFPoint, sFSize);
        this.asjp = (SFGuiDarkfall)kbr2;
        this.asjm = iln2;
        int n = 0;
        int n2 = (this.ovt() - 420) / 2;
        for (int i = 0; i < ilvArray.length; ++i) {
            iwd iwd2 = new iwd(kbr2, "Extension " + i, new SFPoint(n2, n), iwd.asjc.btxx, this, ilvArray[i]);
            this.asjn.add(iwd2);
            this.aal(iwd2);
            n += iwd.asjc.btxx.H + 5;
        }
        this.asjo = new ldl(kbr2, "Scrollbar", SFPoint.ZERO, SFSize.btwg, this.asjp.awzw, SFDimension.VERTICAL, this.asjv, this.asjw, this.asjz, this.asjy, this.asjx);
        this.aal(this.asjo);
        this.noh();
    }

    void noh() {
        for (int i = 0; i < this.asjn.size(); ++i) {
            iwd iwd2 = (iwd)this.asjn.get(i);
            boolean bl = false;
            int n = SFSkillExtension.aag(this.asjm.aqvi.Type, iwd2.asje.aqvy);
            switch (n) {
                case 1: {
                    bl = this.asjm.aqvi.aqwb == iwd2.asje.aqvy;
                    break;
                }
                case 2: {
                    bl = this.asjm.aqvi.aqwc == iwd2.asje.aqvy;
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            iwd2.setActive(bl);
            iwd2.aar(this.asjm.aaq(iwd2.asje.aqvy));
        }
    }

    List aac(ilv ilv2) {
        return this.asjm.aab(ilv2);
    }

    void aaa(iwd iwd2) {
        this.asjm.aaa(iwd2.asje);
        for (int i = 0; i < this.asjn.size(); ++i) {
            ((iwd)this.asjn.get(i)).aap(this.asjn.get(i) == iwd2);
        }
    }

    void czp(int n) {
        if (n > this.noi() - this.ovu()) {
            n = this.noi() - this.ovu();
        }
        if (n < 0) {
            n = 0;
        }
        this.arxl = n;
        this.asjo.aip(this.noi(), this.arxl);
        this.nbx();
    }

    private int noi() {
        return this.asjn.size() * asju;
    }

    private void nbx() {
        int n = this.asjp.awzw.bbni.btyc.W;
        this.asjo.aaj(this.ovt() - n, 0, n, this.ovu());
        int n2 = 0;
        int n3 = (this.ovt() - asjt) / 2;
        for (int i = 0; i < this.asjn.size(); ++i) {
            ((iwd)this.asjn.get(i)).aaj(n3, (n2 += 5) - this.arxl, asjt, asjs);
            n2 += asjs;
            n2 += 0;
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.czp(0);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.czp(this.arxl);
    }
}

