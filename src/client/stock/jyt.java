// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jyt
extends jyp {
    private static final int cfsy = 22;
    private final SFGuiDarkfall awfy;
    kgb ayuy;
    SFComponentText cfsz;
    kvy awga;
    private List awgb = new ArrayList();
    private final int awgc = -1;
    private final int awgd = -1;
    private final int awge = 75;
    private final int awgf = 75;
    private final int awgg = 100;
    private SFManagerForCharacter awgh;
    private SFGUID[] agrj;
    private String[] agtd;
    private SFGUID awgi;
    private String cfta;
    private int cftb;
    private SFComponentText cftc;
    private SFGUID[] cftd = new SFGUID[0];
    private String[] cfte = new String[0];
    private String[] cftf = new String[0];
    private String[] cftg = new String[0];
    static final kuw cfth = new kuw(nfb.bqla);
    private static final kuw cfti = new kuw(nfb.bqlb);
    final kwy awgj = new kwz(new kbp("Arial", 9, 800, false), new SFColorRGBA(new Color(235, 191, 92)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private final ndt awgk = new jyu(this);
    private final ndk awgl = new jyw(this);
    private final ndk cftj = new jyx(this);
    private ndq awgm = new qmf(this);
    private ndq awgn = new qmg(this);

    public jyt(SFGuiDarkfall sFGuiDarkfall, String string, String string2, int n, lml lml2, SFSize sFSize, SFPoint sFPoint, SFManagerForCharacter sFManagerForCharacter) {
        super(sFGuiDarkfall, string, string2, n, lml2, sFSize, sFPoint);
        this.awfy = sFGuiDarkfall;
        this.awgh = sFManagerForCharacter;
    }

    void ahk(int n, int n2) {
        kdw[] kdwArray;
        if (n2 != 3) {
            return;
        }
        if (this.awgh == null || this.awgh.oam() == null || this.awgh.oam().ehf() == null) {
            return;
        }
        int n3 = n;
        SFGUID sFGUID = this.agrj[n];
        String string = this.agtd != null && n < this.agtd.length ? this.agtd[n] : "";
        String string2 = nfb.cgst.fjh();
        String string3 = nfb.cgsu.aad(new nly(string), new nly(this.cfta != null ? this.cfta : "")).fjh();
        kdwArray = new kdw[]{this.awfy.aaa(string2, string3, new kuw[]{cfth, cfti}, null, cfth, cfti, new jyv(this, kdwArray, n3, sFGUID))};
    }

    void abf(int n, SFGUID sFGUID) {
        ezb ezb2 = (ezb)this.awgh.chs(13904);
        ezb2.aal(this.awgh.oeq().bcan);
        ezb2.bfa(this.awgh.oam().ehf());
        ezb2.bgq(this.awgh.eyp());
        ezb2.aaq(new SFGUID[]{sFGUID});
        ezb2.als(this.awgi);
        ezb2.abn(new int[]{13});
        ezb2.avf(true);
        ezb2.blt(this.awgh.eyp().getObjectSpaceGUID());
        this.awgh.abz(ezb2);
        this.awga.ppq();
        this.awgb.remove(n);
        this.awga.aaa(this.awgb.toArray(new kwe[0]));
        String string = this.ayuy != null ? this.ayuy.getText() : null;
        this.bfz(string != null && !string.isEmpty());
    }

    public void aaa(SFGUID sFGUID, String string, int n) {
        this.mfn();
        this.awgi = sFGUID;
        this.cfta = string;
        this.cftb = n;
        this.mfl().aah(string != null ? nfb.cgsm.aad(new nly(string)) : nfb.bsbq);
        this.osu();
    }

    public void aad(evn evn2) {
        this.cftd = new SFGUID[evn2.agew];
        this.cfte = new String[evn2.agew];
        this.cftf = new String[evn2.agew];
        this.cftg = new String[evn2.agew];
        for (int i = 0; i < evn2.agew; ++i) {
            this.cftd[i] = evn2.agev[i];
            this.cfte[i] = evn2.agfc[i];
            this.cftf[i] = evn2.abaf[i];
            this.cftg[i] = new nmc(evn2.agfa[i]).fjh();
        }
        if (this.cfsz != null) {
            this.cfsz.bdx((String)(this.cftb > 0 ? this.cfte.length + " / " + this.cftb : String.valueOf(this.cfte.length)));
        }
        this.nvf();
    }

    void nvf() {
        this.awga.ppq();
        this.awgb.clear();
        String string = this.ayuy != null ? this.ayuy.getText() : null;
        boolean bl = string != null && !string.isEmpty();
        String string2 = bl ? string.toLowerCase() : null;
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        int n = 0;
        for (int i = 0; i < this.cfte.length; ++i) {
            if (bl && (this.cfte[i] == null || !this.cfte[i].toLowerCase().contains(string2))) continue;
            arrayList.add(this.cftd[i]);
            arrayList2.add(this.cfte[i]);
            kwe kwe2 = new kwe(this.awfy, "binding row_" + n, new SFSize(this.awga.ovt(), 38), this.awgj);
            kwe2.aab(new lbe[]{new lbe(this.cfte[i], -1, false), new lbe(this.cftf[i], -1, false), new lbe(this.cftg[i], 75, false), new lbe(nfb.cgsv.fjh(), 100)});
            kwe2.ppy().aaa(true, this.awgk);
            kwe2.dhn(n);
            this.awgb.add(kwe2);
            ++n;
        }
        this.agrj = arrayList.toArray(new SFGUID[0]);
        this.agtd = arrayList2.toArray(new String[0]);
        this.awga.aaa(this.awgb.toArray(new kwe[0]));
        this.awga.dhm(this.ost().ovt());
        this.bfz(bl);
    }

    private void bfz(boolean bl) {
        if (this.cftc == null) {
            return;
        }
        boolean bl2 = this.awgb.isEmpty();
        this.cftc.bew(!bl2);
        if (bl2) {
            this.cftc.bdx(bl ? nfb.cgsp.fjh() : nfb.cgso.fjh());
        }
        this.awga.bew(bl2);
    }

    void osu() {
        evm evm2 = (evm)this.awgh.chs(18718);
        evm2.bfa(this.awgi);
        evm2.aal(this.awgh.oeq().bcan);
        evm2.ager = this.awgh.eyp();
        evm2.ages = this.awgh.oam().ehf();
        evm2.aget = this.awgh.obd();
        evm2.afxe = 0;
        evm2.ageu = evm.ageq | evm.agep;
        this.awgh.abz(evm2);
    }

    @Override
    public void ora() {
        this.mfl().aah(nfb.bsbq);
        this.cfsz = new SFComponentText(this.awfy, "text", new SFPoint(8, 5), new SFSize(this.mfl().ovt() - 16, 22), this.awfy.awvu, "");
        this.aag(this.cfsz);
        this.ayuy = new kgb(this.awfy, "binds search", new SFPoint(8, 27), new SFSize(this.mfl().ovt() - 16, 30));
        this.ayuy.aaj(nfb.cgsn);
        this.aag(this.ayuy);
        this.awga = new kvy(this.awfy, this.ost(), "bindstone data table", new SFPoint(0, 61), new SFSize(this.ost().ovt(), 38), this.awgj);
        this.awga.acq(new int[]{0, 10, 0, 10});
        this.awga.aaa(new lbe[]{new lbe(nfb.bryw.fjh(), -1), new lbe(nfb.bryx.fjh(), -1), new lbe(nfb.bryy.fjh(), 75), new lbe(nfb.bryv.fjh(), 100, false)});
        this.awga.dhm(this.ost().ovt());
        this.aah(this.awga);
        this.cftc = new SFComponentText(this.awfy, "text", new SFPoint(0, 105), new SFSize(this.ost().ovt(), 30), this.awfy.awwd, "");
        this.aah(this.cftc);
        this.cftc.bew(true);
    }

    @Override
    protected void beu(boolean bl) {
        super.beu(bl);
        this.awgh.oaw().aaa(bl, this.awgm);
        this.awgh.oax().aaa(bl, this.awgn);
        this.ost().ouz().aaa(bl, this.awgl);
        this.ayuy.pen().aaa(bl, this.cftj);
    }
}

