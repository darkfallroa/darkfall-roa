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

public class puv
extends JDialog {
    private oxh bygl;

    public puv(Frame frame, boolean bl) {
        super(frame, bl);
    }

    public void aaa(nvt nvt2, boolean[] blArray) {
        this.bygl = new oxh(nvt2);
        InternalFrameUI internalFrameUI = this.bygl.getUI();
        ((BasicInternalFrameUI)internalFrameUI).setNorthPane(null);
        this.bygl.aaa(nvt2);
        this.bygl.aap(blArray);
        this.add(this.bygl);
        this.setSize(new Dimension((int)this.bygl.getSize().getWidth(), (int)this.bygl.getSize().getHeight()));
        this.setTitle("Select a Tile,then select a marker and close the window from x");
        this.setResizable(false);
    }

    public void bsi(boolean bl) {
        this.bygl.setVisible(bl);
        this.bygl.setClosable(false);
        this.bygl.setMaximizable(false);
        this.setVisible(bl);
    }

    public nhz ufa() {
        SFQuestMarkerUtil sFQuestMarkerUtil = this.bygl.tty();
        return new nhz(sFQuestMarkerUtil.Caption, sFQuestMarkerUtil.getPosition());
    }
}

