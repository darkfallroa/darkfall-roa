// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

public class aep {
    private final kki fq;
    private final amh anr;
    private List ans = kvs.cgy();
    private SFGUID ada;
    private final aps ant = new jzc(this);

    public aep(amh amh2, kki kki2) {
        this.anr = amh2;
        this.fq = kki2;
        this.fq.dIH.a(true, gfl.class, this.ant);
    }

    public void dispose() {
        if (!this.ans.isEmpty()) {
            this.dx(-1);
        }
        this.fq.dIH.a(false, gfl.class, this.ant);
    }

    private void a(gfl gfl2) {
        if (this.anr.cM() == null || this.anr.cM().bAq.aGQ() || !this.ans.isEmpty()) {
            ni ni2 = (ni)this.fq.kyT.bR(2578);
            ni2.l(gfl2.alC());
            ni2.hD(gfl2.cC());
            ni2.Ha = null;
            this.fq.kyU.l(ni2);
            return;
        }
        for (int i2 = 0; i2 < gfl2.fGE.length; ++i2) {
            hje hje2 = new hje(gfl2, i2);
            this.ans.add(hje2);
        }
        this.ada = gfl2.cC();
        this.anr.cM().bAq.aGS();
    }

    public int uF() {
        return this.ans.size();
    }

    public hje dw(int n2) {
        return (hje)this.ans.get(n2);
    }

    public void dx(int n2) {
        if (this.ada == null) {
            dkh.c(5, "SFManagerForTeleportationChamber", "citySelected(): No current request");
            return;
        }
        ni ni2 = (ni)this.fq.kyT.bR(2578);
        ni2.l(bvd.cXH);
        ni2.hD(this.ada);
        ni2.Ha = n2 < 0 || n2 >= this.uF() ? null : this.dw((int)n2).kb;
        this.fq.kyU.l(ni2);
        this.ans.clear();
        this.ada = null;
    }

    static /* synthetic */ void a(aep aep2, gfl gfl2) {
        aep2.a(gfl2);
    }
}

