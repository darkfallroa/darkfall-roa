// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

class bvw
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bzp dah;

    bvw(bzp bzp2) {
        this.dah = bzp2;
    }

    @Override
    public final void w() {
        if (!s && !bzp.a(this.dah)) {
            throw new AssertionError();
        }
        int n2 = 1000;
        int n3 = (int)this.dah.cN().aHN.kNU.cfE();
        if (n2 > n3) {
            bzp.a(this.dah, "You do not have enough gold. Gold required: " + n2);
            return;
        }
        gft gft2 = bzp.b(this.dah);
        if (gft2 == null) {
            return;
        }
        Map map2 = this.dah.cN().aHN.chU();
        if (map2 == null) {
            this.dah.cN().aHN.chK();
            bzp.a(this.dah, "Purchase failed. Try again.");
            return;
        }
        if (bzp.f(this.dah) == null || bzp.f((bzp)this.dah).dAE == null) {
            return;
        }
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = bzp.f((bzp)this.dah).dAE;
        ggz ggz2 = (ggz)bzp.g((bzp)this.dah).aFr.bV(11781);
        ggz2.hD(bzp.h(this.dah));
        ggz2.l(bvd.cXH);
        ggz2.hnB = 4;
        ggz2.SkillType = gft2.hWb.Type;
        ggz2.hnG = sFSkillExtension$ExtensionType.ordinal();
        ggz2.gce = this.dah.cN().aHN.kNU.KN.abu;
        ggz2.Uk = this.dah.cN().aHN.gQ;
        this.dah.cN().aHN.a(ggz2);
    }

    static {
        s = !bzp.class.desiredAssertionStatus();
    }
}

