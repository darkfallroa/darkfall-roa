// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.component.animation.create;

import java.util.Map;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.component.animation.create.SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes;

public class SFAttachableWeaponsManagerForAnimationCreateDialog {
    private Map bxeq = ner.rzk();
    private nvt bwdk;
    private SFGUID AttachPointRelationGUID = null;
    private SFGUID bxdx = null;
    private afk qqd;

    public SFAttachableWeaponsManagerForAnimationCreateDialog(nvt nvt2) {
        this.bwdk = nvt2;
        oho oho2 = new oho(this);
        oho2.bxet = "waw_sword001.xml";
        oho2.AttachPointName = "AttachPoint_Weapon";
        oho2.lkt = this.bwdk.kbu();
        oho2.bxes = SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.SINGLE_HANDED;
        this.bxeq.put(oho2.bxes, oho2);
        this.aai(SFDarkfallConfig.bprh + "xml/waw/" + oho2.bxet, oho2.lkt);
        oho2 = new oho(this);
        oho2.bxet = "waw_greatclub_headcrusher_01.xml";
        oho2.AttachPointName = "AttachPoint_Weapon TwoHanded";
        oho2.lkt = this.bwdk.kbu();
        oho2.bxes = SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.TWO_HANDED;
        this.bxeq.put(oho2.bxes, oho2);
        this.aai(SFDarkfallConfig.bprh + "xml/waw/" + oho2.bxet, oho2.lkt);
        oho2 = new oho(this);
        oho2.bxet = "waw_dagger_001.xml";
        oho2.AttachPointName = "AttachPoint_Weapon";
        oho2.lkt = this.bwdk.kbu();
        oho2.bxes = SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.DUAL_WIELD;
        this.bxeq.put(oho2.bxes, oho2);
        this.aai(SFDarkfallConfig.bprh + "xml/waw/" + oho2.bxet, oho2.lkt);
        oho2 = new oho(this);
        oho2.bxet = "waw_staff_human_01.xml";
        oho2.AttachPointName = "AttachPoint_Weapon Halberd";
        oho2.lkt = this.bwdk.kbu();
        oho2.bxes = SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.POLEARM;
        this.bxeq.put(oho2.bxes, oho2);
        this.aai(SFDarkfallConfig.bprh + "xml/waw/" + oho2.bxet, oho2.lkt);
        try {
            Thread.sleep(200L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
    }

    private void aai(String string, SFGUID sFGUID) {
        hge hge2 = (hge)this.bwdk.aac(4097);
        hge2.bfa(net.boyu);
        hge2.aal(net.bowf);
        hge2.cvj(1);
        hge2.setFileName(string);
        hge2.ahm(sFGUID);
        this.bwdk.aaa(hge2);
    }

    public void tkm() {
    }

    private void tkn() {
        if (this.AttachPointRelationGUID != null) {
            this.AttachPointRelationGUID = null;
        }
        if (this.bxdx == null) {
            return;
        }
        if (this.AttachPointRelationGUID != null) {
            return;
        }
        this.AttachPointRelationGUID = this.bwdk.kbu();
        hfz hfz2 = (hfz)this.bwdk.aac(4112);
        if (this.qqd.amw() == 0) {
            hfz2.cvh(5);
        } else if (this.qqd.amw() == 1) {
            hfz2.cvh(64);
            hfz2.azm(true);
        } else assert (false);
        hfz2.bfa(this.bxdx);
        hfz2.aal(net.bowf);
        hfz2.bjo(this.bxdx);
        hfz2.bjn(this.bxdx);
        hfz2.setAttachPointName("");
        hfz2.aby(this.qqd.amx());
        hfz2.setRotation(this.qqd.getRotation());
        hfz2.aas(this.qqd.amy());
        hfz2.bjp(this.AttachPointRelationGUID);
        hfz2.acp(this.qqd.amw());
        this.bwdk.aaa(hfz2);
    }

    private void tko() {
        if (this.AttachPointRelationGUID == null || this.bxdx == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "detachItemButton_ActionPerformed() : Nothing attached! AttachPointRelationGUID = " + String.valueOf(this.AttachPointRelationGUID) + ", AttachableObjectGUID = " + String.valueOf(this.bxdx));
            return;
        }
        hfz hfz2 = (hfz)this.bwdk.aac(4112);
        hfz2.cvh(2);
        hfz2.bfa(this.bxdx);
        hfz2.aal(net.bowf);
        hfz2.bjo(this.bxdx);
        hfz2.bjn(this.bxdx);
        hfz2.setAttachPointName("");
        hfz2.aby(this.qqd.amx());
        hfz2.setRotation(new SFVector3());
        hfz2.aas(new SFVector3());
        hfz2.bjp(this.AttachPointRelationGUID);
        hfz2.acp(this.qqd.amw());
        this.bwdk.aaa(hfz2);
        this.AttachPointRelationGUID = null;
    }
}

