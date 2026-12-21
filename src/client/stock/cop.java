// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public class cop {
    public static final boolean qlr = false;
    private Map qls = ner.rzk();
    private cnx qlt = null;
    private cnw qlu = new cnw();

    public cop() {
        this.qlu.setDefaultValues();
    }

    public Map gqf() {
        return this.qls;
    }

    public void aac(cnx cnx2) {
        assert (this.qlt == null);
        assert (cnx2 != null);
        this.qlt = cnx2;
    }

    public cnw goy() {
        return this.qlu;
    }

    public void aac(cnw cnw2) {
        this.qlu = cnw2;
    }

    public void aaa(cop cop2) {
        for (List list : this.qls.values()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                coc coc2 = (coc)list.get(i);
                cop2.aaa(coc2.gpj());
            }
        }
    }

    public void aaa(cnw cnw2, boolean bl, boolean bl2) {
        if (this.qlu.equals(cnw2)) {
            return;
        }
        if (bl) {
            if (this.qlu.gni() != cnw2.gni()) {
                this.aac(1, cnw2.gni(), bl2);
            }
            if (this.qlu.gnj() != cnw2.gnj()) {
                this.aac(2, cnw2.gnj(), bl2);
            }
            if (this.qlu.gnl() != cnw2.gnl()) {
                this.aac(4, cnw2.gnl(), bl2);
            }
            if (this.qlu.gnm() != cnw2.gnm()) {
                this.aac(5, cnw2.gnm(), bl2);
            }
            if (this.qlu.gnn() != cnw2.gnn()) {
                this.aac(6, cnw2.gnn(), bl2);
            }
        } else if (this.qlu.gnk() != cnw2.gnk()) {
            this.aac(3, cnw2.gnk(), bl2);
        }
    }

    public void aad(cnw cnw2) {
        if (this.qlu.equals(cnw2)) {
            return;
        }
        if (this.qlu.gni() != cnw2.gni()) {
            this.aac(1, cnw2.gni(), true);
        }
        if (this.qlu.gnl() != cnw2.gnl()) {
            this.aac(4, cnw2.gnl(), true);
        }
        if (this.qlu.gnn() != cnw2.gnn()) {
            this.aac(6, cnw2.gnn(), true);
        }
    }

    public void aaa(coc coc2) {
        if (coc2 == null) {
            nhv.aav(5, "SFStateMachine", "addOperationRule() OperationRule is null.");
            return;
        }
        int n = coc.aag(coc2.cfp(), coc2.gpe(), coc2.gpf());
        Integer n2 = new Integer(n);
        List list = (List)this.qls.get(n2);
        if (list == null) {
            list = ner.dwb(5);
            this.qls.put(n2, list);
        }
        if (list.contains(coc2)) {
            nhv.aav(5, "SFStateMachine", "addOperationRule() Rule has already been added to rules list.");
            nhv.aav(5, "SFStateMachine", "addOperationRule() " + String.valueOf(coc2));
            return;
        }
        list.add(coc2);
    }

    public void ade(int n, int n2) {
        boolean bl = this.aaf(this.qlt.ano(), n);
        this.aac(n, n2, bl);
    }

    private void aai(coa coa2) {
        int n = coc.aag(coa2.hdp, 0, 0);
        this.aaa(n, coa2);
        n = coc.aag(coa2.hdp, coa2.qjs, 0);
        this.aaa(n, coa2);
        n = coc.aag(coa2.hdp, 0, coa2.qjt);
        this.aaa(n, coa2);
        n = coc.aag(coa2.hdp, coa2.qjs, coa2.qjt);
        this.aaa(n, coa2);
    }

    private void aaa(int n, coa coa2) {
        Integer n2 = new Integer(n);
        List list = (List)this.qls.get(n2);
        if (list != null) {
            if (list.isEmpty()) {
                this.qls.remove(n2);
                return;
            }
            int n3 = list.size();
            for (int i = 0; i < n3; ++i) {
                coc coc2 = (coc)list.get(i);
                if (!coc2.aag(coa2)) continue;
                SFObjectStateConstants$OperationTypes[] sFObjectStateConstants$OperationTypesArray = coc2.gph();
                int n4 = sFObjectStateConstants$OperationTypesArray.length;
                for (int j = 0; j < n4; ++j) {
                    this.qlt.aaa(sFObjectStateConstants$OperationTypesArray[j], coa2);
                }
                SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray = coc2.gpi();
                if (sFObjectStateConstants$EventTypesArray == null) continue;
                int n5 = sFObjectStateConstants$EventTypesArray.length;
                for (n4 = 0; n4 < n5; ++n4) {
                    this.qlt.aaa(sFObjectStateConstants$EventTypesArray[n4]);
                }
            }
        }
    }

    private String add(int n, int n2) {
        return SFObjectStateConstants.add(n, n2);
    }

    private boolean aaf(boolean bl, int n) {
        if (bl) {
            switch (n) {
                case 3: 
                case 7: {
                    return true;
                }
            }
            return false;
        }
        switch (n) {
            case 1: 
            case 2: 
            case 4: 
            case 5: 
            case 6: {
                return true;
            }
        }
        return false;
    }

    private void aac(int n, int n2, boolean bl) {
        Object object;
        if (this.qlt.ano()) {
            // empty if block
        }
        int n3 = 0;
        switch (n) {
            case 1: {
                if (this.qlu.gni() == n2) {
                    return;
                }
                n3 = this.qlu.gni();
                this.qlu.bfp(n2);
                break;
            }
            case 2: {
                if (this.qlu.gnj() == n2) {
                    return;
                }
                n3 = this.qlu.gnj();
                this.qlu.bfq(n2);
                break;
            }
            case 3: {
                if (this.qlu.gnk() == n2) {
                    return;
                }
                n3 = this.qlu.gnk();
                this.qlu.bfr(n2);
                break;
            }
            case 4: {
                if (this.qlu.gnl() == n2) {
                    return;
                }
                n3 = this.qlu.gnl();
                this.qlu.bfs(n2);
                break;
            }
            case 5: {
                if (this.qlu.gnm() == n2) {
                    return;
                }
                n3 = this.qlu.gnm();
                this.qlu.bft(n2);
                break;
            }
            case 6: {
                css css2;
                if (this.qlu.gnn() == n2) {
                    return;
                }
                n3 = this.qlu.gnn();
                this.qlu.bfu(n2);
                if (n2 != 4 || !this.qlt.ano() || !((object = this.qlt.gmj()) instanceof css) || (css2 = (css)object).had() == null) break;
                css2.had().itk();
                break;
            }
            case 7: {
                if (this.qlu.gno() == n2) {
                    return;
                }
                n3 = this.qlu.gno();
                this.qlu.bfv(n2);
                break;
            }
            default: {
                nhv.aav(5, "SFStateMachine", "performStateChange() ModeType is invalid: " + n);
                assert (false);
                return;
            }
        }
        object = new coa();
        ((coa)object).hdp = n;
        ((coa)object).qjs = n3;
        ((coa)object).qjt = n2;
        ((coa)object).qju = bl;
        this.aai((coa)object);
        this.qlt.aaa(this.qlu.gnp(), ((coa)object).qju);
    }

    private void aah(int n, String string, String string2) {
    }
}

