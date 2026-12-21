// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class byq
extends bvy {
    private cux nsp = null;

    public byq() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.TELEPORT_TO_PLAYER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        assert (foo2 != null);
        fnt fnt2 = (fnt)foo2;
        if (fnt2.dqb == null) {
            nhv.aav(5, "SFTeleportToPlayerFO", "doFunction() PlayerName is null.");
            this.fdb();
            return;
        }
        this.nsp = (cux)this.apq(foo2.TargetObjectGUID);
        if (this.nsp == null) {
            nhv.aav(5, "SFTeleportToPlayerFO", "doFunction() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            this.fdb();
            return;
        }
        if (SFDarkfallConfig.sah()) {
            if (!ddt.txa) {
                nhv.aav(5, "SFTeleportToPlayerFO", "doFunction() Admin commands are currently disabled in standalone.");
                this.fdb();
                return;
            }
            gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.GUID, this.GUID);
            gdz2.dbz = this.nsp.bes().getGUID();
            this.MessageDelegator.abd(gdz2);
            return;
        }
        gdz gdz3 = (gdz)this.MessageDelegator.aap(5639, this.GUID, net.aagg);
        gdz3.aai = fnt2.dqb;
        this.MessageDelegator.abd(gdz3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1028: {
                this.aaa((gde)sFMessageBase);
                break;
            }
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gdw gdw2) {
        assert (gdw2 != null);
        if (gdw2.dho == null) {
            nhv.aav(5, "SFTeleportToPlayerFO", "handleObjectInfoGUIDResponseMessage() MeshObjectGUID is null.");
            this.fdb();
            return;
        }
        gde gde2 = (gde)this.MessageDelegator.aap(1028, this.GUID, gdw2.dho);
        gde2.acom = true;
        this.MessageDelegator.abd(gde2);
    }

    private void aaa(gdz gdz2) {
        if (gdz2.dbz == null) {
            nhv.aav(5, "SFTeleportToPlayerFO", "handleObjectInfoNameLookupMessage() PSOGUID is null.");
            this.fdb();
            return;
        }
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, gdz2.dbz);
        gdv2.aiwq = 2;
        this.MessageDelegator.abd(gdv2);
    }

    private void aaa(gde gde2) {
        if (gde2.Position == null) {
            nhv.aav(5, "SFTeleportToPlayerFO", "handleObjectPositionInfoMessage() Position is null.");
            this.fdb();
            return;
        }
        SFGUID sFGUID = this.nsp.has().getGUID();
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, sFGUID);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = gde2.Position;
        this.MessageDelegator.abd(gxm2);
    }
}

