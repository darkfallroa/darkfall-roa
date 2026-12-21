// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dlg
extends djq {
    private boolean xla = false;
    private boolean xlb = false;
    private boolean xkx = false;
    private SFGUID xky = null;

    public boolean ixq() {
        return this.xla;
    }

    public void arn(boolean bl) {
        this.xla = bl;
    }

    public boolean ixr() {
        return this.xlb;
    }

    public void aro(boolean bl) {
        this.xlb = bl;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            case 9221: {
                this.aaa((fob)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void imn() {
        assert (!this.xkx);
        assert (this.xky == null);
        assert (this.vwm);
        assert (this.vum != null);
        if (this.xla) {
            this.xkx = true;
            this.aah(this.vum);
        }
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dlg dlg2 = (dlg)dhf2;
        dlg2.arn(this.xla);
        dlg2.aro(this.xlb);
    }

    @Override
    public void imp() {
        assert (!this.xla);
        if (this.vwm) {
            assert (this.vum != null);
            this.aah(this.vum);
        } else {
            SFGUID sFGUID = null;
            sFGUID = this.vul.TargetObjectGUID == null ? this.rcs.isy().getGUID() : this.vul.TargetObjectGUID;
            SFGUID sFGUID2 = this.rcs.isy().getGUID();
            int n = this.rcs.isy().getObjectType();
            this.aab(sFGUID2, sFGUID, sFGUID2, n);
        }
    }

    @Override
    public void imr() {
        if (this.vwm) {
            assert (this.vum != null);
            if (this.xla) {
                this.xkx = false;
                if (this.xky != null) {
                    this.bbl(this.xky);
                    this.xky = null;
                }
            } else {
                if (this.vum.hjm == SFSkillConstants.vzk && this.rcs.isy().gwg()) {
                    ((cux)this.rcs.isy()).aad(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_PREVENTS_GANKING, (nlg[])null);
                    if (this.xlb) {
                        fnl fnl2 = (fnl)this.MessageDelegator.aap(9219, this.GUID, this.GUID);
                        fnl2.ahuc = false;
                        fnl2.hig = this.ilv();
                        this.aaa(fnl2);
                    }
                    return;
                }
                this.aah(this.vum);
            }
        } else {
            assert (this.vul.TargetObjectGUID != null);
            SFGUID sFGUID = this.vul.TargetObjectGUID;
            SFGUID sFGUID2 = this.rcs.isy().getGUID();
            int n = this.rcs.isy().getObjectType();
            this.aab(sFGUID2, sFGUID, sFGUID2, n);
        }
    }

    @Override
    public final void ims() {
        if (!this.xla) {
            return;
        }
        this.xkx = false;
        if (this.xky != null) {
            this.bbl(this.xky);
            this.xky = null;
        }
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            return;
        }
        if (fnl2.hig != this.ilv()) {
            return;
        }
        if (!this.xlb) {
            return;
        }
        if (this.vwm) assert (this.vum != null);
        djy djy2 = this.rcs.baz(this.GUID);
        if (djy2 == null) {
            return;
        }
        if (fnl2.ahuc) {
            if (fnl2.hig == SFFunctionConstants.nhz || fnl2.hig == SFFunctionConstants.nib) {
                this.imh().afa(djy2);
            }
            djy2.iuk();
            djy2.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED, this.vum);
        } else {
            djy2.imi();
        }
    }

    private void aaa(fob fob2) {
        if (fob2.xky == null) {
            return;
        }
        if (this.xkx) {
            this.xky = fob2.xky;
        } else {
            assert (this.xky == null);
            this.bbl(fob2.xky);
        }
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n) {
        foo foo2 = (foo)this.MessageDelegator.aap(9217, this.GUID, this.MessageDelegator.getGUID());
        if (this.xlb) {
            foo2.ahvp |= 8;
        }
        foo2.hig = this.ilv();
        foo2.SourceObjectGUID = sFGUID;
        foo2.TargetObjectGUID = sFGUID2;
        foo2.hjk = sFGUID3;
        foo2.hjl = this.rcs.isy().getResourceType();
        if (this.rcs.isy().has() != null && this.rcs.isy().has() instanceof SFSessionObjectPlayer) {
            foo2.egp = ((SFSessionObjectPlayer)this.rcs.isy().has()).bfa();
            foo2.hjn = this.rcs.isy().bes().azx().isAdmin();
        }
        foo2.drr = aiq.aaa(this.rcs.isy());
        foo2.hjm = n;
        this.MessageDelegator.abd(foo2);
    }

    private void aah(dnq dnq2) {
        foo foo2 = (foo)this.MessageDelegator.aap(9217, this.GUID, this.MessageDelegator.getGUID());
        if (this.xla) {
            foo2.ahvp |= 4;
        }
        if (this.xlb) {
            foo2.ahvp |= 8;
        }
        foo2.hig = this.ilv();
        foo2.SourceObjectGUID = dnq2.hjk;
        foo2.TargetObjectGUID = dnq2.TargetObjectGUID;
        foo2.hjk = dnq2.hjk;
        foo2.hjl = this.rcs.isy().getResourceType();
        foo2.hjm = dnq2.hjm;
        foo2.lgd = dnq2.lgd;
        foo2.drr = aiq.aaa(this.rcs.isy());
        if (dnq2.TargetObjectGUID.equals(net.bpgj)) {
            foo2.TargetResourceType = dnq2.TargetResourceType;
        }
        this.MessageDelegator.abd(foo2);
    }
}

