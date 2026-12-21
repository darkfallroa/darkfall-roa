// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jgm
extends kay {
    private nki attg = new nki(16, 32, "gui/tabpanel/tab_button_edge_fore_lo.dds", "gui/tabpanel/tab_button_edge_fore_hi.dds", true, true);
    private nki atth = new nki(64, 32, "gui/tabpanel/tab_button_shaft_lo.dds", "gui/tabpanel/tab_button_shaft_hi.dds", true, true);
    private nki atti = new nki(16, 32, "gui/tabpanel/tab_button_edge_aft_lo.dds", "gui/tabpanel/tab_button_edge_aft_hi.dds", true, true);
    private kvo attj;
    private kvo attk;
    private kvo attl;
    private SFComponentText attm;
    private int edw;
    private List attn = ner.rzj();
    private boolean atox;
    private int atto = 1000;
    private String pgo;
    private String Title;
    private ndr attp;
    private static final int cvgj = 16;
    private static final int cvgk = 32;
    private static final int cvgl = 4;

    public jgm(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, String string2, int n, ndr ndr2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.Title = string2;
        this.attp = ndr2;
        this.attm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 4), new SFSize(Math.max(1, sFSize.W - 32), 32), SFMarketConstants.exh, string2);
        this.aal(this.attm);
        this.fpw(this.bbs(string2));
    }

    private void fpw(int n) {
        if (this.attj != null) {
            this.attj.ous();
        }
        if (this.attk != null) {
            this.attk.ous();
        }
        if (this.attl != null) {
            this.attl.ous();
        }
        int n2 = this.atox ? 1 : 0;
        int n3 = Math.max(1, n - 32);
        this.attj = new kvo(this.axfv, null, new SFPoint(0, 4), new SFSize(16, 32), this.attg.dyk(n2));
        this.attk = new kvo(this.axfv, null, new SFPoint(16, 4), new SFSize(n3, 32), this.atth.dyk(n2));
        this.attk.abi((float)n3 / 64.0f, 1.0f);
        this.attl = new kvo(this.axfv, null, new SFPoint(16 + n3, 4), new SFSize(16, 32), this.atti.dyk(n2));
        this.aal(this.attj);
        this.aal(this.attk);
        this.aal(this.attl);
        this.attj.ovy();
        this.attk.ovy();
        this.attl.ovy();
    }

    public void dbl(int n) {
        this.edw = n;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.imx();
    }

    void imx() {
        this.attm.abw(this.isActive() ? SFColorRGBA.COLORSHIFT_NEUTRAL : sjj.cwce);
        int n = this.bbs(this.attm.pqo());
        this.ddw(n);
        this.attm.ddw(Math.max(1, n - 32));
        this.fpw(n);
    }

    protected void czy(int n) {
        this.atox = this.edw == n;
        this.bds(this.atox);
        this.nvp();
        this.imx();
    }

    private void bds(boolean bl) {
        if (this.attn != null) {
            for (jgg jgg2 : this.attn) {
                jgg2.bew(!bl);
            }
        }
    }

    private void nvp() {
        if (!this.isActive()) {
            return;
        }
        if (this.attn != null) {
            for (jgg jgg2 : this.attn) {
                jgg2.nur();
            }
        }
    }

    public boolean isActive() {
        return this.atox;
    }

    public void amo(String object) {
        if (!((String)object).equals("")) {
            object = " " + (String)object;
        }
        this.pgo = object;
        this.attm.bdx(this.Title + this.pgo);
        this.imx();
    }

    public void aaa(jgg jgg2) {
        this.attn.add(jgg2);
    }

    private int bbs(String string) {
        SFSize sFSize = this.axfv.aaa(SFMarketConstants.exh.bapz, string);
        int n = sFSize.W;
        return n += 45;
    }

    public List nvq() {
        return this.attn;
    }

    @Override
    public void lyq() {
        super.lyq();
        this.attp.cwl(this.edw);
    }
}

