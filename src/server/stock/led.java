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

public class led
extends JInternalFrame {
    private JTextField kVL;
    private JButton tU;
    private JLabel dv;
    private JLabel Nx;
    private frh fx;

    public led() {
        this.hf();
        this.it();
    }

    private void hf() {
        this.tU = new JButton();
        this.dv = new JLabel();
        this.kVL = new JTextField();
        this.Nx = new JLabel();
        this.setClosable(true);
        this.setTitle("Set Camera Position");
        this.tU.setText("Set Position");
        this.tU.addActionListener(new gia(this));
        this.dv.setText("Position text:");
        this.Nx.setText("The Position text is in the format (rotation is optional): Position: [0,0,0] Rotation: [0,0,0]");
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.tU).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dv).addPreferredGap(0).add((Component)this.kVL, -1, 469, Short.MAX_VALUE)).add((Component)this.Nx)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.kVL, -2, -1, -2)).addPreferredGap(0).add((Component)this.Nx).addPreferredGap(0, 18, Short.MAX_VALUE).add((Component)this.tU).addContainerGap()));
        this.pack();
    }

    private void a(ActionEvent actionEvent) {
        this.aTP();
    }

    private void it() {
    }

    private void aTP() {
        StringTokenizer stringTokenizer;
        Object object;
        SFVector3 sFVector3 = new SFVector3();
        SFVector3 sFVector32 = new SFVector3();
        if (this.kVL.getText().equals("")) {
            return;
        }
        String string = this.kVL.getText();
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
        object = (gky)this.fx.g(4097);
        ((gky)object).wu(116);
        ((gky)object).setPosition(sFVector3);
        ((gky)object).setRotation(sFVector32);
        this.fx.a((SFMessageBase)object);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ void a(led led2, ActionEvent actionEvent) {
        led2.a(actionEvent);
    }
}

