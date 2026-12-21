// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.GroupLayout;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager$SFAIChatParameters;

class exu
extends JFrame {
    private JScrollPane tZ;
    private JTable fHf;

    public exu() {
        this.hf();
    }

    private void hf() {
        this.tZ = new JScrollPane();
        this.fHf = new JTable();
        this.setAlwaysOnTop(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(1);
        this.setTitle("Variables List Reminder");
        Object[][] objectArray = new String[SFAIChatManager$SFAIChatParameters.Values.size()][];
        for (SFAIChatManager$SFAIChatParameters sFAIChatManager$SFAIChatParameters : SFAIChatManager$SFAIChatParameters.Values) {
            objectArray[SFAIChatManager$SFAIChatParameters.getArrayPositionForParameter((SFAIChatManager$SFAIChatParameters)sFAIChatManager$SFAIChatParameters)] = new String[]{sFAIChatManager$SFAIChatParameters.name(), sFAIChatManager$SFAIChatParameters.getChatVariable()};
        }
        this.fHf.setModel(new erl(this, objectArray, new String[]{"You want:", "You write:"}));
        this.fHf.setEnabled(false);
        this.fHf.setFocusable(false);
        this.fHf.getTableHeader().setReorderingAllowed(false);
        this.tZ.setViewportView(this.fHf);
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.tZ, -1, 300, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.tZ, -1, 190, Short.MAX_VALUE));
        this.pack();
    }
}

