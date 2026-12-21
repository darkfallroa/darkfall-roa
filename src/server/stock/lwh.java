// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lwh
extends jui {
    private tj lzL = null;
    private lug aCz = null;
    private aoy aCw = null;
    private cuf gWa = null;
    private cjd eiv = new cjd(true);

    public lwh() {
        super(true);
        this.ObjectType = 103;
        this.aCw = new aoy(this);
    }

    @Override
    public final gsz iC() {
        return this.aCw;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.aCw.doTick(sFGameTime);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.lzL != null) {
            this.lzL.nr();
            this.lzL = null;
        }
        if (this.eiv != null) {
            this.eiv.cleanUp();
            this.eiv = null;
        }
    }

    public lug aXa() {
        return this.aCz;
    }

    public void c(lug lug2) {
        this.aCz = lug2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gWa == null || !this.gWa.a(sFMessageBase, this)) {
            switch (sFMessageBase.caC()) {
                default: 
            }
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    public void a(efr efr2) {
        if (this.aCz != null && !this.aCz.b(this, efr2)) {
            return;
        }
        if (efr2.getType() == 352) {
            fsm fsm2 = (fsm)this.aCw.bjm();
            if (fsm2 != null) {
                this.aCw.a(5, fsm2);
            }
            if (this.aCz != null) {
                this.aCz.b(this);
            }
        }
        super.a(efr2);
    }

    @Override
    public void a(efr efr2, float f2) {
        super.a(efr2, f2);
        if (this.aCz != null) {
            this.aCz.a(this, efr2);
        }
    }

    @Override
    protected void q() {
        super.q();
        assert (this.ayf != null);
        bdf bdf2 = this.bu();
        Map map2 = ezk.iG(bdf2.getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint_GuardTower Fire 01");
        if (dqc2 == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector3 = new SFVector3(dqc2.kD());
        assert (this.Initialized);
        assert (this.MessageDelegator != null);
        this.lzL = lgg.a(sFVector3, this.ayf, this.MessageDelegator, this);
        if (this.ayf.aEr().equals((Object)SFAIGuardTowerInfo$SFGuardTowerTypes.CITY)) {
            this.enable();
        }
        if (this.vO != null) {
            this.eiv.setMessageDelegator(this.MessageDelegator);
            this.eiv.b(this.bu());
            this.eiv.d("AttachPoint_Structure Kill 01", 20, this.vO.hs());
        }
    }

    public void enable() {
        if (this.lzL != null) {
            this.lzL.nt();
        }
    }

    public void disable() {
        if (this.lzL != null) {
            this.lzL.ns();
        }
    }

    public void jo() {
        this.q();
    }

    public void kI(SFGUID sFGUID) {
        if (this.lzL != null) {
            this.lzL.ad(sFGUID);
        }
    }

    public void kJ(SFGUID sFGUID) {
        if (this.lzL != null) {
            this.lzL.ah(sFGUID);
        }
    }

    public void bPz() {
        if (this.lzL != null) {
            this.lzL.nq();
        }
    }

    public void z(Set set) {
        if (this.lzL != null) {
            this.lzL.e(set);
        }
    }

    public void kK(SFGUID sFGUID) {
        if (this.lzL != null) {
            this.lzL.ac(sFGUID);
        }
    }

    public void kL(SFGUID sFGUID) {
        if (this.lzL != null) {
            this.lzL.ag(sFGUID);
        }
    }

    public void kM(SFGUID sFGUID) {
        if (this.lzL != null) {
            this.lzL.ab(sFGUID);
        }
    }

    public void kN(SFGUID sFGUID) {
        if (this.lzL != null) {
            this.lzL.af(sFGUID);
        }
    }

    public void bPA() {
        if (this.lzL != null) {
            this.lzL.no();
            this.lzL.np();
        }
    }

    public void s(Set set) {
        if (this.lzL != null) {
            this.lzL.d(set);
        }
    }

    public void t(Set set) {
        if (this.lzL != null) {
            this.lzL.c(set);
        }
    }

    public void hh(SFGUID sFGUID) {
        if (this.lzL != null) {
            this.lzL.ai(sFGUID);
        }
    }

    public void a(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        if (this.lzL != null) {
            this.lzL.b(sFGuardTowerKOSPolicy);
        }
    }

    public cuf aXc() {
        return this.gWa;
    }

    public void c(cuf cuf2) {
        this.gWa = cuf2;
    }
}

