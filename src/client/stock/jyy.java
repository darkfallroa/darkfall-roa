// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jyy
extends jyp {
    private static final int cftp = 41;
    private final SFGuiDarkfall awgs;
    kgb ayuy;
    kvy awga;
    private SFComponentText cftc;
    private List awgb = new ArrayList();
    private final int awgt = -1;
    private final int awgu = -1;
    private final int awgv = 75;
    private final int awgw = 75;
    private final int awgx = 100;
    private SFManagerForCharacter awgh;
    private SFGUID[] agrj;
    private SFGUID awgi;
    private SFGUID[] cftd = new SFGUID[0];
    private String[] cfte = new String[0];
    final kwy awgy = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(new Color(235, 191, 92)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final ndt awgz = new jyz(this);
    private final ndk awha = new jza(this);
    private final ndk cftq = new jzb(this);
    private final ndq awhb = new jzc(this);
    ndk awhc;
    private final ndf awhd = new qmh(this);

    public jyy(SFGuiDarkfall sFGuiDarkfall, String string, String string2, int n, lml lml2, SFSize sFSize, SFPoint sFPoint, SFManagerForCharacter sFManagerForCharacter) {
        super(sFGuiDarkfall, string, string2, n, lml2, sFSize, sFPoint);
        this.awgs = sFGuiDarkfall;
        this.awgh = sFManagerForCharacter;
    }

    void ahk(int n, int n2) {
        if (n2 != 1) {
            return;
        }
        if (this.awgh == null || this.awgh.oam() == null || this.awgh.oam().ehf() == null) {
            return;
        }
        SFGUID sFGUID = this.agrj[n];
        eww eww2 = (eww)this.awgh.chs(18720);
        eww2.aal(this.awgh.oeq().bcan);
        eww2.bfa(this.awgi);
        eww2.dbz = sFGUID;
        eww2.aft = 0;
        this.awgh.abz(eww2);
    }

    public void abm(SFGUID sFGUID, String string) {
        this.mfn();
        this.awgi = sFGUID;
        this.mfl().aah(string != null ? nfb.cgsl.aad(new nly(string)) : nfb.bsbl);
        this.awgh.aaa(100, 0, "", SFClanRole.NONE);
    }

    public void aae(fbe fbe2) {
        this.cftd = new SFGUID[fbe2.agpk];
        this.cfte = new String[fbe2.agpk];
        for (int i = 0; i < fbe2.agpk; ++i) {
            this.cftd[i] = fbe2.agpl[i];
            this.cfte[i] = fbe2.agpo[i];
        }
        this.nvf();
    }

    void nvf() {
        int n;
        this.awga.ppq();
        this.awgb.clear();
        String string = this.ayuy != null ? this.ayuy.getText() : null;
        boolean bl = string != null && !string.isEmpty();
        String string2 = bl ? string.toLowerCase() : null;
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        int n2 = 0;
        for (n = 0; n < this.cfte.length; ++n) {
            if (bl && (this.cfte[n] == null || !this.cfte[n].toLowerCase().contains(string2))) continue;
            arrayList.add(this.cftd[n]);
            kwe kwe2 = new kwe(this.awgs, "member row_" + n2, new SFSize(this.awga.ovt(), 38), this.awgy);
            kwe2.aab(new lbe[]{new lbe(this.cfte[n], -1, false), new lbe(nfb.bsbr.fjh(), 120, true)});
            kwe2.ppy().aaa(true, this.awgz);
            kwe2.dhn(n2);
            this.awgb.add(kwe2);
            ++n2;
        }
        this.agrj = arrayList.toArray(new SFGUID[0]);
        this.awga.aaa(this.awgb.toArray(new kwe[0]));
        this.awga.dhm(this.ost().ovt());
        if (this.cftc != null) {
            n = this.awgb.isEmpty() ? 1 : 0;
            this.cftc.bew(n == 0);
            if (n != 0) {
                this.cftc.bdx(this.cfte.length == 0 ? nfb.cgsr.fjh() : nfb.cgss.fjh());
            }
        }
        this.awga.bew(this.awgb.isEmpty());
    }

    @Override
    public void ora() {
        this.mfl().aah(nfb.bsbl);
        this.ayuy = new kgb(this.awgs, "mayor search", new SFPoint(8, 5), new SFSize(this.mfl().ovt() - 16, 30));
        this.ayuy.aaj(nfb.cgsq);
        this.aag(this.ayuy);
        this.awga = new kvy(this.awgs, this.ost(), "bindstone data table", new SFPoint(0, 39), new SFSize(this.ost().ovt(), 38), this.awgy);
        this.awga.acq(new int[]{0, 10, 0, 10});
        this.awga.aaa(new lbe[]{new lbe(nfb.bryw.fjh(), -1), new lbe(nfb.bryv.fjh(), 120, false)});
        this.awga.dhm(this.ost().ovt());
        this.aah(this.awga);
        this.cftc = new SFComponentText(this.awgs, "text", new SFPoint(0, 90), new SFSize(this.ost().ovt(), 30), this.awgs.awwd, "");
        this.aah(this.cftc);
        this.cftc.bew(true);
    }

    public void aae(ndk ndk2) {
        this.awhc = ndk2;
    }

    @Override
    protected void beu(boolean bl) {
        this.awgh.oed().aaa(bl, this.awhb);
        this.ost().ouz().aaa(bl, this.awha);
        this.ayuy.pen().aaa(bl, this.cftq);
        this.awgh.aaa(bl, ewx.class, this.awhd);
        super.beu(bl);
    }
}

