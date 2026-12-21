// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;
import spenefett.worldbuilder.managers.SFLevelConverter;

public class ony
extends JInternalFrame {
    JTextField bxtx;
    private JButton bxty;
    private JButton bwop;
    private JPanel bxtz;
    private JButton bxua;
    private JButton bxft;
    JTextField bxub;
    private JLabel icj;
    private JPanel bwcf;
    private JPanel bwih;
    private JProgressBar bwii;
    oxc bxuc;
    private nvt bwdk;
    private boolean bxud = false;
    private boolean bxue = false;

    public ony() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.bwop = new JButton();
        this.bxua = new JButton();
        this.bxtz = new JPanel();
        this.bxtx = new JTextField();
        this.bxub = new JTextField();
        this.icj = new JLabel();
        this.bxty = new JButton();
        this.bxft = new JButton();
        this.bwih = new JPanel();
        this.bwii = new JProgressBar();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setTitle("Convert Dungeon");
        this.bwop.setText("Convert");
        this.bwop.addActionListener(new onz(this));
        this.bxua.setText("Move Dungeon to Tile");
        this.bxua.addActionListener(new ooa(this));
        GroupLayout groupLayout = new GroupLayout(this.bxtz);
        this.bxtz.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 532, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 525, Short.MAX_VALUE));
        this.bxtx.setEditable(false);
        this.bxub.setEditable(false);
        this.icj.setText("Selected Tile(s):");
        this.bxty.setText("Clear All");
        this.bxty.addActionListener(new oob(this));
        this.bxft.setText("Select All");
        this.bxft.addActionListener(new ooc(this));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Progress"));
        GroupLayout groupLayout2 = new GroupLayout(this.bwih);
        this.bwih.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bwii, -1, 500, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.bwii, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout3 = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.bxua).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwop).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 166, Short.MAX_VALUE).addComponent(this.bxty).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxft)).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addGroup(GroupLayout.Alignment.LEADING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.bwih, -1, -1, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.LEADING, groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.bxtz, -1, -1, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.LEADING, groupLayout3.createSequentialGroup().addGap(20, 20, 20).addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxub, -2, 333, -2).addGap(18, 18, 18).addComponent(this.bxtx, -2, 90, -2)))).addContainerGap()));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bxub, -2, -1, -2).addComponent(this.bxtx, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.bxtz, -2, -1, -2).addGap(18, 18, 18).addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.bxua).addComponent(this.bwop).addComponent(this.bxft).addComponent(this.bxty)).addGap(18, 18, 18).addComponent(this.bwih, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addComponent(this.bwcf, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addComponent(this.bwcf, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.pack();
    }

    void adr(ActionEvent actionEvent) {
        this.ton();
    }

    void ads(ActionEvent actionEvent) {
        this.tom();
    }

    void adt(ActionEvent actionEvent) {
        this.bxuc.tte();
    }

    void acl(ActionEvent actionEvent) {
        this.bxuc.mvn();
    }

    private void tes() {
        this.bxuc = new oxc();
        this.bxtz.add((Component)this.bxuc, "Center");
        this.bxtz.repaint();
        new Thread(new ood(this)).start();
    }

    synchronized void tok() {
        Point point = this.bxuc.ttg();
        if (point == null) {
            return;
        }
        List list = this.bxuc.tth();
        SFMinimapMarker sFMinimapMarker = new SFMinimapMarker();
        sFMinimapMarker.tpw().height = 10;
        sFMinimapMarker.tpw().width = 10;
        sFMinimapMarker.aaf(Color.cyan);
        sFMinimapMarker.aad(Color.cyan);
        sFMinimapMarker.aaa(SFMinimapMarker$MarkerTypes.SPAWN_POINT);
        sFMinimapMarker.aai(point);
        list.clear();
        list.add(sFMinimapMarker);
        this.bxuc.aak(null);
    }

    private List tol() {
        ArrayList arrayList = ner.rzj();
        int[][] nArray = this.bxuc.ttf();
        for (int i = 0; i < nArray.length; ++i) {
            for (int j = 0; j < nArray[i].length; ++j) {
                lqo[] lqoArray;
                lqo lqo2;
                if (nArray[i][j] == 0 || !(lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/dungeons/" + SFDarkfallConfig.aag(new ngk(i, j)).toLowerCase())).exists()) continue;
                for (lqo lqo3 : lqoArray = lqo2.qlt()) {
                    if (!lqo3.isDirectory() || !lqo3.getName().startsWith("dungeon")) continue;
                    arrayList.add(lqo3);
                }
            }
        }
        return arrayList;
    }

    private void tom() {
        Object object;
        Object object22;
        List list = this.tol();
        if (list.isEmpty()) {
            return;
        }
        boolean bl = true;
        for (Object object22 : list) {
            String string;
            this.abs((lqo)object22);
            if (!this.bxud) {
                string = "No Portal in dungeon: " + ((File)object22).getName() + " for Tile [" + ((lqo)object22).qlu().getName() + "]. Can not convert.";
                nhv.aav(5, this.getClass().getSimpleName(), "moveDungeon() : " + string);
                JOptionPane.showMessageDialog(this, string, "Error Converting dungeon", 0);
                bl = false;
            }
            if (this.bxue) continue;
            string = "No Sphere in dungeon" + ((File)object22).getName() + " for Tile [" + ((lqo)object22).qlu().getName() + "]. Can not convert.";
            nhv.aav(5, this.getClass().getSimpleName(), "moveDungeon() : " + string);
            JOptionPane.showMessageDialog(this, string, "Error Converting dungeon", 0);
            bl = false;
        }
        if (!bl) {
            object = "A Dungeon is missing essential files. Not Converting";
            nhv.aav(5, this.getClass().getSimpleName(), "moveDungeon() : " + (String)object);
            JOptionPane.showMessageDialog(this, object, "Error Converting dungeon", 0);
            return;
        }
        object = new SFLevelConverter();
        ((SFLevelConverter)object).aac(list, true);
        ((SFLevelConverter)object).bss(true);
        object22 = (hfy)this.bwdk.aac(4124);
        ((SFMessageBase)object22).bfa(net.boyu);
        ((hfy)object22).aknb = object;
        this.bwdk.aaa((SFMessageBase)object22);
    }

    private void ton() {
        List list = this.tol();
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Could not find any files");
            return;
        }
        for (lqo lqo2 : list) {
            this.abs(lqo2);
        }
        JOptionPane.showMessageDialog(this, "Moving done. Check log for errors");
    }

    private void abs(lqo lqo2) {
        Object object;
        if (!lqo2.exists() || !lqo2.isDirectory()) {
            nhv.aav(4, this.getClass().getSimpleName(), "moveDungeon() : File [" + String.valueOf(lqo2) + "] is invalid.");
            return;
        }
        String string = lqq.bfj(lqo2.qlu().getName());
        int n = -1;
        try {
            n = Integer.parseInt(lqo2.getName().substring(lqo2.getName().length() - 1));
        }
        catch (NumberFormatException numberFormatException) {
            numberFormatException.printStackTrace();
        }
        if (n == -1) {
            JOptionPane.showMessageDialog(this, "Dungeon directory name has wrong format. Check the Wiki.  -> " + String.valueOf(lqo2), "Error finding dungeon number.", 0);
            return;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "moveDungeon() : Level for dungeon = " + string);
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(string);
        sFVector3.x += 512.0f;
        sFVector3.z += 512.0f;
        SFVector3 sFVector32 = null;
        ArrayList arrayList = ner.rzj();
        lqo[] lqoArray = lqo2.aaa(new lrb("xml"));
        String string2 = lqq.bfe(SFDarkfallConfig.bprh + "xml-files/objectspace/");
        for (lqo object22 : lqoArray) {
            if (object22.isDirectory()) continue;
            object = lqq.bfe(object22.getAbsolutePath());
            assert (((String)object).startsWith(string2)) : "OSFilename does not start with Dir filename.";
            object = ((String)object).substring(string2.length());
            arrayList.add(object);
        }
        Map map2 = ner.rzk();
        luo luo2 = new luo();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (String string3 : arrayList) {
                map2.putAll(luo2.aab(lqo2, string3, false));
            }
        }
        this.bxud = false;
        this.bxue = false;
        for (SFObject sFObject : map2.values()) {
            if (sFObject instanceof SFSphereShapeRepresentationObject) {
                sFVector32 = ((SFSphereShapeRepresentationObject)sFObject).getPosition();
                object = "Got Sphereshape with position = " + String.valueOf(sFVector32);
                nhv.aav(0, this.getClass().getSimpleName(), "convertObjectsToCity() : " + (String)object);
                this.bxue = true;
            } else if (sFObject instanceof dwr) {
                object = (dwr)sFObject;
                nhv.aav(0, this.getClass().getSimpleName(), "convertToLevelFormat() : Found SFPortalRepresentationObject in: " + string);
                this.bxud = true;
            }
            if (!this.bxud || !this.bxue) continue;
            break;
        }
        if (sFVector32 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "moveDungeon() : SpherePosition is null. Prolly missing Sphere Shape object in dungeon");
            JOptionPane.showMessageDialog(this, "Missing Sphere shape object in Dungeon files!", "Error Moving dungeon", 0);
            return;
        }
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.subtract(sFVector32);
        sFVector33.y = (float)(-2000 * n) - sFVector32.y;
        pxq pxq2 = new pxq();
        pxq2.bsm(true);
        pxq2.aaa(lqoArray, 1.0, sFVector33);
        nhv.aav(0, this.getClass().getSimpleName(), "moveDungeon() : Moved file [" + lqo2.getName() + "] this much: " + String.valueOf(sFVector33));
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

