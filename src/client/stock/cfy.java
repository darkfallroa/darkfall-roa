// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.util.SFVector3;

public class cfy
extends SFLevelObject {
    private String ouq = "audio/cannons/emote_test.xml";
    private SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    private float our = 10.0f;
    private float MaxRadius = 100.0f;
    private int ous = 360;
    private int out = 360;
    private nir ouu = new nir(0.0f, 0.0f, 0.0f, 1.0f);
    private long ConeOutsideVolume = 0L;
    private int ouv = 0;

    public cfy() {
        this.ouk = SFLevelObject$Types.SOUND_EMITTER;
    }

    public int fun() {
        return this.ous;
    }

    public Node aaa(Document document, lrs lrs2) {
        cfy cfy2 = this;
        Element element = document.createElement("SFLevelObjectSoundEmitter");
        Element element2 = lrs2.aaa(document, cfy2.fur(), "SoundFile");
        element.appendChild(element2);
        element2 = lrs2.aaa(document, cfy2.getPosition(), "Position");
        element.appendChild(element2);
        element2 = lrs2.aaa(document, cfy2.fus(), "MinRadius");
        element.appendChild(element2);
        element2 = lrs2.aaa(document, cfy2.getMaxRadius(), "MaxRadius");
        element.appendChild(element2);
        element2 = lrs2.aaa(document, cfy2.fuq(), "ConeAxis");
        element.appendChild(element2);
        element2 = lrs2.aaa(document, cfy2.fun(), "ConeInnerAngle");
        element.appendChild(element2);
        element2 = lrs2.aaa(document, cfy2.fup(), "ConeOuterAngle");
        element.appendChild(element2);
        element2 = lrs2.aaa(document, cfy2.getConeOutsideVolume(), "ConeOutsideVolume");
        element.appendChild(element2);
        element2 = lrs2.aaa(document, cfy2.getRollOffType(), "RollOffType");
        element.appendChild(element2);
        return element;
    }

    public void aaj(Node node) {
        NodeList nodeList = node.getChildNodes();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            Node node2 = nodeList.item(i);
            if (node2.getNodeName().equals("SoundFile")) {
                this.ouq = lrq.aay(node2);
                continue;
            }
            if (node2.getNodeName().equals("Position")) {
                this.Position = lrq.abh(node2);
                continue;
            }
            if (node2.getNodeName().equals("MinRadius")) {
                this.our = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("MaxRadius")) {
                this.MaxRadius = lrq.aba(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConeAxis")) {
                this.ouu = lrq.abp(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConeInnerAngle")) {
                this.ous = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConeOuterAngle")) {
                this.out = lrq.abd(node2);
                continue;
            }
            if (node2.getNodeName().equals("ConeOutsideVolume")) {
                this.ConeOutsideVolume = lrq.abe(node2);
                continue;
            }
            if (!node2.getNodeName().equals("RollOffType")) continue;
            this.ouv = lrq.abd(node2);
        }
    }

    public SFVector3 fuo() {
        return this.ouu.akc(new SFVector3(0.0f, 1.0f, 0.0f));
    }

    public void bdf(int n) {
        this.ous = n;
    }

    public int fup() {
        return this.out;
    }

    public void bdg(int n) {
        this.out = n;
    }

    public nir fuq() {
        return this.ouu;
    }

    public void aaf(nir nir2) {
        this.ouu = nir2;
    }

    public String fur() {
        return this.ouq;
    }

    public void ame(String string) {
        this.ouq = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public float fus() {
        return this.our;
    }

    public void ahu(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.our = f;
    }

    public float getMaxRadius() {
        return this.MaxRadius;
    }

    public void setMaxRadius(float f) {
        this.MaxRadius = f;
    }

    public long getConeOutsideVolume() {
        return this.ConeOutsideVolume;
    }

    public void setConeOutsideVolume(long l) {
        this.ConeOutsideVolume = l;
    }

    public int getRollOffType() {
        return this.ouv;
    }

    public void setRollOffType(int n) {
        this.ouv = n;
    }
}

