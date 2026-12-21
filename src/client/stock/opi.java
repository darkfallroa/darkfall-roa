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
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

public class opi
extends JInternalFrame {
    JTextField bxtx;
    private JButton bwcv;
    private JPanel bxtz;
    JTextField bxub;
    private JLabel icj;
    private JPanel bwcf;
    oxc bxuc;
    private nvt bwdk;

    public opi() {
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.bxub = new JTextField();
        this.bxtx = new JTextField();
        this.bxtz = new JPanel();
        this.bwcv = new JButton();
        this.setClosable(true);
        this.icj.setText("Selected Tile(s):");
        this.bxub.setEditable(false);
        this.bxtx.setEditable(false);
        GroupLayout groupLayout = new GroupLayout(this.bxtz);
        this.bxtz.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 629, Short.MAX_VALUE));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 523, Short.MAX_VALUE));
        this.bwcv.setText("Load");
        this.bwcv.addActionListener(new opj(this));
        GroupLayout groupLayout2 = new GroupLayout(this.bwcf);
        this.bwcf.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.icj).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxub, -2, 333, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 125, Short.MAX_VALUE).addComponent(this.bxtx, -2, 90, -2)).addComponent(this.bxtz, GroupLayout.Alignment.TRAILING, -1, -1, Short.MAX_VALUE).addComponent(this.bwcv)).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.icj).addComponent(this.bxub, -2, -1, -2).addComponent(this.bxtx, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bxtz, -1, -1, Short.MAX_VALUE).addGap(27, 27, 27).addComponent(this.bwcv).addContainerGap()));
        GroupLayout groupLayout3 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.bwcf, -1, -1, Short.MAX_VALUE).addContainerGap()));
        this.pack();
    }

    void abt(ActionEvent actionEvent) {
        this.tgv();
    }

    private void tes() {
        this.bxuc = new oxc();
        this.bxtz.add((Component)this.bxuc, "Center");
        this.bxtz.repaint();
        new Thread(new opk(this)).start();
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

    private void tgv() {
        Object object;
        ArrayList arrayList = ner.rzj();
        int[][] nArray = this.bxuc.ttf();
        for (int i = 0; i < nArray.length; ++i) {
            for (int j = 0; j < nArray[i].length; ++j) {
                Object object2;
                if (nArray[i][j] == 0 || !((File)(object2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/" + SFDarkfallConfig.aag(new ngk(i, j)).toLowerCase()))).exists()) continue;
                arrayList.add(object2);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        luo luo2 = new luo();
        Map map2 = ner.rzk();
        for (Comparable<File> comparable : arrayList) {
            object = comparable.qlt();
            if (object == null || ((lqo[])object).length == 0) {
                return;
            }
            for (lqo lqo2 : object) {
                String string;
                if (lqo2.isDirectory() || !(string = lqo2.getAbsolutePath().toLowerCase()).endsWith(".xml")) continue;
                SFGUID sFGUID = luo2.aba(lqo2);
                if (sFGUID == null) {
                    nhv.aav(4, this.getClass().getSimpleName(), "loadLevels() : File is not an ObjectSpace: " + String.valueOf(lqo2));
                    continue;
                }
                if (map2.containsKey(sFGUID)) {
                    String string2 = "[" + lqo2.getName() + "] has the same GUID [" + String.valueOf(sFGUID) + "] as file [" + (String)map2.get(sFGUID) + "] that is already loaded. Fix this GUID conflict. Aborting load.";
                    nhv.aav(5, this.getClass().getSimpleName(), "loadLevels() : " + string2);
                    JOptionPane.showMessageDialog(this, string2, "Error loading tile", 0);
                    return;
                }
                map2.put(sFGUID, string);
            }
        }
        nhv.aav(0, this.getClass().getSimpleName(), "loadLevels() : GUIDs are ok. Lets actually load stuff.");
        for (Comparable<File> comparable : map2.keySet()) {
            object = (String)map2.get(comparable);
            hge hge2 = (hge)this.bwdk.aac(4097);
            hge2.bfa(net.boyu);
            hge2.aal(net.bowf);
            hge2.cvj(1);
            hge2.setFileName((String)object);
            this.bwdk.aaa(hge2);
        }
        map2.clear();
        this.dispose();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

