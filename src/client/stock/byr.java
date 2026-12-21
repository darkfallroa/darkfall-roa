// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.util.SFGUID;

public class byr
extends bvy {
    public byr() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.TELEPORT_TO_POSITION;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        assert (foo2 != null);
        fnt fnt2 = (fnt)foo2;
        if (fnt2.Position == null) {
            this.fdb();
            return;
        }
        cux cux2 = (cux)this.apq(foo2.TargetObjectGUID);
        if (cux2 == null) {
            this.fdb();
            return;
        }
        SFGUID sFGUID = cux2.has().getGUID();
        gxm gxm2 = (gxm)this.MessageDelegator.aap(11052, this.GUID, sFGUID);
        gxm2.aaa(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        gxm2.Position = fnt2.Position;
        this.MessageDelegator.abd(gxm2);
    }
}

