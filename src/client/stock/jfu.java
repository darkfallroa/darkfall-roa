// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.Collection;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jfu
extends jgg {
    private SFColorRGBA atqj = new SFColorRGBA(new Color(255, 255, 255));
    private kwy atqk = new kxa(new kbp("Arial", 10, 800, false), jze.awls, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
    jdz atql;
    SFComponentText aqxe;
    SFComponentText aqxf;
    kvo apwk;
    kvo atqm;
    protected jfc atqn;
    protected jfc atqo;
    public jfw atqp = null;
    private boolean Initialized;
    private long atqq;
    private ndk atqr;
    private static final int clob = 50;
    private final List cloc = ner.rzj();
    private final List clod = ner.rzj();
    private int cloe;
    private int clof;
    private int clog = Integer.MIN_VALUE;

    public jfu(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        int n = sFSize.H / 2 - 30;
        this.apwk = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(52, 52), new nkh(64, 64, "gui/paperdoll/placeholder_64x64_2.dds", true, true));
        this.aal(this.apwk);
        this.apwk.bew(true);
        this.atqm = new kvo((kbr)this.amkp, null, SFPoint.ZERO, new SFSize(52, 52), nkh.btxu);
        this.aal(this.atqm);
        this.aqxe = new SFComponentText(sFGuiDarkfall, null, new SFPoint(60, 0), new SFSize(500, 30), this.atqk, nfb.brlg.fjh());
        this.aal(this.aqxe);
        this.aqxf = new SFComponentText(sFGuiDarkfall, null, new SFPoint(60, 20), new SFSize(500, 30), this.amkp.awwz, nfb.brlh.fjh());
        this.aal(this.aqxf);
        jeo jeo2 = new jeo(sFGuiDarkfall, null, new SFPoint(0, this.apwk.ovu() + 5), new SFSize(sFSize.W - 5, n), null);
        this.aal(jeo2);
        this.atqn = new jfc(sFGuiDarkfall, null, 1, SFPoint.ZERO, new SFSize(sFSize.W - 5, n), 0);
        jeo2.aal(this.atqn);
        jeo jeo3 = new jeo(sFGuiDarkfall, null, new SFPoint(0, jeo2.ovo() + jeo2.ovu() + 4), new SFSize(sFSize.W - 5, n), null);
        this.aal(jeo3);
        this.atqo = new jfc(sFGuiDarkfall, null, 2, SFPoint.ZERO, new SFSize(sFSize.W - 5, n), 1);
        jeo3.aal(this.atqo);
        this.atqn.aaa(this);
        this.atqo.aaa(this);
        this.atqr = new jfv(this);
        this.amkp.mfz().aoft.olv().aaa(true, this.atqr);
        nkh nkh2 = new nkh(256, 32, "gui/loader_32.dds");
        this.atql = new jdz(sFGuiDarkfall, null, new SFPoint(this.ovt() - 100, 10), new SFSize(32, 32), 20.0f, nkh2, true);
        this.aal(this.atql);
        this.atql.stop();
    }

    public void aaa(Collection collection, int n, boolean bl) {
        int n2;
        this.atql.stop();
        List list = bl ? this.cloc : this.clod;
        list.clear();
        if (collection != null) {
            String string = bl && this.amkp.mfz().aoft.omq() > 0 ? this.amkp.mfz().aoft.wgr() : "";
            for (azu azu2 : collection) {
                if (!SFResourceConstants.bra(azu2.ResourceType) || !this.aab(azu2, string)) continue;
                list.add(azu2);
            }
        }
        if ((n2 = this.amkp.mfz().aoft.omq()) != this.clog) {
            this.clog = n2;
            this.cloe = 0;
            this.clof = 0;
            this.atqn.wgp();
            this.atqo.wgp();
        }
        int n3 = jfu.aie(list) - 1;
        if (bl && this.cloe > n3) {
            this.cloe = n3;
            this.atqn.wgp();
        } else if (!bl && this.clof > n3) {
            this.clof = n3;
            this.atqo.wgp();
        }
        this.bvm(bl);
    }

    public void aak(boolean bl, int n) {
        List list = bl ? this.cloc : this.clod;
        int n2 = (bl ? this.cloe : this.clof) + n;
        n2 = Math.max(0, Math.min(n2, jfu.aie(list) - 1));
        if (bl) {
            this.cloe = n2;
        } else {
            this.clof = n2;
        }
        jfw jfw2 = this.amkp.mfz().aoft.omr();
        if (jfw2 != null && jfw2.wgq() == (bl ? this.atqn : this.atqo)) {
            this.amkp.mfz().aoft.aaa((jfw)null);
        }
        (bl ? this.atqn : this.atqo).wgp();
        this.bvm(bl);
    }

    private static int aie(List list) {
        return Math.max(1, (list.size() + 50 - 1) / 50);
    }

    private void bvm(boolean bl) {
        List list = bl ? this.cloc : this.clod;
        int n = bl ? this.cloe : this.clof;
        jfc jfc2 = bl ? this.atqn : this.atqo;
        jfc2.clear();
        int n2 = n * 50;
        int n3 = Math.min(list.size(), n2 + 50);
        for (int i = n2; i < n3; ++i) {
            azu azu2 = (azu)list.get(i);
            ipi ipi2 = this.abg(azu2.cib());
            String string = bl ? azu2.hii : azu2.hii.toLowerCase();
            jfc2.aaa(ipi2, this, Float.valueOf(azu2.hil.replace(",", "")), string, azu2.him, azu2.aai, azu2.ID);
        }
        jfc2.amh(n, jfu.aie(list));
    }

    private boolean aab(azu azu2, String string) {
        Object object;
        if (string.isEmpty()) {
            return true;
        }
        String string2 = SFResourceConstants.brt(azu2.ResourceType);
        if (string2 != null && (((String)(object = string2.toLowerCase())).contains(string) || string.contains((CharSequence)object))) {
            return true;
        }
        object = azu2.cib().mia();
        return object != null && ((nlg)object).fjh().toLowerCase().contains(string);
    }

    public void bdr(boolean bl) {
        (bl ? this.cloc : this.clod).clear();
        if (bl) {
            this.cloe = 0;
        } else {
            this.clof = 0;
        }
        jfc jfc2 = bl ? this.atqn : this.atqo;
        jfc2.wgp();
        jfc2.clear();
        jfc2.amh(0, 1);
    }

    @Override
    public void cne() {
        super.cne();
        if (this.atqr != null) {
            this.amkp.mfz().aoft.olv().aaa(false, this.atqr);
            this.atqr = null;
        }
    }

    @Override
    protected void nur() {
        super.nur();
        if (!this.Initialized) {
            this.Initialized = true;
        }
        this.amkp.mfz().aoft.omb();
    }
}

