// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kmk
extends kgd {
    private static final int azdn = 30;
    private static final int azdo = 14;
    private static final int azdp = 230;
    private static final int azdq = 446;
    private static final int azdr = 200;
    private final SFGuiDarkfall azds;
    final SFManagerForCharacter azdt;
    final boolean azdu;
    final kwy azdv = new kxa(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private kkc azas;
    private let azat;
    private let azau;
    private lfp azav;
    private SFComponentText azaw;
    private SFComponentText azax;
    private SFComponentText azay;
    private SFComponentText azaz;
    private lev aqdc;
    private laz aqdd;
    private final List azdw = new ArrayList();
    private final ndk azdx = new kml(this);
    private final ndk azdy = new kmm(this);
    private final ndk azdz = new kmn(this);

    public kmk(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.azds = sFGuiDarkfall;
        this.azdt = sFGuiDarkfall.mfz().aofz;
        this.azdu = this.azdt.obg().contains((Object)SFClanRole.DIPLOMAT);
        this.azas = new kkc(sFGuiDarkfall, "kos bar", SFPoint.ZERO, new SFSize(sFSize.W, 41));
        this.aal(this.azas);
        if (this.azdu) {
            this.azat = new let(sFGuiDarkfall, "kos first", new SFPoint(sFSize.W - 330, 6), new SFSize(105, 28), sFGuiDarkfall.axag, 32);
            this.azas.aal(this.azat);
            this.azau = new let(sFGuiDarkfall, "kos last", new SFPoint(sFSize.W - 220, 6), new SFSize(105, 28), sFGuiDarkfall.axag, 32);
            this.azas.aal(this.azau);
            this.azav = new lfp((kbr)sFGuiDarkfall, "kos add", new SFPoint(sFSize.W - 110, 6), new SFSize(100, 28), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bset.fjh());
            this.azas.aal(this.azav);
        }
        int n = 46;
        this.azaw = new SFComponentText(sFGuiDarkfall, "kos title", new SFPoint(14, n), new SFSize(sFSize.W - 28, 20), sFGuiDarkfall.awvu, nfb.bses.fjh());
        this.aal(this.azaw);
        this.azax = new SFComponentText(sFGuiDarkfall, "kos first header", new SFPoint(14, n += 24), new SFSize(200, 24), sFGuiDarkfall.annq, nfb.bsev.fjh());
        this.aal(this.azax);
        this.azay = new SFComponentText(sFGuiDarkfall, "kos last header", new SFPoint(230, n), new SFSize(200, 24), sFGuiDarkfall.annq, nfb.bsew.fjh());
        this.aal(this.azay);
        this.azaz = new SFComponentText(sFGuiDarkfall, "kos empty", new SFPoint(14, (n += 26) + 8), new SFSize(sFSize.W - 28, 22), sFGuiDarkfall.awvu, nfb.bsey.fjh());
        this.aal(this.azaz);
        this.azaz.bew(true);
        this.aqdc = new lev((kbr)sFGuiDarkfall, "kos viewport", new SFPoint(0, n), new SFSize(sFSize.W, sFSize.H - n - 8), sFGuiDarkfall.axad);
        this.aal(this.aqdc);
        this.aqdd = new laz(sFGuiDarkfall, "kos workspace", new SFPoint(1, 1), new SFSize(0, 0), sFGuiDarkfall.axac);
        this.aqdc.pvk().ouf().aaa(this.aqdd);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.azdt.odg();
        this.pjb();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.azas != null) {
            this.azas.ddw(this.ovt());
        }
        if (this.aqdc != null) {
            this.aqdc.aak(new SFSize(this.ovt(), this.ovu() - this.aqdc.ovo() - 8));
        }
    }

    void pjb() {
        int n;
        SFGUID[] sFGUIDArray = this.azdt.odi();
        String[] stringArray = this.azdt.odj();
        String[] stringArray2 = this.azdt.odk();
        int n2 = sFGUIDArray != null ? sFGUIDArray.length : 0;
        int n3 = 100;
        String string = this.azas != null && this.azas.getText() != null ? this.azas.getText().trim().toLowerCase() : "";
        this.azaw.bdx(nfb.bses.fjh() + " (" + n2 + " / " + n3 + ")");
        if (this.azav != null) {
            this.azav.bga(n2 >= n3);
        }
        int n4 = 0;
        for (n = 0; n < n2; ++n) {
            String string2;
            String string3 = stringArray != null && n < stringArray.length && stringArray[n] != null ? stringArray[n] : "";
            String string4 = string2 = stringArray2 != null && n < stringArray2.length && stringArray2[n] != null ? stringArray2[n] : "";
            if (string.length() > 0 && !string3.toLowerCase().contains(string) && !string2.toLowerCase().contains(string)) continue;
            kmo kmo2 = this.dfx(n4);
            kmo2.aaj(sFGUIDArray[n], string3, string2);
            kmo2.ddv(n4 * 30);
            kmo2.bew(false);
            ++n4;
        }
        for (n = n4; n < this.azdw.size(); ++n) {
            ((kmo)this.azdw.get(n)).bew(true);
        }
        this.azaz.bew(n4 != 0);
        this.aqdd.ddx(Math.max(1, n4 * 30 + 4));
        this.aqdd.ddw(this.ovt());
    }

    private kmo dfx(int n) {
        while (this.azdw.size() <= n) {
            kmo kmo2 = new kmo(this, this.azds, "kos row " + this.azdw.size(), new SFPoint(0, this.azdw.size() * 30), new SFSize(this.ovt(), 30));
            this.aqdd.aal(kmo2);
            this.azdw.add(kmo2);
        }
        return (kmo)this.azdw.get(n);
    }

    void pjc() {
        if (this.azat == null || this.azau == null) {
            return;
        }
        String string = this.azat.pvj().mvl();
        String string2 = this.azau.pvj().mvl();
        this.azdt.abk(string, string2);
        this.azat.pvj().bao("");
        this.azau.pvj().bao("");
    }

    private void bal(boolean bl) {
        this.azdt.odh().aaa(bl, this.azdx);
        this.azas.pen().aaa(bl, this.azdz);
        if (this.azav != null) {
            this.azav.pti().aaa(bl, this.azdy);
        }
    }
}

