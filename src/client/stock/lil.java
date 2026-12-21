// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.util.SFGUICursor;
import spenefett.hid.gui.util.SFGUIHorizontalAlignment;
import spenefett.hid.gui.util.SFGUISpriteSizeMode;
import spenefett.hid.gui.util.SFGUIVerticalAlignment;
import spenefett.util.SFGameTime;

public class lil
extends ljg
implements cgj {
    ljl bcea;
    ljm bceb;
    ljm bcec;
    lke bced;
    ljo bcee;
    int bcef = -1;
    double mww = 0.0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.bcee != null) {
            this.bceb.aab(this.bcee);
            this.bcee = null;
        }
    }

    @Override
    public void initialize() {
        this.bcea = new ljl();
        this.bcea.aae(0.0f, 0.0f, 800.0f, 800.0f);
        this.bcgr.pzw().aac(this.bcea);
        this.bceb = new ljm();
        this.bceb.bel("gui/main_menu/mainmenu_background.dds");
        this.bceb.aae(10.0f, 10.0f, 400.0f, 400.0f);
        this.bceb.aaa(SFGUISpriteSizeMode.AUTOSIZE);
        this.bceb.aaa(SFGUIVerticalAlignment.VERTICAL_CENTRE);
        this.bceb.aaa(SFGUIHorizontalAlignment.HORIZONTAL_CENTRE);
        this.bceb.aaa(SFGUICursor.HAND);
        this.bcea.aac(this.bceb);
    }
}

