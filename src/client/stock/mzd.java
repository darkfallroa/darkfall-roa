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
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class mzd
extends nbu {
    int nqc = 0;
    String bnth = null;
    Map bofe = null;
    boolean boff = false;
    SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public mzd(mxm mxm2) {
        super(mxm2);
    }

    @Override
    public void ack() {
        super.ack();
        this.bolh.setCellRenderer(new mwt());
    }

    public void aaa(int n, String string, Map map2, boolean bl) {
        if (n <= 0) {
            nhv.aav(5, "SFXMLPaperDollTreeView", "setPaperdollItemMap() ResourceType is invalid.");
            return;
        }
        if (map2 == null) {
            nhv.aav(5, "SFXMLPaperDollTreeView", "setPaperdollItemMap() PaperdollItemMap is null.");
            return;
        }
        this.nqc = n;
        this.bnth = string;
        this.bofe = map2;
        this.boff = bl;
        this.boln.actionPerformed(null);
    }

    @Override
    protected DefaultTreeModel rul() {
        this.bolj = this.boff ? new mys(16, 0, "PaperdollNPCNodes") : new mys(16, 0, "PaperdollNodes");
        if (this.bofe == null) {
            DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.bolj);
            return defaultTreeModel;
        }
        ArrayList arrayList = ner.rzj();
        for (cpo cpo2 : this.bofe.values()) {
            mys mys2 = this.aad(cpo2);
            arrayList.add(mys2);
        }
        Collections.sort(arrayList);
        for (int i = 0; i < arrayList.size(); ++i) {
            this.bolj.add((mys)arrayList.get(i));
        }
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(this.bolj);
        return defaultTreeModel;
    }

    @Override
    protected JPopupMenu rum() {
        JPopupMenu jPopupMenu = super.rum();
        jPopupMenu.add(new JSeparator());
        this.bols = new mze(this, "Add Node");
        mzf mzf2 = new mzf(this, "Create NodeCopy");
        this.bolt = new mzg(this, "Delete Node");
        mzh mzh2 = new mzh(this, "Save PaperdollTree");
        mzi mzi2 = new mzi(this, "Save All PaperdollTrees");
        mzj mzj2 = new mzj(this, "Select PaperdollItemMap");
        mzk mzk2 = new mzk(this, "Send PaperdollMessage");
        mzl mzl2 = new mzl(this, "Copy to other PaperdollMap");
        jPopupMenu.add(this.bols);
        jPopupMenu.add(mzf2);
        jPopupMenu.add(this.bolv);
        jPopupMenu.addSeparator();
        jPopupMenu.add(mzj2);
        jPopupMenu.add(mzi2);
        jPopupMenu.add(mzh2);
        jPopupMenu.addSeparator();
        jPopupMenu.add(mzk2);
        jPopupMenu.add(mzl2);
        jPopupMenu.addSeparator();
        jPopupMenu.add(this.bolt);
        return jPopupMenu;
    }

    cpj rwr() {
        cpi cpi2 = new cpi();
        cpi2.bgu(0);
        cpi2.aar(new String[]{"dds\\texture_of_doom_01.dds"});
        cpz cpz2 = new cpz();
        cpz2.aob(false);
        cpz2.bgu(0);
        cpz2.setShaderName("ShaderDefault.xml");
        cpj cpj2 = new cpj();
        cpj2.aaa(SFPaperdollConstants$MaterialPriorityLevels.HEAD_NAKED);
        cpj2.aab(cpi2);
        cpj2.aaa(cpz2);
        return cpj2;
    }

    SFMeshItem aaa(SFMeshItem$MeshItemTypes sFMeshItem$MeshItemTypes) {
        SFMeshItem sFMeshItem;
        assert (sFMeshItem$MeshItemTypes != null);
        SFMeshItem sFMeshItem2 = null;
        switch (sFMeshItem$MeshItemTypes) {
            case ATTACHED_MESHITEM: {
                sFMeshItem = new cox();
                ((cox)sFMeshItem).aaa(SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_ROBE_HOOD);
                ((cox)sFMeshItem).setAttachPointName("AttachPoint_Engine");
                ((cox)sFMeshItem).anw("NULL");
                sFMeshItem2 = sFMeshItem;
                break;
            }
            case DUMMY_MESHITEM: {
                sFMeshItem = new cpd();
                ((cpd)sFMeshItem).aaa(SFPaperdollConstants$DummyMeshPriorityLevels.VISUAL_FEATURE);
                sFMeshItem2 = sFMeshItem;
                break;
            }
            case SUBSET_MESHITEM: {
                sFMeshItem = new cqb();
                ((cqb)sFMeshItem).aaa(SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_BODY);
                ((cqb)sFMeshItem).aoe("NULL");
                sFMeshItem2 = sFMeshItem;
                break;
            }
            default: {
                nhv.aav(5, "SFXMLPaperDollTreeView", "createDefaultMeshItem() Invalid meshitemtype provided: " + String.valueOf((Object)sFMeshItem$MeshItemTypes));
                assert (false);
                return null;
            }
        }
        sFMeshItem2.bgv(0);
        sFMeshItem = new cpj[]{this.rwr()};
        sFMeshItem2.aaa((cpj[])sFMeshItem);
        return sFMeshItem2;
    }

    cpo rws() {
        cpo cpo2 = new cpo();
        cpo2.aaa(new SFMeshItem[]{this.aaa(SFMeshItem$MeshItemTypes.SUBSET_MESHITEM)});
        return cpo2;
    }

    cpq rwt() {
        cpq cpq2 = new cpq();
        cpq2.aaa(new SFMeshItem[]{this.aaa(SFMeshItem$MeshItemTypes.SUBSET_MESHITEM)});
        return cpq2;
    }

    mys aaf(cpj cpj2) {
        assert (cpj2 != null);
        assert (cpj2.grf() != null);
        assert (cpj2.grg() != null);
        return new mys(8, cpj2);
    }

    mys aaf(SFMeshItem sFMeshItem) {
        assert (sFMeshItem != null);
        assert (sFMeshItem.grm() != null);
        mys mys2 = null;
        switch (sFMeshItem.grk()) {
            case ATTACHED_MESHITEM: {
                mys2 = new mys(2, sFMeshItem);
                break;
            }
            case DUMMY_MESHITEM: {
                mys2 = new mys(3, sFMeshItem);
                break;
            }
            case SUBSET_MESHITEM: {
                mys2 = new mys(22, sFMeshItem);
                break;
            }
            default: {
                nhv.aav(5, "SFXMLPaperDollTreeView", "createMeshNode() Invalid meshitemtype provided: " + String.valueOf((Object)sFMeshItem.grk()));
                assert (false);
                return null;
            }
        }
        cpj[] cpjArray = sFMeshItem.grm();
        int n = cpjArray.length;
        for (int i = 0; i < n; ++i) {
            assert (cpjArray[i] != null);
            assert (cpjArray[i].grf() != null);
            assert (cpjArray[i].grg() != null);
            mys mys3 = this.aaf(cpjArray[i]);
            mys2.add(mys3);
        }
        return mys2;
    }

    private void aaa(mys mys2, cpo cpo2) {
        assert (mys2 != null);
        assert (cpo2 != null);
        assert (cpo2.gsg() != null);
        SFMeshItem[] sFMeshItemArray = cpo2.gsg();
        for (int i = 0; i < sFMeshItemArray.length; ++i) {
            mys mys3 = this.aaf(sFMeshItemArray[i]);
            mys2.add(mys3);
        }
    }

    mys aad(cpo cpo2) {
        assert (cpo2 != null);
        assert (cpo2.gsg() != null);
        mys mys2 = null;
        String string = cpo2.gsi();
        mys2 = this.boff ? new mys(11, cpo2.getResourceType(), string, cpo2) : new mys(10, cpo2.getResourceType(), string, cpo2);
        this.aaa(mys2, cpo2);
        return mys2;
    }

    String[] rwu() {
        Object object;
        Iterator iterator = SFGamelogicInfo.scs().values().iterator();
        ArrayList arrayList = ner.dwb(2);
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

    void aab(String string, Map map2, boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("'");
        stringBuilder.append(string);
        stringBuilder.append("' could not be saved\n");
        stringBuilder.append("Mismatching # of materials and shaders found:\n\n");
        boolean bl2 = false;
        if (bl2) {
            JOptionPane.showMessageDialog(this, stringBuilder.toString(), "PaperdollItemMap could not be saved", 0);
            return;
        }
        this.bnxs.aab(string, map2, bl);
    }
}

