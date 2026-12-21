// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.factionwar.SFFactionXpBoostConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class rkf {
    private final aiq cnii;
    private final rke cnij = new rke();
    private boolean cnik = false;
    public static final String cnil = "XP Boost";
    private SFGUID cnim = null;
    private final rex cnin = new rex();
    private boolean cnio = false;
    private static final long cnip = 10000L;
    private long cniq = 0L;

    public rkf(aiq aiq2) {
        this.cnii = aiq2;
    }

    private static SFFactionXpBoostConfig wur() {
        return SFGamelogicInfo.yro().getXpBoost();
    }

    public float lhz() {
        SFFactionXpBoostConfig sFFactionXpBoostConfig = rkf.wur();
        return rke.aaa(sFFactionXpBoostConfig.isEnabled(), this.cnij.wup(), sFFactionXpBoostConfig.getRate());
    }

    public void wus() {
        this.wuy();
    }

    public void wut() {
        try {
            if (!this.cnik) {
                this.cnij.eye(this.wux());
                this.cnik = true;
                if (this.cnij.wup() > 0) {
                    this.cnii.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_XP_BOOST_ACTIVE, rkf.eyi(this.cnij.wup()), rkf.eyj(this.cnij.wup()));
                }
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFXpBoostManager", "restore failed: " + String.valueOf(runtimeException));
        }
        try {
            this.wuu();
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFXpBoostManager", "buff row failed: " + String.valueOf(runtimeException));
        }
    }

    public void adf(long l) {
        try {
            if (!this.cnii.awu() || !rkf.wur().isEnabled()) {
                if (this.cnii.awu()) {
                    this.wuv();
                }
                if (this.cnij.eyf(1)) {
                    this.hkh();
                }
                this.cnij.wdb();
                if (this.cnii.axi() == null) {
                    this.cnik = false;
                }
                return;
            }
            boolean bl = this.cnij.aer(l);
            if (this.cnij.eyf(rkf.wur().getPersistStepSeconds())) {
                this.hkh();
            }
            if (bl) {
                this.wuv();
                this.cnii.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_XP_BOOST_ENDED);
            } else if (rke.aan(true, this.cnij.wup()) && l - this.cniq >= 10000L && !this.wuw()) {
                this.cniq = l;
                this.cnim = null;
                this.cnim = this.eyg(this.cnij.wup());
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFXpBoostManager", "tick failed: " + String.valueOf(runtimeException));
        }
    }

    public void adl(SFGUID sFGUID, int n) {
        SFFactionXpBoostConfig sFFactionXpBoostConfig = rkf.wur();
        int n2 = sFFactionXpBoostConfig.secondsForType(n);
        rke rke2 = new rke();
        rke2.eye(this.cnij.wup());
        int n3 = rke2.anh(n2, sFFactionXpBoostConfig.getMaxTotalSeconds());
        if (n3 == 1) {
            this.cnii.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_XP_BOOST_CAP_REACHED, new nls(sFFactionXpBoostConfig.getMaxTotalSeconds() / 3600));
            return;
        }
        if (n3 != 0) {
            nhv.aav(5, "SFXpBoostManager", "resource " + n + " has no XP boost duration in factionquartermaster.xml; item kept");
            return;
        }
        if (!this.bvd(sFGUID)) {
            return;
        }
        if (this.cnij.anh(n2, sFFactionXpBoostConfig.getMaxTotalSeconds()) != 0) {
            nhv.aav(5, "SFXpBoostManager", "item " + String.valueOf(sFGUID) + " of account " + this.cnii.aei() + " was taken but its " + n2 + "s were refused; refund the XP boost.");
            return;
        }
        this.hkh();
        try {
            this.wuu();
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFXpBoostManager", "buff row failed: " + String.valueOf(runtimeException));
        }
        this.cnii.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_XP_BOOST_ADDED, rkf.eyi(this.cnij.wup()), rkf.eyj(this.cnij.wup()));
    }

    private void wuu() {
        this.wuv();
        if (!rke.aan(rkf.wur().isEnabled(), this.cnij.wup())) {
            return;
        }
        this.cnim = this.eyg(this.cnij.wup());
    }

    private void wuv() {
        rew.aac(this.cnii.axi(), this.cnim);
        this.cnim = null;
    }

    private boolean wuw() {
        return rew.aab(this.cnii.axi(), this.cnim);
    }

    private SFGUID eyg(int n) {
        cux cux2 = this.cnii.axi();
        if (cux2 == null) {
            return null;
        }
        int n2 = SFGamelogicInfo.sbv().arm(cnil);
        if (n2 <= 0) {
            if (!this.cnio) {
                nhv.aav(5, "SFXpBoostManager", "effect tree has no 'XP Boost' leaf; no buff-bar row");
            }
            this.cnio = true;
            return null;
        }
        return rew.aaa(cux2, n2, n, this.cnin);
    }

    private void hkh() {
        this.eyh(this.cnij.wup());
        this.cnij.wuq();
    }

    private int wux() {
        afq afq2 = this.cnii.axp();
        if (afq2 == null) {
            return 0;
        }
        afx afx2 = afq2.adi(4690);
        return afx2 == null ? 0 : afx2.aop();
    }

    private void eyh(int n) {
        afx afx2 = this.wuy();
        if (afx2 != null) {
            afx2.aet(n);
        }
    }

    private afx wuy() {
        afq afq2 = this.cnii.axp();
        if (afq2 == null) {
            return null;
        }
        afx afx2 = afq2.adi(4690);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(4690);
            afq2.aab(afx2);
        }
        return afx2;
    }

    private boolean bvd(SFGUID sFGUID) {
        ngg ngg2;
        cdi cdi2;
        cec cec2 = this.cnii.axi() == null ? null : (cec)this.cnii.axi().hag().fgb();
        cdi cdi3 = cdi2 = cec2 == null || sFGUID == null ? null : cec2.ase(sFGUID);
        if (cdi2 == null || cdi2.byd() != 1 || cdi2.fnz()) {
            nhv.aav(5, "SFXpBoostManager", "item " + String.valueOf(sFGUID) + " is not a single boost in the pack; not used");
            return false;
        }
        ngg ngg3 = ngg2 = bxs.aaa(cec2, cdi2) ? null : cec2.fmj().aax(sFGUID, true);
        if (ngg2 == null) {
            this.cnii.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_COULD_NOT_BE_LOCKED);
            return false;
        }
        boolean bl = cec2.abh(cdi2);
        cec2.fmj().aaa(sFGUID, ngg2);
        if (!bl) {
            this.cnii.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED);
        }
        return bl;
    }

    private static nls eyi(int n) {
        return new nls(n / 3600);
    }

    private static nls eyj(int n) {
        return new nls(n % 3600 / 60);
    }
}

