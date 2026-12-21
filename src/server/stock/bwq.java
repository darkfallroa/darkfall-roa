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

public class bwq
extends JInternalFrame {
    private JButton dde;
    private JButton ddf;
    private JTextField ddg;
    private JTextField ddh;
    private JTextField ddi;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private frh fx = null;
    private static float ddj = 0.25f;
    private static float ddk = 450.0f;
    private static int ddl = 45;

    public bwq() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.dv = new JLabel();
        this.ddh = new JTextField();
        this.Nx = new JLabel();
        this.ddi = new JTextField();
        this.ajJ = new JLabel();
        this.ddg = new JTextField();
        this.dde = new JButton();
        this.ddf = new JButton();
        this.setTitle("Camera Parameters");
        this.dv.setText("Camera Far Plane:");
        this.Nx.setText("Camera Near Plane:");
        this.ajJ.setText("Camera FOV:");
        this.dde.setText("Apply");
        this.ddf.setText("Cancel");
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout.createSequentialGroup().addComponent(this.dde).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ddf)).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addComponent(this.dv, -2, 103, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ddh, -2, 116, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.Nx, -2, 103, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ddi, -2, 116, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.ajJ, -2, 103, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ddg, -2, 116, -2)))).addContainerGap(38, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dv).addComponent(this.ddh, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx).addComponent(this.ddi, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ajJ).addComponent(this.ddg, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.dde).addComponent(this.ddf))));
        this.pack();
    }

    public void it() {
        this.ddi.setText(String.valueOf(ddj));
        this.ddh.setText(String.valueOf(ddk));
        this.ddg.setText(String.valueOf(ddl));
        this.setClosable(true);
        this.ddf.addActionListener(new chn(this));
        this.dde.addActionListener(new chl(this));
    }

    public frh ca() {
        return this.fx;
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void Yk() {
        ddj = Float.valueOf(this.ddi.getText()).floatValue();
        ddk = Float.valueOf(this.ddh.getText()).floatValue();
        ddl = Integer.valueOf(this.ddg.getText());
        cxg cxg2 = (cxg)this.fx.uk(2054);
        cxg2.ey(false);
        cxg2.ba(bvd.cyr);
        cxg2.mL(19);
        cxg2.ct((float)Math.toRadians(ddl));
        cxg2.cr(ddj);
        cxg2.cs(ddk);
        this.fx.a(cxg2, null, null);
    }

    static /* synthetic */ void a(bwq bwq2) {
        bwq2.Yk();
    }
}

