// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hzy
extends ixk {
    SFManagerForCharacter aofz;

    public hzy(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFManagerForCharacter sFManagerForCharacter) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axco, false, false);
        this.aofz = sFManagerForCharacter;
        super.aaa(new hzz(this));
        if (this.banq.pqi() > 0) {
            this.banq.abp(0, false);
        }
    }

    protected final SFGuiDarkfall mua() {
        return (SFGuiDarkfall)this.axfv;
    }
}

