// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ezv {
    private final amh anr;
    private boolean fTg = false;
    private final hcz ox = new aso(this);

    public ezv(amh amh2) {
        this.anr = amh2;
        this.anr.aHN.kNU.aDr().a(true, this.ox);
    }

    public void c(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3) {
        if (this.anr.cM().bAr.aGQ()) {
            if (this.anr.cM().bAr.bXd().equals(sFGUID)) {
                this.anr.cM().bAr.hA(false);
                return;
            }
            this.anr.cM().bAr.hA(false);
        }
        this.anr.cM().bAr.k(sFGUID, sFVector3);
        this.anr.cM().bAr.hA(true);
    }

    public void dispose() {
        this.anr.aHN.kNU.aDr().a(false, this.ox);
    }

    private void aLo() {
        if (this.fTg) {
            return;
        }
        if (!this.anr.cM().bAr.aGQ()) {
            return;
        }
        this.fTg = true;
        this.anr.JP.a(new asn(this));
    }

    private void aLp() {
        this.fTg = false;
        if (!this.anr.cM().bAr.aGQ()) {
            return;
        }
        SFGUID sFGUID = this.anr.cM().bAr.bXd();
        Collection collection = this.anr.aHN.kNU.arS();
        for (lqj lqj2 : collection) {
            if (!lqj2.abu.equals(sFGUID)) continue;
            return;
        }
        this.anr.cM().bAr.hA(false);
    }

    static /* synthetic */ void a(ezv ezv2) {
        ezv2.aLo();
    }

    static /* synthetic */ void b(ezv ezv2) {
        ezv2.aLp();
    }
}

