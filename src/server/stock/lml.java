// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class lml
extends jfm {
    private lwh lnD = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        return false;
    }

    @Override
    public ld jE() {
        if (this.lnD == null) {
            return null;
        }
        return this.lnD.jE();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19202: {
                this.a((bxa)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void lF() {
        super.lF();
    }

    @Override
    public void lG() {
        this.lnD = null;
        super.lG();
    }

    private void a(bxa bxa2) {
        if (bxa2.ac() < jya) {
            assert (false);
            return;
        }
        this.jxV = true;
        if (bxa2.Yr() == null) {
            dkh.c(5, "SFGuardTowerStructure", "handleGuardTowerCreateResponse() GuardTower IS NULL!");
            return;
        }
        if (bxa2.ac() == jyb) {
            dkh.c(0, "SFBuildingStructure", "handleBuildingCreateResponse() ChaningStructureDamage");
            this.b(bxa2);
            return;
        }
        if (bxa2.ac() == jya) {
            this.a(this.lnD);
            this.lnD = null;
            this.acg = null;
        }
        this.lnD = bxa2.Yr();
        this.acg = this.lnD;
        this.lnD.c(this);
        this.lnD.c(this);
        if (bxa2.ac() == jyd) {
            this.bPs();
            this.lnD.jo();
            this.bPt();
        } else {
            this.bBS();
            this.lnD.jo();
        }
        if (bxa2.ac() != jyd) {
            this.a(this.acg, 15.0f, SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        }
    }

    @Override
    protected void disable() {
        super.disable();
        if (this.lnD != null) {
            this.lnD.disable();
        }
    }

    @Override
    protected void enable() {
        super.enable();
        if (this.lnD != null) {
            this.lnD.enable();
            this.lnD.bPA();
            this.lnD.bPz();
            this.lnD.a(this.jxX.ec());
            this.lnD.hh(this.jxX.aiv());
            this.lnD.s(this.jxX.bZc());
            this.lnD.t(this.jxX.bZd());
            this.lnD.z(this.jxX.bZe());
        }
    }

    private void b(bxa bxa2) {
        super.s(bxa2.Yr());
        this.lnD = bxa2.Yr();
        this.lnD.c(this);
    }

    @Override
    protected void n(int n2, int n3) {
        glq glq2 = (glq)this.MessageDelegator.a(19201, this.getGUID(), bvd.cWD);
        glq2.S(n2);
        glq2.ep(true);
        glq2.setPosition(this.jxW.getPosition());
        glq2.setRotation(this.jxW.getRotation());
        glq2.eu(this.getGUID());
        glq2.j(n3);
        this.MessageDelegator.w(glq2);
    }

    @Override
    protected void a(gcu gcu2) {
        assert (gcu2 instanceof lwh);
        lwh lwh2 = (lwh)gcu2;
        joc joc2 = (joc)this.MessageDelegator.a(19203, this.getGUID(), bvd.cWD);
        joc2.nk(true);
        joc2.dS(lwh2.getGUID());
        this.MessageDelegator.w(joc2);
        this.MessageDelegator.bv(gcu2.getGUID());
        super.a(gcu2);
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
        dkh.c(0, "SFBuildingStructure", "handleFloatAttributeChanged() Attrib changed!");
        super.a(gcu2, efr2);
    }

    @Override
    public void kI(SFGUID sFGUID) {
        if (this.lnD != null) {
            this.lnD.kI(sFGUID);
        }
    }

    @Override
    public void kJ(SFGUID sFGUID) {
        if (this.lnD != null) {
            this.lnD.kJ(sFGUID);
        }
    }

    @Override
    public void r(Set set) {
        if (this.lnD != null) {
            this.lnD.z(set);
        }
    }

    @Override
    public void bPz() {
        if (this.lnD != null) {
            this.lnD.bPz();
        }
    }

    @Override
    public void kK(SFGUID sFGUID) {
        if (this.lnD != null) {
            this.lnD.kK(sFGUID);
        }
    }

    @Override
    public void kL(SFGUID sFGUID) {
        if (this.lnD != null) {
            this.lnD.kL(sFGUID);
        }
    }

    @Override
    public void kM(SFGUID sFGUID) {
        if (this.lnD != null) {
            this.lnD.kM(sFGUID);
        }
    }

    @Override
    public void kN(SFGUID sFGUID) {
        if (this.lnD != null) {
            this.lnD.kN(sFGUID);
        }
    }

    @Override
    public void bPA() {
        if (this.lnD != null) {
            this.lnD.bPA();
        }
    }

    @Override
    public void s(Set set) {
        if (this.lnD != null) {
            this.lnD.s(set);
        }
    }

    @Override
    public void t(Set set) {
        if (this.lnD != null) {
            this.lnD.t(set);
        }
    }

    @Override
    public void hh(SFGUID sFGUID) {
        if (this.lnD != null) {
            this.lnD.hh(sFGUID);
        }
    }

    public void a(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        if (this.lnD != null) {
            this.lnD.a(sFGuardTowerKOSPolicy);
        }
    }
}

