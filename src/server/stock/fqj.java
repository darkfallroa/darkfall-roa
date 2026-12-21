// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class fqj {
    private final lai dBB;
    private SFGameTime CurrentTime = new SFGameTime();
    private azs gmS = null;
    private dux Xl = hsj.bvK();

    public fqj(lai lai2, SFGameTime sFGameTime) {
        this.dBB = lai2;
        this.CurrentTime = sFGameTime;
    }

    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        if (this.gmS == null) {
            return;
        }
        this.gmS.xc();
        if (this.gmS.Hd()) {
            this.a(this.gmS);
            this.gmS = null;
        }
    }

    public boolean aSU() {
        return this.gmS != null;
    }

    public void a(enh enh2, int n2, float f2) {
        if (enh2 == null) {
            return;
        }
        if (n2 <= 0) {
            return;
        }
        if ((double)f2 <= 0.0) {
            return;
        }
        if (this.gmS != null) {
            // empty if block
        }
        this.gmS = new azs(this, n2, enh2, f2);
    }

    public void uf(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.gmS == null) {
            return;
        }
        if (this.gmS.SkillType != n2) {
            return;
        }
        this.a(this.gmS);
        this.gmS = null;
    }

    private void a(azs azs2) {
        assert (azs2 != null);
        jwr[] jwrArray = azs2.brF.ftl;
        int n2 = jwrArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            dzq dzq2;
            if (!(jwrArray[i2] instanceof dzq) || (dzq2 = (dzq)jwrArray[i2]).ayd() == null) continue;
            this.fi(dzq2.ayd());
            dzq2.fL(null);
        }
    }

    private void a(int n2, dzq dzq2) {
        assert (n2 > 0);
        assert (dzq2 != null);
        assert (dzq2.ayc() != null);
        SFGUID sFGUID = this.dBB.bWK().a(n2, dzq2.ayc());
        if (sFGUID == null) {
            return;
        }
        dzq2.fL(sFGUID);
    }

    private void fi(SFGUID sFGUID) {
        assert (sFGUID != null);
        this.dBB.bWK().ir(sFGUID);
    }

    private void b(cyu cyu2, float f2) {
        assert (cyu2 != null);
        assert (cyu2.alX() != null);
        if (this.dBB.bWI() == null) {
            return;
        }
        if (cyu2.alX() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS) {
            this.dBB.a(cyu2, f2);
            return;
        }
        SFGUID sFGUID = this.dBB.c(cyu2.alX());
        if (sFGUID == null) {
            return;
        }
        jgp jgp2 = (jgp)this.dBB.bWI().getMessageDelegator().a(7425, this.dBB.bWI().getGUID(), sFGUID);
        jgp2.jzv = cyu2.oG();
        jgp2.abQ = f2;
        this.dBB.bWI().getMessageDelegator().w(jgp2);
    }

    static /* synthetic */ SFGameTime a(fqj fqj2) {
        return fqj2.CurrentTime;
    }

    static /* synthetic */ void a(fqj fqj2, cyu cyu2, float f2) {
        fqj2.b(cyu2, f2);
    }

    static /* synthetic */ void a(fqj fqj2, int n2, dzq dzq2) {
        fqj2.a(n2, dzq2);
    }

    static /* synthetic */ lai b(fqj fqj2) {
        return fqj2.dBB;
    }
}

