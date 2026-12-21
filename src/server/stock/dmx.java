// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dmx {
    private final lai dBB;
    private hxm eww;
    private cgs ewx = null;
    private SFGUID Mb = null;
    private SFVector3 Position = null;
    private static dux Xl = hsj.bvK();

    public dmx(lai lai2) {
        this.dBB = lai2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.ewx == null) {
            return;
        }
        boolean bl2 = false;
        buk buk2 = this.eww.ax();
        if (buk2 == null) {
            bl2 = true;
        } else if (buk2.WU()) {
            bl2 = true;
        } else if (!buk2.getGUID().equals(this.Mb)) {
            dkh.c(5, "SFSkillAutoSheatheManager", "doTick() ItemGUID=" + this.Mb);
            dkh.c(5, "SFSkillAutoSheatheManager", "doTick() AttachedWeapon: " + buk2);
            this.reset();
        }
        if (bl2) {
            SFVector3 sFVector3 = this.dBB.bWI().bu().Js();
            if (this.Position.distanceLength(sFVector3) <= 6.5f) {
                this.dBB.d(this.ewx);
            }
            this.reset();
        }
    }

    public void b(cgs cgs2) {
        buk buk2;
        if (cgs2 == null) {
            dkh.c(5, "SFSkillAutoSheatheManager", "sheatheAndStartSkill() Message is null.");
            return;
        }
        if (this.eww == null) {
            this.eww = (hxm)this.dBB.bWI().eR().rK();
        }
        if (this.ewx != null) {
            this.reset();
        }
        if ((buk2 = this.eww.ax()) == null || buk2.WU()) {
            this.dBB.d(cgs2);
            return;
        }
        this.ewx = cgs2;
        this.Mb = buk2.getGUID();
        this.Position = this.dBB.bWI().bu().getPosition();
        this.g(buk2);
    }

    private void reset() {
        this.ewx = null;
        this.Mb = null;
        this.Position = null;
    }

    private void g(buk buk2) {
        assert (buk2 != null);
        exv exv2 = this.dBB.bWI().getMessageDelegator();
        cgs cgs2 = (cgs)exv2.a(4617, this.dBB.bWI().getGUID(), this.dBB.bWI().getGUID());
        cgs2.SkillType = arc.aQG;
        this.dBB.d(cgs2);
    }
}

