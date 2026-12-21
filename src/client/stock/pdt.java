// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;

public class pdt
extends nzd {
    private afm gqd;
    SFPhysicalObject ajmn;
    private Dimension bwny = new Dimension(400, 350);
    nzt bzpx = new nzt("Value", 0.0f, 100.0f, 50.0f, 2, false);
    nzt bzpy = new nzt("MaxValue", 0.0f, 100.0f, 50.0f, 2, false);
    nzt bzpz = new nzt("MaxMaxValue", 0.0f, 100.0f, 50.0f, 2, false);
    nzt bzqa = new nzt("MinValue", 0.0f, 100.0f, 50.0f, 2, false);
    nyc bzqb;
    nym bzqc;

    public pdt(afm afm2, SFPhysicalObject sFPhysicalObject) {
        this.gqd = afm2;
        this.ajmn = sFPhysicalObject;
        this.setTitle("Modify Attribute: " + this.gqd.anh());
        this.setClosable(true);
        this.setResizable(false);
        this.setPreferredSize(this.bwny);
        if (this.gqd instanceof aga) {
            this.txb();
        } else if (this.gqd instanceof afu) {
            this.txa();
        } else if (this.gqd instanceof agi) {
            this.txc();
        } else if (this.gqd instanceof afs) {
            this.txd();
        }
        this.pack();
    }

    private void txa() {
        if (this.gqd instanceof afu) {
            afu afu2 = (afu)this.gqd;
            this.bzpx.azw(((afu)this.gqd).aom());
            this.bzpx.aab(new pdu(this, afu2));
            JPanel jPanel = new JPanel(new FlowLayout(2));
            jPanel.add(this.bzpx);
            this.bwhv.add(jPanel);
        }
    }

    private void txb() {
        if (this.gqd instanceof aga) {
            aga aga2 = (aga)this.gqd;
            int n = SFAttributeTypes.aan(this.gqd.getType(), 0);
            int n2 = SFAttributeTypes.aan(n, 2);
            int n3 = SFAttributeTypes.aan(n, 4);
            int n4 = SFAttributeTypes.aan(n, 1);
            JPanel jPanel = new JPanel(new FlowLayout(2));
            this.bzpx.azw(((afu)this.gqd).aom());
            jPanel.add(this.bzpx);
            this.bzpx.azw(aga2.aom());
            this.bzpx.aab(new pdv(this, aga2));
            jPanel.add(this.bzpx);
            this.bzpy.azw(this.ajmn.gvx().adf(n2));
            this.bzpy.aab(new pdw(this, n2));
            jPanel.add(this.bzpy);
            this.bzpz.azw(this.ajmn.gvx().adf(n3));
            this.bzpz.aab(new pdx(this, n3));
            jPanel.add(this.bzpz);
            this.bzqa.azw(this.ajmn.gvx().adf(n4));
            this.bzqa.aab(new pdy(this, n4));
            jPanel.add(this.bzqa);
            this.bwhv.add(jPanel);
        }
    }

    private void txc() {
        if (this.gqd instanceof agi) {
            agi agi2 = (agi)this.gqd;
            this.bzqc = new nym("String value", agi2.aqc());
            this.bzqc.addKeyListener(new pdz(this, agi2));
            JPanel jPanel = new JPanel(new FlowLayout(2));
            jPanel.add(this.bzqc);
            jPanel.add(new JLabel("You must press Enter to Commit String changes!"));
            this.bwhv.add(jPanel);
        }
    }

    private void txd() {
        if (this.gqd instanceof afs) {
            afs afs2 = (afs)this.gqd;
            this.bzqb = new nyc("Enabled", afs2.aoa());
            this.bzqb.aac(new pea(this, afs2));
            JPanel jPanel = new JPanel(new FlowLayout(2));
            jPanel.add(this.bzqb);
            this.bwhv.add(jPanel);
        }
    }

    @Override
    protected void tgg() {
        if (this.gqd instanceof afu) {
            afu afu2 = (afu)this.gqd;
            afu2.aak(this.bzpx.cod());
        } else if (this.gqd instanceof afs) {
            afs afs2 = (afs)this.gqd;
            afs2.acc(this.bzqb.tfp());
        } else if (this.gqd instanceof agi) {
            agi agi2 = (agi)this.gqd;
            agi2.ach(this.bzqc.ter());
        } else if (this.gqd instanceof aga) {
            aga aga2 = (aga)this.gqd;
            int n = SFAttributeTypes.aan(this.gqd.getType(), 0);
            int n2 = SFAttributeTypes.aan(n, 2);
            int n3 = SFAttributeTypes.aan(n, 4);
            int n4 = SFAttributeTypes.aan(n, 1);
            aga2.aak(this.bzpx.cod());
            afu afu3 = this.ajmn.gvx().adb(n2);
            if (afu3 != null) {
                afu3.aak(this.bzpy.cod());
            }
            if ((afu3 = this.ajmn.gvx().adb(n3)) != null) {
                afu3.aak(this.bzpz.cod());
            }
            if ((afu3 = this.ajmn.gvx().adb(n4)) != null) {
                afu3.aak(this.bzqa.cod());
            }
        }
    }
}

