// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFRectangle;

public class fzv {
    public final SFChatEntryDisplayElementType hby;
    private final String bD;
    private final String hbz;
    public final lzk hO;
    public final inm hbA;
    public final SFRectangle hbB;
    public final SFRectangle hbC;
    public final dhe axJ;
    public final SFColorRGBA Color;
    public final int hbD;
    public final List bcs;

    public int aZP() {
        return this.hbz.length();
    }

    public String getText() {
        return this.bD;
    }

    public String aZQ() {
        return this.hbz;
    }

    public fzv(SFChatEntryDisplayElementType sFChatEntryDisplayElementType, String string, String string2, List list, lzk lzk2, inm inm2, SFRectangle sFRectangle, SFRectangle sFRectangle2, dhe dhe2, SFColorRGBA sFColorRGBA, int n2) {
        this.hby = sFChatEntryDisplayElementType;
        this.bD = string2;
        this.hbz = string;
        this.bcs = list;
        this.hbA = inm2;
        this.hO = lzk2 == null && this.hbA != null ? this.hbA.kS() : lzk2;
        this.hbB = sFRectangle;
        this.hbC = sFRectangle2;
        this.axJ = dhe2;
        this.Color = sFColorRGBA;
        this.hbD = n2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Type=" + (this.hby == null ? "null" : this.hby));
        stringBuilder.append(", ");
        stringBuilder.append("Text=" + (this.bD == null ? "null" : this.bD));
        stringBuilder.append(", ");
        stringBuilder.append("Token=" + (this.hbz == null ? "null" : this.hbz));
        stringBuilder.append(", ");
        stringBuilder.append("Texture=" + (this.hO == null ? "null" : this.hO));
        stringBuilder.append(", ");
        stringBuilder.append("GuiItemClass=" + (this.hbA == null ? "null" : this.hbA));
        stringBuilder.append(", ");
        stringBuilder.append("DisplayRect=" + (this.hbB == null ? "null" : this.hbB));
        stringBuilder.append(", ");
        stringBuilder.append("HitTestRect=" + (this.hbC == null ? "null" : this.hbC));
        stringBuilder.append(", ");
        stringBuilder.append("Font=" + (this.axJ == null ? "null" : this.axJ));
        stringBuilder.append(", ");
        stringBuilder.append("Color=" + (this.Color == null ? "null" : this.Color));
        stringBuilder.append(", ");
        stringBuilder.append("CharIndex=" + this.hbD);
        stringBuilder.append(", ");
        stringBuilder.append("Attributes=");
        if (this.bcs == null) {
            stringBuilder.append("null");
        } else {
            for (String string : this.bcs) {
                stringBuilder.append("[" + string + "] ");
            }
        }
        return stringBuilder.toString();
    }
}

