// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bzl
extends fgx {
    private boolean dqM = false;
    private boolean dqN = false;
    private boolean dqO = false;
    private SFGUID dqP = null;

    public boolean ZM() {
        return this.dqM;
    }

    public void dW(boolean bl2) {
        this.dqM = bl2;
    }

    public boolean ZN() {
        return this.dqN;
    }

    public void dX(boolean bl2) {
        this.dqN = bl2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            case 9221: {
                this.a((cgx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void ZO() {
        assert (!this.dqO);
        assert (this.dqP == null);
        assert (this.iGL);
        assert (this.loO != null);
        if (this.dqM) {
            this.dqO = true;
            this.d(this.loO);
        }
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        bzl bzl2 = (bzl)kor2;
        bzl2.dW(this.dqM);
        bzl2.dX(this.dqN);
    }

    @Override
    protected void Ne() {
        assert (!this.dqM);
        if (this.iGL) {
            assert (this.loO != null);
            this.d(this.loO);
        } else {
            SFGUID sFGUID = null;
            sFGUID = this.loN.TargetObjectGUID == null ? this.HM.bWI().getGUID() : this.loN.TargetObjectGUID;
            SFGUID sFGUID2 = this.HM.bWI().getGUID();
            int n2 = this.HM.bWI().getObjectType();
            this.a(sFGUID2, sFGUID, sFGUID2, n2);
        }
    }

    @Override
    protected void ZP() {
        if (this.iGL) {
            assert (this.loO != null);
            if (this.dqM) {
                this.dqO = false;
                if (this.dqP != null) {
                    this.gR(this.dqP);
                    this.dqP = null;
                }
            } else {
                if (this.loO.IY == arc.aRm && this.HM.bWI().bbf()) {
                    ((beo)this.HM.bWI()).a(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_GANKING, (hbe[])null);
                    if (this.dqN) {
                        aw aw2 = (aw)this.MessageDelegator.a(9219, this.GUID, this.GUID);
                        aw2.bs = false;
                        aw2.bt = this.getFunctionType();
                        this.a(aw2);
                    }
                    return;
                }
                this.d(this.loO);
            }
        } else {
            assert (this.loN.TargetObjectGUID != null);
            SFGUID sFGUID = this.loN.TargetObjectGUID;
            SFGUID sFGUID2 = this.HM.bWI().getGUID();
            int n2 = this.HM.bWI().getObjectType();
            this.a(sFGUID2, sFGUID, sFGUID2, n2);
        }
    }

    @Override
    protected final void ZQ() {
        if (!this.dqM) {
            return;
        }
        this.dqO = false;
        if (this.dqP != null) {
            this.gR(this.dqP);
            this.dqP = null;
        }
    }

    private void a(aw aw2) {
        if (aw2.bt <= 0) {
            return;
        }
        if (aw2.bt != this.getFunctionType()) {
            return;
        }
        if (!this.dqN) {
            return;
        }
        if (this.iGL) assert (this.loO != null);
        bib bib2 = this.HM.lw(this.GUID);
        if (bib2 == null) {
            return;
        }
        if (aw2.bs) {
            if (aw2.bt == lmr.lnE || aw2.bt == lmr.lnG) {
                this.atU().bl(bib2);
            }
            bib2.aOL();
            bib2.a(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED, this.loO);
        } else {
            bib2.cnZ();
        }
    }

    private void a(cgx cgx2) {
        if (cgx2.dqP == null) {
            return;
        }
        if (this.dqO) {
            this.dqP = cgx2.dqP;
        } else {
            assert (this.dqP == null);
            this.gR(cgx2.dqP);
        }
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n2) {
        ayz ayz2 = (ayz)this.MessageDelegator.a(9217, this.GUID, this.MessageDelegator.getGUID());
        if (this.dqN) {
            ayz2.aYS |= 8;
        }
        ayz2.bt = this.getFunctionType();
        ayz2.SourceObjectGUID = sFGUID;
        ayz2.TargetObjectGUID = sFGUID2;
        ayz2.IW = sFGUID3;
        ayz2.NG = this.HM.bWI().br();
        ayz2.IY = n2;
        this.MessageDelegator.w(ayz2);
    }

    private void d(oe oe2) {
        ayz ayz2 = (ayz)this.MessageDelegator.a(9217, this.GUID, this.MessageDelegator.getGUID());
        if (this.dqM) {
            ayz2.aYS |= 4;
        }
        if (this.dqN) {
            ayz2.aYS |= 8;
        }
        ayz2.bt = this.getFunctionType();
        ayz2.SourceObjectGUID = oe2.IW;
        ayz2.TargetObjectGUID = oe2.TargetObjectGUID;
        ayz2.IW = oe2.IW;
        ayz2.NG = this.HM.bWI().br();
        ayz2.IY = oe2.IY;
        if (oe2.TargetObjectGUID.equals(bvd.cZl)) {
            ayz2.TargetResourceType = oe2.TargetResourceType;
        }
        this.MessageDelegator.w(ayz2);
    }
}

