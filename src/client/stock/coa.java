// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;

public class coa {
    public int hdp = 0;
    public int qjs = 0;
    public int qjt = 0;
    public boolean qju = false;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFOperationParameters: Mode='");
        stringBuilder.append(SFObjectStateConstants.bfx(this.hdp));
        stringBuilder.append("' PreviousModeValue='");
        stringBuilder.append(SFObjectStateConstants.add(this.hdp, this.qjs));
        stringBuilder.append("' NewModeValue='");
        stringBuilder.append(SFObjectStateConstants.add(this.hdp, this.qjt));
        stringBuilder.append("' ForwardUpdate=");
        stringBuilder.append(this.qju);
        return stringBuilder.toString();
    }
}

