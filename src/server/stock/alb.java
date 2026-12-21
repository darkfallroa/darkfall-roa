// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class alb
extends epa {
    private avg aFf = null;
    private beo aFg = null;

    public alb() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.PLAY_MONSTER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        assert (ayz2 != null);
        this.aFf = (avg)ayz2;
        if (this.aFf.bkv <= 0) {
            dkh.c(5, "SFPlayMonsterFO", "doFunction() MonsterResourceType is invalid.");
            this.aAC();
            return;
        }
        this.aFg = (beo)this.br(ayz2.TargetObjectGUID);
        if (this.aFg == null) {
            dkh.c(5, "SFPlayMonsterFO", "doFunction() TargetObject " + ayz2.TargetObjectGUID + " was not found.");
            this.aAC();
            return;
        }
        this.ec(this.aFf.bkv);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6151: {
                this.a((jsa)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(jsa jsa2) {
        if (jsa2.jOX) {
            cex cex2 = (cex)ResourceTree.pi(this.aFf.bkv);
            assert (cex2 != null);
            this.ed(this.aFf.bkv);
        } else {
            dkh.c(5, "SFPlayMonsterFO", "handleResourceLoadResponse() Resource '" + ResourceTree.getName(this.aFf.bkv) + "' could not be loaded.");
            this.aAC();
        }
    }

    private void ec(int n2) {
        assert (n2 > 0);
        mav mav2 = (mav)this.MessageDelegator.a(6150, this.GUID, bvd.cXv);
        mav2.bu = 1;
        mav2.ResourceType = n2;
        this.MessageDelegator.w(mav2);
    }

    private void ed(int n2) {
        assert (n2 > 0);
        SFGUID sFGUID = this.aFg.yg().getGUID();
        bts bts2 = (bts)this.MessageDelegator.a(11052, this.GUID, sFGUID);
        bts2.a(SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER);
        bts2.Position = this.aFg.bu().getPosition();
        bts2.bkv = n2;
        this.MessageDelegator.w(bts2);
    }
}

