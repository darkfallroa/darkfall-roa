// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFRectangle;

public class hkb {
    public final SFChatEntryDisplayElementType alkr;
    private final String alks;
    private final String alkt;
    public final nkh alku;
    public final SFGuiItemClass alkv;
    public final SFRectangle alkw;
    public final SFRectangle alkx;
    public final kbp alky;
    public final SFColorRGBA alkz;
    public final int alla;
    public final List allb;

    public int lzp() {
        return this.alkt.length();
    }

    public String getText() {
        return this.alks;
    }

    public String lzq() {
        return this.alkt;
    }

    public hkb(SFChatEntryDisplayElementType sFChatEntryDisplayElementType, String string, String string2, List list, nkh nkh2, SFGuiItemClass sFGuiItemClass, SFRectangle sFRectangle, SFRectangle sFRectangle2, kbp kbp2, SFColorRGBA sFColorRGBA, int n) {
        this.alkr = sFChatEntryDisplayElementType;
        this.alks = string2;
        this.alkt = string;
        this.allb = list;
        this.alkv = sFGuiItemClass;
        this.alku = nkh2 == null && this.alkv != null ? this.alkv.fja() : nkh2;
        this.alkw = sFRectangle;
        this.alkx = sFRectangle2;
        this.alky = kbp2;
        this.alkz = sFColorRGBA;
        this.alla = n;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Type=" + String.valueOf(this.alkr == null ? "null" : this.alkr));
        stringBuilder.append(", ");
        stringBuilder.append("Text=" + (this.alks == null ? "null" : this.alks));
        stringBuilder.append(", ");
        stringBuilder.append("Token=" + (this.alkt == null ? "null" : this.alkt));
        stringBuilder.append(", ");
        stringBuilder.append("Texture=" + String.valueOf(this.alku == null ? "null" : this.alku));
        stringBuilder.append(", ");
        stringBuilder.append("GuiItemClass=" + String.valueOf(this.alkv == null ? "null" : this.alkv));
        stringBuilder.append(", ");
        stringBuilder.append("DisplayRect=" + String.valueOf(this.alkw == null ? "null" : this.alkw));
        stringBuilder.append(", ");
        stringBuilder.append("HitTestRect=" + String.valueOf(this.alkx == null ? "null" : this.alkx));
        stringBuilder.append(", ");
        stringBuilder.append("Font=" + String.valueOf(this.alky == null ? "null" : this.alky));
        stringBuilder.append(", ");
        stringBuilder.append("Color=" + String.valueOf(this.alkz == null ? "null" : this.alkz));
        stringBuilder.append(", ");
        stringBuilder.append("CharIndex=" + this.alla);
        stringBuilder.append(", ");
        stringBuilder.append("Attributes=");
        if (this.allb == null) {
            stringBuilder.append("null");
        } else {
            for (String string : this.allb) {
                stringBuilder.append("[" + string + "] ");
            }
        }
        return stringBuilder.toString();
    }
}

