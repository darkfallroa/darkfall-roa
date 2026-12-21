// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Frame;
import javax.swing.JDialog;
import javax.swing.plaf.InternalFrameUI;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;

public class ksl
extends JDialog {
    private bwc fIy;

    public ksl(Frame frame, boolean bl2) {
        super(frame, bl2);
    }

    public void a(frh frh2, boolean[] blArray) {
        this.fIy = new bwc(frh2);
        InternalFrameUI internalFrameUI = this.fIy.getUI();
        ((BasicInternalFrameUI)internalFrameUI).setNorthPane(null);
        this.fIy.a(frh2);
        this.fIy.e(blArray);
        this.add(this.fIy);
        this.setSize(new Dimension((int)this.fIy.getSize().getWidth(), (int)this.fIy.getSize().getHeight()));
        this.setTitle("Select a Tile,then select a marker and close the window from x");
        this.setResizable(false);
    }

    public void ob(boolean bl2) {
        this.fIy.setVisible(bl2);
        this.fIy.setClosable(false);
        this.fIy.setMaximizable(false);
        this.setVisible(bl2);
    }

    public gms cfQ() {
        SFQuestMarkerUtil sFQuestMarkerUtil = this.fIy.XV();
        return new gms(sFQuestMarkerUtil.Caption, sFQuestMarkerUtil.getPosition());
    }
}

