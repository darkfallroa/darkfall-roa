// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Insets;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;

public class gpp
extends JToolBar {
    private frh hxt;

    public gpp(frh frh2) {
        this.hxt = frh2;
        this.setFloatable(false);
        String string = hip.igT + "worldbuilder/icons/";
        String string2 = string + "silk" + "/";
        this.c(string + "open.gif", "Open File Explorer", "Load SFFile..", "Load");
        this.c(string + "save.gif", "Save Worlddata", "Save World data", "Save");
        this.c(string2 + "brick.gif", "Load Tile", "<HTML>Load Palette</HTML>", "Load Tile");
        this.c(string2 + "folder_star.gif", "Quick Load", "Quick-loads the last Worlddata save", "QuickLoad");
        this.c(string2 + "lightning.gif", "Full Preprocessing", "Preprocess Files", "Preprocess");
        this.c(string2 + "page_go.gif", "FILE DUMP", "Makes a file-dump for selected files.", "File Dump");
        JToggleButton jToggleButton = new JToggleButton("GroupMode", true);
        jToggleButton.setMargin(new Insets(2, 2, 2, 2));
        jToggleButton.addActionListener(frh2);
        this.add(jToggleButton);
        this.c(string2 + "brick.gif", "Load Object Palette", "<HTML>Load Palette</HTML>", "Load Palette");
        this.c(string2 + "brick_add.gif", "New Object Palette", "New Palette", "new Palette");
        this.c(string2 + "page_edit.gif", "Maintenance Dialog", "Show Maintainance dialog.", null);
        this.c(string2 + "user_edit.gif", "Setup VendorTest", "Sets up Standalone for testing vendors and Quests.", null);
        this.c(string2 + "world_go.gif", "PreProcess Level(s)", "Makes Levels from tiles.", "Make Levels");
        this.c(string2 + "bricks.gif", "PreProcess Dungeon(s)", "Makes Dungeon levels from dungeons.", "Convert Dungeons");
        this.c(string2 + "palette.gif", "Convert Animation", "<HTML>Convert Animation.</HTML>", null);
        this.c(string2 + "ruby.gif", "AttachPoint Dialog", "Edit AttachPoints", null);
        this.addSeparator(new Dimension(32, 16));
        this.c(string + "worldb_mode.gif", "World Overview Dialog", "Show World overview", null);
        this.c(string2 + "chart_pie.gif", "Reload SFX", "Reload SFX", null);
        this.c(string2 + "computer_edit.gif", "Configuration", "Edit preferences", null);
        this.c(string2 + "computer_edit.gif", "Reload Shaders", "Reload Shaders", "Reload Shaders");
        this.addSeparator(new Dimension(32, 16));
        JCheckBox jCheckBox = new JCheckBox("Use Audio Cache");
        jCheckBox.setSelected(true);
        jCheckBox.addActionListener(frh2);
        this.add(jCheckBox);
        JCheckBox jCheckBox2 = new JCheckBox("Wireframe");
        jCheckBox2.addActionListener(frh2);
        this.add(jCheckBox2);
    }

    private void c(String string, String string2, String string3, String string4) {
        JButton jButton = new JButton(new ImageIcon(string));
        jButton.setActionCommand(string2);
        jButton.setToolTipText(string3);
        jButton.addActionListener(this.hxt);
        jButton.setText(string4);
        jButton.setOpaque(false);
        this.add(jButton);
    }
}

