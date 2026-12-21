// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.GroupLayout;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager$SFAIChatParameters;

class ozi
extends JFrame {
    private JScrollPane hzy;
    private JTable bzff;

    public ozi() {
        this.cpz();
    }

    private void cpz() {
        this.hzy = new JScrollPane();
        this.bzff = new JTable();
        this.setAlwaysOnTop(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(1);
        this.setTitle("Variables List Reminder");
        Object[][] objectArray = new String[SFAIChatManager$SFAIChatParameters.Values.size()][];
        for (SFAIChatManager$SFAIChatParameters sFAIChatManager$SFAIChatParameters : SFAIChatManager$SFAIChatParameters.Values) {
            objectArray[SFAIChatManager$SFAIChatParameters.getArrayPositionForParameter((SFAIChatManager$SFAIChatParameters)sFAIChatManager$SFAIChatParameters)] = new String[]{sFAIChatManager$SFAIChatParameters.name(), sFAIChatManager$SFAIChatParameters.getChatVariable()};
        }
        this.bzff.setModel(new ozj(this, objectArray, new String[]{"You want:", "You write:"}));
        this.bzff.setEnabled(false);
        this.bzff.setFocusable(false);
        this.bzff.getTableHeader().setReorderingAllowed(false);
        this.hzy.setViewportView(this.bzff);
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.hzy, -1, 300, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.hzy, -1, 190, Short.MAX_VALUE));
        this.pack();
    }
}

