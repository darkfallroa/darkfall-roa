// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorBindstoneLocation;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorStateConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFStartingTownConfig;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hjd
extends key
implements hht {
    private SFStartingTownConfig algq;
    private Integer algr;
    SFCharacterCreatorBindstoneLocation algs;
    public static final int algt = 9;
    private hhr alai;
    kdw albd = null;
    private static final nkh ccsg = new nkh(190, 265, "gui/character_creator/chr_cr_background_content_medium.dds", true, true);
    private static final nkh ccsh = new nkh(82, 32, "gui/character_creator/chr_cr_button_select_middle.dds", true, true);
    private static final int ccsi = 24;
    private static final int ccsj = 16;
    private static final int ccsk = 26;
    private static final int ccsl = 16;
    private static final int ccsm = 32;
    private static final int ccsn = 10;
    private static final int ccso = 460;
    private static final int ccsp = 16;
    private static final int ccsq = 16;
    private static final int ccsr = 16;
    private static final int ccss = 200;
    private static final int cqzo = 12;
    private static final int cqzp = 72;
    private static final SFColorRGBA ccst = new SFColorRGBA(0.55f, 0.55f, 0.55f, 1.0f);
    private final List ccsx = new ArrayList();
    private final List ccsy = new ArrayList();
    private SFComponentText asip;
    private SFComponentText cqzq;
    private int cqzr;
    private kvo ccsz;
    boolean Initialized;
    private final ndk algw = new hje(this);
    static final kuw algy = new kuw(nfb.bqlc);
    private static final kuw algz = new kuw(nfb.bqlh);

    public hjd(hib hib2, SFStartingTownConfig sFStartingTownConfig, Integer n) {
        super(hib2, "", SFPoint.ZERO, hjd.aaa(hib2, sFStartingTownConfig), new kez(ccsg, SFColorRGBA.COLORSHIFT_NEUTRAL));
        this.algq = sFStartingTownConfig;
        this.algr = n;
        if (this.algq == null) {
            assert (false) : "No config";
            this.algq = new SFStartingTownConfig(new ArrayList(), null);
        }
    }

    private static SFSize aaa(hib hib2, SFStartingTownConfig sFStartingTownConfig) {
        int n;
        int n2;
        int n3 = 0;
        int n4 = 460;
        if (sFStartingTownConfig != null && sFStartingTownConfig.Bindstones != null) {
            n3 = sFStartingTownConfig.Bindstones.size();
            for (n2 = 0; n2 < n3; ++n2) {
                n = hib2.awtk.awnn.btyc.W + hib2.awtk.awnp + hib2.aaa((kbp)hib2.awvu.bapz, (String)((SFCharacterCreatorBindstoneLocation)sFStartingTownConfig.Bindstones.get((int)n2)).getLocationName()).W;
                n4 = Math.max(n4, n + 32 + 16);
            }
        }
        n2 = Math.max(n3, 1);
        n = n4 + 48;
        int n5 = 58 + n2 * 32 + (n2 - 1) * 10 + 16 + 200 + 12 + 72 + 24;
        return new SFSize(n, n5);
    }

    @Override
    public void cnd() {
        int n;
        this.Initialized = true;
        super.cnd();
        SFSize sFSize = this.axfv.axln.ovl();
        this.ahl((sFSize.W - this.ovt()) / 2, (sFSize.H - this.ovu()) / 2);
        if (this.ccsz != null && this.ccsz.ovj() != null) {
            this.ccsz.ous();
        }
        Object object = "gui/character_creator/chr_cr_start_background_tiled.dds";
        Object object2 = new nkh(sFSize.W, sFSize.H, (String)object);
        this.ccsz = new kvo(this.axfv, null, new SFPoint(0, 0), new SFSize(sFSize.W, sFSize.H), (nkh)object2);
        this.lyd().albq.aal(this.ccsz);
        object = new SFComponentText(this.axfv, null, new SFPoint(0, 16), new SFSize(this.ovt(), 26), this.lyd().albb, nfa.bqca.fjh());
        this.aal((SFComponent)object);
        object = this.algq.Bindstones;
        object2 = new lfa(this.lyd().awyr, this.lyd().awtk.awnn, this.lyd().awtk.awnp, this.lyd().awvu);
        int n2 = 24;
        int n3 = this.ovt() - 48;
        int n4 = 58;
        int n5 = 0;
        while (n5 < object.size()) {
            n = n4 + n5 * 42;
            kvo kvo2 = new kvo(this.axfv, null, new SFPoint(n2, n), new SFSize(n3, 32), ccsh);
            this.aal(kvo2);
            this.ccsx.add(kvo2);
            lez lez2 = new lez(this.axfv, "town row " + n5, new SFPoint(n2 + 16, n + 6), new SFSize(n3 - 32, 20), (lfa)object2, ((SFCharacterCreatorBindstoneLocation)object.get(n5)).getLocationName());
            int n6 = n5++;
            lez2.pti().aaa(true, new qar(this, n6));
            this.aal(lez2);
            this.ccsy.add(lez2);
        }
        n5 = n4 + object.size() * 32 + Math.max(object.size() - 1, 0) * 10 + 16;
        this.asip = new SFComponentText(this.axfv, null, new SFPoint(n2, n5), new SFSize(n3, 200), this.lyd().alba, "");
        this.aal(this.asip);
        this.cqzr = n5;
        this.cqzq = new SFComponentText(this.axfv, null, new SFPoint(n2, n5 + 200 + 12), new SFSize(n3, 72), this.lyd().cqzm, "");
        this.aal(this.cqzq);
        if (!object.isEmpty()) {
            n = 0;
            if (this.algr != null && this.algr >= 0 && this.algr < object.size()) {
                n = this.algr;
            }
            this.efg(n);
        }
    }

    void efg(int n) {
        this.algs = (SFCharacterCreatorBindstoneLocation)this.algq.Bindstones.get(n);
        boolean bl = "Dawnshore".equals(this.algs.getBindstoneName());
        this.asip.bdx(bl ? nfa.cxiy.fjh() : nfa.cxix.fjh());
        this.cqzq.bdx(bl ? nfa.cxiz.fjh() : "");
        this.xrq();
        for (int i = 0; i < this.ccsy.size(); ++i) {
            ((lez)this.ccsy.get(i)).bgn(i == n);
            ((kvo)this.ccsx.get(i)).abw(i == n ? SFColorRGBA.BRIGHT_WHITE : ccst);
        }
    }

    private void xrq() {
        if (this.cqzq == null || this.asip == null) {
            return;
        }
        int n = this.asip.pqn() * this.asip.pqq();
        int n2 = Math.min(n, 200) + 12;
        this.cqzq.ahl(this.cqzq.ovm().X, this.cqzr + n2);
    }

    public void lxx() {
        this.alai = ((hib)this.axfv).aay(9, true);
        this.alai.aaa(this);
        this.lyd().albq.aal(this.alai);
    }

    hib lwp() {
        return (hib)this.axfv;
    }

    @Override
    public void cwl(int n) {
        if ((n & 0xFF) == 4) {
            this.albd = this.axfv.aaa(nfa.bqcb.fjh(), null, new kuw[]{algy, algz}, null, algy, algy, this.algw);
            return;
        }
        etk etk2 = (etk)this.lwp().bcbv.bcar.btqa.atl(14341);
        etk2.cjw(n);
        etk2.bfa(net.bpgp);
        adu adu2 = new adu();
        adu2.aaa(SFCharacterCreatorStateConstants.atw);
        adu2.aad(this.algs.getBindstoneName());
        etk2.aab(new adu[]{adu2});
        this.lwp().bcbv.bcar.btqb.aah(etk2);
    }

    public void aaa(SFStartingTownConfig sFStartingTownConfig) {
        this.algq = sFStartingTownConfig;
    }

    protected final hib lyd() {
        return (hib)this.axfv;
    }
}

