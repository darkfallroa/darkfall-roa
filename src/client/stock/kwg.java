// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kwg
extends kwe {
    private final SFGuiDarkfall bane;
    private kvo azga;
    private kvo azgb;
    private kvo azgc;
    private SFGUID afsw;
    private SFComponentText azgi;
    private SFComponentText banf;
    private SFComponentText bang;
    private SFComponentText banh;
    SFComponentText bani;
    private ldc azgp;
    kvo banj;
    kvo bank;
    kvo banl;
    kvo banm;
    public int bann;

    public kwg(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2) {
        super(sFGuiDarkfall, string, sFSize, kwy2);
        this.bane = sFGuiDarkfall;
        int n = 50;
        int n2 = 130;
        int n3 = 75;
        int n4 = (sFSize.W - n2 - n3 - n) / 2;
        this.axgw = true;
        this.banj = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, 0), new SFSize(1, sFSize.H), sFGuiDarkfall.annr.awhl);
        this.banj.abw(sjj.cwbu);
        this.bann = 0;
        this.banf = new SFComponentText(sFGuiDarkfall, "text", new SFPoint(this.bann, 0), new SFSize(n4, sFSize.H), kwy2, "");
        this.bann += this.banf.ovt();
        this.azgi = new SFComponentText(sFGuiDarkfall, "text", new SFPoint(this.bann, 0), new SFSize(n4, sFSize.H), kwy2, "");
        this.bann += this.azgi.ovt();
        this.azga = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(this.banf.ovn() + this.banf.ovt(), 0), new SFSize(1, sFSize.H), sFGuiDarkfall.annr.awhl);
        this.azga.abw(sjj.cwbu);
        this.bang = new SFComponentText(sFGuiDarkfall, "text", new SFPoint(this.bann, 0), new SFSize(n3, sFSize.H), kwy2, "");
        this.bann += this.bang.ovt();
        this.azgb = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(this.bang.ovn(), 0), new SFSize(1, sFSize.H), sFGuiDarkfall.annr.awhl);
        this.azgb.abw(sjj.cwbu);
        this.banh = new SFComponentText(sFGuiDarkfall, "text", new SFPoint(this.bann, 0), new SFSize(n2, sFSize.H), kwy2, "Race");
        this.bann += this.banh.ovt();
        this.azgc = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(this.banh.ovn(), 0), new SFSize(1, sFSize.H), sFGuiDarkfall.annr.awhl);
        this.azgc.abw(sjj.cwbu);
        this.bann += this.azgc.ovt();
        this.bank = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(this.bann - 1, 0), new SFSize(1, sFSize.H), sFGuiDarkfall.annr.awhl);
        this.bann += this.bank.ovt();
        this.bank.abw(sjj.cwbu);
        this.bani = new SFComponentText(sFGuiDarkfall, "text", new SFPoint(this.bann, 0), new SFSize(n, sFSize.H), kwy2, "Vault");
        this.bann += this.bani.ovt();
        this.banl = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(this.bann - 1, 0), new SFSize(1, sFSize.H), sFGuiDarkfall.annr.awhl);
        this.bann += this.banl.ovt();
        this.banl.abw(sjj.cwbu);
        this.banm = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, sFSize.H - 1), new SFSize(this.bann, 1), sFGuiDarkfall.annr.awhl);
        this.banm.abw(sjj.cwbu);
        this.aal(this.banj);
        this.aal(this.banf);
        this.aal(this.azgi);
        this.aal(this.azga);
        this.aal(this.bang);
        this.aal(this.azgb);
        this.aal(this.banh);
        this.aal(this.azgc);
        this.aal(this.bank);
        this.aal(this.bani);
        this.aal(this.banl);
        this.aal(this.banm);
        this.ddw(this.bann);
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    @Override
    public void cne() {
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public void lzj() {
    }

    @Override
    public void lyq() {
        super.lyq();
    }

    public void reset() {
        this.azgi.bdx("");
        this.banf.bdx("");
        this.bang.bdx("");
        this.banh.bdx("");
        if (this.azgp != null) {
            this.azgp.ous();
            this.azgp = null;
        }
        this.bew(true);
    }

    public void setName(String string) {
        this.azgi.bdx(string);
        int n = this.bane.aaa(this.azgi.pqp().bapz, this.azgi.pqo(), true, this.azgi.ovt(), true);
        if (this.ovu() < n) {
            this.ddx(n);
            this.ppw();
        }
    }

    public void bdt(String string) {
        this.banf.bdx(string);
    }

    public void bdu(String string) {
        this.bang.bdx(string);
    }

    public void bdv(String string) {
        this.banh.bdx(string);
    }

    public void bdw(String string) {
        this.bani.bdx(string);
    }

    @Override
    public void ppw() {
        super.ppw();
        int n = this.ovu();
        this.banj.ddx(n);
        this.banf.ddx(n);
        this.azgi.ddx(n);
        this.azga.ddx(n);
        this.bang.ddx(n);
        this.azgb.ddx(n);
        this.banh.ddx(n);
        this.bani.ddx(n);
        this.azgc.ddx(n);
        this.bank.ddx(n);
        this.banl.ddx(n);
        this.banm.ddv(n - 1);
    }

    @Override
    public void dhm(int n) {
        super.dhm(n);
        n = this.ovt();
        int n2 = (n - this.banh.ovt() - this.bang.ovt() - this.bani.ovt()) / 2;
        int n3 = 0;
        this.banf.ddw(n2);
        n3 = this.banf.ovt();
        this.azgi.ddw(n2);
        this.azgi.ddu(n3);
        this.azga.ddu(this.banf.ovn() + this.banf.ovt());
        this.bang.ddu(n3 += this.azgi.ovt());
        this.azgb.ddu(this.bang.ovn());
        this.banh.ddu(n3 += this.bang.ovt());
        this.azgc.ddu(this.banh.ovn());
        this.bank.ddu((n3 += this.banh.ovt()) - 1);
        this.bani.ddu(n3 += this.bank.ovt());
        this.banl.ddu((n3 += this.bani.ovt()) - 1);
        this.banm.ddw(n3);
    }

    @Override
    protected void imx() {
        super.imx();
    }
}

