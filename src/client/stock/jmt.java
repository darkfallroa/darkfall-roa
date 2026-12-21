// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;
import spenefett.gui.darkfall.managers.SFManagerForConquest;

public class jmt
implements ndf {
    final /* synthetic */ SFManagerForConquest auxu;

    public jmt(SFManagerForConquest sFManagerForConquest) {
        this.auxu = sFManagerForConquest;
    }

    public void aab(fge fge2) {
        jms jms2 = null;
        for (Object object2 : this.auxu.lra) {
            if (!((jms)object2).aaa(fge2)) continue;
            jms2 = object2;
            break;
        }
        if (jms2 == null) {
            jms2 = new jms(this.auxu);
            this.auxu.lra.add(jms2);
        }
        if (fge2.ahhh) {
            this.auxu.lra.remove(jms2);
            if (jms2.auxm != null && jms2.auxm.mfm()) {
                jms2.auxm.mfp();
            }
        } else {
            Object object;
            Object object2;
            String[] stringArray = jms2.lsi;
            object2 = jms2.auxp;
            jms2.pex = fge2.pex;
            jms2.pey = fge2.pey;
            jms2.auxn = fge2.pez;
            jms2.lnp = fge2.lnp;
            jms2.ahhf = fge2.ahhf;
            jms2.ahhg = fge2.ahhg;
            jms2.ahhi = fge2.ahhi;
            jms2.gql = fge2.gql;
            jms2.kvk = fge2.kvk;
            jms2.lsh = fge2.lsh;
            jms2.lsi = fge2.lsi;
            jms2.ahhq = fge2.ahhq;
            jms2.ahhj = fge2.ahhj;
            jms2.ahhk = fge2.ahhk;
            jms2.ahhl = fge2.ahhl;
            jms2.ahhm = fge2.ahhm;
            jms2.ahhn = fge2.ahhn;
            jms2.ahhp = fge2.ahhp;
            jms2.ahho = fge2.ahho;
            jms2.lov = fge2.lov;
            jms2.ahhr = fge2.ahhr;
            jms2.ahhs = fge2.ahhs;
            jms2.ahht = fge2.ahht;
            jms2.ahhu = fge2.ahhu;
            jms2.auxr = fge2.ahhv;
            jms2.auxq = fge2.ahhw;
            if (jms2.auxo < fge2.ahhn) {
                jms2.auxo = fge2.ahhn;
            }
            if (stringArray == null || object2 == null) {
                jms2.auxp = fge2.ahht;
            } else {
                object = new int[jms2.lsi.length];
                for (int i = 0; i < ((int[])object).length; ++i) {
                    int n = -1;
                    for (int j = 0; j < stringArray.length; ++j) {
                        if (jms2.lsi[i].compareTo((String)stringArray[j]) != 0) continue;
                        n = j;
                        break;
                    }
                    object[i] = n < 0 || object2[n] < jms2.ahht[i] ? jms2.ahht[i] : (int)object2[n];
                }
                jms2.auxp = object;
            }
            object = (Set)this.auxu.auxi.get(jms2);
            if (object != null) {
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    ndk ndk2 = (ndk)iterator.next();
                    ndk2.observeEvent();
                }
            }
        }
        for (Object object2 : this.auxu.auxj) {
            object2.observeEvent();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fge)object);
    }
}

