// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class oti
extends JInternalFrame {
    private JTextField byqs;
    private JButton bwcd;
    private JLabel icj;
    private JLabel ick;
    private nvt bwdk;

    public oti() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcd = new JButton();
        this.icj = new JLabel();
        this.byqs = new JTextField();
        this.ick = new JLabel();
        this.setClosable(true);
        this.setTitle("Set Camera Position");
        this.bwcd.setText("Set Position");
        this.bwcd.addActionListener(new otj(this));
        this.icj.setText("Position text:");
        this.ick.setText("The Position text is in the format (rotation is optional): Position: [0,0,0] Rotation: [0,0,0]");
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bwcd).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.icj).addPreferredGap(0).add((Component)this.byqs, -1, 469, Short.MAX_VALUE)).add((Component)this.ick)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.byqs, -2, -1, -2)).addPreferredGap(0).add((Component)this.ick).addPreferredGap(0, 18, Short.MAX_VALUE).add((Component)this.bwcd).addContainerGap()));
        this.pack();
    }

    void aah(ActionEvent actionEvent) {
        this.tae();
    }

    private void tes() {
    }

    private void tae() {
        StringTokenizer stringTokenizer;
        Object object;
        SFVector3 sFVector3 = new SFVector3();
        SFVector3 sFVector32 = new SFVector3();
        if (this.byqs.getText().equals("")) {
            return;
        }
        String string = this.byqs.getText();
        StringTokenizer stringTokenizer2 = new StringTokenizer(string, " ");
        try {
            object = stringTokenizer2.nextToken();
            object = stringTokenizer2.nextToken();
            object = ((String)object).substring(1, ((String)object).length() - 1);
            stringTokenizer = new StringTokenizer((String)object, ",");
            sFVector3.x = Float.parseFloat(stringTokenizer.nextToken());
            sFVector3.y = Float.parseFloat(stringTokenizer.nextToken());
            sFVector3.z = Float.parseFloat(stringTokenizer.nextToken());
        }
        catch (NoSuchElementException noSuchElementException) {
            return;
        }
        catch (NumberFormatException numberFormatException) {
            return;
        }
        try {
            object = stringTokenizer2.nextToken();
            object = stringTokenizer2.nextToken();
            object = ((String)object).substring(1, ((String)object).length() - 1);
            stringTokenizer = new StringTokenizer((String)object, ",");
            sFVector32.x = Float.parseFloat(stringTokenizer.nextToken());
            sFVector32.y = Float.parseFloat(stringTokenizer.nextToken());
            sFVector32.z = Float.parseFloat(stringTokenizer.nextToken());
        }
        catch (NoSuchElementException noSuchElementException) {
        }
        catch (NumberFormatException numberFormatException) {
            return;
        }
        object = (hge)this.bwdk.aac(4097);
        ((hge)object).cvj(116);
        ((hge)object).setPosition(sFVector3);
        ((hge)object).setRotation(sFVector32);
        this.bwdk.aaa((SFMessageBase)object);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

