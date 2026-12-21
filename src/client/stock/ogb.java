// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.message.SFMessageBase;

public class ogb
extends nzd
implements ActionListener {
    nvt bwdk;
    nnh bxap = null;
    private nwf bxbj;
    private ogl bxbk = null;
    SFAnimatedMeshObjectClient bwsw;
    private nwf bxbl;
    private nzt bxbm;
    nyc bxbn;
    nyc bxbo;
    private nyf bxbp;
    nzt bxbq;
    private nwf bxbr;
    nxx bxbs;
    nxx bxbt;
    private JButton bxbu = new JButton("Add Specialeffect");
    private JButton bxbv = new JButton("Refresh List");
    private JButton bwxo = new JButton("Play");
    private Dimension bwbt = new Dimension(650, 450);
    ogn bxar;
    oel bxas;
    nyc bxbw;
    nzt bxbx;

    public ogb(nvt nvt2, nnh nnh2, SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        this.bwdk = nvt2;
        this.bxap = nnh2;
        this.bwsw = sFAnimatedMeshObjectClient;
        this.bxbk = new ogl(this);
        this.bxar = new ogn(this);
        this.bxas = new oel(this);
        this.setTitle("Animation State Properties");
        this.setPreferredSize(this.bwbt);
        this.setMinimumSize(this.bwbt);
        this.setClosable(true);
        this.tjt();
        this.pack();
    }

    private void tjt() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel();
        BoxLayout boxLayout = new BoxLayout(jPanel2, 1);
        jPanel2.setLayout(boxLayout);
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        Object[] objectArray = nnk.soy();
        Arrays.sort(objectArray, String.CASE_INSENSITIVE_ORDER);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.bxbj = new nwf("State ID:", objectArray, nnk.dzk(this.bxap.soi()));
        jPanel4.add(this.bxbj);
        this.bwsw.gcl().btp(this.bxap.getSetName());
        Object[] objectArray2 = this.bwsw.gcl().sod();
        Arrays.sort(objectArray2, String.CASE_INSENSITIVE_ORDER);
        this.bxbl = new nwf("Set ID", objectArray2, this.bxap.getSetName());
        jPanel4.add(this.bxbl);
        jPanel2.add(jPanel4);
        JPanel jPanel5 = new JPanel(new FlowLayout(0));
        this.bxbq = new nzt("Speed", 0.0f, 5.0f, this.bxap.kps(), 2);
        this.bxbq.aab(new ogc(this));
        jPanel5.add(this.bxbq);
        this.bxbp = new nyf("Length (seconds)", Float.toString(this.bxap.sok()));
        jPanel5.add(this.bxbp);
        jPanel2.add(jPanel5);
        jPanel5 = new JPanel(new FlowLayout(0));
        this.bxbo = new nyc("Loop", this.bxap.isLooping());
        jPanel5.add(this.bxbo);
        this.bxbo.aaa(new ogd(this));
        this.bxbr = new nwf("Playback Type", (Object[])mgl.bkil, this.bxap.soo());
        jPanel5.add(this.bxbr);
        nyc nyc2 = new nyc("Remove Partial", this.bxap.som());
        this.bxbn = new nyc("Partial Animation", this.bxap.soj());
        jPanel5.add(this.bxbn);
        this.bxbn.aaa(new oge(this, nyc2));
        jPanel5.add(nyc2);
        nyc2.aaa(new ogf(this, nyc2));
        jPanel2.add(jPanel5);
        JPanel jPanel6 = new JPanel(new FlowLayout(0));
        this.bxbw = new nyc("Stop At Position", this.bxap.sor());
        jPanel6.add(this.bxbw);
        this.bxbw.aaa(new ogg(this, nyc2));
        this.bxbx = new nzt("Normalized Stop Position", 0.0f, 1.0f, this.bxap.soq(), 2);
        this.bxbx.aab(new ogh(this));
        jPanel6.add(this.bxbx);
        jPanel2.add(jPanel6);
        JPanel jPanel7 = new JPanel();
        jPanel7.setLayout(new BoxLayout(jPanel7, 0));
        this.bxbs = new nxx(new Object[0], "Chained States", true);
        this.bxbs.ebw(5);
        this.bxbs.aaa(this.bxbk);
        jPanel7.add(this.bxbs);
        this.tjv();
        JPanel jPanel8 = new JPanel();
        JPanel jPanel9 = new JPanel(new FlowLayout(0));
        BoxLayout boxLayout2 = new BoxLayout(jPanel8, 1);
        jPanel8.setLayout(boxLayout2);
        this.bxbt = new nxx(new Object[0], "Special Effects", true);
        this.bxbt.ebw(5);
        this.bxbt.aaa(this.bxbk);
        jPanel8.add(this.bxbt);
        this.bxbu.addActionListener(new ogi(this));
        jPanel9.add(this.bxbu);
        this.bxbv.addActionListener(new ogj(this));
        jPanel9.add(this.bxbv);
        jPanel8.add(jPanel9);
        jPanel7.add(jPanel8);
        jPanel2.add(jPanel7);
        this.tjw();
        this.bwxo.addActionListener(new ogk(this));
        jPanel3.add(this.bwxo);
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.bwhv.add(jPanel);
    }

    protected void acd(ActionEvent actionEvent) {
        nnf nnf2 = new nnf();
        nnf2.dyx(13);
        nnf2.setStartTime(0.0f);
        this.bxap.aac(nnf2);
        oec oec2 = new oec(this.bwdk, this.bwsw, this.bxap);
        oec2.aad(nnf2);
        this.bwdk.tdt().add(oec2);
        oec2.setVisible(true);
        this.tjw();
    }

    private void tjv() {
        if (this.bxap.sop() != null) {
            Object[] objectArray = new String[this.bxap.sop().length];
            int[] nArray = this.bxap.sop();
            for (int i = 0; i < nArray.length; ++i) {
                objectArray[i] = nnk.dzk(nArray[i]);
            }
            this.bxbs.ahp(objectArray);
            this.bxbs.repaint();
        }
    }

    void tjw() {
        if (this.bxap.sos() != null) {
            List list = this.bxap.sos();
            Object[] objectArray = new nnf[list.size()];
            int n = 0;
            for (nnf nnf2 : list) {
                objectArray[n] = nnf2;
                ++n;
            }
            this.bxbt.ahp(objectArray);
            this.bxbt.repaint();
        }
    }

    private void eci(int n) {
        int[] nArray = this.bxap.sop();
        int[] nArray2 = null;
        if (this.bxap.sop() != null) {
            nArray2 = new int[nArray.length + 1];
            System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
            nArray2[nArray.length] = n;
        } else {
            nArray2 = new int[]{n};
        }
        nArray = nArray2;
        Integer[] integerArray = new Integer[nArray.length];
        this.bxap.adg(nArray);
    }

    private void ecj(int n) {
        int[] nArray = this.bxap.sop();
        int[] nArray2 = null;
        if (nArray != null) {
            int n2;
            ArrayList arrayList = ner.rzj();
            for (n2 = 0; n2 < nArray.length; ++n2) {
                arrayList.add(new Integer(nArray[n2]));
            }
            arrayList.remove(n);
            nArray2 = new int[arrayList.size()];
            n2 = 0;
            for (Integer n3 : arrayList) {
                nArray2[n2] = n3;
                ++n2;
            }
        } else {
            return;
        }
        nArray = nArray2;
        this.bxap.adg(nArray);
    }

    @Override
    protected void tgg() {
        String string;
        Object object = this.bxbj.prk();
        if (object != null) {
            int n = nnk.btt((String)object);
            n = nnk.dzj(n);
            this.bxap.dyy(n);
        }
        if ((string = (String)this.bxbl.prk()) != null) {
            this.bxap.setSetName(string);
        } else {
            nhv.aav(0, this.getClass().getSimpleName(), "ApplyChanges() : SelIndex = -1!");
        }
        int n = this.bxbr.nlf();
        if (n != -1) {
            this.bxap.dza(n);
        }
        if (this.bxap.getSetName() == null) {
            this.bxap.setSetName(this.bwsw.gcl().sod()[0]);
        }
        this.tke();
    }

    public void tke() {
        double d = 0.0;
        String string = null;
        nnd nnd2 = this.bwsw.gcl();
        nnb nnb2 = null;
        string = this.bxap.getSetName();
        nnb2 = nnd2.btq(string);
        if (nnb2 != null && d < nnb2.getDuration()) {
            d = nnb2.getDuration();
        }
        this.bxap.ayo((float)d);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Add State")) {
            nhv.aav(0, this.getClass().getSimpleName(), "mousePressed() : Ja!");
            Object[] objectArray = nnk.soy();
            Arrays.sort(objectArray, String.CASE_INSENSITIVE_ORDER);
            nwf nwf2 = new nwf("Choose", objectArray, 0);
            int n = JOptionPane.showConfirmDialog(this.bwdk.tdt(), nwf2, "Add Chained State", 2);
            if (n == 0 && nwf2.prk() != null) {
                nhv.aav(0, this.getClass().getSimpleName(), "mousePressed() : Selected Item = " + String.valueOf(nwf2.prk()));
                this.eci(nnk.btt((String)nwf2.prk()));
                this.tjv();
            } else {
                nhv.aav(5, this.getClass().getSimpleName(), "mousePressed() : Selected Item = " + String.valueOf(nwf2.prk()));
            }
        } else if (actionEvent.getActionCommand().equals("Remove State")) {
            nhv.aav(0, this.getClass().getSimpleName(), "actionPerformed() : REMOVE");
            int n = this.bxbs.tfl();
            if (n != -1) {
                this.ecj(n);
                this.tjv();
            }
        } else if (actionEvent.getActionCommand().equals("Remove effect")) {
            nhv.aav(0, this.getClass().getSimpleName(), "actionPerformed() : Remove Effect");
            int n = this.bxbt.tfl();
            if (n != -1) {
                List list = this.bxap.sos();
                list.remove(n);
                this.tjw();
            } else {
                nhv.aav(0, this.getClass().getSimpleName(), "actionPerformed() : Nothing selected!");
            }
        }
    }

    void ace(ActionEvent actionEvent) {
        Object object;
        if (this.bxap.getSetName() == null) {
            String string = nnk.dzk(this.bxap.soi());
            JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "State [" + string + "] has invalid setname [null]!");
            return;
        }
        List list = this.bwsw.gcl().soc();
        boolean bl = false;
        for (nnb nnb2 : list) {
            if (!nnb2.ral().equalsIgnoreCase(this.bxap.getSetName())) continue;
            bl = true;
            break;
        }
        if (!bl) {
            object = nnk.dzk(this.bxap.soi());
            JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "State [" + (String)object + "] refers to non-existing set [" + this.bxap.getSetName() + "] !");
            return;
        }
        object = (enh)this.bwdk.aac(7425);
        ((SFMessageBase)object).bfa(this.bwsw.getGUID());
        ((SFMessageBase)object).aal(net.bowf);
        ((enh)object).pou = this.bxap.soi();
        this.bwdk.aaa((SFMessageBase)object);
    }
}

