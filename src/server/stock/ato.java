// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ato
implements arh {
    private guv bhb = null;
    private final klh bhc = new klh();
    private final bsz bhd = new bsz();
    private final bsz bhe = new bsz();
    private final bsz bhf = new bsz();
    private List bhg = kvs.cgy();
    private List bhh = kvs.cgy();

    public ato() {
        this.bhd.a(this);
        this.bhe.a(this);
        this.bhf.a(this);
    }

    @Override
    public void c(guv guv2) {
        this.bhb = guv2;
    }

    public SFGUID DT() {
        return this.bhb.DT();
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.bhg.isEmpty()) {
            return;
        }
        List list = this.bhg;
        this.bhg = this.bhh;
        this.bhh = list;
        int n2 = this.bhh.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            abg abg2 = (abg)this.bhh.get(i2);
            this.c((kof)abg2);
        }
        this.bhh.clear();
    }

    public List DU() {
        ArrayList arrayList = kvs.cgy();
        this.bhd.Q(arrayList);
        this.bhe.Q(arrayList);
        this.bhf.Q(arrayList);
        return arrayList;
    }

    public SFMessageBase a(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.bhb.a(n2, sFGUID, sFGUID2);
    }

    public void a(SFMessageBase sFMessageBase) {
        this.bhb.w(sFMessageBase);
    }

    @Override
    public boolean b(kof kof2) {
        return true;
    }

    @Override
    public void c(kof kof2) {
        if (kof2 instanceof abg) {
            abg abg2 = (abg)kof2;
            int n2 = abg2.getRelationType();
            switch (n2) {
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
                    this.a(abg2);
                    break;
                }
            }
        }
    }

    @Override
    public void d(kof kof2) {
        if (kof2 instanceof abg) {
            abg abg2 = (abg)kof2;
            int n2 = abg2.getRelationType();
            switch (n2) {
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
                    this.c(abg2);
                    break;
                }
            }
        } else {
            SFGUID sFGUID = kof2.getGUID();
            this.bhd.dI(sFGUID);
            this.bhe.dI(sFGUID);
            this.bhf.dI(sFGUID);
        }
    }

    @Override
    public boolean e(kof kof2) {
        return true;
    }

    @Override
    public SFMessageBase l(SFMessageBase sFMessageBase) {
        Object var2_2 = null;
        int n2 = sFMessageBase.caC();
        if ((n2 & 0xFFF00) == 1024 && n2 == 1025) {
            return this.bhd.r(sFMessageBase);
        }
        return sFMessageBase;
    }

    @Override
    public SFMessageBase m(SFMessageBase sFMessageBase) {
        Object var2_2 = null;
        int n2 = sFMessageBase.caC();
        if ((n2 & 0xFFF00) == 1024 && n2 == 1025) {
            return this.bhe.s(sFMessageBase);
        }
        return sFMessageBase;
    }

    private boolean a(abg abg2) {
        if (!abg2.rG().equalsObjectSpace(abg2.rH())) {
            return false;
        }
        kof kof2 = this.bhb.br(abg2.rG());
        kof kof3 = this.bhb.br(abg2.rH());
        if (kof2 != null && kof3 != null) {
            if (kof2 instanceof esw) {
                if (!this.a(abg2.getRelationType(), kof2, kof3)) {
                    return false;
                }
                ((esw)kof2).addRelation(abg2);
                this.bhf.addRelation(abg2);
                return true;
            }
            return false;
        }
        this.bhg.add(abg2);
        if (kof2 == null) {
            return false;
        }
        if (kof3 == null) {
            return false;
        }
        return false;
    }

    private void b(abg abg2) {
        assert (abg2 != null);
        if (!abg2.rG().equalsObjectSpace(abg2.rH())) {
            return;
        }
        switch (abg2.getRelationType()) {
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
        kof kof2 = this.bhb.br(abg2.rG());
        if (kof2 == null) {
            return;
        }
        kof kof3 = this.bhb.br(abg2.rH());
        if (kof3 == null) {
            return;
        }
        if (kof2 instanceof esw) {
            if (!this.a(abg2.getRelationType(), kof2, kof3)) {
                return;
            }
        } else {
            return;
        }
        this.bhf.addRelation(abg2);
    }

    private boolean c(abg abg2) {
        if (!abg2.rG().equalsObjectSpace(abg2.rH())) {
            return false;
        }
        kof kof2 = this.bhb.br(abg2.rG());
        if (kof2 == null) {
            return false;
        }
        if (kof2 instanceof esw) {
            ((esw)kof2).removeRelation(abg2);
            return true;
        }
        return false;
    }

    public SFMessageBase a(blv blv2) {
        if (blv2.caC() == 773) {
            return blv2;
        }
        int n2 = blv2.rI();
        switch (n2) {
            case 768: {
                this.c(blv2);
                break;
            }
            case 1024: {
                this.b(blv2);
                break;
            }
            case 1280: {
                blv2.hD(bvd.cVY);
                this.bhb.d(blv2);
                break;
            }
            default: {
                return null;
            }
        }
        return null;
    }

    private void b(blv blv2) {
        switch (blv2.caC()) {
            case 769: {
                das das2 = (das)blv2;
                if (das2.wd.equalsObjectSpace(this.DV())) {
                    abg abg2 = this.a(blv2.RelationType, das2.RelationGUID, das2.wc, das2.wd);
                    this.c((kof)abg2);
                    break;
                }
                blv2.hD(das2.wd.getOSGUID());
                this.a((SFMessageBase)blv2);
                break;
            }
            case 770: {
                bvf bvf2 = (bvf)blv2;
                abg abg3 = this.bhf.dH(bvf2.RelationGUID);
                if (abg3 != null || this.bhg.isEmpty()) break;
                Iterator iterator = this.bhg.iterator();
                while (iterator.hasNext()) {
                    abg3 = (abg)iterator.next();
                    if (!abg3.getGUID().equals(bvf2.RelationGUID)) continue;
                    iterator.remove();
                    return;
                }
                return;
            }
            case 771: {
                fzd fzd2 = (fzd)blv2;
                kof kof2 = this.bhb.br(fzd2.wc);
                if (kof2 != null && kof2 instanceof esw) {
                    ((esw)kof2).removeObserverObject(fzd2.wd);
                }
                this.bhf.d(blv2);
                break;
            }
            case 776: {
                mr mr2 = (mr)blv2;
                if (mr2.wc == null) {
                    return;
                }
                if (mr2.wd == null) {
                    return;
                }
                if (mr2.wd.equalsObjectSpace(this.DV())) {
                    abg abg4 = this.a(mr2.RelationType, null, mr2.wc, mr2.wd);
                    if (abg4 == null) {
                        return;
                    }
                    this.b(abg4);
                    break;
                }
                blv2.hD(mr2.wd.getOSGUID());
                this.a((SFMessageBase)blv2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void c(blv blv2) {
        this.bhd.d(blv2);
        this.bhe.d(blv2);
    }

    SFGUID DV() {
        if (this.bhb != null) {
            return this.bhb.getGUID();
        }
        return null;
    }

    void d(abg abg2) {
        kez kez2 = this.bhb.bkw();
        if (kez2 != null) {
            kez2.c(abg2);
        }
    }

    void e(abg abg2) {
        this.d((kof)abg2);
        kez kez2 = this.bhb.bkw();
        if (kez2 != null) {
            kez2.d(abg2);
        }
    }

    protected final abg a(int n2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        abg abg2 = this.bhc.o(n2, sFGUID2, sFGUID3);
        if (abg2 == null) {
            return null;
        }
        if (sFGUID != null) {
            abg2.setGUID(sFGUID);
        } else {
            abg2.setGUID(this.DT());
        }
        abg2.initialize();
        return abg2;
    }

    private boolean a(int n2, kof kof2, kof kof3) {
        assert (n2 > 0);
        assert (kof2 != null);
        assert (kof3 != null);
        boolean bl2 = false;
        switch (n2) {
            case 1025: {
                return true;
            }
            case 1026: {
                if (!(kof2 instanceof esw) || !(kof3 instanceof bdf)) break;
                return true;
            }
            case 1027: {
                if (!(kof2 instanceof gcu) || !(kof3 instanceof bdf)) break;
                return true;
            }
            case 1028: {
                if (!(kof2 instanceof gcu) || kof3.getObjectType() != 56) break;
                return true;
            }
            case 1029: {
                if (kof2.getObjectType() != 65 || !(kof3 instanceof ffc)) break;
                return true;
            }
            case 1030: {
                if (kof2.getObjectType() != 65 || !(kof3 instanceof kna)) break;
                return true;
            }
            case 1031: {
                if (!(kof2 instanceof exn) || !(kof3 instanceof kna)) break;
                return true;
            }
            case 1032: {
                if (!(kof2 instanceof czu) || !(kof3 instanceof exn)) break;
                return true;
            }
            case 1033: {
                if (!(kof2 instanceof gpb) || kof3.getObjectType() != 65) break;
                return true;
            }
            case 1034: {
                if (kof2 instanceof iwl && kof3 instanceof ked) {
                    return true;
                }
                if (!(kof2 instanceof knc) || !(kof3 instanceof ked)) break;
                return true;
            }
            case 1035: {
                if (!(kof2 instanceof knc) || !(kof3 instanceof fpw)) break;
                return true;
            }
            case 1036: {
                if (!(kof2 instanceof drx) || !(kof3 instanceof cim)) break;
                return true;
            }
            default: {
                dkh.c(5, "SFRelationManagerContainer", "validateObserverRelation() Invalid ObserverRelationType provided: " + n2);
                return false;
            }
        }
        dkh.c(5, "SFRelationManagerContainer", "validateObserverRelation() ObjectType of StartPoint and EndPoint do not match ObserverRelationType: " + n2);
        dkh.c(5, "SFRelationManagerContainer", "validateObserverRelation() StartPoint=" + kof2.getObjectType() + " EndPoint=" + kof3.getObjectType());
        return false;
    }
}

