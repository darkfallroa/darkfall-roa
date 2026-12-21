// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class mbd
extends etv {
    private int lGm;
    private w jJM;
    private SFGUID L = null;
    private String ml;

    public mbd() {
        super(SFPersistenceWorkerType.UPDATE_CLAN_VAULT_LIST);
    }

    public void a(w w2, SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerUpdateClanVaultList", "setStorageClanAndClanGUID: Can't set while working");
            assert (false);
            return;
        }
        this.jJM = w2;
        this.L = sFGUID;
    }

    @Override
    protected void x() {
        this.lGm = 0;
        this.ml = null;
    }

    @Override
    protected void y() {
        if (this.L == null) {
            this.pI("ClanGUID is invalid");
            return;
        }
        if (this.jJM == null) {
            this.pI("StorageClan is null");
            return;
        }
        String string = "DELETE FROM clan_vault WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND ClanGUID=" + this.L.getGUID();
        this.a(string, null, false);
        ++this.lGm;
        lwx lwx2 = this.jJM.ah;
        string = null;
        Map map2 = kvs.cgz();
        if (lwx2 != null) {
            Object object;
            Object object2;
            this.a(map2, lwx2);
            Map map3 = kvs.cgz();
            for (lwx lwx3 : map2.values()) {
                object2 = lwx3.lzY;
                if (((String)object2).equalsIgnoreCase("root_container")) continue;
                if (!map3.containsKey(object2)) {
                    object = new gms(object2, lwx3.jW);
                    map3.put(object2, object);
                    continue;
                }
                object = (gms)map3.get(object2);
                ((gms)object).fGJ = (Integer)((gms)object).fGJ + lwx3.jW;
                map3.put(object2, object);
            }
            gms[] gmsArray = map3.values().toArray(new gms[map3.size()]);
            for (int i2 = 0; i2 < gmsArray.length; ++i2) {
                object2 = gmsArray[i2];
                object = "'" + (String)((gms)object2).fGI + "'";
                int n2 = (Integer)((gms)object2).fGJ;
                string = string == null ? "INSERT INTO clan_vault(`GameID`,`WorldID`,`ClanGUID`,`ResourceName`,`Quantity`) VALUES (" + hip.bba + "," + hip.bbb + "," + this.L.getGUID() + "," + (String)object + "," + n2 + ")" : string + ",(" + hip.bba + "," + hip.bbb + "," + this.L.getGUID() + "," + (String)object + "," + n2 + ")";
                if ((i2 + 1) % 10 != 0) continue;
                ++this.lGm;
                this.a(string, null, false);
                string = null;
            }
            if (string != null) {
                ++this.lGm;
                this.a(string, null, false);
                string = null;
            }
        }
    }

    private void a(Map map2, lwx lwx2) {
        map2.put(lwx2.Mb, lwx2);
        lwx[] lwxArray = lwx2.lAa;
        if (lwxArray != null) {
            for (lwx lwx3 : lwxArray) {
                if (lwx3.Mb == null) continue;
                this.a(map2, lwx3);
            }
        }
    }

    @Override
    protected void a(ckj ckj2, hsy hsy2) {
        if (hsy2.getErrorCode() != 0) {
            this.ml = "Got error code " + hsy2.getErrorCode() + " for ClanGUID " + this.L;
            dkh.c(5, "SFPersistenceWorkerUpdateClanVaultList", "handleQueryResults: " + this.ml);
        }
        --this.lGm;
        if (this.lGm == 0) {
            this.pI(this.ml);
        }
    }
}

