// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient$RandomAnimationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kth
extends esw
implements lct {
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected jei Rotation = new jei();
    protected int ResourceType = -1;
    private SFGUID mG;
    private String jlR;
    private List kKl = kvs.cgy();
    private List kKm = kvs.cgy();
    private static final boolean bX = true;
    private boolean vJ = true;
    private SFAnimatedMeshObjectClient$RandomAnimationTypes kKn = SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_ACTION;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ && hip.idf) {
            this.cgg();
            this.vJ = false;
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        dkh.c(2, "SFCharacterRepresentationLogic", "initialize() GUID=" + this.GUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9475: {
                this.a((khn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(khn khn2) {
        kof kof2 = khn2.caZ();
        if (!(kof2 instanceof igg)) {
            dkh.c(5, this.getClass().getSimpleName(), "handleObjectAddMessage() : loaded object not correct type!");
            assert (false);
            return;
        }
        this.MessageDelegator.a(kof2);
        igg igg2 = (igg)kof2;
        igg2.a(true, this.kKn);
        String string = kqo.qR(igg2.getFileName()) + ".xml";
        dkh.c(0, this.getClass().getSimpleName(), "handleObjectAddMessage() : Added Char [" + string + "]");
        int n2 = lft.rz(string);
        if (n2 < 0) {
            dkh.c(0, this.getClass().getSimpleName(), "handleObjectAddMessage() : Cannot dress char = " + string);
            return;
        }
        igg2.B(string);
        cs cs2 = new cs();
        cs2.a(igg2);
        SFGUID sFGUID = this.MessageDelegator.DT();
        cs2.setGUID(sFGUID);
        this.MessageDelegator.a(cs2);
        String string2 = igs.Ct(n2);
        if (string2 == null) {
            assert (false);
            dkh.c(5, this.getClass().getSimpleName(), "handleObjectAddMessage() : Invalid resourceType!");
            igg2.a(true, SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_ATTACK);
            this.f(igg2);
            return;
        }
        this.b(this.kKl, sFGUID);
        this.a(this.kKm, sFGUID);
        dkh.c(0, this.getClass().getSimpleName(), "handleObjectAddMessage() : Setting up Anim [" + string + "] with AppearanceManagerGUID = " + sFGUID);
    }

    private void f(igg igg2) {
        if (!igg2.dX().contains("undead_dwarf")) {
            return;
        }
        dkh.c(0, this.getClass().getSimpleName(), "addWeaponsForMonster() : Adding wepon to monster: " + igg2.dX());
        ArrayList arrayList = kvs.cgy();
        arrayList.add("r_dwarven maul");
        cs cs2 = new cs();
        cs2.a(igg2);
        SFGUID sFGUID = this.MessageDelegator.DT();
        cs2.setGUID(sFGUID);
        this.MessageDelegator.a(cs2);
        this.b(arrayList, sFGUID);
    }

    private void cgg() {
        this.mG = this.MessageDelegator.DT();
        cex cex2 = (cex)hsj.bvJ().pi(this.ResourceType);
        if (cex2 == null) {
            dkh.c(5, "SFResourceConstants", "getMeshFileName() ResourceType is invalid. Checking AnimationFilename");
            if (this.jlR == null) {
                dkh.c(0, this.getClass().getSimpleName(), "addCharacter() : Invalid ResourceType and AnimationFilename == null. Not loading!");
                return;
            }
        } else {
            this.jlR = cex2.bv();
        }
        SFGUID sFGUID = this.MessageDelegator.DT();
        iqx iqx2 = (iqx)this.MessageDelegator.a(11521, this.GUID, bvd.cUQ);
        iqx2.aL("xml-files/object/animation/" + this.jlR);
        iqx2.aH(sFGUID);
        iqx2.setPosition(new SFVector3(this.Position));
        iqx2.setRotation(new SFVector3(this.Rotation.bPb()));
        iqx2.kh(this.GUID);
        iqx2.setServerObject(false);
        iqx2.mo(true);
        iqx2.d(SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        this.MessageDelegator.w(iqx2);
    }

    private void b(List list, SFGUID sFGUID) {
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            boolean bl2 = false;
            String string = (String)iterator.next();
            int n2 = hsj.bvJ().getType(string);
            jyo jyo2 = (jyo)this.MessageDelegator.a(20737, this.GUID, sFGUID);
            jyo2.RV = 1;
            if (hsj.bvJ().isDescendant(n2, lft.kZw)) {
                dkh.c(0, this.getClass().getSimpleName(), "addResourceTocharacter() : Resource [" + string + "] is weapon! Attaching as weapon");
                jyo2.RV = 5;
                bl2 = true;
            }
            jyo2.ResourceType = n2;
            this.MessageDelegator.w(jyo2);
            if (!bl2) continue;
            jyo2 = (jyo)this.MessageDelegator.a(20737, this.GUID, sFGUID);
            jyo2.RV = 8;
            jyo2.ResourceType = n2;
            this.MessageDelegator.w(jyo2);
        }
    }

    private void b(int n2, SFGUID sFGUID, boolean bl2) {
        assert (n2 > 0);
        int n3 = 3;
        if (!bl2) {
            n3 = 4;
        }
        jyo jyo2 = (jyo)this.MessageDelegator.a(20737, this.GUID, sFGUID);
        jyo2.ResourceType = n2;
        jyo2.RV = n3;
        this.MessageDelegator.w(jyo2);
    }

    private void a(List list, SFGUID sFGUID) {
        for (String string : list) {
            int n2 = hsj.bvJ().getType(string);
            this.b(n2, sFGUID, true);
        }
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public void x(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new jei(sFVector3);
        } else {
            this.Rotation.cw(sFVector3);
        }
    }

    public List cgh() {
        return this.kKl;
    }

    public void bh(List list) {
        this.kKl = new ArrayList(list);
    }

    public List cgi() {
        return this.kKm;
    }

    public void bi(List list) {
        this.kKm = new ArrayList(list);
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public void oR(String string) {
        this.jlR = string;
    }

    public SFAnimatedMeshObjectClient$RandomAnimationTypes cgj() {
        return this.kKn;
    }

    public void a(SFAnimatedMeshObjectClient$RandomAnimationTypes sFAnimatedMeshObjectClient$RandomAnimationTypes) {
        this.kKn = sFAnimatedMeshObjectClient$RandomAnimationTypes;
    }
}

