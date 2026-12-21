// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cin
extends jfm {
    private fwj dFP = null;
    private Set dFQ = kvs.cgA();
    private Map dFR = kvs.cgz();
    private int dFS = 0;
    private iaa dFT = null;
    private Map lGn = kvs.cgz();
    private int lGo = 0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        switch (sFMessageBase.caC()) {
            case 13884: {
                this.a((abh)sFMessageBase);
                return true;
            }
            case 19460: {
                this.b((lnj)sFMessageBase);
                return true;
            }
            case 13890: {
                this.a((cys)sFMessageBase);
                return true;
            }
            case 13902: {
                this.a((ud)sFMessageBase);
                return true;
            }
            case 13892: {
                this.a((frg)sFMessageBase);
                return true;
            }
            case 13914: {
                this.a((dex)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19458: {
                this.a((hgk)sFMessageBase);
                break;
            }
            case 13892: {
                this.a((frg)sFMessageBase);
                break;
            }
            case 13903: {
                this.a((dak)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 13938: {
                this.a((mbj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(abh abh2) {
        ace ace2 = (ace)this.MessageDelegator.a(13885, this.dFP.getGUID(), abh2.cC());
        this.MessageDelegator.a(ace2, abh2);
        ace2.aeC = this.isEnabled();
        if (this.isEnabled()) {
            this.eB(abh2.my);
        }
        this.MessageDelegator.w(ace2);
    }

    private void a(dex dex2) {
        if (this.dFT == null) {
            this.dFT = new iaa(this);
        }
        this.dFT.a(dex2);
    }

    private void b(lnj lnj2) {
        if (this.dFP == null) {
            jzx jzx2 = (jzx)this.MessageDelegator.a(19461, this.getGUID(), lnj2.cC());
            this.MessageDelegator.a(lnj2, jzx2);
            this.MessageDelegator.w(jzx2);
        }
        assert (this.dFP != null);
        boolean bl2 = this.dFP.a(lnj2, this.isEnabled());
        if (bl2) {
            this.eB(lnj2.kT);
        }
    }

    private void eB(SFGUID sFGUID) {
        if (this.bPv() == null) {
            return;
        }
        if (this.bPv().aiv() == null) {
            return;
        }
        if (this.dFP == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        hlc hlc2 = (hlc)this.MessageDelegator.a(18722, this.bPv().getGUID(), this.bPv().aiv());
        hlc2.kT = sFGUID;
        hlc2.iot = this.dFP.br();
        this.MessageDelegator.w(hlc2);
    }

    private boolean aem() {
        if (this.dFP == null) {
            return false;
        }
        if (!hsj.bvJ().b(this.dFP.br(), lft.let, true)) {
            return false;
        }
        return this.isEnabled();
    }

    private void a(frg frg2) {
        this.eD(frg2.my);
    }

    private void a(ud ud2) {
        if (this.jxX.aiv() == null) {
            dak dak2 = (dak)this.MessageDelegator.a(13903, this.getGUID(), ud2.cC());
            this.MessageDelegator.a(ud2, dak2);
            dak2.cW = 3;
            this.MessageDelegator.w(dak2);
            return;
        }
        if (this.dFP == null || !this.dFP.canToggleGate()) {
            dak dak3 = (dak)this.MessageDelegator.a(13903, this.getGUID(), ud2.cC());
            this.MessageDelegator.a(ud2, dak3);
            dak3.cW = 3;
            this.MessageDelegator.w(dak3);
            return;
        }
        this.dFR.put(this.dFS, ud2);
        ud ud3 = (ud)this.MessageDelegator.a(13902, this.getGUID(), this.jxX.aiv());
        ud3.mD = ud2.mD;
        ud3.j(this.dFS);
        ++this.dFS;
        this.MessageDelegator.w(ud3);
    }

    private void a(dak dak2) {
        ud ud2 = (ud)this.dFR.remove(dak2.ac());
        if (ud2 == null) {
            return;
        }
        dak dak3 = (dak)this.MessageDelegator.a(13903, this.getGUID(), dak2.cC());
        this.MessageDelegator.a(ud2, dak3);
        dak3.cW = dak2.cW;
        if (this.dFP == null || !this.dFP.canToggleGate()) {
            dak3.cW = 3;
            this.MessageDelegator.w(dak3);
            return;
        }
        if (dak2.cW == 0) {
            this.dFP.rc();
        }
        this.MessageDelegator.w(dak3);
    }

    private void a(cys cys2) {
        this.lGn.put(this.lGo, cys2);
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.GUID, cys2.my);
        gmi2.bu = this.lGo++;
        this.MessageDelegator.w(gmi2);
    }

    private void a(aem aem2) {
        cys cys2 = (cys)this.lGn.get(aem2.ac());
        if (cys2 != null) {
            if (aem2.nu() != null && aem2.nu().equals(this.bPv().aiv())) {
                giw giw2 = (giw)this.MessageDelegator.a(13891, this.dFP.getGUID(), cys2.cC());
                this.MessageDelegator.a(cys2, giw2);
                giw2.aeC = this.aem();
                if (giw2.aeC) {
                    this.eC(cys2.my);
                } else {
                    giw2.lGU = false;
                }
                this.MessageDelegator.w(giw2);
                this.lGn.remove(aem2.ac());
            } else {
                mbn mbn2 = (mbn)this.MessageDelegator.a(13937, this.getGUID(), this.bPv().aiv());
                mbn2.j(aem2.ac());
                mbn2.eKK = aem2.nu();
                mbn2.kT = aem2.cC();
                mbn2.kb = this.bPv().getGUID();
                this.MessageDelegator.w(mbn2);
            }
        } else {
            dkh.c(5, "SFBuildingStructure", "handleCharacterNamedPropertiesResponseMessage() : No request found for received message tag! MessageTag: " + aem2.ac());
            assert (false);
        }
    }

    private void a(mbj mbj2) {
        cys cys2 = (cys)this.lGn.remove(mbj2.ac());
        if (cys2 != null) {
            giw giw2 = (giw)this.MessageDelegator.a(13891, this.dFP.getGUID(), cys2.cC());
            this.MessageDelegator.a(cys2, giw2);
            giw2.aeC = false;
            giw2.lGU = true;
            if (mbj2.aeC && this.bPv().aiv() != null && this.bPv().aiv().equals(mbj2.cC())) {
                giw2.aeC = this.aem();
                if (giw2.aeC) {
                    this.eC(cys2.my);
                } else {
                    giw2.lGU = false;
                }
            }
            this.MessageDelegator.w(giw2);
        } else {
            dkh.c(5, "SFBuildingStructure", "handleClanRelationToClanResponseMessage() : No request found for received message tag! MessageTag: " + mbj2.ac());
            assert (false);
        }
    }

    private void eC(SFGUID sFGUID) {
        if (this.dFQ.contains(sFGUID)) {
            return;
        }
        this.dFQ.add(sFGUID);
    }

    private void eD(SFGUID sFGUID) {
        if (!this.dFQ.remove(sFGUID)) {
            // empty if block
        }
    }

    private void aen() {
        if (this.dFP == null) {
            return;
        }
        assert (this.dFP != null);
        for (SFGUID sFGUID : this.dFQ) {
            frg frg2 = (frg)this.MessageDelegator.a(13892, this.dFP.getGUID(), sFGUID);
            frg2.my = sFGUID;
            this.MessageDelegator.w(frg2);
        }
        this.dFQ.clear();
    }

    @Override
    public void lF() {
        super.lF();
    }

    @Override
    public void lG() {
        if (this.dFP != null) {
            this.aen();
            this.dFP = null;
        }
        super.lG();
    }

    @Override
    protected void disable() {
        this.aen();
        super.disable();
    }

    @Override
    protected void a(hgk hgk2) {
        if (hgk2.ac() < jya) {
            super.a(hgk2);
            return;
        }
        if (hgk2.bpJ() == null) {
            this.jxV = true;
            return;
        }
        this.jxV = true;
        if (hgk2.ac() == jyb) {
            this.b(hgk2);
            return;
        }
        if (hgk2.ac() == jya) {
            this.a(this.dFP);
            this.dFP = null;
            this.acg = null;
        }
        this.dFP = hgk2.bpJ();
        this.acg = this.dFP;
        this.dFP.c(this);
        this.dFP.c(this);
        if (hgk2.ac() == jyd) {
            this.bPs();
            this.dFP.jo();
            this.bPt();
        } else {
            this.bBS();
            this.dFP.jo();
        }
        if (hgk2.ac() != jyd) {
            this.a(this.acg, 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        }
    }

    private void b(hgk hgk2) {
        super.s(hgk2.bpJ());
        this.dFP = hgk2.bpJ();
        this.dFP.c(this);
        this.dFP.c(this);
        this.dFP.jo();
    }

    @Override
    protected void n(int n2, int n3) {
        hyl hyl2 = (hyl)this.MessageDelegator.a(19457, this.getGUID(), bvd.cWB);
        hyl2.S(n2);
        hyl2.j(n3);
        hyl2.ep(true);
        hyl2.setPosition(this.jxW.getPosition());
        hyl2.setRotation(this.jxW.getRotation());
        hyl2.eu(this.getGUID());
        this.MessageDelegator.w(hyl2);
    }

    @Override
    protected void a(gcu gcu2) {
        assert (gcu2 instanceof fwj);
        fwj fwj2 = (fwj)gcu2;
        cjx cjx2 = (cjx)this.MessageDelegator.a(19459, this.getGUID(), bvd.cWB);
        cjx2.aw(fwj2.getGUID());
        cjx2.ex(true);
        this.MessageDelegator.w(cjx2);
        this.MessageDelegator.bv(fwj2.getGUID());
        super.a(gcu2);
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
        super.a(gcu2, efr2);
    }

    @Override
    public ld jE() {
        return this.dFP.jE();
    }
}

