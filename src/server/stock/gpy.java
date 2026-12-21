// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.component.animation.create.SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes;

public class gpy {
    private Map hAd = kvs.cgz();
    private frh fx;
    private SFGUID AttachPointRelationGUID = null;
    private SFGUID dxG = null;
    private dqc amx;

    public gpy(frh frh2) {
        this.fx = frh2;
        zz zz2 = new zz(this, null);
        zz2.abv = "waw_sword001.xml";
        zz2.AttachPointName = "AttachPoint_Weapon";
        zz2.abu = this.fx.DT();
        zz2.abt = SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.SINGLE_HANDED;
        this.hAd.put(zz2.abt, zz2);
        this.c(hip.igT + "xml/waw/" + zz2.abv, zz2.abu);
        zz2 = new zz(this, null);
        zz2.abv = "waw_greatclub_headcrusher_01.xml";
        zz2.AttachPointName = "AttachPoint_Weapon TwoHanded";
        zz2.abu = this.fx.DT();
        zz2.abt = SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.TWO_HANDED;
        this.hAd.put(zz2.abt, zz2);
        this.c(hip.igT + "xml/waw/" + zz2.abv, zz2.abu);
        zz2 = new zz(this, null);
        zz2.abv = "waw_dagger_001.xml";
        zz2.AttachPointName = "AttachPoint_Weapon";
        zz2.abu = this.fx.DT();
        zz2.abt = SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.DUAL_WIELD;
        this.hAd.put(zz2.abt, zz2);
        this.c(hip.igT + "xml/waw/" + zz2.abv, zz2.abu);
        zz2 = new zz(this, null);
        zz2.abv = "waw_staff_human_01.xml";
        zz2.AttachPointName = "AttachPoint_Weapon Halberd";
        zz2.abu = this.fx.DT();
        zz2.abt = SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.POLEARM;
        this.hAd.put(zz2.abt, zz2);
        this.c(hip.igT + "xml/waw/" + zz2.abv, zz2.abu);
        try {
            Thread.sleep(200L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }

    private void c(String string, SFGUID sFGUID) {
        gky gky2 = (gky)this.fx.g(4097);
        gky2.hD(bvd.cVT);
        gky2.l(bvd.cUO);
        gky2.wu(1);
        gky2.setFileName(string);
        gky2.c(sFGUID);
        this.fx.a(gky2);
    }

    public void bhT() {
    }

    private void bhU() {
        if (this.AttachPointRelationGUID != null) {
            this.AttachPointRelationGUID = null;
        }
        if (this.dxG == null) {
            return;
        }
        if (this.AttachPointRelationGUID != null) {
            return;
        }
        this.AttachPointRelationGUID = this.fx.DT();
        vi vi2 = (vi)this.fx.g(4112);
        if (this.amx.ou() == 0) {
            vi2.ci(5);
        } else if (this.amx.ou() == 1) {
            vi2.ci(64);
            vi2.ad(true);
        } else assert (false);
        vi2.hD(this.dxG);
        vi2.l(bvd.cUO);
        vi2.aq(this.dxG);
        vi2.ap(this.dxG);
        vi2.setAttachPointName("");
        vi2.bd(this.amx.oo());
        vi2.setRotation(this.amx.getRotation());
        vi2.s(this.amx.kD());
        vi2.G(this.AttachPointRelationGUID);
        vi2.cj(this.amx.ou());
        this.fx.a(vi2);
    }

    private void bhV() {
        if (this.AttachPointRelationGUID == null || this.dxG == null) {
            dkh.c(4, this.getClass().getSimpleName(), "detachItemButton_ActionPerformed() : Nothing attached! AttachPointRelationGUID = " + this.AttachPointRelationGUID + ", AttachableObjectGUID = " + this.dxG);
            return;
        }
        vi vi2 = (vi)this.fx.g(4112);
        vi2.ci(2);
        vi2.hD(this.dxG);
        vi2.l(bvd.cUO);
        vi2.aq(this.dxG);
        vi2.ap(this.dxG);
        vi2.setAttachPointName("");
        vi2.bd(this.amx.oo());
        vi2.setRotation(new SFVector3());
        vi2.s(new SFVector3());
        vi2.G(this.AttachPointRelationGUID);
        vi2.cj(this.amx.ou());
        this.fx.a(vi2);
        this.AttachPointRelationGUID = null;
    }
}

