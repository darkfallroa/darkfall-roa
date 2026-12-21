// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

class imf
implements ndk {
    static final /* synthetic */ boolean aqxt;
    final /* synthetic */ ilx aqxu;

    imf(ilx ilx2) {
        this.aqxu = ilx2;
    }

    @Override
    public final void observeEvent() {
        if (!aqxt && !this.aqxu.Initialized) {
            throw new AssertionError();
        }
        int n = this.aqxu.yds();
        if (!this.aqxu.ncv().aofz.bca(Integer.toString(n))) {
            this.aqxu.bay("You do not have enough gold. Gold required: " + n);
            return;
        }
        hsf hsf2 = this.aqxu.ncu();
        if (hsf2 == null) {
            return;
        }
        Map map2 = this.aqxu.ncv().aofz.oet();
        if (map2 == null) {
            this.aqxu.ncv().aofz.ocq();
            this.aqxu.bay("Purchase failed. Try again.");
            return;
        }
        if (this.aqxu.aqwi == null || this.aqxu.aqwi.aqyb == null) {
            return;
        }
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = this.aqxu.aqwi.aqyb;
        fun fun2 = (fun)this.aqxu.nbj().bcby.chs(11781);
        fun2.bfa(this.aqxu.aqwo);
        fun2.aal(net.bpct);
        fun2.yzq = 4;
        fun2.SkillType = hsf2.aobs.Type;
        fun2.afvc = sFSkillExtension$ExtensionType.ordinal();
        fun2.nvw = this.aqxu.ncv().aofz.aumq.aoly.aobr;
        fun2.dqd = this.aqxu.ncv().aofz.aumn;
        this.aqxu.ncv().aofz.abz(fun2);
    }

    static {
        aqxt = !ilx.class.desiredAssertionStatus();
    }
}

