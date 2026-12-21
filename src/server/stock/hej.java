// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class hej
extends ahv {
    protected hej(SFVector3 sFVector3, elt elt2, gcu gcu2) {
        super(sFVector3, elt2, gcu2);
    }

    @Override
    public boolean b(Set set) {
        return false;
    }

    @Override
    public boolean c(Set set) {
        return false;
    }

    @Override
    public boolean d(Set set) {
        return false;
    }

    @Override
    public boolean aa(SFGUID sFGUID) {
        return false;
    }

    @Override
    public boolean ab(SFGUID sFGUID) {
        return false;
    }

    @Override
    public boolean ac(SFGUID sFGUID) {
        return false;
    }

    @Override
    public void nn() {
    }

    @Override
    public void no() {
    }

    @Override
    public void np() {
    }

    @Override
    public SFGUID nu() {
        return null;
    }

    @Override
    public boolean ae(SFGUID sFGUID) {
        return false;
    }

    @Override
    public boolean af(SFGUID sFGUID) {
        return false;
    }

    @Override
    public boolean ag(SFGUID sFGUID) {
        return false;
    }

    @Override
    public void ai(SFGUID sFGUID) {
    }

    @Override
    public void b(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
    }

    @Override
    public void b(hin hin2) {
        if (hin2 instanceof lve) {
            lve lve2 = (lve)hin2;
            if (lve2.cri()) {
                this.ayg.remove(lve2.mO());
            } else {
                this.ayg.add(lve2.mO());
            }
            return;
        }
        if (hin2 instanceof rx) {
            rx rx2 = (rx)hin2;
            SFGUID sFGUID = rx2.mO();
            kgj kgj2 = (kgj)this.ayi.get(sFGUID);
            if (rx2.mP() && !rx2.mQ() || rx2.isGM()) {
                if (this.ayg.contains(sFGUID)) {
                    this.ayg.remove(sFGUID);
                    if (kgj2 != null) {
                        kgj2.cau();
                    }
                }
                return;
            }
            if (!this.ayg.contains(sFGUID)) {
                this.ayg.add(sFGUID);
                if (kgj2 != null) {
                    kgj2.cat();
                }
            }
        }
    }

    @Override
    protected void wl() {
        this.ayl = this.ayg;
    }
}

