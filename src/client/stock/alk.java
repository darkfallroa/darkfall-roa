// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class alk
extends cgf {
    private exl eso = null;
    private exr esp = null;
    private exm esq = null;
    private aiq aop = null;
    private static final int esr = 1942;
    private static final int cche = 30811;
    private boolean cchf = false;
    private long cchg = 0L;
    private static final long cchh = 15000L;

    public alk(aiq aiq2) {
        this.aop = aiq2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18702: {
                this.aaa((ewl)sFMessageBase);
                break;
            }
            case 18703: {
                SFGUID sFGUID = net.aal(net.bpct, this.aop.axt(), this.aop.getGUID().getObjectSpaceGUID());
                sFMessageBase.bfa(sFGUID);
                sFMessageBase.aal(this.aop.getGUID());
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 18759: {
                SFGUID sFGUID = net.aal(net.bpct, this.aop.axt(), this.aop.getGUID().getObjectSpaceGUID());
                sFMessageBase.bfa(sFGUID);
                sFMessageBase.aal(this.aop.getGUID());
                this.MessageDelegator.abd(sFMessageBase);
                break;
            }
            case 18714: {
                this.aaa((exl)sFMessageBase);
                break;
            }
            case 18750: {
                this.aaa((exr)sFMessageBase);
                break;
            }
            case 18695: {
                this.aaa((exq)sFMessageBase);
                break;
            }
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            case 18717: {
                this.aaa((evq)sFMessageBase);
                break;
            }
            case 18728: {
                this.aaa((ewo)sFMessageBase);
                break;
            }
            case 18747: {
                this.aaa((exm)sFMessageBase);
                break;
            }
            case 18749: {
                this.aaa((exo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ewl ewl2) {
        if (this.aop.auz() == null) {
            return;
        }
        ewl2.hnr = this.aop.auz();
        ewl2.bfa(net.bpgo);
        ewl2.aal(this.aop.getGUID());
        this.aop.getMessageDelegator().abc(ewl2);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void aaa(evq evq2) {
        if (this.aop.azx() == null) {
            return;
        }
        if (this.aop.azx() != SFPlayerAccessLevelType.ADMIN) {
            return;
        }
        switch (evq2.agfm) {
            case 1: {
                SFCityServer.ahz(evq2.agfn);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                bov.adh(evq2.agfo);
                break;
            }
            case 4: {
                bov.adi(evq2.agfp);
                break;
            }
            case 5: {
                bov.adh(evq2.agfq);
                bov.adi(evq2.agfq);
                break;
            }
            case 6: {
                bov.lwo = evq2.agfr;
                break;
            }
        }
    }

    private void aaa(exr exr2) {
        if (this.esp != null) {
            nhv.acy("SFPlayerCityManager", "handleCityStructureModifyServerRequestMessage() Already have a managementmessage from this one. Skipping");
            return;
        }
        if (!this.adu("handleCityStructureModifyServerRequestMessage")) {
            return;
        }
        if (!this.adv("handleCityStructureModifyServerRequestMessage")) {
            return;
        }
        if (!this.aaa(exr2, "handleCityStructureModifyServerRequestMessage")) {
            return;
        }
        int n = this.aop.axi().hag().fgb().fmk().bck(exr2.getResourceType());
        this.esp = exr2;
        exp exp2 = (exp)this.MessageDelegator.aap(18690, this.getGUID(), exr2.bod());
        exp2.cjr(this.aop.avb());
        exp2.ahp(this.aop.auz());
        exp2.bgp(this.aop.getGUID());
        exp2.cko(n);
        exp2.aai(exr2.getResourceType());
        exp2.ajz(exr2.dyq());
        exp2.avf(true);
        exp2.blt(1942);
        exp2.ckl(exr2.ktt());
        exp2.ckm(exr2.ktu());
        exp2.chy(exr2.kkn());
        this.MessageDelegator.abd(exp2);
    }

    private boolean adu(String string) {
        if (!this.aop.awu()) {
            return false;
        }
        if (this.aop.axi() == null) {
            return false;
        }
        return this.aop.axi().gwi();
    }

    private boolean adv(String string) {
        if (this.aop.axi().hag() == null) {
            return false;
        }
        return this.aop.axi().hag().fgb() != null;
    }

    private boolean aaa(exr exr2, String string) {
        if (exr2.bod() == null) {
            return false;
        }
        return exr2.getResourceType() != -1;
    }

    private void aaa(exl exl2) {
        if (this.eso != null) {
            return;
        }
        if (!this.aop.awu()) {
            return;
        }
        if (this.aop.axi() == null) {
            return;
        }
        if (!this.aop.axi().gwi()) {
            return;
        }
        if (exl2.bod() == null) {
            return;
        }
        if (this.aop.axi().hag() == null) {
            return;
        }
        if (this.aop.axi().hag().fgb() == null) {
            return;
        }
        float f = this.aop.axi().hag().fgb().fmk().bck(SFResourceConstants.vbc);
        this.eso = exl2;
        exp exp2 = (exp)this.MessageDelegator.aap(18690, this.getGUID(), exl2.bod());
        exp2.cjr(this.aop.avb());
        exp2.ahp(this.aop.auz());
        exp2.bgp(this.aop.getGUID());
        exp2.cko((int)f);
        exp2.avf(true);
        exp2.blt(1942);
        exp2.ckl(exl2.ktt());
        exp2.ckm(exl2.ktu());
        exp2.chy(exl2.kkn());
        this.MessageDelegator.abd(exp2);
    }

    private void aaa(exq exq2) {
        SFGUID sFGUID = null;
        if (this.eso != null) {
            sFGUID = this.eso.aej();
        }
        if (this.esp != null) {
            sFGUID = this.esp.aej();
        }
        if (sFGUID == null) {
            return;
        }
        exq2.bfa(sFGUID);
        this.MessageDelegator.abd(exq2);
        this.eso = null;
        this.esp = null;
    }

    private void aaa(exk exk2) {
        if (this.esq == null) {
            return;
        }
        exk2.bfa(this.esq.aej());
        this.MessageDelegator.abd(exk2);
        this.esq = null;
    }

    private void aaa(exo exo2) {
        if (exo2.hqo() == 30811) {
            this.cchf = false;
            this.aop.lya();
            return;
        }
        if (this.esq == null) {
            return;
        }
        exo2.bfa(this.esq.aej());
        this.MessageDelegator.abd(exo2);
        this.esq = null;
    }

    public void boc(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.cchf) {
            long l = System.currentTimeMillis() - this.cchg;
            if (l < 15000L) {
                return;
            }
            nhv.aav(4, "SFPlayerCityManager", "sendMaintPanelPayRequest() MaintPanelPayRequestOutstanding guard expired after " + l + "ms with no response -- proceeding and re-arming");
        }
        exn exn2 = (exn)this.MessageDelegator.aap(18748, this.getGUID(), sFGUID);
        exn2.cjr(this.aop.avb());
        exn2.ahp(this.aop.auz());
        exn2.bgp(this.aop.getGUID());
        exn2.ckn(0);
        exn2.avf(true);
        exn2.blt(30811);
        exn2.chy(2);
        this.cchf = true;
        this.cchg = System.currentTimeMillis();
        this.MessageDelegator.abd(exn2);
    }

    private void aac(gxy gxy2) {
        if (gxy2.lpc() != 1942) {
            assert (false);
            return;
        }
        if (this.eso == null) {
            assert (false);
            return;
        }
        exq exq2 = (exq)this.MessageDelegator.aap(18695, this.aop.getGUID(), this.eso.aej());
        exq2.cib(7);
        exq2.aaa((exx[])null);
        exq2.aaa((exx)null);
        this.MessageDelegator.abd(exq2);
        this.eso = null;
    }

    private void aaa(ewo ewo2) {
        if (this.aop.azx() != null && this.aop.azx().ordinal() > SFPlayerAccessLevelType.PLAYER.ordinal()) {
            return;
        }
        if (ewo2.aghp && this.aop.axi() != null && this.aop.axi().has() != null && this.aop.axi().has() instanceof SFSessionObjectPlayer) {
            ((SFSessionObjectPlayer)this.aop.axi().has()).bfb();
        }
    }

    private void aaa(exm exm2) {
        if (this.esq != null) {
            return;
        }
        if (!this.aop.awu()) {
            return;
        }
        if (this.aop.axi() == null) {
            return;
        }
        if (!this.aop.axi().gwi()) {
            return;
        }
        if (exm2.bod() == null) {
            return;
        }
        if (this.aop.axi().hag() == null) {
            return;
        }
        if (this.aop.axi().hag().fgb() == null) {
            return;
        }
        this.esq = exm2;
        exn exn2 = (exn)this.MessageDelegator.aap(18748, this.getGUID(), exm2.bod());
        exn2.cjr(this.aop.avb());
        exn2.ahp(this.aop.auz());
        exn2.bgp(this.aop.getGUID());
        exn2.ckn(0);
        exn2.avf(true);
        exn2.blt(1942);
        exn2.chy(exm2.kkn());
        this.MessageDelegator.abd(exn2);
    }
}

