// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JSeparator;
import javax.swing.tree.DefaultTreeModel;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;

public class hhn
extends hjq {
    private int hYn = 0;
    private String dcU = null;
    private Map hYo = null;
    private boolean hYp = false;
    private dux ResourceTree = hsj.bvJ();

    public hhn(fwq fwq2) {
        super(fwq2);
    }

    @Override
    public void init() {
        super.init();
        this.dSS.setCellRenderer(new gyq());
    }

    public void a(int n2, String string, Map map2, boolean bl2) {
        if (n2 <= 0) {
            dkh.c(5, "SFXMLPaperDollTreeView", "setPaperdollItemMap() ResourceType is invalid.");
            return;
        }
        if (map2 == null) {
            dkh.c(5, "SFXMLPaperDollTreeView", "setPaperdollItemMap() PaperdollItemMap is null.");
            return;
        }
        this.hYn = n2;
        this.dcU = string;
        this.hYo = map2;
        this.hYp = bl2;
        this.imA.actionPerformed(null);
    }

    @Override
    protected DefaultTreeModel Mb() {
        this.imx = this.hYp ? new og(16, 0, "PaperdollNPCNodes") : new og(16, 0, "PaperdollNodes");
        if (this.hYo == null) {
            DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.imx);
            return defaultTreeModel;
        }
        ArrayList arrayList = kvs.cgy();
        for (kzt kzt2 : this.hYo.values()) {
            og og2 = this.d(kzt2);
            arrayList.add(og2);
        }
        Collections.sort(arrayList);
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            this.imx.add((og)arrayList.get(i2));
        }
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.imx);
        return defaultTreeModel;
    }

    @Override
    protected JPopupMenu Mc() {
        JPopupMenu jPopupMenu = super.Mc();
        jPopupMenu.add(new JSeparator());
        this.imC = new hwr(this, "Add Node");
        hwn hwn2 = new hwn(this, "Create NodeCopy");
        this.imD = new hwm(this, "Delete Node");
        hwp hwp2 = new hwp(this, "Save PaperdollTree");
        hwo hwo2 = new hwo(this, "Save All PaperdollTrees");
        hwu hwu2 = new hwu(this, "Select PaperdollItemMap");
        hwt hwt2 = new hwt(this, "Send PaperdollMessage");
        hwx hwx2 = new hwx(this, "Copy to other PaperdollMap");
        jPopupMenu.add(this.imC);
        jPopupMenu.add(hwn2);
        jPopupMenu.add(this.imF);
        jPopupMenu.addSeparator();
        jPopupMenu.add(hwu2);
        jPopupMenu.add(hwo2);
        jPopupMenu.add(hwp2);
        jPopupMenu.addSeparator();
        jPopupMenu.add(hwt2);
        jPopupMenu.add(hwx2);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.imD);
        return jPopupMenu;
    }

    private sd bpU() {
        cc cc2 = new cc();
        cc2.p(0);
        cc2.a(new String[]{"dds\\texture_of_doom_01.dds"});
        ksa ksa2 = new ksa();
        ksa2.dt(false);
        ksa2.p(0);
        ksa2.setShaderName("ShaderDefault.xml");
        sd sd2 = new sd();
        sd2.a(SFPaperdollConstants$MaterialPriorityLevels.HEAD_NAKED);
        sd2.b(cc2);
        sd2.a(ksa2);
        return sd2;
    }

    private jie a(SFMeshItem$MeshItemTypes sFMeshItem$MeshItemTypes) {
        jie jie2;
        assert (sFMeshItem$MeshItemTypes != null);
        jie jie3 = null;
        switch (sFMeshItem$MeshItemTypes) {
            case ATTACHED_MESHITEM: {
                jie2 = new gxi();
                ((gxi)jie2).a(SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_ROBE_HOOD);
                ((gxi)jie2).setAttachPointName("AttachPoint_Engine");
                ((gxi)jie2).setFileName("NULL");
                jie3 = jie2;
                break;
            }
            case DUMMY_MESHITEM: {
                jie2 = new hdh();
                ((hdh)jie2).a(SFPaperdollConstants$DummyMeshPriorityLevels.VISUAL_FEATURE);
                jie3 = jie2;
                break;
            }
            case SUBSET_MESHITEM: {
                jie2 = new cca();
                ((cca)jie2).a(SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_BODY);
                ((cca)jie2).setFileName("NULL");
                jie3 = jie2;
                break;
            }
            default: {
                dkh.c(5, "SFXMLPaperDollTreeView", "createDefaultMeshItem() Invalid meshitemtype provided: " + (Object)((Object)sFMeshItem$MeshItemTypes));
                assert (false);
                return null;
            }
        }
        jie3.dK(0);
        jie2 = new sd[]{this.bpU()};
        jie3.a((sd[])jie2);
        return jie3;
    }

    private kzt bpV() {
        kzt kzt2 = new kzt();
        kzt2.a(new jie[]{this.a(SFMeshItem$MeshItemTypes.SUBSET_MESHITEM)});
        return kzt2;
    }

    private foz bpW() {
        foz foz2 = new foz();
        foz2.a(new jie[]{this.a(SFMeshItem$MeshItemTypes.SUBSET_MESHITEM)});
        return foz2;
    }

    private og c(sd sd2) {
        assert (sd2 != null);
        assert (sd2.mZ() != null);
        assert (sd2.na() != null);
        return new og(8, sd2);
    }

    private og d(jie jie2) {
        assert (jie2 != null);
        assert (jie2.bQl() != null);
        og og2 = null;
        switch (jie2.bQk()) {
            case ATTACHED_MESHITEM: {
                og2 = new og(2, jie2);
                break;
            }
            case DUMMY_MESHITEM: {
                og2 = new og(3, jie2);
                break;
            }
            case SUBSET_MESHITEM: {
                og2 = new og(22, jie2);
                break;
            }
            default: {
                dkh.c(5, "SFXMLPaperDollTreeView", "createMeshNode() Invalid meshitemtype provided: " + (Object)((Object)jie2.bQk()));
                assert (false);
                return null;
            }
        }
        sd[] sdArray = jie2.bQl();
        int n2 = sdArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            assert (sdArray[i2] != null);
            assert (sdArray[i2].mZ() != null);
            assert (sdArray[i2].na() != null);
            og og3 = this.c(sdArray[i2]);
            og2.add(og3);
        }
        return og2;
    }

    private void a(og og2, kzt kzt2) {
        assert (og2 != null);
        assert (kzt2 != null);
        assert (kzt2.cjh() != null);
        jie[] jieArray = kzt2.cjh();
        for (int i2 = 0; i2 < jieArray.length; ++i2) {
            og og3 = this.d(jieArray[i2]);
            og2.add(og3);
        }
    }

    private og d(kzt kzt2) {
        assert (kzt2 != null);
        assert (kzt2.cjh() != null);
        og og2 = null;
        String string = kzt2.aSr();
        og2 = this.hYp ? new og(11, kzt2.br(), string, kzt2) : new og(10, kzt2.br(), string, kzt2);
        this.a(og2, kzt2);
        return og2;
    }

    private String[] bpX() {
        Object object;
        Iterator iterator = hsj.bwe().values().iterator();
        ArrayList arrayList = kvs.Il(2);
        while (iterator.hasNext()) {
            object = iterator.next();
            if (!(object instanceof String)) continue;
            arrayList.add(object);
        }
        Collections.sort(arrayList);
        object = new String[arrayList.size()];
        arrayList.toArray((T[])object);
        return object;
    }

    private void b(String string, Map map2, boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'");
        stringBuilder.append(string);
        stringBuilder.append("' could not be saved\n");
        stringBuilder.append("Mismatching # of materials and shaders found:\n\n");
        boolean bl3 = false;
        if (bl3) {
            JOptionPane.showMessageDialog(this, stringBuilder.toString(), "PaperdollItemMap could not be saved", 0);
            return;
        }
        this.Wu.b(string, map2, bl2);
    }

    static /* synthetic */ dux a(hhn hhn2) {
        return hhn2.ResourceTree;
    }

    static /* synthetic */ boolean b(hhn hhn2) {
        return hhn2.hYp;
    }

    static /* synthetic */ Map c(hhn hhn2) {
        return hhn2.hYo;
    }

    static /* synthetic */ jie a(hhn hhn2, SFMeshItem$MeshItemTypes sFMeshItem$MeshItemTypes) {
        return hhn2.a(sFMeshItem$MeshItemTypes);
    }

    static /* synthetic */ og a(hhn hhn2, jie jie2) {
        return hhn2.d(jie2);
    }

    static /* synthetic */ sd d(hhn hhn2) {
        return hhn2.bpU();
    }

    static /* synthetic */ og a(hhn hhn2, sd sd2) {
        return hhn2.c(sd2);
    }

    static /* synthetic */ kzt e(hhn hhn2) {
        return hhn2.bpV();
    }

    static /* synthetic */ og a(hhn hhn2, kzt kzt2) {
        return hhn2.d(kzt2);
    }

    static /* synthetic */ foz f(hhn hhn2) {
        return hhn2.bpW();
    }

    static /* synthetic */ int g(hhn hhn2) {
        return hhn2.hYn;
    }

    static /* synthetic */ String h(hhn hhn2) {
        return hhn2.dcU;
    }

    static /* synthetic */ void a(hhn hhn2, String string, Map map2, boolean bl2) {
        hhn2.b(string, map2, bl2);
    }

    static /* synthetic */ String[] i(hhn hhn2) {
        return hhn2.bpX();
    }
}

