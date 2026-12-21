// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cs
extends esw
implements rw {
    private static final boolean bX = false;
    private static final int ea = 14602;
    private static final int eb = 14612;
    private static final int ec = 14622;
    private igg ed = null;
    private lbg ee = null;
    private int ef = 0;
    private boolean eg = false;
    private Map eh = new EnumMap(SFPaperdollConstants$LayerTypes.class);
    private Map ei = new EnumMap(SFPaperdollConstants$LayerTypes.class);
    private kfq ej = null;
    private boolean ek = false;
    private SFGUID el = null;
    private SFGUID em = null;
    private boolean en = false;
    private SFGUID eo = null;
    private SFGUID ep = null;
    private static dux ResourceTree = hsj.bvJ();

    public cs() {
        this.setObjectType(109);
    }

    public final igg bq() {
        return this.ed;
    }

    public final void a(igg igg2) {
        this.ed = igg2;
    }

    @Override
    public final int br() {
        return this.ef;
    }

    @Override
    public final void cleanUp() {
        this.MessageDelegator.bv(this.ee.getGUID());
        this.bt();
    }

    public final float q(int n2) {
        switch (n2) {
            case 352: {
                return 10.0f;
            }
            case 354: {
                return 10.0f;
            }
        }
        return 0.0f;
    }

    @Override
    public final void initialize() {
        assert (this.ed != null);
        assert (this.ef == 0);
        super.initialize();
        this.ef = lft.rz(this.ed.dX());
        if (this.ef <= 0) {
            return;
        }
        this.eg = ResourceTree.isDescendant(this.ef, lft.kYX);
        if (this.eg) {
            this.ee = new iys();
            this.ee.setGUID(this.MessageDelegator.DT());
        } else {
            this.ee = new jjw();
            this.ee.setGUID(this.MessageDelegator.DT());
            kyx kyx2 = new kyx();
            kyx2.tj = 1;
            kyx2.Value = this.ef;
            this.ee.c(kyx2);
        }
        this.ee.a(this);
        this.MessageDelegator.a(this.ee);
        this.bs();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 20737: {
                this.a((jyo)sFMessageBase);
                break;
            }
            case 20738: {
                this.a((hwk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            case 1: {
                this.a((exm)sFResourceResponseBase);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    @Override
    public final void e(boolean bl2) {
    }

    private boolean r(int n2) {
        assert (this.ee != null);
        assert (!this.eg);
        irl irl2 = new irl(n2);
        return this.ee.bYi().containsKey(irl2);
    }

    private SFPaperdollConstants$LayerTypes getLayerType(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            return null;
        }
        return cex2.zr();
    }

    private void a(jyo jyo2) {
        if (jyo2.RV <= 0) {
            return;
        }
        if (jyo2.ResourceType <= 0) {
            return;
        }
        if (this.eg) {
            return;
        }
        switch (jyo2.RV) {
            case 1: {
                this.a(jyo2.ResourceType, this.getLayerType(jyo2.ResourceType));
                break;
            }
            case 2: {
                this.b(jyo2.ResourceType, this.getLayerType(jyo2.ResourceType));
                break;
            }
            case 3: {
                this.c(jyo2.ResourceType, this.getLayerType(jyo2.ResourceType));
                break;
            }
            case 4: {
                this.d(jyo2.ResourceType, this.getLayerType(jyo2.ResourceType));
                break;
            }
            case 5: {
                this.s(jyo2.ResourceType);
                break;
            }
            case 6: {
                this.t(jyo2.ResourceType);
                break;
            }
            case 7: {
                this.u(jyo2.ResourceType);
                break;
            }
            case 8: {
                this.v(jyo2.ResourceType);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(hwk hwk2) {
        if (hwk2.RV <= 0) {
            return;
        }
        if (hwk2.Color == null) {
            return;
        }
        if (this.eg) {
            return;
        }
        switch (hwk2.RV) {
            case 1: {
                vk vk2 = new vk();
                vk2.tj = 2;
                vk2.TY = hwk2.Color;
                this.ee.c(vk2);
                break;
            }
            case 2: {
                vk vk3 = new vk();
                vk3.tj = 3;
                vk3.TY = hwk2.Color;
                this.ee.c(vk3);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(int n2, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n2 > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.isDescendant(n2, lft.kZT)) {
            return;
        }
        eec eec2 = (eec)this.eh.get((Object)sFPaperdollConstants$LayerTypes);
        if (eec2 != null) {
            this.b(eec2.ResourceType, sFPaperdollConstants$LayerTypes);
        }
        eec2 = new eec();
        eec2.GUID = this.MessageDelegator.DT();
        eec2.ResourceType = n2;
        eec2.fgl = this.r(n2);
        this.eh.put(sFPaperdollConstants$LayerTypes, eec2);
        dnq dnq2 = new dnq();
        dnq2.tj = 14602;
        dnq2.aGI = 1;
        dnq2.exb = eec2.aAX();
        this.ee.c(dnq2);
    }

    private void b(int n2, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n2 > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.isDescendant(n2, lft.kZT)) {
            return;
        }
        eec eec2 = (eec)this.eh.remove((Object)sFPaperdollConstants$LayerTypes);
        if (eec2 == null) {
            return;
        }
        dnq dnq2 = new dnq();
        dnq2.tj = 14602;
        dnq2.aGI = 4;
        dnq2.exb = eec2.aAX();
        this.ee.c(dnq2);
    }

    private void c(int n2, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n2 > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.isDescendant(n2, lft.laO)) {
            return;
        }
        kts kts2 = (kts)this.ei.get((Object)sFPaperdollConstants$LayerTypes);
        if (kts2 != null) {
            this.d(kts2.ResourceType, sFPaperdollConstants$LayerTypes);
        }
        kts2 = new kts();
        kts2.ResourceType = n2;
        kts2.br = sFPaperdollConstants$LayerTypes;
        this.ei.put(sFPaperdollConstants$LayerTypes, kts2);
        hlv hlv2 = new hlv();
        hlv2.tj = 14612;
        hlv2.aGI = 1;
        hlv2.ResourceType = kts2.ResourceType;
        this.ee.c(hlv2);
    }

    private void d(int n2, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n2 > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.isDescendant(n2, lft.laO)) {
            return;
        }
        kts kts2 = (kts)this.ei.remove((Object)sFPaperdollConstants$LayerTypes);
        if (kts2 == null) {
            return;
        }
        hlv hlv2 = new hlv();
        hlv2.tj = 14612;
        hlv2.aGI = 4;
        hlv2.ResourceType = kts2.ResourceType;
        this.ee.c(hlv2);
    }

    private void s(int n2) {
        assert (n2 > 0);
        if (!ResourceTree.isDescendant(n2, lft.kZw)) {
            return;
        }
        if (this.ej != null) {
            this.t(this.ej.ResourceType);
        }
        this.ej = new kfq();
        this.ej.GUID = this.MessageDelegator.DT();
        this.ej.ResourceType = n2;
        this.ej.cRu = true;
        vp vp2 = new vp();
        vp2.tj = 14622;
        vp2.aGI = 1;
        vp2.Ub = this.ej.bZs();
        this.ee.c(vp2);
    }

    private void t(int n2) {
        assert (n2 > 0);
        if (!ResourceTree.isDescendant(n2, lft.kZw)) {
            return;
        }
        if (this.ej == null) {
            return;
        }
        if (!this.ej.cRu) {
            this.u(this.ej.ResourceType);
        }
        vp vp2 = new vp();
        vp2.tj = 14622;
        vp2.aGI = 4;
        vp2.Ub = this.ej.bZs();
        this.ee.c(vp2);
        this.ej = null;
    }

    private void u(int n2) {
        if (!ResourceTree.isDescendant(n2, lft.kZw)) {
            return;
        }
        if (this.ej == null) {
            return;
        }
        if (this.ej.ResourceType != n2) {
            return;
        }
        if (this.ej.cRu) {
            return;
        }
        this.ej.cRu = true;
        vp vp2 = new vp();
        vp2.tj = 14622;
        vp2.aGI = 2056;
        vp2.Ub = this.ej.bZs();
        this.ee.c(vp2);
    }

    private void v(int n2) {
        if (!ResourceTree.isDescendant(n2, lft.kZw)) {
            return;
        }
        if (this.ej == null) {
            return;
        }
        if (this.ej.ResourceType != n2) {
            return;
        }
        if (!this.ej.cRu) {
            return;
        }
        this.ej.cRu = false;
        vp vp2 = new vp();
        vp2.tj = 14622;
        vp2.aGI = 4104;
        vp2.Ub = this.ej.bZs();
        this.ee.c(vp2);
    }

    private void bs() {
        assert (this.Initialized);
        String string = igs.CD(this.ef);
        String string2 = igs.CE(this.ef);
        if (string == null || string2 == null) {
            return;
        }
        this.el = this.MessageDelegator.DT();
        this.eo = this.MessageDelegator.DT();
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        adf2.di(64);
        adf2.aH(true);
        adf2.bt(string);
        adf2.c(this.el);
        adf2.setObjectType(0);
        adf2.i(this.getGUID());
        adf2.bD("");
        adf2.bC("");
        this.MessageDelegator.a(adf2);
        adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        adf2.di(64);
        adf2.aH(true);
        adf2.bt(string2);
        adf2.c(this.eo);
        adf2.setObjectType(0);
        adf2.i(this.getGUID());
        adf2.bD("");
        adf2.bC("");
        this.MessageDelegator.a(adf2);
    }

    private void a(exm exm2) {
        if (exm2.aj().equals(this.el)) {
            if (exm2.getResult() != 0) {
                return;
            }
            Map map2 = ezk.iG(this.ed.getFileName());
            if (map2 == null) {
                return;
            }
            dqc dqc2 = (dqc)map2.get("AttachPoint_Left Eye");
            if (dqc2 == null) {
                return;
            }
            this.ek = true;
            this.em = this.MessageDelegator.DT();
            hgf hgf2 = (hgf)this.MessageDelegator.ef(775);
            hgf2.ze(1);
            hgf2.i(this.GUID);
            hgf2.mP(true);
            hgf2.ey(false);
            hgf2.b(false);
            hgf2.G(this.em);
            hgf2.bh(this.ed.getGUID());
            hgf2.bi(this.el);
            hgf2.ac(false);
            hgf2.bd(dqc2.oo());
            hgf2.bU(dqc2.getRotation());
            hgf2.bT(dqc2.kD());
            hgf2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
            this.MessageDelegator.a(hgf2);
        } else if (exm2.aj().equals(this.eo)) {
            if (exm2.getResult() != 0) {
                return;
            }
            Map map3 = ezk.iG(this.ed.getFileName());
            if (map3 == null) {
                return;
            }
            dqc dqc3 = (dqc)map3.get("AttachPoint_Right Eye");
            if (dqc3 == null) {
                return;
            }
            this.en = true;
            this.ep = this.MessageDelegator.DT();
            hgf hgf3 = (hgf)this.MessageDelegator.ef(775);
            hgf3.ze(1);
            hgf3.i(this.GUID);
            hgf3.mP(true);
            hgf3.ey(false);
            hgf3.b(false);
            hgf3.G(this.ep);
            hgf3.bh(this.ed.getGUID());
            hgf3.bi(this.eo);
            hgf3.ac(false);
            hgf3.bd(dqc3.oo());
            hgf3.bU(dqc3.getRotation());
            hgf3.bT(dqc3.kD());
            hgf3.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
            this.MessageDelegator.a(hgf3);
        }
    }

    private void bt() {
        jad jad2;
        assert (this.Initialized);
        if (this.ek) {
            jad2 = (dyu)this.MessageDelegator.ef(1026);
            jad2.i(this.GUID);
            ((dyu)jad2).eE(dyu.aMk);
            ((dyu)jad2).bT = this.el;
            this.MessageDelegator.a(jad2);
        }
        if (this.en) {
            jad2 = (dyu)this.MessageDelegator.ef(1026);
            jad2.i(this.GUID);
            ((dyu)jad2).eE(dyu.aMk);
            ((dyu)jad2).bT = this.eo;
            this.MessageDelegator.a(jad2);
        }
        if (this.em != null) {
            jad2 = (hgf)this.MessageDelegator.ef(775);
            jad2.i(this.GUID);
            ((hgf)jad2).ze(2);
            ((age)jad2).G(this.em);
            jad2.mP(true);
            this.MessageDelegator.a(jad2);
        }
        if (this.ep != null) {
            jad2 = (hgf)this.MessageDelegator.ef(775);
            jad2.i(this.GUID);
            ((hgf)jad2).ze(2);
            ((age)jad2).G(this.ep);
            jad2.mP(true);
            this.MessageDelegator.a(jad2);
        }
        this.ek = false;
        this.el = null;
        this.em = null;
        this.en = false;
        this.eo = null;
        this.ep = null;
    }
}

