// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dyu
implements dxe {
    private dxg aakm = null;
    private final dys aapg = new dys();
    private final dyt aaph = new dyt();
    private final dyt aapi = new dyt();
    private final dyt aapj = new dyt();
    private List aapk = ner.rzj();
    private List aapl = ner.rzj();

    public dyu() {
        this.aaph.aaa(this);
        this.aapi.aaa(this);
        this.aapj.aaa(this);
    }

    @Override
    public void aab(dxg dxg2) {
        this.aakm = dxg2;
    }

    public SFGUID kbu() {
        return this.aakm.kbu();
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.aapk.isEmpty()) {
            return;
        }
        List list = this.aapk;
        this.aapk = this.aapl;
        this.aapl = list;
        int n = this.aapl.size();
        for (int i = 0; i < n; ++i) {
            dyr dyr2 = (dyr)this.aapl.get(i);
            this.aac(dyr2);
        }
        this.aapl.clear();
    }

    public List kbq() {
        ArrayList arrayList = ner.rzj();
        this.aaph.ade(arrayList);
        this.aapi.ade(arrayList);
        this.aapj.ade(arrayList);
        return arrayList;
    }

    public SFMessageBase aap(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.aakm.aap(n, sFGUID, sFGUID2);
    }

    public void aaa(SFMessageBase sFMessageBase) {
        this.aakm.abd(sFMessageBase);
    }

    @Override
    public boolean aab(SFObject sFObject) {
        return true;
    }

    @Override
    public void aac(SFObject sFObject) {
        if (sFObject instanceof dyr) {
            dyr dyr2 = (dyr)sFObject;
            int n = dyr2.getRelationType();
            switch (n) {
                case 1025: 
                case 1026: 
                case 1027: 
                case 1028: 
                case 1029: 
                case 1030: 
                case 1031: 
                case 1032: 
                case 1033: 
                case 1034: 
                case 1035: 
                case 1036: {
                    this.aad(dyr2);
                    break;
                }
            }
        }
    }

    @Override
    public void aad(SFObject sFObject) {
        if (sFObject instanceof dyr) {
            dyr dyr2 = (dyr)sFObject;
            int n = dyr2.getRelationType();
            switch (n) {
                case 1025: 
                case 1026: 
                case 1027: 
                case 1028: 
                case 1029: 
                case 1030: 
                case 1031: 
                case 1032: 
                case 1033: 
                case 1034: 
                case 1035: 
                case 1036: {
                    this.aaf(dyr2);
                    break;
                }
            }
        } else {
            SFGUID sFGUID = sFObject.getGUID();
            this.aaph.adc(sFGUID);
            this.aapi.adc(sFGUID);
            this.aapj.adc(sFGUID);
        }
    }

    @Override
    public boolean aae(SFObject sFObject) {
        return true;
    }

    @Override
    public SFMessageBase aaf(SFMessageBase sFMessageBase) {
        Object var2_2 = null;
        int n = sFMessageBase.kor();
        if ((n & 0xFFF00) == 1024 && n == 1025) {
            return this.aaph.abk(sFMessageBase);
        }
        return sFMessageBase;
    }

    @Override
    public SFMessageBase aag(SFMessageBase sFMessageBase) {
        Object var2_2 = null;
        int n = sFMessageBase.kor();
        if ((n & 0xFFF00) == 1024 && n == 1025) {
            return this.aapi.abl(sFMessageBase);
        }
        return sFMessageBase;
    }

    private boolean aad(dyr dyr2) {
        if (!dyr2.ccb().equalsObjectSpace(dyr2.ccc())) {
            return false;
        }
        SFObject sFObject = this.aakm.aad(dyr2.ccb());
        SFObject sFObject2 = this.aakm.aad(dyr2.ccc());
        if (sFObject != null && sFObject2 != null) {
            if (sFObject instanceof cgf) {
                if (!this.aaa(dyr2.getRelationType(), sFObject, sFObject2)) {
                    return false;
                }
                ((cgf)sFObject).addRelation(dyr2);
                this.aapj.addRelation(dyr2);
                return true;
            }
            return false;
        }
        this.aapk.add(dyr2);
        if (sFObject == null) {
            return false;
        }
        if (sFObject2 == null) {
            return false;
        }
        return false;
    }

    private void aae(dyr dyr2) {
        assert (dyr2 != null);
        if (!dyr2.ccb().equalsObjectSpace(dyr2.ccc())) {
            return;
        }
        switch (dyr2.getRelationType()) {
            case 1027: 
            case 1031: 
            case 1032: 
            case 1034: 
            case 1035: 
            case 1036: {
                break;
            }
            default: {
                return;
            }
        }
        SFObject sFObject = this.aakm.aad(dyr2.ccb());
        if (sFObject == null) {
            return;
        }
        SFObject sFObject2 = this.aakm.aad(dyr2.ccc());
        if (sFObject2 == null) {
            return;
        }
        if (sFObject instanceof cgf) {
            if (!this.aaa(dyr2.getRelationType(), sFObject, sFObject2)) {
                return;
            }
        } else {
            return;
        }
        this.aapj.addRelation(dyr2);
    }

    private boolean aaf(dyr dyr2) {
        if (!dyr2.ccb().equalsObjectSpace(dyr2.ccc())) {
            return false;
        }
        SFObject sFObject = this.aakm.aad(dyr2.ccb());
        if (sFObject == null) {
            return false;
        }
        if (sFObject instanceof cgf) {
            ((cgf)sFObject).removeRelation(dyr2);
            return true;
        }
        return false;
    }

    public SFMessageBase aac(gnk gnk2) {
        if (gnk2.kor() == 773) {
            return gnk2;
        }
        int n = gnk2.llq();
        switch (n) {
            case 768: {
                this.aae(gnk2);
                break;
            }
            case 1024: {
                this.aad(gnk2);
                break;
            }
            case 1280: {
                gnk2.bfa(net.boyy);
                this.aakm.abc(gnk2);
                break;
            }
            default: {
                return null;
            }
        }
        return null;
    }

    private void aad(gnk gnk2) {
        switch (gnk2.kor()) {
            case 769: {
                gnj gnj2 = (gnj)gnk2;
                if (gnj2.gyn == null || gnj2.gym == null) {
                    nhv.aav(5, "SFRelationManagerContainer", "checkObserverRelationMessage() Dropping SFRelationCreateMessage with a null endpoint: RelationGUID=" + String.valueOf(gnj2.RelationGUID) + " RelationType=" + gnj2.RelationType + " StartPoint=" + String.valueOf(gnj2.gym) + " EndPoint=" + String.valueOf(gnj2.gyn) + " From=" + String.valueOf(gnk2.aej()));
                    return;
                }
                if (gnj2.gyn.equalsObjectSpace(this.kev())) {
                    dyr dyr2 = this.aad(gnk2.RelationType, gnj2.RelationGUID, gnj2.gym, gnj2.gyn);
                    this.aac(dyr2);
                    break;
                }
                gnk2.bfa(gnj2.gyn.getOSGUID());
                this.aaa(gnk2);
                break;
            }
            case 770: {
                gnp gnp2 = (gnp)gnk2;
                dyr dyr3 = this.aapj.bff(gnp2.RelationGUID);
                if (dyr3 != null || this.aapk.isEmpty()) break;
                Iterator iterator = this.aapk.iterator();
                while (iterator.hasNext()) {
                    dyr3 = (dyr)iterator.next();
                    if (!dyr3.getGUID().equals(gnp2.RelationGUID)) continue;
                    iterator.remove();
                    return;
                }
                return;
            }
            case 771: {
                gnq gnq2 = (gnq)gnk2;
                SFObject sFObject = this.aakm.aad(gnq2.gym);
                if (sFObject != null && sFObject instanceof cgf) {
                    ((cgf)sFObject).removeObserverObject(gnq2.gyn);
                }
                this.aapj.aab(gnk2);
                break;
            }
            case 776: {
                gno gno2 = (gno)gnk2;
                if (gno2.gym == null) {
                    return;
                }
                if (gno2.gyn == null) {
                    return;
                }
                if (gno2.gyn.equalsObjectSpace(this.kev())) {
                    dyr dyr4 = this.aad(gno2.RelationType, null, gno2.gym, gno2.gyn);
                    if (dyr4 == null) {
                        return;
                    }
                    this.aae(dyr4);
                    break;
                }
                gnk2.bfa(gno2.gyn.getOSGUID());
                this.aaa(gnk2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aae(gnk gnk2) {
        this.aaph.aab(gnk2);
        this.aapi.aab(gnk2);
    }

    SFGUID kev() {
        if (this.aakm != null) {
            return this.aakm.getGUID();
        }
        return null;
    }

    void aag(dyr dyr2) {
        alg alg2 = this.aakm.kbo();
        if (alg2 != null) {
            alg2.aac(dyr2);
        }
    }

    void aah(dyr dyr2) {
        this.aad((SFObject)dyr2);
        alg alg2 = this.aakm.kbo();
        if (alg2 != null) {
            alg2.aad(dyr2);
        }
    }

    protected final dyr aad(int n, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        dyr dyr2 = this.aapg.aat(n, sFGUID2, sFGUID3);
        if (dyr2 == null) {
            return null;
        }
        if (sFGUID != null) {
            dyr2.setGUID(sFGUID);
        } else {
            dyr2.setGUID(this.kbu());
        }
        dyr2.initialize();
        return dyr2;
    }

    private boolean aaa(int n, SFObject sFObject, SFObject sFObject2) {
        assert (n > 0);
        assert (sFObject != null);
        assert (sFObject2 != null);
        boolean bl = false;
        switch (n) {
            case 1025: {
                return true;
            }
            case 1026: {
                if (!(sFObject instanceof cgf) || !(sFObject2 instanceof cjc)) break;
                return true;
            }
            case 1027: {
                if (!(sFObject instanceof SFPhysicalObject) || !(sFObject2 instanceof cjc)) break;
                return true;
            }
            case 1028: {
                if (!(sFObject instanceof SFPhysicalObject) || sFObject2.getObjectType() != 56) break;
                return true;
            }
            case 1029: {
                if (sFObject.getObjectType() != 65 || !(sFObject2 instanceof bzj)) break;
                return true;
            }
            case 1030: {
                if (sFObject.getObjectType() != 65 || !(sFObject2 instanceof cdb)) break;
                return true;
            }
            case 1031: {
                if (!(sFObject instanceof cdl) || !(sFObject2 instanceof cdb)) break;
                return true;
            }
            case 1032: {
                if (!(sFObject instanceof cds) || !(sFObject2 instanceof cdl)) break;
                return true;
            }
            case 1033: {
                if (!(sFObject instanceof cyz) || sFObject2.getObjectType() != 65) break;
                return true;
            }
            case 1034: {
                if (sFObject instanceof ctk && sFObject2 instanceof cps) {
                    return true;
                }
                if (!(sFObject instanceof cuu) || !(sFObject2 instanceof cps)) break;
                return true;
            }
            case 1035: {
                if (!(sFObject instanceof cuu) || !(sFObject2 instanceof bgx)) break;
                return true;
            }
            case 1036: {
                if (!(sFObject instanceof css) || !(sFObject2 instanceof csx)) break;
                return true;
            }
            default: {
                nhv.aav(5, "SFRelationManagerContainer", "validateObserverRelation() Invalid ObserverRelationType provided: " + n);
                return false;
            }
        }
        nhv.aav(5, "SFRelationManagerContainer", "validateObserverRelation() ObjectType of StartPoint and EndPoint do not match ObserverRelationType: " + n);
        nhv.aav(5, "SFRelationManagerContainer", "validateObserverRelation() StartPoint=" + sFObject.getObjectType() + " EndPoint=" + sFObject2.getObjectType());
        return false;
    }
}

