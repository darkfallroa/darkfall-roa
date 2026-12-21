// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class byj
extends bvy {
    private fnt nso = null;
    private cux nsp = null;

    public byj() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PLAY_MONSTER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        assert (foo2 != null);
        this.nso = (fnt)foo2;
        if (this.nso.ahvf <= 0) {
            nhv.aav(5, "SFPlayMonsterFO", "doFunction() MonsterResourceType is invalid.");
            this.fdb();
            return;
        }
        this.nsp = (cux)this.apq(foo2.TargetObjectGUID);
        if (this.nsp == null) {
            nhv.aav(5, "SFPlayMonsterFO", "doFunction() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            this.fdb();
            return;
        }
        this.azk(this.nso.ahvf);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6151: {
                this.aaa((goi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(goi goi2) {
        if (goi2.ajms) {
            njb njb2 = (njb)ResourceTree.dxj(this.nso.ahvf);
            assert (njb2 != null);
            this.azl(this.nso.ahvf);
        } else {
            nhv.aav(5, "SFPlayMonsterFO", "handleResourceLoadResponse() Resource '" + ResourceTree.dww(this.nso.ahvf) + "' could not be loaded.");
            this.fdb();
        }
    }

    private void azk(int n) {
        assert (n > 0);
        goh goh2 = (goh)this.MessageDelegator.aap(6150, this.GUID, net.bpch);
        goh2.nhn = 1;
        goh2.ResourceType = n;
        this.MessageDelegator.abd(goh2);
    }

    private void azl(int n) {
        assert (n > 0);
        SFGUID sFGUID = this.nsp.has().getGUID();
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, sFGUID);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.PLAYING_MONSTER);
        gxm2.Position = this.nsp.gdz().gav();
        gxm2.ahvf = n;
        this.MessageDelegator.abd(gxm2);
    }
}

