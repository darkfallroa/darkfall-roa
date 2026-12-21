// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;

public class omp
extends JInternalFrame {
    private JButton bxpq;
    private JButton bxpr;
    private JTextField bxps;
    private JTextField bxpt;
    private JTextField bxpu;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private nvt bwdk = null;
    private static float bxpv = 0.25f;
    private static float bxpw = 450.0f;
    private static int bxpx = 45;

    public omp() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.icj = new JLabel();
        this.bxpt = new JTextField();
        this.ick = new JLabel();
        this.bxpu = new JTextField();
        this.bwce = new JLabel();
        this.bxps = new JTextField();
        this.bxpq = new JButton();
        this.bxpr = new JButton();
        this.setTitle("Camera Parameters");
        this.icj.setText("Camera Far Plane:");
        this.ick.setText("Camera Near Plane:");
        this.bwce.setText("Camera FOV:");
        this.bxpq.setText("Apply");
        this.bxpr.setText("Cancel");
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout.createSequentialGroup().addComponent(this.bxpq).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxpr)).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(this.icj, -2, 103, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxpt, -2, 116, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.ick, -2, 103, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxpu, -2, 116, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.bwce, -2, 103, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxps, -2, 116, -2)))).addContainerGap(38, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bxpt, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick).addComponent(this.bxpu, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bwce).addComponent(this.bxps, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bxpq).addComponent(this.bxpr))));
        this.pack();
    }

    public void tes() {
        this.bxpu.setText(String.valueOf(bxpv));
        this.bxpt.setText(String.valueOf(bxpw));
        this.bxps.setText(String.valueOf(bxpx));
        this.setClosable(true);
        this.bxpr.addActionListener(new omq(this));
        this.bxpq.addActionListener(new omr(this));
    }

    public nvt thc() {
        return this.bwdk;
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    void tnm() {
        bxpv = Float.valueOf(this.bxpu.getText()).floatValue();
        bxpw = Float.valueOf(this.bxpt.getText()).floatValue();
        bxpx = Integer.valueOf(this.bxps.getText());
        mha mha2 = (mha)this.bwdk.atj(2054);
        mha2.bjk(false);
        mha2.bgk(net.bbr);
        mha2.dpg(19);
        mha2.aof((float)Math.toRadians(bxpx));
        mha2.aod(bxpv);
        mha2.aoe(bxpw);
        this.bwdk.aaa(mha2, null, null);
    }
}

