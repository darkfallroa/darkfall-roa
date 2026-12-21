// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.util.SFGUID;

public class ffe
extends epa {
    public ffe() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.TELEPORT_TO_POSITION;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        assert (ayz2 != null);
        avg avg2 = (avg)ayz2;
        if (avg2.Position == null) {
            this.aAC();
            return;
        }
        beo beo2 = (beo)this.br(ayz2.TargetObjectGUID);
        if (beo2 == null) {
            this.aAC();
            return;
        }
        SFGUID sFGUID = beo2.yg().getGUID();
        bts bts2 = (bts)this.MessageDelegator.a(11052, this.GUID, sFGUID);
        bts2.a(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        bts2.Position = avg2.Position;
        this.MessageDelegator.w(bts2);
    }
}

