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
import spenefett.gamelogic.message.SFMessageBase;

public class jyc
extends dqj
implements ActionListener {
    private frh fx;
    private hb hoY = null;
    private ahb jVe;
    private lpm jVf = null;
    private igg cBI;
    private ahb jVg;
    private lke jVh;
    private dwq jVi;
    private dwq jVj;
    private cj jVk;
    private lke jVl;
    private ahb jVm;
    private lpf jVn;
    private lpf jVo;
    private JButton jVp = new JButton("Add Specialeffect");
    private JButton jVq = new JButton("Refresh List");
    private JButton eBh = new JButton("Play");
    private Dimension aks = new Dimension(650, 450);
    private eiv hpa;
    private jsq hpb;
    private dwq jVr;
    private lke jVs;

    public jyc(frh frh2, hb hb2, igg igg2) {
        this.fx = frh2;
        this.hoY = hb2;
        this.cBI = igg2;
        this.jVf = new lpm(this);
        this.hpa = new eiv(this);
        this.hpb = new jsq(this);
        this.setTitle("Animation State Properties");
        this.setPreferredSize(this.aks);
        this.setMinimumSize(this.aks);
        this.setClosable(true);
        this.bez();
        this.pack();
    }

    private void bez() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel();
        BoxLayout boxLayout = new BoxLayout(jPanel2, 1);
        jPanel2.setLayout(boxLayout);
        JPanel jPanel3 = new JPanel(new FlowLayout(0));
        Object[] objectArray = byg.Zp();
        Arrays.sort(objectArray, String.CASE_INSENSITIVE_ORDER);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        this.jVe = new ahb("State ID:", objectArray, byg.ku(this.hoY.fk()));
        jPanel4.add(this.jVe);
        this.cBI.bEc().dr(this.hoY.getSetName());
        Object[] objectArray2 = this.cBI.bEc().HX();
        Arrays.sort(objectArray2, String.CASE_INSENSITIVE_ORDER);
        this.jVg = new ahb("Set ID", objectArray2, this.hoY.getSetName());
        jPanel4.add(this.jVg);
        jPanel2.add(jPanel4);
        JPanel jPanel5 = new JPanel(new FlowLayout(0));
        this.jVl = new lke("Speed", 0.0f, 5.0f, this.hoY.dP(), 2);
        this.jVl.a(new ctr(this));
        jPanel5.add(this.jVl);
        this.jVk = new cj("Length (seconds)", Float.toString(this.hoY.fl()));
        jPanel5.add(this.jVk);
        jPanel2.add(jPanel5);
        jPanel5 = new JPanel(new FlowLayout(0));
        this.jVj = new dwq("Loop", this.hoY.isLooping());
        jPanel5.add(this.jVj);
        this.jVj.addChangeListener(new cto(this));
        this.jVm = new ahb("Playback Type", (Object[])fn.jp, this.hoY.fp());
        jPanel5.add(this.jVm);
        dwq dwq2 = new dwq("Remove Partial", this.hoY.fn());
        this.jVi = new dwq("Partial Animation", this.hoY.isPartial());
        jPanel5.add(this.jVi);
        this.jVi.addChangeListener(new ctm(this, dwq2));
        jPanel5.add(dwq2);
        dwq2.addChangeListener(new ctk(this, dwq2));
        jPanel2.add(jPanel5);
        JPanel jPanel6 = new JPanel(new FlowLayout(0));
        this.jVr = new dwq("Stop At Position", this.hoY.fs());
        jPanel6.add(this.jVr);
        this.jVr.addChangeListener(new cti(this, dwq2));
        this.jVs = new lke("Normalized Stop Position", 0.0f, 1.0f, this.hoY.fr(), 2);
        this.jVs.a(new cth(this));
        jPanel6.add(this.jVs);
        jPanel2.add(jPanel6);
        JPanel jPanel7 = new JPanel();
        jPanel7.setLayout(new BoxLayout(jPanel7, 0));
        this.jVn = new lpf(new Object[0], "Chained States", true);
        this.jVn.setVisibleRowCount(5);
        this.jVn.b(this.jVf);
        jPanel7.add(this.jVn);
        this.beB();
        JPanel jPanel8 = new JPanel();
        JPanel jPanel9 = new JPanel(new FlowLayout(0));
        BoxLayout boxLayout2 = new BoxLayout(jPanel8, 1);
        jPanel8.setLayout(boxLayout2);
        this.jVo = new lpf(new Object[0], "Special Effects", true);
        this.jVo.setVisibleRowCount(5);
        this.jVo.b(this.jVf);
        jPanel8.add(this.jVo);
        this.jVp.addActionListener(new cte(this));
        jPanel9.add(this.jVp);
        this.jVq.addActionListener(new ctd(this));
        jPanel9.add(this.jVq);
        jPanel8.add(jPanel9);
        jPanel7.add(jPanel8);
        jPanel2.add(jPanel7);
        this.beC();
        this.eBh.addActionListener(new ctb(this));
        jPanel3.add(this.eBh);
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "South");
        this.ezQ.add(jPanel);
    }

    protected void cN(ActionEvent actionEvent) {
        eyb eyb2 = new eyb();
        eyb2.rV(13);
        eyb2.setStartTime(0.0f);
        this.hoY.a(eyb2);
        ebg ebg2 = new ebg(this.fx, this.cBI, this.hoY);
        ebg2.c(eyb2);
        this.fx.aVC().add(ebg2);
        ebg2.setVisible(true);
        this.beC();
    }

    private void beB() {
        if (this.hoY.fq() != null) {
            Object[] objectArray = new String[this.hoY.fq().length];
            int[] nArray = this.hoY.fq();
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                objectArray[i2] = byg.ku(nArray[i2]);
            }
            this.jVn.setListData(objectArray);
            this.jVn.repaint();
        }
    }

    private void beC() {
        if (this.hoY.ft() != null) {
            List list = this.hoY.ft();
            Object[] objectArray = new eyb[list.size()];
            int n2 = 0;
            for (eyb eyb2 : list) {
                objectArray[n2] = eyb2;
                ++n2;
            }
            this.jVo.setListData(objectArray);
            this.jVo.repaint();
        }
    }

    private void wk(int n2) {
        int[] nArray = this.hoY.fq();
        int[] nArray2 = null;
        if (this.hoY.fq() != null) {
            nArray2 = new int[nArray.length + 1];
            System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
            nArray2[nArray.length] = n2;
        } else {
            nArray2 = new int[]{n2};
        }
        nArray = nArray2;
        Integer[] integerArray = new Integer[nArray.length];
        this.hoY.c(nArray);
    }

    private void wl(int n2) {
        int[] nArray = this.hoY.fq();
        int[] nArray2 = null;
        if (nArray != null) {
            int n3;
            ArrayList arrayList = kvs.cgy();
            for (n3 = 0; n3 < nArray.length; ++n3) {
                arrayList.add(new Integer(nArray[n3]));
            }
            arrayList.remove(n2);
            nArray2 = new int[arrayList.size()];
            n3 = 0;
            for (Integer n4 : arrayList) {
                nArray2[n3] = n4;
                ++n3;
            }
        } else {
            return;
        }
        nArray = nArray2;
        this.hoY.c(nArray);
    }

    @Override
    protected void qx() {
        String string;
        Object object = this.jVe.getSelectedItem();
        if (object != null) {
            int n2 = byg.eL((String)object);
            n2 = byg.kt(n2);
            this.hoY.ae(n2);
        }
        if ((string = (String)this.jVg.getSelectedItem()) != null) {
            this.hoY.setSetName(string);
        } else {
            dkh.c(0, this.getClass().getSimpleName(), "ApplyChanges() : SelIndex = -1!");
        }
        int n3 = this.jVm.getSelectedIndex();
        if (n3 != -1) {
            this.hoY.ag(n3);
        }
        if (this.hoY.getSetName() == null) {
            this.hoY.setSetName(this.cBI.bEc().HX()[0]);
        }
        this.beK();
    }

    public void beK() {
        double d2 = 0.0;
        String string = null;
        bbo bbo2 = this.cBI.bEc();
        bfq bfq2 = null;
        string = this.hoY.getSetName();
        bfq2 = bbo2.ds(string);
        if (bfq2 != null && d2 < bfq2.getDuration()) {
            d2 = bfq2.getDuration();
        }
        this.hoY.F((float)d2);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Add State")) {
            dkh.c(0, this.getClass().getSimpleName(), "mousePressed() : Ja!");
            Object[] objectArray = byg.Zp();
            Arrays.sort(objectArray, String.CASE_INSENSITIVE_ORDER);
            ahb ahb2 = new ahb("Choose", objectArray, 0);
            int n2 = JOptionPane.showConfirmDialog(this.fx.aVC(), ahb2, "Add Chained State", 2);
            if (n2 == 0 && ahb2.getSelectedItem() != null) {
                dkh.c(0, this.getClass().getSimpleName(), "mousePressed() : Selected Item = " + ahb2.getSelectedItem());
                this.wk(byg.eL((String)ahb2.getSelectedItem()));
                this.beB();
            } else {
                dkh.c(5, this.getClass().getSimpleName(), "mousePressed() : Selected Item = " + ahb2.getSelectedItem());
            }
        } else if (actionEvent.getActionCommand().equals("Remove State")) {
            dkh.c(0, this.getClass().getSimpleName(), "actionPerformed() : REMOVE");
            int n3 = this.jVn.coW();
            if (n3 != -1) {
                this.wl(n3);
                this.beB();
            }
        } else if (actionEvent.getActionCommand().equals("Remove effect")) {
            dkh.c(0, this.getClass().getSimpleName(), "actionPerformed() : Remove Effect");
            int n4 = this.jVo.coW();
            if (n4 != -1) {
                List list = this.hoY.ft();
                list.remove(n4);
                this.beC();
            } else {
                dkh.c(0, this.getClass().getSimpleName(), "actionPerformed() : Nothing selected!");
            }
        }
    }

    private void cO(ActionEvent actionEvent) {
        Object object;
        if (this.hoY.getSetName() == null) {
            String string = byg.ku(this.hoY.fk());
            JOptionPane.showInternalMessageDialog(this.fx.aVC(), "State [" + string + "] has invalid setname [null]!");
            return;
        }
        List list = this.cBI.bEc().HW();
        boolean bl2 = false;
        for (bfq bfq2 : list) {
            if (!bfq2.Lv().equalsIgnoreCase(this.hoY.getSetName())) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            object = byg.ku(this.hoY.fk());
            JOptionPane.showInternalMessageDialog(this.fx.aVC(), "State [" + (String)object + "] refers to non-existing set [" + this.hoY.getSetName() + "] !");
            return;
        }
        object = (jgp)this.fx.g(7425);
        ((SFMessageBase)object).hD(this.cBI.getGUID());
        ((SFMessageBase)object).l(bvd.cUO);
        ((jgp)object).jzv = this.hoY.fk();
        this.fx.a((SFMessageBase)object);
    }

    static /* synthetic */ lke a(jyc jyc2) {
        return jyc2.jVl;
    }

    static /* synthetic */ hb b(jyc jyc2) {
        return jyc2.hoY;
    }

    static /* synthetic */ dwq c(jyc jyc2) {
        return jyc2.jVj;
    }

    static /* synthetic */ dwq d(jyc jyc2) {
        return jyc2.jVi;
    }

    static /* synthetic */ dwq e(jyc jyc2) {
        return jyc2.jVr;
    }

    static /* synthetic */ lke f(jyc jyc2) {
        return jyc2.jVs;
    }

    static /* synthetic */ void g(jyc jyc2) {
        jyc2.beC();
    }

    static /* synthetic */ void a(jyc jyc2, ActionEvent actionEvent) {
        jyc2.cO(actionEvent);
    }

    static /* synthetic */ lpf h(jyc jyc2) {
        return jyc2.jVn;
    }

    static /* synthetic */ eiv i(jyc jyc2) {
        return jyc2.hpa;
    }

    static /* synthetic */ lpf j(jyc jyc2) {
        return jyc2.jVo;
    }

    static /* synthetic */ jsq k(jyc jyc2) {
        return jyc2.hpb;
    }

    static /* synthetic */ frh l(jyc jyc2) {
        return jyc2.fx;
    }

    static /* synthetic */ igg m(jyc jyc2) {
        return jyc2.cBI;
    }
}

