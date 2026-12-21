// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.io;

import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class SFIOManager
extends SFModuleBase {
    private ekn juf = new ekn();
    private lri bejy = null;
    private meb bejz = null;
    private meg beka = null;
    private mek bekb = null;
    private mea bekc = null;
    private boolean aih = true;
    private boolean bekd = false;

    public lri qly() {
        return this.bejy;
    }

    @Override
    public void abj() {
        this.biyf = new maw();
        this.biyf.aji(0, 1);
        this.biyf.setName(this.getClass().getName());
        this.biyf.dmj(1);
        this.biyf.ajj(1, 14);
        this.biyf.ajj(1, 7);
        this.biyf.ajj(1, 27);
        this.biyf.ajj(1, 30);
        this.biyf.ajj(1, 12);
    }

    @Override
    public void aaa(List list, int n) {
        this.biyg.addAll(list);
        this.biyf.cga(n);
        this.bejy = new lri();
        this.bejy.aaa(this);
        this.bejy.initialize();
    }

    @Override
    public void aae(SFGameTime sFGameTime) {
        if (this.aih) {
            if (SFDarkfallConfig.bpmh == 3) {
                this.qlz();
            }
            this.aih = false;
        }
        this.bejy.doTick(sFGameTime);
    }

    public void bfl(String string) {
        this.qlz();
        this.bejy.bfl(string);
    }

    public void qlz() {
        if (this.bekd) {
            return;
        }
        if (!SFDarkfallConfig.bpkq) {
            return;
        }
        if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.sam()) {
            pup.ueq();
            pup.uer();
            pve.ufd();
        }
        if (SFDarkfallConfig.bpmh == 15 || SFDarkfallConfig.bpmh == 12) {
            return;
        }
        try {
            Object object;
            ltw ltw2 = new ltw();
            ltw2.qou();
            if (!SFDarkfallConfig.bplj) {
                object = new cfq();
                this.aaq((SFObject)object);
            }
            object = new lvi();
            ((lvi)object).qoa();
            if (!SFDarkfallConfig.ccgl) {
                pup.uep();
            }
        }
        catch (acn acn2) {
            return;
        }
        this.bekd = true;
    }

    @Override
    public int aaa(ngg ngg2, ngg ngg3) {
        return this.bejy.aaa(ngg2, ngg3);
    }

    @Override
    public void aaa(mcz mcz2, int n) {
        if (mcz2.qtc() == 30 && !mcz2.qtf().equals(max.bizf)) {
            this.bejy.aaa(mcz2);
        }
        if (mcz2.qtc() == 30 && mcz2.qtf().equals(max.bizf)) {
            this.bejy.aab(mcz2);
        }
        if (mcz2.qtc() == 7 && mcz2.qtf().equals(max.bizf)) {
            this.bejz = (meb)mcz2;
        }
        if (mcz2.qtc() == 27 && mcz2.qtf().equals(max.bizf)) {
            this.bekb = (mek)mcz2;
        }
        if (mcz2.qtc() == 12 && mcz2.qtf().equals(max.bizf)) {
            this.beka = (meg)mcz2;
        }
        if (mcz2.qtc() == 14 && mcz2.qtf().equals(max.bizf)) {
            this.bekc = (mea)mcz2;
        }
        super.aaa(mcz2, n);
    }

    public void aaa(SFMessageBase sFMessageBase) {
        if (this.beka != null) {
            this.beka.abn(sFMessageBase);
        }
    }

    public void aaq(SFObject sFObject) {
        this.bejz.abn(sFObject);
    }

    public void aaf(dxg dxg2) {
        this.bekb.abn(dxg2);
    }

    public SFMessageBase aac(int n) {
        return this.juf.chs(n);
    }

    public void bfm(String string) {
        if (this.bekc != null) {
            gxh gxh2 = (gxh)this.aac(11020);
            gxh2.awm(this.biyf.getName());
            gxh2.awn(string);
            this.bekc.aaa(gxh2);
        }
    }

    public dep qma() {
        return this.bejy.qma();
    }

    public SFGUID azx(SFGUID sFGUID) {
        return ngb.sbn().dwy(sFGUID.getObjectSpaceGUID()).azx(sFGUID);
    }

    public void azw(SFGUID sFGUID) {
        ngb.sbn().dwy(sFGUID.getObjectSpaceGUID()).azw(sFGUID);
    }
}

