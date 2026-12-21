// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class jly
extends fhu {
    public SFGuiMarkerRequestMessage$OPERATION jKl;
    public hbe Ou;
    public lzk hO;
    public SFVector3 egB;
    public SFGUID abu;
    public float Rotation;
    public SFVector2 auR;
    public int ResourceType;

    public static jly a(sf sf2, SFGUID sFGUID, SFGUID sFGUID2, hbe hbe2, lzk lzk2, SFVector3 sFVector3, float f2, SFVector2 sFVector2) {
        jly jly2 = (jly)sf2.bR(2571);
        jly2.hD(sFGUID);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        jly2.abu = sFGUID2;
        jly2.Ou = hbe2;
        jly2.hO = lzk2;
        jly2.egB = new SFVector3(sFVector3);
        jly2.Rotation = f2;
        jly2.auR = sFVector2;
        return jly2;
    }

    public static jly c(sf sf2, SFGUID sFGUID, SFGUID sFGUID2) {
        jly jly2 = (jly)sf2.bR(2571);
        jly2.hD(sFGUID);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        jly2.abu = sFGUID2;
        return jly2;
    }

    public static jly b(sf sf2, SFGUID sFGUID, SFGUID sFGUID2, hbe hbe2, lzk lzk2, SFVector3 sFVector3, float f2, SFVector2 sFVector2) {
        jly jly2 = (jly)sf2.bR(2571);
        jly2.hD(sFGUID);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        jly2.abu = sFGUID2;
        jly2.Ou = hbe2;
        jly2.hO = lzk2;
        jly2.egB = new SFVector3(sFVector3);
        jly2.Rotation = f2;
        jly2.auR = sFVector2;
        return jly2;
    }

    protected jly() {
        super(2571);
    }
}

