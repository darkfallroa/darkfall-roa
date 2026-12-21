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
import spenefett.util.SFDarkfallConfig;

public class owu
extends JToolBar {
    private nvt bxxw;

    public owu(nvt nvt2) {
        this.bxxw = nvt2;
        this.setFloatable(false);
        String string = SFDarkfallConfig.bprh + "worldbuilder/icons/";
        String string2 = string + "silk/";
        this.aac(string + "open.gif", "Open File Explorer", "Load SFFile..", "Load");
        this.aac(string + "save.gif", "Save Worlddata", "Save World data", "Save");
        this.aac(string + "save.gif", "Save All", "<HTML>Saves <B>everything</B> at once: every loaded ObjectSpace, the world data,<br>and the terrain mesh if the Terrain Editor is open.</HTML>", "Save All");
        this.aac(string2 + "brick.gif", "Load Tile", "<HTML>Load Palette</HTML>", "Load Tile");
        this.aac(string2 + "folder_star.gif", "Quick Load", "Quick-loads the last Worlddata save", "QuickLoad");
        this.aac(string2 + "lightning.gif", "Full Preprocessing", "Preprocess Files", "Preprocess");
        this.aac(string2 + "page_go.gif", "FILE DUMP", "Makes a file-dump for selected files.", "File Dump");
        JToggleButton jToggleButton = new JToggleButton("GroupMode", true);
        jToggleButton.setMargin(new Insets(2, 2, 2, 2));
        jToggleButton.addActionListener(nvt2);
        this.add(jToggleButton);
        this.aac(string2 + "brick.gif", "Load Object Palette", "<HTML>Load Palette</HTML>", "Load Palette");
        this.aac(string2 + "brick_add.gif", "New Object Palette", "New Palette", "new Palette");
        this.aac(string2 + "page_edit.gif", "MaintenanceHamlet Dialog", "Show Maintainance dialog.", null);
        this.aac(string2 + "user_edit.gif", "Setup VendorTest", "Sets up Standalone for testing vendors and Quests.", null);
        this.aac(string2 + "world_go.gif", "PreProcess Level(s)", "Makes Levels from tiles.", "Make Levels");
        this.aac(string2 + "world_go.gif", "Bake Level", "<HTML>Bake one tile into the level files the game loads.<br>Protects the zone files and reports the real result.</HTML>", "Bake Level");
        this.aac(string2 + "bricks.gif", "PreProcess Dungeon(s)", "Makes Dungeon levels from dungeons.", "Convert Dungeons");
        this.aac(string2 + "palette.gif", "Convert Animation", "<HTML>Convert Animation.</HTML>", null);
        this.aac(string2 + "ruby.gif", "AttachPoint Dialog", "Edit AttachPoints", null);
        this.addSeparator(new Dimension(32, 16));
        this.aac(string + "worldb_mode.gif", "World Overview Dialog", "Show World overview", null);
        this.aac(string2 + "chart_pie.gif", "Reload SFX", "Reload SFX", null);
        this.aac(string2 + "computer_edit.gif", "Configuration", "Edit preferences", null);
        this.aac(string2 + "computer_edit.gif", "Reload Shaders", "Reload Shaders", "Reload Shaders");
        this.addSeparator(new Dimension(32, 16));
        JCheckBox jCheckBox = new JCheckBox("Use Audio Cache");
        jCheckBox.setSelected(true);
        jCheckBox.addActionListener(nvt2);
        this.add(jCheckBox);
        JCheckBox jCheckBox2 = new JCheckBox("Wireframe");
        jCheckBox2.addActionListener(nvt2);
        this.add(jCheckBox2);
    }

    private void aac(String string, String string2, String string3, String string4) {
        JButton jButton = new JButton(new ImageIcon(string));
        jButton.setActionCommand(string2);
        jButton.setToolTipText(string3);
        jButton.addActionListener(this.bxxw);
        jButton.setText(string4);
        jButton.setOpaque(false);
        this.add(jButton);
    }
}

