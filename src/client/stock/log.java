// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class log
extends cgf {
    private final SFGamelogicActionHandler bebw;
    private SFSystemObjectSpace kpo = null;
    private boolean bebx = true;
    private int ohn = 1;
    private SFGUID cxi = null;

    public log(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.bebw = sFGamelogicActionHandler;
    }

    @Override
    public void initialize() {
        this.kpo = (SFSystemObjectSpace)this.MessageDelegator;
    }

    public void aae(ned ned2, boolean bl) {
        int n = ned2.getType();
        if (n == lnj.bdvr) {
            if (!this.bebw.qit().beau) {
                nhv.aav(5, "SFTestActionHandler", "triggerTestAction() You must enable moving the camera first.");
                return;
            }
            this.bebw.qir().aaa(ned2);
        } else if (n == lnj.bdvt) {
            if (!this.bebw.qit().beau) {
                nhv.aav(5, "SFTestActionHandler", "triggerTestAction() You must enable moving the camera first.");
                return;
            }
            this.bebw.qir().aaa(ned2);
        } else if (n == lnj.bdvu) {
            if (!this.bebw.qit().beau) {
                nhv.aav(5, "SFTestActionHandler", "triggerTestAction() You must enable moving the camera first.");
                return;
            }
            this.bebw.qir().aaa(ned2);
        } else if (n == lnj.bdvs) {
            if (!this.bebw.qit().beau) {
                nhv.aav(5, "SFTestActionHandler", "triggerTestAction() You must enable moving the camera first.");
                return;
            }
            this.bebw.qir().aaa(ned2);
        } else if (n == lnj.bdvv) {
            this.aah(ned2, bl);
        } else if (n == lnj.bdvw) {
            this.aai(ned2, bl);
        } else if (n == lnj.bdvx) {
            this.aaj(ned2, bl);
        } else if (n == lnj.bdvy) {
            this.aak(ned2, bl);
        } else if (n == lnj.bdvp) {
            this.aaf(ned2, bl);
        } else if (n == lnj.bdvq) {
            this.aag(ned2, bl);
        } else if (n == lnj.bdvz) {
            this.bebx = !this.bebx;
            erb erb2 = (erb)this.MessageDelegator.aap(12811, this.GUID, this.fxb());
            erb2.cjh(3);
            erb2.setActive(this.bebx);
            this.MessageDelegator.abd(erb2);
        } else {
            nhv.aav(5, "SFTestActionHandler", "triggerTestAction() Unhandled action provided: '" + ned2.getName() + "'");
        }
    }

    private SFGUID fxb() {
        return this.bebw.qis().qje().getGUID();
    }

    private void aaf(ned ned2, boolean bl) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        float f = 10.0f;
        float f2 = -10.0f;
        SFGUID sFGUID = net.acu(this.fxb(), 3);
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(f);
        azz2.aou(1);
        azz2.aot(352);
        if (ddt.txo) {
            azz2.aov(azz2.cin() | 4);
        }
        if (azz2.cil() > 0.0 && azz2.cjf()) {
            int n = (int)azz2.cil() * 1;
            float f3 = f2 / (float)n;
            nhv.aav(0, "SFTestActionHandler", "handleAddFixedModifier() ExpirationTime=" + azz2.cil() + " NumberOfTicks=" + n + " TickIncrease=" + f3);
            azz2.aow(n);
            azz2.acl(f3);
            azz2.ack(0.0f);
            azz2.acm(f2);
        } else if (azz2.cil() == -2.0 && azz2.cjf()) {
            azz2.aow(1);
            azz2.ack(0.0f);
            azz2.acl(f2);
            azz2.ack(0.0f);
            azz2.acm(0.0f);
        } else {
            azz2.aow(0);
            azz2.acl(0.0f);
            azz2.ack(f2);
            azz2.acm(f2);
        }
        azz2.aiv(this.GUID);
        azz2.aox(SFResourceConstants.uew);
        azz2.aoy(SFSkillConstants.vze);
        azz2.aoz(4896);
        azz2.apa(this.ohn);
        ++this.ohn;
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.GUID, sFGUID);
        gbd2.airo = true;
        gbd2.airp = new baa[]{azz2};
        nhv.aav(0, "SFTestActionHandler", "handleAddFixedModifier() Sending ModifierAddMessage to " + String.valueOf(gbd2.ess()));
        this.MessageDelegator.abd(gbd2);
    }

    private void aag(ned ned2, boolean bl) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        float f = niu.six().dxw(1) * 20.0f + 3.0f;
        float f2 = 10.0f;
        SFGUID sFGUID = net.acu(this.fxb(), 3);
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(f);
        azz2.aou(1);
        azz2.aot(352);
        if (azz2.cil() > 0.0 && azz2.cjf()) {
            int n = (int)azz2.cil() * 1;
            float f3 = f2 / (float)n;
            nhv.aav(0, "SFTestActionHandler", "handleAddRandomModifier() ExpirationTime=" + azz2.cil() + " NumberOfTicks=" + n + " TickIncrease=" + f3);
            azz2.aow(n);
            azz2.acl(f3);
            azz2.ack(0.0f);
            azz2.acm(f2);
        } else if (azz2.cil() == -2.0 && azz2.cjf()) {
            azz2.aow(1);
            azz2.ack(0.0f);
            azz2.acl(f2);
            azz2.ack(0.0f);
            azz2.acm(0.0f);
        } else {
            azz2.aow(0);
            azz2.acl(0.0f);
            azz2.ack(f2);
            azz2.acm(f2);
        }
        azz2.aiv(this.GUID);
        azz2.aox(SFResourceConstants.uew);
        azz2.aoy(SFSkillConstants.vze);
        azz2.aoz(4896);
        azz2.apa(this.ohn);
        ++this.ohn;
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.GUID, sFGUID);
        gbd2.airo = true;
        gbd2.airp = new baa[]{azz2};
        nhv.aav(0, "SFTestActionHandler", "handleAddRandomModifier() Sending ModifierAddMessage to " + String.valueOf(gbd2.ess()));
        this.MessageDelegator.abd(gbd2);
    }

    private void aah(ned ned2, boolean bl) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
    }

    private void aai(ned ned2, boolean bl) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
    }

    private void aaj(ned ned2, boolean bl) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
    }

    private void aak(ned ned2, boolean bl) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
    }
}

