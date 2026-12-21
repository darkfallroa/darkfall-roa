// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.KeyEventDispatcher;
import java.awt.KeyboardFocusManager;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.beans.PropertyVetoException;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import javax.swing.AbstractButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JToggleButton;
import javax.swing.filechooser.FileFilter;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.fortresssystem.SFFortressSystemType;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFObjectConvertType$ConvertTypes;
import spenefett.worldbuilder.SFObjectConvertType$PhysicsTypes;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

public class frh
extends JFrame
implements KeyEventDispatcher,
ClipboardOwner,
ActionListener {
    private jjv gPG = new jjv();
    private tb aFr = new tb();
    private gqy aFo = new gqy();
    private final fro fVR;
    private cjy fsO = new cjy();
    private ien gPH = null;
    private ixn gPI = null;
    private gpp gPJ = null;
    private SFVector3 ajg = null;
    private SFVector3 czq = null;
    private fyp csO = new fyp("xml");
    private fyp gPK = new fyp("x");
    private awk gPL = new awk();
    private String fVP = "Worldbuilder Desktop." + act.agV + " (" + "Go worldbuilders go!" + ")";
    private jgi gPM = null;
    private cwo gPN = null;
    private api gPO = null;
    private Map aFv = null;
    private ahg gPP = null;
    private zv gPQ = null;
    private fws gPR;
    private bqa gPS = null;
    private hmu gPT;
    private jcx gPU;
    private crp ayF = new crp();
    private SFGUID gPV = null;
    private boolean gPW = false;

    public frh() {
        this.fVR = lp.hR().aO(1);
        this.gPN = new cwo(this);
        this.gPO = new api(this);
        JScrollPane jScrollPane = new JScrollPane();
        jScrollPane.getViewport().add(this.fsO);
        this.getContentPane().setLayout(new BorderLayout());
        this.getContentPane().add((Component)jScrollPane, "Center");
        this.setTitle(this.fVP);
        if (act.ahi != null) {
            this.setLocation(act.ahi);
        } else {
            this.setLocation(50, 50);
            act.ahi = new Point(this.getLocation());
        }
        this.addWindowListener(new gqp(this));
        this.addComponentListener(new cdk(this));
        if (act.MainWindowSize != null) {
            this.setPreferredSize(act.MainWindowSize);
        } else {
            this.setPreferredSize(new Dimension(1024, 768));
            act.MainWindowSize = new Dimension(this.getPreferredSize());
        }
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
        this.addKeyListener(this.gPN);
        this.addMouseListener(this.gPO);
        this.gPI = new ixn();
        this.getContentPane().add((Component)this.gPI, "South");
        this.gPJ = new gpp(this);
        this.getContentPane().add((Component)this.gPJ, "North");
        this.gPH = new ien(this);
        this.setJMenuBar(this.gPH);
        this.setDefaultCloseOperation(0);
        this.pack();
        this.aTp();
        this.aTo();
        this.aTm();
        lvd.crd().b(this);
    }

    private void aTh() {
        String string = hip.igT + "xml-files/objectspace/";
        dbg dbg2 = new dbg(this.aVC(), string);
        dbg2.a(this);
        dbg2.setLocation(new Point(100, 0));
        this.aVC().add(dbg2);
        dbg2.setVisible(true);
        string = hip.igT + "xml/" + "prop/";
        dbg2 = new dbg(this.aVC(), string);
        dbg2.a(this);
        dbg2.setLocation(new Point(0, 350));
        this.aVC().add(dbg2);
        dbg2.setVisible(true);
        string = hip.igT + "xml/" + "nature/";
        dbg2 = new dbg(this.aVC(), string);
        dbg2.a(this);
        dbg2.setLocation(new Point(550, 350));
        this.aVC().add(dbg2);
        dbg2.setVisible(true);
        string = hip.igT + "xml/" + "building/";
        dbg2 = new dbg(this.aVC(), string);
        dbg2.a(this);
        dbg2.setLocation(new Point(550, 0));
        this.aVC().add(dbg2);
        dbg2.setVisible(true);
    }

    private void aTi() {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(43);
        this.a(gky2);
    }

    private void aTj() {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(38);
        this.a(gky2);
    }

    private void aTk() {
        if (act.agr == null) {
            return;
        }
        kmp kmp2 = new kmp();
        gky gky2 = kmp2.HA(4097);
        gky2.wu(115);
        gky2.c(act.agr);
        gky2.hrC = true;
        this.gPM.a(gky2);
    }

    private void aTl() {
        SFGUID sFGUID = act.agr;
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 0);
        JComponent jComponent = null;
        for (int i2 = 0; i2 < this.fsO.getComponentCount(); ++i2) {
            bqa bqa2;
            Component component = this.fsO.getComponent(i2);
            if (!(component instanceof bqa) || !sFGUID2.equals((bqa2 = (bqa)component).DV())) continue;
            jComponent = bqa2;
            break;
        }
        if (jComponent == null) {
            guv guv2 = (guv)this.aFv.get(sFGUID2);
            jComponent = new bqa(guv2.bky(), guv2.getObjectDescriptionFilename(), guv2.getGUID());
            ((bqa)jComponent).a(this);
            this.fsO.c((JInternalFrame)jComponent);
            jComponent.setLocation(0, 0);
            try {
                Thread.sleep(100L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
        jComponent.setVisible(true);
        ((JInternalFrame)jComponent).moveToFront();
        jComponent.requestFocus();
        ((bqa)jComponent).dD(sFGUID);
        cms cms2 = (cms)this.g(2839);
        cms2.a(new ffh(4, 29, 0, 0));
        cms2.hD(bvd.cVT);
        cms2.l(bvd.cUO);
        this.a(cms2);
        cms2 = (cms)this.g(2839);
        cms2.a(new ffh(4, 57, 0, 0));
        cms2.hD(bvd.cVT);
        cms2.l(bvd.cUO);
        this.a(cms2);
    }

    private void aTm() {
        ArrayList arrayList = kvs.cgy();
        this.gPS = new bqa(arrayList, "none", new SFGUID(0, 0, 0));
        this.gPS.a(this);
        this.aVC().add(this.gPS);
        this.gPS.setVisible(true);
        this.gPS.setClosable(false);
    }

    public bqa aTn() {
        return this.gPS;
    }

    private void aTo() {
        this.gPR = new fws();
        this.gPR.setLocation(0, 600);
        this.aVC().add(this.gPR);
        this.gPR.setVisible(true);
    }

    private void aTp() {
        if (this.gPU == null) {
            this.gPU = new jcx();
            this.aVC().add(this.gPU);
            this.gPU.setVisible(true);
        } else {
            this.gPU.show();
        }
    }

    public void a(jgi jgi2) {
        this.gPM = jgi2;
    }

    public void a(SFMessageBase sFMessageBase) {
        this.gPM.a(sFMessageBase);
    }

    public void jx(String string) {
        this.gPI.oP(string);
    }

    public void m(Map map2) {
        this.aFv = map2;
        this.aVl();
        SFWorldbuilderPersistence.load(this);
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.processKeyEvent(keyEvent);
        return false;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object object;
        if (actionEvent.getActionCommand().equals("Open File Explorer")) {
            this.aVH();
        } else if (actionEvent.getActionCommand().equals("Save Worlddata")) {
            this.aVB();
        } else if (actionEvent.getActionCommand().equals("Save As..")) {
            this.iZ(false);
        } else if (actionEvent.getActionCommand().equals("Save Finalized Worldfile")) {
            this.iZ(true);
        } else if (actionEvent.getActionCommand().equals("Prepare Standalone")) {
            this.aUo();
        } else if (actionEvent.getActionCommand().equals("Exit")) {
            this.aVJ();
        } else if (actionEvent.getActionCommand().equals("Undo(Ctrl+Z)")) {
            this.undo();
        } else if (actionEvent.getActionCommand().equals("Redo(Ctrl+Y)")) {
            this.redo();
        } else if (actionEvent.getActionCommand().equals("Find Object(Ctrl+Shift+F)")) {
            this.aVE();
        } else if (actionEvent.getActionCommand().equals("Find Resource(Ctrl+F)")) {
            this.aVG();
        } else if (actionEvent.getActionCommand().equals("Show Selected Object(Ctrl+Space)")) {
            this.aTl();
        } else if (actionEvent.getActionCommand().equals("Center Selected Object(Home)")) {
            this.aTk();
        } else if (actionEvent.getActionCommand().equals("View Initialized ObjectSpaces")) {
            if (this.gPQ == null) {
                if (this.aFv != null) {
                    this.aVl();
                }
            } else if (this.gPQ.isIcon()) {
                try {
                    this.gPQ.setIcon(false);
                }
                catch (PropertyVetoException propertyVetoException) {
                    System.out.println("SFWorldbuilderDesktop Exception: " + propertyVetoException);
                    propertyVetoException.printStackTrace();
                }
            }
        } else if (actionEvent.getActionCommand().equals("MeshObject")) {
            if (this.gPP == null) {
                this.gPP = new ahg(new jtz(hip.igT + "worldbuilder/" + "ObjectTemplate.xml"));
                this.aVC().add(this.gPP);
            } else if (this.gPP.isIcon()) {
                try {
                    this.gPP.setIcon(false);
                }
                catch (PropertyVetoException propertyVetoException) {
                    propertyVetoException.printStackTrace();
                }
            }
        } else if (actionEvent.getActionCommand().equals("PointLight")) {
            this.aVo();
        } else if (actionEvent.getActionCommand().equals("DirectionalLight")) {
            this.aVp();
        } else if (actionEvent.getActionCommand().equals("Old ParticleObject")) {
            this.aVr();
        } else if (actionEvent.getActionCommand().equals("Insert Global Event")) {
            this.aVt();
        } else if (actionEvent.getActionCommand().equals("Insert Road")) {
            this.aVv();
        } else if (actionEvent.getActionCommand().equals("Insert Sound Emitter")) {
            this.aVu();
        } else if (actionEvent.getActionCommand().equals("Tri1 ParticleObject")) {
            this.aVs();
        } else if (actionEvent.getActionCommand().equals("Skybox")) {
            this.aVq();
        } else if (actionEvent.getActionCommand().equals("XML Editor")) {
            this.aVy();
        } else if (actionEvent.getActionCommand().equals("Terrain Editor")) {
            this.aVk();
        } else if (actionEvent.getActionCommand().equals("Effects Editor")) {
            this.aVi();
        } else if (actionEvent.getActionCommand().equals("Maintenance Dialog")) {
            this.aVj();
        } else if (actionEvent.getActionCommand().equals("AttachPoint Dialog")) {
            this.aUg();
        } else if (actionEvent.getActionCommand().equals("Camera Path Dialog")) {
            this.aUf();
        } else if (actionEvent.getActionCommand().equals("Camera Parameters")) {
            this.aUe();
        } else if (actionEvent.getActionCommand().equals("Edit Terrain")) {
            this.aUd();
        } else if (actionEvent.getActionCommand().equals("Interactive Map(Ctrl+W)")) {
            this.aVF();
        } else if (actionEvent.getActionCommand().equals("Name Generator Dialog")) {
            this.aTX();
        } else if (actionEvent.getActionCommand().equals("City Converter Dialog")) {
            this.aTW();
        } else if (actionEvent.getActionCommand().equals("Convert Village")) {
            this.aTs();
        } else if (actionEvent.getActionCommand().equals("Convert Fortress System")) {
            this.aTr();
        } else if (actionEvent.getActionCommand().equals("Convert Traderoute System")) {
            this.aTq();
        } else if (actionEvent.getActionCommand().equals("Change ResourceType for Mesh")) {
            this.aTV();
        } else if (actionEvent.getActionCommand().equals("World Overview Dialog")) {
            this.aTY();
        } else if (actionEvent.getActionCommand().equals("Object Reflector")) {
            this.aVn();
        } else if (actionEvent.getActionCommand().equals("Relation Setup")) {
            this.aVm();
        } else if (actionEvent.getActionCommand().equals("Create Modular Collection")) {
            this.aVh();
        } else if (actionEvent.getActionCommand().equals("Create Composite Collection")) {
            this.aVg();
        } else if (actionEvent.getActionCommand().equals("Create Loose Collection")) {
            this.aVg();
        } else if (actionEvent.getActionCommand().equals("Group(Ctrl+M)")) {
            this.aVM();
        } else if (actionEvent.getActionCommand().equals("Ungroup(Ctrl+U)")) {
            this.aVN();
        } else if (actionEvent.getActionCommand().equals("GroupMode")) {
            object = (JToggleButton)actionEvent.getSource();
            act.agi = ((AbstractButton)object).isSelected();
        } else if (actionEvent.getActionCommand().equals("Create ObjectSpace")) {
            this.aVf();
        } else if (actionEvent.getActionCommand().equals("Configuration")) {
            this.aAR();
        } else if (actionEvent.getActionCommand().equals("Object Scatter Tool")) {
            this.aVe();
        } else if (actionEvent.getActionCommand().equals("Convert Animation")) {
            this.aUV();
        } else if (actionEvent.getActionCommand().equals("Animation Player")) {
            this.aTu();
        } else if (actionEvent.getActionCommand().equals("Spawnpoint Setup")) {
            this.aUW();
        } else if (actionEvent.getActionCommand().equals("Vendor Setup")) {
            this.aUX();
        } else if (actionEvent.getActionCommand().equals("Weapon Property Editor")) {
            this.aUY();
        } else if (actionEvent.getActionCommand().equals("Gun Cannon Tool")) {
            this.aVa();
        } else if (actionEvent.getActionCommand().equals("Structures Tool")) {
            this.aVb();
        } else if (actionEvent.getActionCommand().equals("Vehicles Tool")) {
            this.aVc();
        } else if (actionEvent.getActionCommand().equals("Missile Info Editor")) {
            this.aVd();
        } else if (actionEvent.getActionCommand().equals("Collision PreProcess")) {
            this.aUM();
        } else if (actionEvent.getActionCommand().equals("Mesh Texel Statistics")) {
            this.aUZ();
        } else if (actionEvent.getActionCommand().equals("Change Collision Scheme in File(s)")) {
            assert (false) : "Depricated!";
            this.aUO();
        } else if (actionEvent.getActionCommand().equals("Create XML File(s)")) {
            this.aUJ();
        } else if (actionEvent.getActionCommand().equals("Process XML File(s)")) {
            this.aUK();
        } else if (actionEvent.getActionCommand().equals("Optimize Mesh File(s)")) {
            this.aUL();
        } else if (actionEvent.getActionCommand().equals("Process Mesh Scene")) {
            this.aUP();
        } else if (actionEvent.getActionCommand().equals("Process Convex Hull for Scene")) {
            this.aUQ();
        } else if (actionEvent.getActionCommand().equals("PreProcess Level(s)")) {
            this.aUR();
        } else if (actionEvent.getActionCommand().equals("PreProcess Dungeon(s)")) {
            this.aUS();
        } else if (actionEvent.getActionCommand().equals("PreProcess Level MANUAL")) {
            this.aUT();
        } else if (actionEvent.getActionCommand().equals("Change Shader in File(s)")) {
            this.aUH();
        } else if (actionEvent.getActionCommand().equals("Add Extra Tile Info")) {
            this.aUa();
        } else if (actionEvent.getActionCommand().equals("Fix OS Files")) {
            this.aUc();
        } else if (actionEvent.getActionCommand().equals("Validate Mesh")) {
            this.aUF();
        } else if (actionEvent.getActionCommand().equals("Full Preprocessing")) {
            this.aUI();
        } else if (actionEvent.getActionCommand().equals("Convert Meshes")) {
            this.aUk();
        } else if (actionEvent.getActionCommand().equals("Apply texture Blending")) {
            this.aUG();
        } else if (actionEvent.getActionCommand().equals("AutoScale Mesh(es)")) {
            this.aUE();
        } else if (actionEvent.getActionCommand().equals("Resolve OS GUID Conflicts")) {
            this.aUA();
        } else if (actionEvent.getActionCommand().equals("Reorganize GUIDs for ObjectSpaces")) {
            this.aTE();
        } else if (actionEvent.getActionCommand().equals("Update used OS GUIDs to Used List")) {
            this.aUB();
        } else if (actionEvent.getActionCommand().equals("Move and Sort new XML files")) {
            this.aUD();
        } else if (actionEvent.getActionCommand().equals("Reposition ObjectSpaces")) {
            this.aUC();
        } else if (actionEvent.getActionCommand().equals("Default")) {
            this.aVw();
        } else if (actionEvent.getActionCommand().equals("Elevator")) {
            this.aVx();
        } else if (actionEvent.getActionCommand().equals("Insert Bindstone")) {
            this.aTQ();
        } else if (actionEvent.getActionCommand().equals("Insert Guard Tower")) {
            this.aTR();
        } else if (actionEvent.getActionCommand().equals("Insert Portal")) {
            this.aTS();
        } else if (actionEvent.getActionCommand().equals("Box")) {
            this.aUy();
        } else if (actionEvent.getActionCommand().equals("Sphere")) {
            this.aUz();
        } else if (actionEvent.getActionCommand().equals("Make a Worldata File-dump")) {
            this.aUs();
        } else if (actionEvent.getActionCommand().equals("FILE DUMP")) {
            this.aUw();
        } else if (actionEvent.getActionCommand().equals("Delete Backup Directories")) {
            this.aUx();
        } else if (actionEvent.getActionCommand().equals("Generate Vegetation")) {
            this.aUl();
        } else if (actionEvent.getActionCommand().equals("Quick Load")) {
            this.aVI();
        } else if (actionEvent.getActionCommand().equals("Reload Textures")) {
            this.aUm();
        } else if (actionEvent.getActionCommand().equals("Reload Shaders")) {
            this.aUn();
        } else if (actionEvent.getActionCommand().equals("Build Info")) {
            this.aTp();
        } else if (actionEvent.getActionCommand().equals("New Object Palette")) {
            this.aUq();
        } else if (actionEvent.getActionCommand().equals("Load Object Palette")) {
            this.aUr();
        } else if (actionEvent.getActionCommand().equals("Load Tile")) {
            this.aTB();
        } else if (actionEvent.getActionCommand().equals("Reload SFX")) {
            this.aTC();
        } else if (actionEvent.getActionCommand().equals("Generate AI Nodes")) {
            this.aUj();
        } else if (actionEvent.getActionCommand().equals("Training Rules Editor")) {
            this.aTN();
        } else if (actionEvent.getActionCommand().equals("Create new quest target")) {
            this.aTA();
        } else if (actionEvent.getActionCommand().equals("Item Creator")) {
            this.aUp();
        } else if (actionEvent.getActionCommand().equals("Generate Worlddata from Directory(s)")) {
            this.aUt();
        } else if (actionEvent.getActionCommand().equals("Add Coastal Planes & Surf water")) {
            this.aUu();
        } else if (actionEvent.getActionCommand().equals("Set TerrainMeshType on Tiles")) {
            this.aUv();
        } else if (actionEvent.getActionCommand().equals("Check mesh size(s)")) {
            this.aUb();
        } else if (actionEvent.getActionCommand().equals("Combine Mesh")) {
            this.aUi();
        } else if (actionEvent.getActionCommand().equals("Set ResourceType For Tile Object")) {
            this.aUh();
        } else if (actionEvent.getActionCommand().equals("Get Used Shaders")) {
            this.aUU();
        } else if (actionEvent.getActionCommand().equals("Add spawn position for tile")) {
            this.aTZ();
        } else if (actionEvent.getActionCommand().equals("MAKE LEVEL FROM CURRENT DATA")) {
            this.aVA();
        } else if (actionEvent.getActionCommand().equals("Setup VendorTest")) {
            this.aVz();
        } else if (actionEvent.getActionCommand().equals("Edit Structure Info List File")) {
            this.aTU();
        } else if (actionEvent.getActionCommand().equals("Preprocess Structures")) {
            this.aUN();
        } else if (actionEvent.getActionCommand().equals("Check Tile Terrain Properties")) {
            this.aTT();
        } else if (actionEvent.getActionCommand().equals("Set Spawn position")) {
            this.aTO();
        } else if (actionEvent.getActionCommand().equals("Set Camera Position")) {
            this.aTP();
        } else if (actionEvent.getActionCommand().equals("BlackList Tool")) {
            this.aTM();
        } else if (actionEvent.getActionCommand().equals("Edit Quests")) {
            this.aTI();
        } else if (actionEvent.getActionCommand().equals("Export all quests")) {
            this.aTK();
        } else if (actionEvent.getActionCommand().equals("Export quest targets")) {
            this.aTL();
        } else if (actionEvent.getActionCommand().equals("Check quests")) {
            this.aTJ();
        } else if (actionEvent.getActionCommand().equals("Minimap Generation Setup")) {
            this.aTH();
        } else if (actionEvent.getActionCommand().equals("Merge Anim SFX into SFX file")) {
            this.aTG();
        } else if (actionEvent.getActionCommand().equals("Create All Zones for World")) {
            this.aTF();
        } else if (actionEvent.getActionCommand().equals("Create Environment Configs")) {
            this.aTy();
        } else if (actionEvent.getActionCommand().equals("Show Environment Controller")) {
            this.aTx();
        } else if (actionEvent.getActionCommand().equals("Music Distributor")) {
            this.iY(false);
        } else if (actionEvent.getActionCommand().equals("Weather Distributor")) {
            this.iY(true);
        } else if (actionEvent.getActionCommand().equals("Select Shader Model")) {
            this.aTz();
        } else if (actionEvent.getActionCommand().equals("Convert Minimap coords")) {
            this.aTv();
        } else if (actionEvent.getActionCommand().equals("AI Notification Config")) {
            this.aTw();
        } else if (actionEvent.getActionCommand().equals("Convert Long to GUID")) {
            this.aTt();
        } else if (actionEvent.getActionCommand().equals("Wireframe")) {
            this.ja(((JCheckBox)actionEvent.getSource()).isSelected());
        } else if (actionEvent.getActionCommand().equals("Set durations for audio effects")) {
            try {
                this.aTD();
            }
            catch (iyg iyg2) {
                iyg2.printStackTrace();
            }
        }
        if (actionEvent.getActionCommand().equals("Use Audio Cache")) {
            object = actionEvent.getSource();
            assert (object instanceof JCheckBox);
            boolean bl2 = ((JCheckBox)object).isSelected();
            gky gky2 = (gky)this.g(4097);
            gky2.wu(117);
            gky2.aE(bl2);
            this.gPM.a(gky2);
            this.jx("Use Audio Cache = " + bl2);
        }
    }

    private void aTq() {
        Object object;
        Object object2;
        Object object32;
        List list = this.C(hip.igT + "xml-files/objectspace/", "Convert TradeRouteSystem");
        if (list.isEmpty()) {
            return;
        }
        ktd ktd2 = new ktd();
        Map map2 = ktd2.f((jtz)list.get(0), false);
        dvv dvv2 = new dvv();
        for (Object object32 : map2.values()) {
            object2 = new jtz(hip.igT + "xml/" + ((kof)object32).getObjectDescriptionFilename());
            object = new rq();
            String string = ((rq)object).s((jtz)object2);
            assert (string != null) : "ResourceName is null for Object = " + ((kof)object32).getObjectDescriptionFilename();
            int n2 = hsj.bvJ().getType(string);
            hqd hqd2 = null;
            if (!hsj.bvJ().isDescendant(n2, lft.lgR)) continue;
            assert (object32 instanceof izh);
            izh izh2 = (izh)object32;
            hqd2 = new hqd();
            hqd2.c(izh2.getGUID());
            hqd2.S(n2);
            hqd2.di(hsj.bvJ().getName(n2));
            hqd2.P(izh2.getPosition());
            hqd2.l(izh2.getRotation());
            dvv2.a(hqd2);
        }
        if (!dvv2.awx()) {
            assert (false);
            return;
        }
        if (!dvv2.aww()) {
            assert (false);
            return;
        }
        o o2 = hip.bX(dvv2.awu().Hl());
        object32 = hip.i(o2);
        object2 = object32 = (String)hsj.bwC().get(((String)object32).toLowerCase());
        dvv2.hy((String)object2 + ".xml");
        dvv2.hz((String)object2);
        dvv2.fF(dvv2.awu().aj());
        object = new dwo();
        ((dwo)object).a(dvv2.awA(), dvv2);
    }

    private void aTr() {
        Object object;
        Object object2;
        Object object32;
        List list = this.C(hip.igT + "xml-files/objectspace/", "Convert Fortress System");
        if (list.isEmpty()) {
            return;
        }
        ktd ktd2 = new ktd();
        Map map2 = ktd2.f((jtz)list.get(0), false);
        au au2 = new au();
        au2.a(SFFortressSystemType.SEA_FORTRESS);
        gyu gyu2 = null;
        for (Object object32 : map2.values()) {
            object2 = new jtz(hip.igT + "xml/" + ((kof)object32).getObjectDescriptionFilename());
            object = new rq();
            String string = ((rq)object).s((jtz)object2);
            assert (string != null) : "ResourceName is null for Object = " + ((kof)object32).getObjectDescriptionFilename();
            int n2 = hsj.bvJ().getType(string);
            if (!hsj.bvJ().isDescendant(n2, lft.lgO) && !hsj.bvJ().isDescendant(n2, lft.lgQ)) continue;
            assert (object32 instanceof izh);
            izh izh2 = (izh)object32;
            gyu2 = new gyu();
            gyu2.c(izh2.getGUID());
            gyu2.S(n2);
            gyu2.di(hsj.bvJ().getName(n2));
            gyu2.P(izh2.getPosition());
            gyu2.l(izh2.getRotation());
            au2.a(gyu2);
        }
        if (!au2.S()) {
            assert (false);
            return;
        }
        o o2 = hip.bX(au2.T().Hl());
        object32 = hip.i(o2);
        object2 = object32 = (String)hsj.bwC().get(((String)object32).toLowerCase());
        au2.j((String)object2 + ".xml");
        au2.i((String)object2);
        au2.b(au2.T().aj());
        object = new duh();
        ((duh)object).a(au2.Y(), au2);
    }

    private void aTs() {
        Object object;
        Object object2;
        Object object32;
        List list = this.C(hip.igT + "xml-files/objectspace/", "Convert Village");
        if (list.isEmpty()) {
            return;
        }
        ktd ktd2 = new ktd();
        Map map2 = ktd2.f((jtz)list.get(0), false);
        dpt dpt2 = new dpt();
        dpt2.a(SFPlayerVillageType.NORMAL_VILLAGE);
        azv azv2 = null;
        for (Object object32 : map2.values()) {
            Object object4;
            Object object5;
            object2 = new jtz(hip.igT + "xml/" + ((kof)object32).getObjectDescriptionFilename());
            object = new rq();
            String string = ((rq)object).s((jtz)object2);
            assert (string != null) : "ResourceName is null for Object = " + ((kof)object32).getObjectDescriptionFilename();
            int n2 = hsj.bvJ().getType(string);
            if (hsj.bvJ().isDescendant(n2, lft.lfB)) {
                assert (object32 instanceof izh);
                object5 = (izh)object32;
                azv2 = new azv();
                azv2.c(((kof)object5).getGUID());
                azv2.S(n2);
                azv2.di(hsj.bvJ().getName(n2));
                azv2.P(((izh)object5).getPosition());
                azv2.l(((izh)object5).getRotation());
                dpt2.a(azv2);
                continue;
            }
            if (!hsj.bvJ().isDescendant(n2, lft.lfC)) continue;
            object5 = hsj.bvJ().getName(n2);
            if (((String)object5).toLowerCase().endsWith("_base")) {
                object4 = ((String)object5).toLowerCase().replace("_base", "");
                n2 = hsj.bvJ().getType((String)object4);
                assert (n2 > 0);
            }
            assert (object32 instanceof izh);
            object4 = (izh)object32;
            azv2 = new azv();
            azv2.c(((kof)object4).getGUID());
            azv2.S(n2);
            azv2.di(hsj.bvJ().getName(n2));
            azv2.P(((izh)object4).getPosition());
            azv2.l(((izh)object4).getRotation());
            dpt2.a(azv2);
        }
        if (!dpt2.asx()) {
            assert (false);
            return;
        }
        if (dpt2.asy() <= 0) {
            assert (false);
            return;
        }
        o o2 = hip.bX(dpt2.asz().Hl());
        object32 = hip.i(o2);
        object2 = object32 = (String)hsj.bwC().get(((String)object32).toLowerCase());
        dpt2.gN((String)object2 + ".xml");
        dpt2.eN((String)object2);
        dpt2.fD(dpt2.asz().aj());
        object = new jsk();
        ((jsk)object).a(dpt2.asB(), dpt2);
    }

    private void aTt() {
        jtn jtn2 = new jtn((Frame)this, false);
        jtn2.setLocationRelativeTo(this);
        jtn2.setVisible(true);
    }

    private void iY(boolean bl2) {
        hvs hvs2 = new hvs(bl2);
        hvs2.setLocation(50, 50);
        hvs2.a(this);
        this.aVC().add(hvs2);
        hvs2.setVisible(true);
    }

    private void aTu() {
        drj drj2 = new drj();
        drj2.setLocation(50, 50);
        drj2.a(this);
        this.aVC().add(drj2);
        drj2.setVisible(true);
    }

    private void aTv() {
        cxu cxu2 = new cxu();
        cxu2.setLocation(50, 50);
        this.aVC().add(cxu2);
        cxu2.setVisible(true);
    }

    private void aTw() {
        gmt gmt2 = new gmt();
        gmt2.setLocation(50, 50);
        this.aVC().add(gmt2);
        gmt2.setVisible(true);
    }

    private void aTx() {
        blc blc2 = new blc();
        blc2.setLocation(50, 50);
        blc2.a(this);
        this.aVC().add(blc2);
        blc2.setVisible(true);
    }

    private void aTy() {
        ecg ecg2 = new ecg();
        ecg2.setLocation(50, 50);
        this.aVC().add(ecg2);
        ecg2.setVisible(true);
    }

    private void aTz() {
        Object[] objectArray = new String[]{"ShaderModel 1", "ShaderModel 2", "ShaderModel 3"};
        String string = (String)JOptionPane.showInputDialog(this.aVC(), "Choose shader model", "Change shader model", 3, null, objectArray, objectArray[0]);
        if (string == null) {
            return;
        }
        lfi lfi2 = (lfi)this.eh(24);
        lfi2.kXg = 1;
        if (string.equals("ShaderModel 1")) {
            lfi2.kXh = 1;
        } else if (string.equals("ShaderModel 2")) {
            lfi2.kXh = 2;
        } else if (string.equals("ShaderModel 3")) {
            lfi2.kXh = 3;
        }
        this.d(lfi2);
    }

    private void aTA() {
        jma jma2 = new jma();
        jma2.setLocation(50, 50);
        jma2.a(this);
        this.aVC().add(jma2);
        jma2.setVisible(true);
    }

    private void aTB() {
        keg keg2 = new keg();
        keg2.a(this);
        this.aVC().add(keg2);
        keg2.setVisible(true);
    }

    private synchronized void aTC() {
        String string = "xml-files/common/specialeffect/specialeffects.xml";
        try {
            new jal().d(string, hsj.bvN());
        }
        catch (iyg iyg2) {
            iyg2.printStackTrace();
            assert (false);
            return;
        }
    }

    private void aTD() {
        jtz jtz2 = new jtz(hip.igT + File.separator + "xml-files/common/specialeffect/effects_for_objects/");
        jtz[] jtzArray = jtz2.a(new fyp("xml"));
        DecimalFormat decimalFormat = new DecimalFormat("##");
        decimalFormat.setMinimumIntegerDigits(2);
        jal jal2 = new jal();
        cqs cqs2 = new cqs();
        avq avq2 = new avq(false);
        for (jtz jtz3 : jtzArray) {
            jtz jtz4;
            if (!jtz3.isFile() || !jtz3.getName().endsWith(".xml") || !(jtz4 = new jtz(hip.igT + "xml-files/object/animation/" + jtz3.getName())).exists()) continue;
            String string = avq2.cP(jtz3.getName());
            cqs2.B(jtz3.getName());
            jny jny2 = cqs2.fD(string);
            assert (jny2 != null);
            List list = jny2.bSQ();
            for (hb hb2 : list) {
                String string2 = byg.ku(hb2.fk());
                double d2 = hb2.fl();
                int n2 = 4;
                for (int i2 = 0; i2 < n2; ++i2) {
                    String string3 = decimalFormat.format(i2);
                    String string4 = this.B(jtz3.getName(), string2) + string3;
                    jal2.b(jtz3.getName(), string4, d2);
                }
            }
        }
        JOptionPane.showMessageDialog(null, "Finished Setting AudioEffect Durations");
    }

    private String B(String string, String string2) {
        int n2 = string.lastIndexOf(".");
        string = string.substring(0, n2);
        String string3 = "se_animaudio:" + string + ":" + string2 + ":";
        return string3;
    }

    private void aTE() {
        List list = this.C(hip.igT + "xml-files/objectspace/", "Resolve Conflicts");
        if (!list.isEmpty()) {
            igv igv2 = new igv();
            for (jtz jtz2 : list) {
                if (!jtz2.isFile()) continue;
                igv2.ag(jtz2);
            }
        }
    }

    private void aTF() {
        ktd ktd2 = new ktd();
        as as2 = new as();
        Map map2 = null;
        try {
            as2.R();
            map2 = krb.iYS;
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        if (map2 == null) {
            assert (false);
            return;
        }
        int n2 = 32;
        int n3 = 0;
        int n4 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n2; ++i3) {
                String string = hip.i(new o(i2, i3)).toLowerCase();
                int n5 = this.a(string, ktd2);
                ArrayList arrayList = kvs.cgy();
                arrayList.add(new kic(string + ".lvl", n5));
                fzs fzs2 = new fzs();
                fzs2.ax(arrayList);
                fzs2.kd(string);
                map2.put(fzs2.aZM(), fzs2);
                ++n3;
                arrayList = kvs.cgy();
                arrayList.add(new kic("empty/" + string + "_empty.lvl", n5));
                fzs2 = new fzs();
                fzs2.ax(arrayList);
                fzs2.kd(string + "_empty");
                map2.put(fzs2.aZM(), fzs2);
                ++n4;
            }
        }
        aah aah2 = new aah();
        aah2.a(map2);
        JOptionPane.showMessageDialog(this, "Generated New Zone entries for [" + n3 + "] Levels, and new Empty Zones for [" + n4 + "] Empty Levels");
    }

    private int a(String string, ktd ktd2) {
        int n2 = 0;
        String string2 = hip.igT + "xml-files/objectspace/" + "built_tiles/";
        String string3 = string2 + string + "/" + string + ".xml";
        Document document = null;
        try {
            document = jqv.al(new jtz(string3));
        }
        catch (kfc kfc2) {
            // empty catch block
        }
        if (document != null) {
            SFGUID sFGUID = ktd2.n(document);
            n2 = sFGUID.getObjectSpaceGUID();
        }
        return n2;
    }

    private void aTG() {
    }

    private void aTH() {
        gcb gcb2 = new gcb();
        this.aVC().add(gcb2);
        gcb2.a(this);
        gcb2.setVisible(true);
    }

    private void aTI() {
        hjg hjg2 = new hjg((Frame)this, false);
        hjg2.setLocationRelativeTo(this);
        hjg2.a(this);
        hjg2.setVisible(true);
    }

    private void aTJ() {
        bbl bbl2 = new bbl(this, false, this);
        bbl2.setLocationRelativeTo(this);
        bbl2.setVisible(true);
    }

    private void aTK() {
        int n2 = JOptionPane.showConfirmDialog(this, "Are you sure you want to export the quests to XML files?", "Quest Export", 0, 3);
        if (n2 != 0) {
            return;
        }
        this.setCursor(new Cursor(3));
        ldv ldv2 = new ldv();
        boolean bl2 = ldv2.cjN();
        if (!bl2) {
            JOptionPane.showMessageDialog(this, "Error Connecting to Database! Check Log!", "Database Error", 0);
            return;
        }
        jtz jtz2 = new jtz(hip.igT + "xml-files/server/quests/simple/");
        jtz jtz3 = new jtz(hip.igT + "xml-files/server/quests/complex/");
        assert (jtz2.exists()) : "SimpleQuest directory does not exist -> " + jtz2.getAbsolutePath();
        assert (jtz3.exists()) : "ComplexQuest directory does not exist -> " + jtz3.getAbsolutePath();
        kqo.as(jtz2);
        kqo.as(jtz3);
        List list = ldv2.MT();
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        String string = "";
        String string2 = "";
        String string3 = "";
        lin lin2 = new lin();
        for (SFQuestDefinition sFQuestDefinition : list) {
            if (sFQuestDefinition.Filename != null && sFQuestDefinition.Filename.length() > 0) {
                if (sFQuestDefinition.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
                    if (arrayList.contains(sFQuestDefinition.Filename)) {
                        string3 = string3 + "ERROR: ComplexQuest Filename  [" + sFQuestDefinition.Filename + "] already exists. Will be overwritten!\n";
                    }
                    arrayList.add(sFQuestDefinition.Filename);
                } else {
                    if (arrayList2.contains(sFQuestDefinition.Filename)) {
                        string2 = string2 + "ERROR: SimpleQuest Filename  [" + sFQuestDefinition.Filename + "] already exists. Will be overwritten!\n";
                    }
                    arrayList2.add(sFQuestDefinition.Filename);
                }
                try {
                    lin2.a(sFQuestDefinition, sFQuestDefinition.Filename);
                }
                catch (iyg iyg2) {
                    dkh.c(5, this.getClass().getSimpleName(), "exportQuestsToFile() : Error saving Quest [" + sFQuestDefinition.Filename + "] -->");
                    iyg2.printStackTrace();
                }
                continue;
            }
            string = string + "[" + sFQuestDefinition.Type.name() + "] ---- " + sFQuestDefinition.Name + "\n";
        }
        lin2.c(arrayList2, arrayList);
        string = string + string3;
        string = string + string2;
        if (string.length() > 0) {
            mi mi2 = new mi((Frame)this, false);
            mi2.ab(string);
            mi2.ac("These quests were not exported because they do not have a filename.\nPlease edit the quests and set a filename!");
            mi2.setLocationRelativeTo(this);
            mi2.setVisible(true);
            this.setCursor(new Cursor(0));
            return;
        }
        this.setCursor(new Cursor(0));
        JOptionPane.showMessageDialog(this, "All Quests Were Exported.");
    }

    private void aTL() {
        hx hx2 = new hx();
        hx2.fC();
        JOptionPane.showMessageDialog(this, "All quest targets were exported.");
    }

    private void aTM() {
        hff hff2 = new hff((Frame)this, false);
        hff2.setLocationRelativeTo(this);
        hff2.setVisible(true);
    }

    private void aTN() {
        cej cej2 = new cej();
        this.aVC().add(cej2);
        cej2.a(this);
        cej2.setVisible(true);
    }

    private void aTO() {
        gtb gtb2 = new gtb();
        this.aVC().add(gtb2);
        gtb2.a(this);
        gtb2.setVisible(true);
    }

    private void aTP() {
        led led2 = new led();
        this.aVC().add(led2);
        led2.a(this);
        led2.setVisible(true);
    }

    private void aTQ() {
        hjc hjc2 = new hjc();
        this.aVC().add(hjc2);
        hjc2.a(this);
        hjc2.setVisible(true);
    }

    private void aTR() {
        adj adj2 = new adj();
        this.aVC().add(adj2);
        adj2.a(this);
        adj2.setVisible(true);
    }

    private void aTS() {
        itw itw2 = new itw();
        this.aVC().add(itw2);
        itw2.a(this);
        itw2.setVisible(true);
    }

    private void aTT() {
        jpx jpx2 = new jpx();
        this.a(jpx2);
    }

    private void aTU() {
        lij lij2 = new lij();
        lij2.a(this);
        this.aVC().add(lij2);
        lij2.setVisible(true);
    }

    private void aTV() {
        geo geo2 = new geo();
        geo2.a(this);
        this.aVC().add(geo2);
        geo2.setVisible(true);
    }

    private void aTW() {
        fsd fsd2 = new fsd();
        this.aVC().add(fsd2);
        fsd2.setVisible(true);
    }

    private void aTX() {
        crk crk2 = new crk();
        this.aVC().add(crk2);
        crk2.setVisible(true);
    }

    private void aTY() {
        bwc bwc2 = new bwc(this);
        bwc2.a(this);
        this.aVC().add(bwc2);
        bwc2.setVisible(true);
    }

    private void aTZ() {
        int n2 = JOptionPane.showInternalConfirmDialog(this.aVC(), "Do you want to set the camera position as a spawn position for a tile?");
        if (n2 != 0) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3(act.agL);
        String string = JOptionPane.showInternalInputDialog(this.aVC(), "Name of tile to set Camera position on:");
        if (string == null) {
            return;
        }
        oi oi2 = new oi();
        Map map2 = oi2.lp();
        List list = (List)map2.get(string = string.toLowerCase());
        if (list == null) {
            list = kvs.cgy();
        }
        list.clear();
        list.add(sFVector3);
        map2.put(string, list);
        jpj jpj2 = new jpj();
        jpj2.x(map2);
    }

    private void aUa() {
        List list = this.C(hip.igT + "xml/_newxmlfiles/", "Add Terrain Info");
        if (!list.isEmpty()) {
            rq rq2 = new rq();
            jtz jtz2 = null;
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                jtz2 = (jtz)list.get(i2);
                rq2.q(jtz2);
            }
            String string = "Added <Extras> info to [" + list.size() + "] XML file(s)";
            this.jx(string);
            JOptionPane.showMessageDialog(this, string);
        }
    }

    private void aUb() {
        float f2 = 1000.0f;
        List list = this.C(hip.igT + "xml/_newxmlfiles/", "Add Terrain Info");
        if (!list.isEmpty()) {
            rq rq2 = new rq();
            jtz jtz2 = null;
            int n2 = 0;
            int n3 = list.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                jtz2 = (jtz)list.get(i2);
                float f3 = rq2.r(jtz2);
                if (!(f3 > 1000.0f)) continue;
                ++n2;
                String string = "File [" + jtz2 + "] Has Radius [" + f3 + " > " + 1000.0f + "]";
                this.jx(string);
            }
            String string = "Checked radius of [" + list.size() + "] XML file(s). Found [" + n2 + "] bad files.";
            this.jx(string);
            JOptionPane.showMessageDialog(this, string);
        }
    }

    private synchronized void aUc() {
        List list = this.C(hip.igT + "xml-files/objectspace/", "Fix OS Files");
        if (!list.isEmpty()) {
            aa aa2 = new aa();
            jtz jtz2 = null;
            boolean bl2 = false;
            int n2 = 0;
            int n3 = list.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                jtz2 = (jtz)list.get(i2);
                bl2 = aa2.i(jtz2);
                if (!bl2) continue;
                ++n2;
            }
            String string = "Added <SFObjectSpaceType> Node to [" + n2 + "] of [" + list.size() + "] XML file(s)";
            this.jx(string);
            JOptionPane.showMessageDialog(this, string);
        }
    }

    private void aUd() {
        if (bnn.Tr() == null) {
            bnn bnn2 = new bnn();
            bnn2.b(this);
            this.aVC().add(bnn2);
            bnn2.it();
            if (bnn2.TD()) {
                bnn2.setVisible(true);
            } else {
                bnn2.close();
            }
        }
    }

    private void aUe() {
        bwq bwq2 = new bwq();
        this.aVC().add(bwq2);
        bwq2.a(this);
        bwq2.setVisible(true);
    }

    private void aUf() {
        agu agu2 = new agu();
        agu2.a(this);
        this.aVC().add(agu2);
        agu2.setVisible(true);
    }

    private void aUg() {
        dwn dwn2 = new dwn(this);
        this.aVC().add(dwn2);
        dwn2.setVisible(true);
    }

    private void aUh() {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/objectspace/");
            krn2.setMultiSelectionEnabled(true);
            krn2.setFileSelectionMode(2);
            n2 = krn2.showDialog(this, "Change Resource Type");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtz[] jtzArray = krn2.cft();
        if (jtzArray != null && n2 == 0) {
            ArrayList arrayList = kvs.cgy();
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                if (!jtzArray[i2].isDirectory()) continue;
                kqo.a(jtzArray[i2], null, arrayList, true);
            }
            for (jtz jtz2 : arrayList) {
                String string = kqo.qR(jtz2.getAbsolutePath());
                if (!jtz2.isDirectory() && string.length() == 3 && !kqo.b(jtz2, 24)) continue;
            }
        }
    }

    private void aUi() {
        if (act.agr != null) {
            String string;
            jtz jtz2;
            rq rq2;
            String string2;
            kof kof2 = this.br(act.agr);
            if (kof2 != null && (string2 = (rq2 = new rq()).m(jtz2 = new jtz(hip.igT + "xml/" + kof2.getObjectDescriptionFilename()))) != null && jtz2.exists() && (string = JOptionPane.showInputDialog(this, "Selected Object Mesh = " + string2 + ", GUID " + kof2.getGUID() + ". Input OutFilename: ", string2)) != null) {
                cmu cmu2 = (cmu)this.g(4121);
                cmu2.hD(bvd.cUO);
                cmu2.l(bvd.cUO);
                cmu2.lO(1);
                cmu2.setMeshName(hip.igT + "mesh/" + string2);
                cmu2.fs(hip.igT + "mesh/" + string);
                cmu2.c(kof2.getGUID());
                this.a(cmu2);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Must select object!");
        }
    }

    private void aUj() {
    }

    private void aUk() {
        bbs bbs2 = new bbs();
        bbs2.a(this);
        this.aVC().add(bbs2);
        bbs2.setVisible(true);
    }

    private void aUl() {
        hap hap2 = new hap();
        hap2.a(this);
        this.aVC().add(hap2);
        hap2.setVisible(true);
    }

    private void aUm() {
    }

    private void aUn() {
        grn grn2 = (grn)this.g(4115);
        grn2.db(4);
        grn2.setShaderName("");
        this.gPM.a(grn2);
        String string = "Reloading all shaders";
        this.jx(string);
    }

    private void aUo() {
        ciz ciz2 = new ciz();
        ciz2.aes();
        jtz jtz2 = new jtz(hip.igT + "/" + "xml-files/worlddata/" + "worldata_preview.xml");
        gky gky2 = (gky)this.g(4097);
        gky2.wu(3);
        gky2.X(jtz2);
        gky2.kp(true);
        this.gPM.a(gky2);
        String string = "Saving Finalized Worlddata [" + jtz2 + "]";
        this.jx(string);
        int n2 = JOptionPane.showConfirmDialog(this, "Preprocess whole scene? (Can take a few minutes)");
        if (n2 == 0) {
            ArrayList arrayList = kvs.cgy();
            arrayList.add(jtz2);
            this.av(arrayList);
        }
        JOptionPane.showMessageDialog(this, "Data Prepared for Running Standalone. Quit and run Standalone application.");
    }

    private void aUp() {
        JInternalFrame[] jInternalFrameArray = this.fsO.getAllFrames();
        for (int i2 = 0; i2 < jInternalFrameArray.length; ++i2) {
            if (!(jInternalFrameArray[i2] instanceof kea) || !act.agJ) continue;
            jInternalFrameArray[i2].moveToFront();
            return;
        }
        kea kea2 = new kea();
        kea2.a(this);
        this.aVC().add(kea2);
        kea2.setVisible(true);
    }

    private void aUq() {
        dzb dzb2 = new dzb(kvs.cgy(), "Not saved yet!");
        dzb2.a(this);
        this.aVC().add(dzb2);
        dzb2.setVisible(true);
    }

    private void aUr() {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "worldbuilder/palette-configs/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            ccq ccq2 = new ccq();
            List list = ccq2.C((jtz)object);
            dzb dzb2 = new dzb(list, ((File)object).getName());
            dzb2.a(this);
            this.aVC().add(dzb2);
            dzb2.setVisible(true);
        }
    }

    private void aUs() {
        jtz[] jtzArray;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/worlddata/");
            jtzArray = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)jtzArray);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setMultiSelectionEnabled(true);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtzArray = krn2.cft();
        if (jtzArray != null && n2 == 0) {
            lfk lfk2 = new lfk(jtzArray);
            this.aVC().add(lfk2);
            lfk2.setVisible(true);
        }
    }

    private void aUt() {
        String string = hip.igT + "xml-files/objectspace/" + "built_tiles";
        jtz[] jtzArray = new jtz(string).a(new cv());
        if (jtzArray != null && jtzArray.length != 0) {
            gju gju2 = new gju();
            ArrayList arrayList = kvs.cgy();
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                arrayList.add(jtzArray[i2]);
            }
            gju2.aH(arrayList);
            JOptionPane.showMessageDialog(this, "WorldData Generated for [" + arrayList.size() + "] Worlddata files!");
        }
    }

    private void aUu() {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/objectspace/");
            krn2.setMultiSelectionEnabled(true);
            krn2.setFileSelectionMode(1);
            n2 = krn2.showDialog(this, "Add Coastal Planes");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtz[] jtzArray = krn2.cft();
        if (jtzArray != null && n2 == 0) {
            aa aa2 = new aa();
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                aa2.c(jtzArray[i2]);
            }
        }
    }

    private void aUv() {
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/objectspace/");
            krn2.setMultiSelectionEnabled(true);
            krn2.setFileSelectionMode(1);
            n2 = krn2.showDialog(this, "Set TerrainTile MeshType");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtz[] jtzArray = krn2.cft();
        if (jtzArray != null && n2 == 0) {
            aa aa2 = new aa();
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                aa2.b(jtzArray[i2]);
            }
        }
    }

    private void aUw() {
        jtz[] jtzArray;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml/_newxmlfiles/");
            jtzArray = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)jtzArray);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            krn2.setMultiSelectionEnabled(true);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtzArray = krn2.cft();
        if (jtzArray != null && n2 == 0) {
            lfk lfk2 = new lfk(jtzArray);
            this.aVC().add(lfk2);
            lfk2.setVisible(true);
        }
    }

    private void aUx() {
        jtz[] jtzArray;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml/_newxmlfiles/");
            jtzArray = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)jtzArray);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(2);
            krn2.setMultiSelectionEnabled(true);
            n2 = krn2.showDialog(this, "Delete Backup Dirs");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        jtzArray = krn2.cft();
        String string = "wb-backup/".substring(0, "wb-backup/".length() - 1);
        if (jtzArray != null && n2 == 0) {
            int n3;
            ArrayList arrayList = kvs.cgy();
            for (n3 = 0; n3 < jtzArray.length; ++n3) {
                if (!jtzArray[n3].isDirectory()) continue;
                kqo.a(jtzArray[n3], (java.io.FileFilter)new cv(), arrayList, true);
            }
            n3 = 0;
            for (jtz jtz2 : arrayList) {
                if (!jtz2.isDirectory() || !jtz2.getAbsolutePath().toLowerCase().contains(string)) continue;
                kqo.e(jtz2, true);
                ++n3;
            }
            JOptionPane.showMessageDialog(this, n3 + "Backup directories removed.");
        }
    }

    private void aUy() {
        goh goh2 = (goh)this.g(4104);
        goh2.gz(2);
        goh2.setWidth(80.0f);
        goh2.bT(10.0f);
        goh2.bU(50.0f);
        this.a(goh2);
    }

    private void aUz() {
        goh goh2 = (goh)this.g(4104);
        goh2.gz(1);
        goh2.setRadius(5.0f);
        goh2.gA(100);
        goh2.gB(100);
        this.a(goh2);
    }

    private void aUA() {
        List list = this.C(hip.igT + "xml-files/objectspace/", "Resolve Conflicts");
        if (!list.isEmpty()) {
            igv igv2 = new igv();
            igv2.aP(list);
        }
    }

    private void aUB() {
        List list = this.C(hip.igT + "xml-files/objectspace/", "Add Used OS GUIDs");
        if (!list.isEmpty()) {
            igv igv2 = new igv();
            igv2.aQ(list);
        }
    }

    private void aUC() {
        List list = this.C(hip.igT + "xml-files/objectspace/", "Scale and Move");
        if (!list.isEmpty()) {
            eky eky2 = new eky();
            jtz[] jtzArray = list.toArray(new jtz[list.size()]);
            int n2 = JOptionPane.showConfirmDialog(this, "Translate to new Origo?", "Translate to new Origo?", 1);
            double d2 = 1.0;
            boolean bl2 = false;
            if (n2 == 2) {
                return;
            }
            if (n2 == 0) {
                bl2 = true;
            }
            float f2 = 20324.047f;
            float f3 = -228.70865f;
            float f4 = 2334.496f;
            if (bl2) {
                f2 = -((float)((double)hip.idM.W * 78.7401574 * (double)hip.idN.x / 2.0)) + (float)((double)hip.idN.x * 78.7401574 / 2.0);
                f4 = -((float)((double)hip.idM.H * 78.7401574 * (double)hip.idN.z / 2.0)) + (float)((double)hip.idN.z * 78.7401574 / 2.0);
            }
            SFVector3 sFVector3 = new SFVector3(f2, f3, f4);
            List list2 = eky2.a(jtzArray, d2, sFVector3);
            boolean bl3 = false;
            if (list2 == null || list2.isEmpty() || bl3) {
                // empty if block
            }
        }
    }

    private void au(List list) {
        if (!list.isEmpty()) {
            String string = null;
            String string2 = null;
            float f2 = 1.0f;
            rq rq2 = new rq();
            izh izh2 = null;
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                izh2 = (izh)list.get(i2);
                String string3 = hip.igT + "xml/" + izh2.getObjectDescriptionFilename();
                string3 = rq2.m(new jtz(string3));
                string = hip.igT + "mesh/" + "scaled" + "/" + string3;
                string2 = hip.igT + "mesh/" + string3;
                ktl ktl2 = (ktl)this.g(4105);
                ktl2.M(1);
                ktl2.o(string2);
                ktl2.p(string);
                ktl2.m(true);
                ktl2.n(false);
                ktl2.setScale(f2);
                ktl2.x(f2);
                this.a(ktl2);
            }
            String string4 = list.size() + " SFFile(s) Scaled with factor [" + f2 + "] !";
            this.jx(string4);
        }
    }

    private void aUD() {
        int n2 = 0;
        List list = this.C(hip.igT + "xml/_newxmlfiles/", "Make it so!");
        if (!list.isEmpty()) {
            jtz[] jtzArray = list.toArray(new jtz[list.size()]);
            jtz jtz2 = new jtz(hip.igT + "xml/");
            jtz jtz3 = new jtz(hip.igT + "xml/_newxmlfiles/");
            jtz[] jtzArray2 = jtz2.a(this.csO);
            ArrayList arrayList = kvs.cgy();
            if (jtzArray2 != null) {
                for (int i2 = 0; i2 < jtzArray2.length; ++i2) {
                    if (jtzArray2[i2].isDirectory() && jtzArray2[i2].equals(jtz3)) continue;
                    this.a(jtzArray2[i2], arrayList, true);
                }
            }
            if (!arrayList.isEmpty()) {
                jtz[] jtzArray3 = arrayList.toArray(new jtz[arrayList.size()]);
                jtz jtz4 = null;
                jtz jtz5 = null;
                boolean bl2 = false;
                for (int i3 = 0; i3 < jtzArray.length; ++i3) {
                    jtz4 = jtzArray[i3];
                    for (int i4 = 0; i4 < jtzArray3.length; ++i4) {
                        jtz5 = jtzArray3[i4];
                        if (!jtz4.getName().equals(jtz5.getName())) continue;
                        ++n2;
                        bl2 = jtz5.delete();
                        if (!bl2) {
                            // empty if block
                        }
                        if (bl2 = jtz4.renameTo(jtz5)) continue;
                    }
                }
            }
            String string = "::: [" + n2 + "] of [" + jtzArray.length + "] files have been resorted";
            JOptionPane.showInternalMessageDialog(this.getContentPane(), string, "Sort and Replace Files", -1);
        }
    }

    private void aUE() {
        List list = this.D(hip.igT + "mesh/_newmeshfiles/", "Scale Mesh(es)");
        if (!list.isEmpty()) {
            jtz jtz2 = null;
            String string = null;
            String string2 = null;
            float f2 = 0.0127f;
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                jtz2 = (jtz)list.get(i2);
                string = hip.igT + "mesh/" + "scaled" + "/" + jtz2.getName();
                string2 = jtz2.getAbsolutePath();
                ktl ktl2 = (ktl)this.g(4105);
                ktl2.M(1);
                ktl2.o(string2);
                ktl2.p(string);
                ktl2.m(true);
                ktl2.n(false);
                ktl2.setScale(f2);
                ktl2.x(f2);
                this.a(ktl2);
            }
            String string3 = list.size() + " SFFile(s) Scaled with factor [" + f2 + "] !";
            this.jx(string3);
        }
    }

    private void aUF() {
        List list = this.C(hip.igT + "xml/", "Create New XMLFiles");
        jtz jtz2 = null;
        String string = null;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jtz2 = (jtz)list.get(i2);
            string = jtz2.getAbsolutePath();
            string = string.toLowerCase();
            bzk bzk2 = (bzk)this.g(4106);
            bzk2.kz(1);
            bzk2.eO(jtz2.getName());
            String string2 = jtz2.getName() + ".blend";
            bzk2.eP(string2);
            bzk2.eR("shadertblend.xml");
            bzk2.eT("ShaderTBlendTex3.xml");
            bzk2.eS("shadertblenddef.xml");
            bzk2.eQ("");
            this.a(bzk2);
        }
    }

    private void aUG() {
        List list = this.C(hip.igT + "xml/", "Create New XMLFiles");
        jtz jtz2 = null;
        String string = null;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jtz2 = (jtz)list.get(i2);
            string = jtz2.getAbsolutePath();
            string = string.toLowerCase();
            bzk bzk2 = (bzk)this.g(4106);
            bzk2.kz(2);
            bzk2.eO(jtz2.getName());
            String string2 = jtz2.getName() + ".blend";
            bzk2.eP(string2);
            Object[] objectArray = new String[]{"Preview Blend", "Preview PS Blend", "Shadow PS Blend", "Shadow Blend"};
            String string3 = (String)JOptionPane.showInternalInputDialog(this.getContentPane(), "Choose Blend Method", "Blend Method", 3, null, objectArray, objectArray[0]);
            if (string3 == null) continue;
            if (string3.equals(objectArray[0])) {
                bzk2.eR("shadertblend.xml");
                bzk2.eT("ShaderTBlendTex3.xml");
                bzk2.eS("shadertblenddef.xml");
            }
            if (string3.equals(objectArray[1])) {
                bzk2.eR("shadertblendtex.xml");
                bzk2.eT("ShaderTBlendTex3.xml");
                bzk2.eS("shadertblenddef.xml");
                bzk2.dV(true);
            } else if (string3.equals(objectArray[2])) {
                bzk2.eR("shadertblendshtex.xml");
                bzk2.eT("ShaderTBlendSHTex3.xml");
                bzk2.eS("shadertblenddefsh.xml");
                bzk2.dV(true);
            } else if (string3.equals(objectArray[3])) {
                bzk2.eR("shadertblendsh.xml");
                bzk2.eT("ShaderTBlendTex3.xml");
                bzk2.eS("shadertblenddefsh.xml");
            } else {
                return;
            }
            bzk2.eQ("");
            this.a(bzk2);
        }
        this.jx(list.size() + " new XML file(s) to be processed");
    }

    private void aUH() {
        List list;
        bkt bkt2 = new bkt((Frame)this, true);
        bkt2.setLocationRelativeTo(this);
        bkt2.setVisible(true);
        String string = bkt2.Qt();
        if (string != null && !(list = this.C(hip.igT + "xml/", "Change Shader")).isEmpty()) {
            jtz jtz2 = null;
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                jtz2 = (jtz)list.get(i2);
                this.gPL.x(jtz2);
                this.gPL.h("Normal", string);
                this.gPL.FQ();
                System.runFinalization();
            }
            String string2 = "Shaders changed in " + list.size() + " XML file(s)";
            this.jx(string2);
        }
    }

    private void aUI() {
        int n2;
        dfw dfw2 = new dfw((Frame)this, true);
        dfw2.setLocationRelativeTo(this);
        dfw2.setVisible(true);
        if (!dfw2.apw() || dfw2.apr() == -1) {
            return;
        }
        boolean bl2 = false;
        boolean bl3 = false;
        float f2 = dfw2.getScale();
        boa boa2 = act.ahm[dfw2.apr()];
        boolean bl4 = dfw2.aps();
        boolean bl5 = dfw2.apt();
        boolean bl6 = dfw2.apu();
        boolean bl7 = dfw2.apv();
        if (boa2 == null) {
            return;
        }
        if (boa2.TV() == SFObjectConvertType$ConvertTypes.DUMMY) {
            bl2 = true;
        }
        if (boa2.TV() == SFObjectConvertType$ConvertTypes.SPAWNABLE) {
            bl3 = true;
        }
        boolean bl8 = bl2;
        boolean bl9 = bl3;
        List list = this.E(hip.igT + "mesh/_newmeshfiles/", "Full preprocessing");
        if (list.isEmpty()) {
            return;
        }
        if (bl6 && (n2 = JOptionPane.showConfirmDialog(this, "Do you want to reset collision schemes to default?", "Reset Collision Schemes?", 0)) != 0) {
            return;
        }
        if (bl7) {
            jtz jtz2 = new jtz(".\\dump\\dfdata\\");
            this.c("Deleting files..", "Full preprocessing", 0, 0);
            kqo.e(jtz2, true);
        }
        cdm cdm2 = new cdm(this, bl8, bl9, f2, boa2, bl4, bl5, bl6, list);
        cdm2.start();
    }

    private void a(boolean bl2, boolean bl3, float f2, boa boa2, boolean bl4, boolean bl5, boolean bl6, List list) {
        if (bl4) {
            this.c("Finding files..", "Full preprocessing", 0, 0);
        } else {
            this.c("Creating files..", "Full preprocessing", 0, 0);
        }
        ArrayList arrayList = kvs.cgy();
        boolean bl7 = false;
        jtz jtz2 = null;
        String string = null;
        this.ayF.eM(true);
        String string2 = hip.igT + "xml/_newxmlfiles/";
        jtz jtz3 = new jtz(string2);
        if (list.size() > 0 && bl4) {
            this.c("Populating cache..", "Full preprocessing", 0, 0);
            this.ayF.D(new jtz(hip.igT + File.separator + "xml/"));
            this.c("Populating cache.. *DONE*", "Full preprocessing", 0, 0);
        }
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jtz2 = (jtz)list.get(i2);
            string = jtz2.getAbsolutePath();
            List list2 = this.ayF.a(jtz2, jtz3, boa2, bl4);
            assert (list2 != null) : "XMLTempFiles are null! Check MeshConverter Errors.";
            for (jtz jtz4 : list2) {
                assert (jtz4 != null) : "XMLTempFile is null.";
                if (boa2.TV() == SFObjectConvertType$ConvertTypes.TERRAIN) {
                    if (!this.jy(jtz2.getName())) {
                        return;
                    }
                    string = jtz2.getName();
                    if (!this.jA(string = string.toLowerCase())) {
                        return;
                    }
                    try {
                        Thread.sleep(500L);
                    }
                    catch (InterruptedException interruptedException) {
                        interruptedException.printStackTrace();
                    }
                    if (!this.jz(string)) {
                        rq rq2 = new rq();
                        String string3 = jtz2.getName();
                        int n3 = string3.lastIndexOf(".");
                        if (n3 == -1) assert (false);
                        string3 = string3.substring(0, n3);
                        string3 = string3 + ".xml";
                        jtz jtz5 = new jtz(jtz3 + "/" + string3);
                        rq2.a(jtz5, false);
                    }
                }
                arrayList.add(jtz4);
                if (bl4) {
                    this.c("Found file [" + jtz4 + "]", "Full preprocessing", list.size(), i2 + 1);
                    continue;
                }
                this.c("Created file [" + jtz4 + "]", "Full preprocessing", list.size(), i2 + 1);
            }
        }
        this.ayF.eM(false);
        this.ayF.clearCache();
        assert (!arrayList.isEmpty());
        ha ha2 = new ha();
        ha2.lI = arrayList;
        ha2.lK = bl2;
        ha2.lM = bl3;
        ha2.lH = f2;
        ha2.lG = bl5;
        ha2.lO = bl6;
        ha2.lN = boa2.TU() == SFObjectConvertType$PhysicsTypes.PHY_SPAWNABLE ? SFObjectConvertType$PhysicsTypes.PHY_ELEVATOR.getValue() : boa2.TU().getValue();
        jlp jlp2 = (jlp)this.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = ha2;
        this.a(jlp2);
    }

    private void c(String string, String string2, int n2, int n3) {
        bim bim2 = (bim)this.g(4098);
        bim2.dQ(string);
        bim2.setMessageType(3);
        bim2.dR(string2);
        bim2.cL(true);
        bim2.cuI = n3;
        bim2.cuH = n2;
        bim2.cuG = false;
        this.b(bim2);
    }

    private boolean jy(String string) {
        String string2 = hip.igT + "worldbuilder/vegetation/";
        String string3 = hip.igT + "xml/detailtexture/";
        string = string.substring(0, string.lastIndexOf("."));
        String string4 = string + "_detail_textures.xml";
        jtz jtz2 = new jtz(string3 + string4);
        if (!jtz2.exists()) {
            JOptionPane.showMessageDialog(this.aVC(), "Cannot process as terrain tile. Detail texture file [" + jtz2 + "] is missing!", "Processing Failed", 0);
            return false;
        }
        jtz jtz3 = new jtz(string2 + string + ".xml");
        if (!jtz3.exists()) {
            JOptionPane.showMessageDialog(this.aVC(), "Cannot process as terrain tile. Vegetation XML file [" + jtz3 + "] is missing!", "Processing Failed", 0);
            return false;
        }
        return true;
    }

    private boolean jz(String string) {
        String string2 = hip.igT + "veg/";
        string = string.substring(0, string.lastIndexOf("."));
        jtz jtz2 = new jtz(string2 + string + ".sfv");
        if (!jtz2.exists()) {
            String string3 = "Cannot process as terrain tile. Vegetation file [" + jtz2 + "] is missing!";
            return false;
        }
        return true;
    }

    private boolean jA(String string) {
        jtz jtz2;
        String string2 = hip.igT + "worldbuilder/vegetation/";
        int n2 = string.lastIndexOf(".");
        if (n2 != -1) {
            string = string.substring(0, n2);
            string = string + ".xml";
        }
        if (!(jtz2 = new jtz(string2 + string)).exists()) {
            JOptionPane.showMessageDialog(this.aVC(), "Vegetation SFFile [" + jtz2 + "] does not exist!");
            return false;
        }
        of of2 = (of)this.g(4116);
        of2.bA(of.Jf);
        of2.ao("");
        of2.ap("axaxa.sfm");
        of2.aj(1.0f);
        of2.an(string2 + "vegetation.xml");
        of2.ar("nature/");
        of2.as(string2 + "region_material.xml");
        of2.aq(jtz2.getPath());
        of2.setXMLFileName("terrain/" + jtz2.getName());
        ges ges2 = new ges();
        ges2.setMeshName("");
        ges2.kp("");
        of2.a(new ges[]{ges2});
        this.a(of2);
        return true;
    }

    private void aUJ() {
        assert (false) : "disabled!";
    }

    public void aUK() {
        List list = this.C(hip.igT + "xml/", "Process XMLFiles");
        jtz jtz2 = null;
        String string = null;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jtz2 = (jtz)list.get(i2);
            string = jtz2.getAbsolutePath();
            string = string.toLowerCase();
            ijf ijf2 = (ijf)this.g(4107);
            ijf2.ao(32);
            ijf2.C(false);
            ijf2.setXMLFileName(jtz2.getAbsolutePath());
            ijf2.o(jtz2.getAbsolutePath());
            ijf2.jY(this.DT());
            ijf2.B(true);
            ijf2.setVersion("1");
            ijf2.G(jtz2.getAbsolutePath());
            ijf2.H(jtz2.getAbsolutePath());
            ijf2.F(jtz2.getAbsolutePath());
            ijf2.A(false);
            this.a(ijf2);
        }
        this.jx(list.size() + " new XML file(s) to be processed");
    }

    private void aUL() {
        List list = this.D(hip.igT + "mesh/", "Optimize Meshes");
        if (!list.isEmpty()) {
            jtz jtz2 = null;
            String string = hip.igT + "mesh/";
            String string2 = null;
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                jtz2 = (jtz)list.get(i2);
                string2 = jtz2.getName();
                string2 = string2.toLowerCase();
                ijf ijf2 = (ijf)this.g(4107);
                ijf2.ao(1);
                ijf2.setXMLFileName(string2);
                ijf2.o(jtz2.getAbsolutePath());
                ijf2.jY(this.DT());
                ijf2.B(false);
                ijf2.setVersion("Normal");
                ijf2.G(string2);
                String string3 = string + "optimized" + "/" + jtz2.getName();
                ijf2.H(string3);
                ijf2.F(string3);
                ijf2.A(true);
                this.a(ijf2);
            }
            this.jx(list.size() + " SFFile(s) Optimized!");
        }
    }

    private void aUM() {
        assert (false) : "DISABLED!";
    }

    private void aUN() {
        List list = this.C(hip.igT + "xml/" + "building/all/clan_cities/", "PreProcess Structues");
        if (!list.isEmpty()) {
            rq rq2 = new rq();
            Object var3_3 = null;
            Object var4_4 = null;
            cdj cdj2 = new cdj(this, list);
            cdj2.start();
        }
    }

    private void aUO() {
        assert (false) : "disabled!";
    }

    private void aUP() {
        List list = this.C(hip.igT + "xml-files/worlddata/", "Preprocess SCENE");
        this.av(list);
    }

    private void aUQ() {
        List list = this.C(hip.igT + "xml-files/worlddata/", "Preprocess SCENE");
        this.aw(list);
    }

    private void av(List list) {
        if (!list.isEmpty()) {
            String string = JOptionPane.showInputDialog(this, "Enter Number of rays", "Light rays", 3);
            int n2 = 128;
            try {
                n2 = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                JOptionPane.showInternalMessageDialog(this.getContentPane(), "Wrong Number format!", "Error", 0);
                return;
            }
            string = JOptionPane.showInputDialog(this, "Enter Number of Bounces", "Ray Bounces", 3);
            int n3 = 0;
            try {
                n3 = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                JOptionPane.showInternalMessageDialog(this.getContentPane(), "Wrong Number format!", "Error", 0);
                return;
            }
            jtz jtz2 = null;
            String string2 = hip.igT + "xml-files/worlddata/";
            String string3 = null;
            int n4 = list.size();
            for (int i2 = 0; i2 < n4; ++i2) {
                jtz2 = (jtz)list.get(i2);
                string3 = jtz2.getAbsolutePath();
                string3 = string3.substring(string2.length());
                cxe cxe2 = (cxe)this.g(4108);
                cxe2.mK(1);
                cxe2.G(jtz2);
                cxe2.mJ(n3);
                cxe2.mI(n2);
                this.a(cxe2);
            }
            this.jx(list.size() + " Scene(s) Preprocessed!");
        }
    }

    private void aw(List list) {
        if (!list.isEmpty()) {
            jtz jtz2 = null;
            String string = hip.igT + "xml-files/worlddata/";
            String string2 = null;
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                jtz2 = (jtz)list.get(i2);
                string2 = jtz2.getAbsolutePath();
                string2 = string2.substring(string.length());
                cxe cxe2 = (cxe)this.g(4108);
                cxe2.mK(2);
                cxe2.G(jtz2);
                cxe2.mJ(0);
                cxe2.mI(0);
                this.a(cxe2);
            }
            String string3 = list.size() + " Scene(s) Preprocessed for Convex HULL!";
            this.jx(string3);
        }
    }

    private void aUR() {
        jnj jnj2 = new jnj();
        jnj2.a(this);
        this.aVC().add(jnj2);
        jnj2.setVisible(true);
    }

    private void aUS() {
        hdf hdf2 = new hdf();
        hdf2.a(this);
        this.aVC().add(hdf2);
        hdf2.setVisible(true);
    }

    private void aUT() {
        List list = this.C(hip.igT + "xml-files/worlddata/", "Preprocess Level");
        jtz jtz2 = null;
        String string = hip.igT + "xml-files/worlddata/";
        String string2 = null;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jtz2 = (jtz)list.get(i2);
            string2 = jtz2.getAbsolutePath();
            string2 = string2.substring(string.length());
            fap fap2 = (fap)this.g(4118);
            fap2.T(jtz2);
            this.a(fap2);
        }
        this.jx(list.size() + " Level(s) Preprocessed!");
    }

    private void aUU() {
        List list = this.C(hip.igT + "xml-files/worlddata/", "Preprocess Level");
        rq rq2 = new rq();
        jtz jtz2 = null;
        TreeSet treeSet = kvs.cgK();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            jtz2 = (jtz)list.get(i2);
            String string = rq2.k(jtz2);
            string = string.toLowerCase();
            treeSet.add(string);
        }
        String string = list.size() + " file(s) processed. " + treeSet.size() + " shaders found.";
        this.jx(string);
        String[] stringArray = treeSet.toArray(new String[treeSet.size()]);
        JOptionPane.showMessageDialog(this.aVC(), new JList<String>(stringArray), string, 1);
    }

    private void aUV() {
        ahw ahw2 = new ahw();
        ahw2.a(this);
        this.aVC().add(ahw2);
        ahw2.setVisible(true);
    }

    private void aUW() {
        jak jak2 = new jak();
        jak2.a(this);
        this.aVC().add(jak2);
        jak2.setVisible(true);
    }

    private void aUX() {
        egm egm2 = new egm(this);
        egm2.a(this);
        this.aVC().add(egm2);
        egm2.setVisible(true);
    }

    private void aUY() {
        bnt bnt2 = new bnt();
        bnt2.a(this);
        this.aVC().add(bnt2);
        bnt2.setVisible(true);
    }

    private void aUZ() {
        gxw gxw2 = new gxw();
        this.aVC().add(gxw2);
        gxw2.a(this);
        gxw2.setVisible(true);
    }

    private void aVa() {
        adr adr2 = new adr();
        adr2.a(this);
        this.aVC().add(adr2);
        adr2.setVisible(true);
    }

    private void aVb() {
        JOptionPane.showMessageDialog(this, "Tool removed.");
    }

    private void aVc() {
        kzz kzz2 = new kzz();
        kzz2.a(this);
        this.aVC().add(kzz2);
        kzz2.setVisible(true);
    }

    private void aVd() {
        hbz hbz2 = new hbz();
        hbz2.a(this);
        this.aVC().add(hbz2);
        hbz2.setVisible(true);
    }

    private void aVe() {
        aoq aoq2 = new aoq();
        aoq2.a(this);
        this.aVC().add(aoq2);
        aoq2.setVisible(true);
    }

    private void aAR() {
        hdw hdw2 = new hdw();
        this.aVC().add(hdw2);
        hdw2.setVisible(true);
    }

    private void aVf() {
        lac lac2 = (lac)this.g(4102);
        lac2.IE(3);
        this.gPM.a(lac2);
    }

    private void aVg() {
        jqm jqm2 = (jqm)this.g(4099);
        jqm2.hD(bvd.cVT);
        jqm2.l(bvd.cUO);
        jqm2.kI(true);
        jqm2.FN(1);
        this.gPM.a(jqm2);
    }

    private void aVh() {
        jqm jqm2 = (jqm)this.g(4099);
        jqm2.hD(bvd.cVT);
        jqm2.l(bvd.cUO);
        jqm2.kI(true);
        Object object = JOptionPane.showInputDialog(this, "Enter cellsize in Meters", "CellSize", 3);
        if (object == null) {
            return;
        }
        float f2 = 0.0f;
        try {
            f2 = Float.parseFloat((String)object);
        }
        catch (NumberFormatException numberFormatException) {
            return;
        }
        jqm2.gf(f2);
        object = new fla();
        n n2 = ((fla)object).a(this, "Enter Grid Dimensions", "Enter X,Y,Z dimensions of grid");
        if (n2 != null) {
            jqm2.d(new n(n2));
            jqm2.FN(3);
            this.gPM.a(jqm2);
        }
    }

    private void aVi() {
        jah jah2 = new jah();
        jah2.setLocation(20, 10);
        jah2.a(this);
        this.aVC().add(jah2);
        jah2.setVisible(true);
    }

    private void aVj() {
        bhs bhs2 = new bhs(this);
        bhs2.setLocation(10, 10);
        bhs2.a(this);
        this.aVC().add(bhs2);
        bhs2.setVisible(true);
    }

    private void aVk() {
        dl dl2 = new dl();
        dl2.setLocation(20, 10);
        dl2.a(this);
        this.aVC().add(dl2);
        dl2.setVisible(true);
    }

    private void aVl() {
        this.gPQ = new zv(this.aFv);
        this.gPQ.a(this);
        this.gPQ.setLocation(1100, 0);
        this.aVC().add(this.gPQ);
        this.gPQ.setVisible(true);
    }

    private void aVm() {
        aia aia2 = new aia();
        aia2.a(this);
        this.aVC().add(aia2);
        aia2.setVisible(true);
    }

    private void aVn() {
        cpx cpx2 = new cpx();
        this.aVC().add(cpx2);
        cpx2.setVisible(true);
    }

    protected void aVo() {
        gky gky2 = (gky)this.g(4097);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.wu(9);
        this.gPM.a(gky2);
        this.jx("PointLight Created");
    }

    protected void aVp() {
        gky gky2 = (gky)this.g(4097);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.wu(8);
        this.gPM.a(gky2);
        this.jx("DirectionalLight Created");
    }

    private void aVq() {
        gky gky2 = (gky)this.g(4097);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.wu(6);
        gky2.setFileName("spheremapbox2.xml");
        this.gPM.a(gky2);
        this.jx("Skybox Created");
    }

    private void aVr() {
        gky gky2 = (gky)this.g(4097);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.wu(7);
        this.gPM.a(gky2);
        this.jx("ParticleSystem Created");
    }

    private void aVs() {
        gky gky2 = (gky)this.g(4097);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.wu(32);
        this.gPM.a(gky2);
        this.jx("Tri1ParticleSystem Created");
    }

    private void aVt() {
        gky gky2 = (gky)this.g(4097);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.wu(44);
        this.gPM.a(gky2);
        this.jx("Global Event Created");
    }

    private void aVu() {
        gky gky2 = (gky)this.g(4097);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.wu(48);
        this.gPM.a(gky2);
        this.jx("Sound Emitter Created");
    }

    private void aVv() {
        gky gky2 = (gky)this.g(4097);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.wu(45);
        this.gPM.a(gky2);
        this.jx("Road Object Created");
    }

    private void aVw() {
        gky gky2 = (gky)this.g(4097);
        gky2.hD(bvd.cUO);
        gky2.l(bvd.cUO);
        gky2.wu(35);
        this.gPM.a(gky2);
        this.jx("SpawnPoint Created");
    }

    private void aVx() {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml/prop/all/elevators/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showDialog(this, "Select Elevator platform object");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            String string = kqo.qM(hip.igT + "xml/");
            String string2 = kqo.qM(((File)object).getAbsolutePath());
            if (string2.startsWith(string)) {
                string2 = string2.substring(string.length());
            }
            gky gky2 = (gky)this.g(4097);
            gky2.hD(bvd.cUO);
            gky2.l(bvd.cUO);
            gky2.wu(41);
            gky2.setFileName(string2);
            this.gPM.a(gky2);
            this.jx("Elevator Created");
        }
    }

    private void aVy() {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            ahg ahg2 = new ahg((jtz)object);
            this.aVC().add(ahg2);
            ahg2.setVisible(true);
        }
    }

    private void aVz() {
        String string = "gamelogic_test_vendors";
        oi oi2 = new oi();
        Map map2 = oi2.lp();
        List list = (List)map2.get(string);
        if (list == null || list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Position for zone [" + string + "] does not exist!");
            return;
        }
        this.b(string, (SFVector3)list.get(0));
        String string2 = hip.igT + "xml-files/worlddata/" + string + ".xml";
        fap fap2 = (fap)this.g(4118);
        fap2.T(new jtz(string2));
        this.a(fap2);
    }

    private void aVA() {
        String string = JOptionPane.showInternalInputDialog(this.aVC(), "Enter name of the Tile:");
        if (string == null) {
            return;
        }
        string = string.toLowerCase();
        boolean bl2 = false;
        int n2 = JOptionPane.showInternalConfirmDialog(this.aVC(), "Do you want to set the camera position as spawn position for the tile?");
        if (n2 == 0) {
            bl2 = true;
        } else if (n2 == 2) {
            return;
        }
        boolean bl3 = false;
        n2 = JOptionPane.showInternalConfirmDialog(this.aVC(), "Setup the DEV Standalone to use this tile and spawn position?");
        if (n2 == 0) {
            bl3 = true;
        } else if (n2 == 2) {
            return;
        }
        if (bl2) {
            oi oi2 = new oi();
            Map map2 = oi2.lp();
            List list = (List)map2.get(string);
            if (list == null) {
                list = kvs.cgy();
            }
            list.clear();
            list.add(new SFVector3(act.agL));
            map2.put(string, list);
            jpj jpj2 = new jpj();
            jpj2.x(map2);
        }
        this.a(string, bl3, null);
    }

    private void a(String string, boolean bl2, SFVector3 sFVector3) {
        String string2 = hip.igT + "xml-files/worlddata/" + string + ".xml";
        gky gky2 = (gky)this.g(4097);
        gky2.wu(3);
        gky2.X(new jtz(string2));
        gky2.kp(false);
        this.gPM.a(gky2);
        String string3 = "Saving Finalized Worlddata [" + string2 + "]";
        this.jx(string3);
        if (sFVector3 == null) {
            sFVector3 = new SFVector3(act.agL);
        }
        Map map2 = null;
        as as2 = new as();
        try {
            as2.R();
            map2 = krb.iYS;
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
            return;
        }
        SFVector3 sFVector32 = new SFVector3();
        dtw.b(string, map2, 0, new jra());
        if (bl2) {
            this.b(string, sFVector3);
        }
        fap fap2 = (fap)this.g(4118);
        fap2.T(new jtz(string2));
        this.a(fap2);
    }

    private void b(String string, SFVector3 sFVector3) {
        dss dss2 = new dss();
        dss2.dq();
        dss2.gS(string);
        dss2.gT("dflauncher df");
        dss2.auh();
        maj maj2 = new maj();
        maj2.dq();
        maj2.cz(sFVector3);
    }

    protected void aVB() {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(3);
        this.gPM.a(gky2);
        this.jx("Worldfile saved!");
    }

    protected void iZ(boolean bl2) {
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(hip.igT + "xml-files/worlddata/");
            object = new fez("xml", "XML Files");
            krn2.ec(".xml");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(0);
            n2 = krn2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            return;
        }
        object = krn2.lR();
        if (object != null && n2 == 0) {
            String string = ((File)object).toString();
            String string2 = string.substring(0, hip.igT.length());
            string = string.substring(hip.igT.length() - 1);
            if (string2.equalsIgnoreCase(hip.igT)) {
                gky gky2 = (gky)this.g(4097);
                gky2.wu(3);
                try {
                    gky2.X((jtz)object);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                gky2.kp(bl2);
                this.gPM.a(gky2);
                String string3 = "Saving Finalized Worlddata [" + object + "]";
                this.jx(string3);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    public JDesktopPane aVC() {
        return this.fsO;
    }

    public SFVector3 getCameraPosition() {
        return this.ajg;
    }

    public void bp(SFVector3 sFVector3) {
        this.ajg = sFVector3;
    }

    public SFVector3 aAz() {
        return this.czq;
    }

    public void bq(SFVector3 sFVector3) {
        this.czq = sFVector3;
    }

    public void dD(SFGUID sFGUID) {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(13);
        gky2.c(sFGUID);
        this.a(gky2);
    }

    public void hk(SFGUID sFGUID) {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(14);
        gky2.c(sFGUID);
        this.a(gky2);
    }

    public void hl(SFGUID sFGUID) {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(22);
        gky2.c(sFGUID);
        this.a(gky2);
    }

    public SFGUID aVD() {
        return act.agu;
    }

    public void hm(SFGUID sFGUID) {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(37);
        gky2.c(sFGUID);
        this.a(gky2);
    }

    public List C(String string, String string2) {
        jtz[] jtzArray;
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            object = new fez("xml", "XML Files");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(2);
            krn2.setMultiSelectionEnabled(true);
            n2 = krn2.showDialog(this, string2);
        }
        catch (Exception exception) {
            return kvs.cgy();
        }
        object = kvs.cgy();
        if (n2 == 0 && (jtzArray = krn2.cft()) != null) {
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                this.a(jtzArray[i2], (List)object, true);
            }
        }
        return object;
    }

    private void a(jtz jtz2, List list, boolean bl2) {
        if (jtz2.isDirectory()) {
            jtz[] jtzArray = jtz2.a(this.csO);
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                this.a(jtzArray[i2], list, bl2);
            }
        } else {
            list.add(jtz2);
        }
    }

    public List D(String string, String string2) {
        jtz[] jtzArray;
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            object = new fez("sfm", "Mesh Files (*.sfm)");
            krn2.addChoosableFileFilter((FileFilter)object);
            object = new fez("x", "Mesh Files (*.x)");
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(2);
            krn2.setMultiSelectionEnabled(true);
            n2 = krn2.showDialog(this, string2);
        }
        catch (Exception exception) {
            return kvs.cgy();
        }
        object = kvs.cgy();
        if (n2 == 0 && (jtzArray = krn2.cft()) != null) {
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                this.a(jtzArray[i2], (List)object);
            }
        }
        return object;
    }

    public List E(String string, String string2) {
        jtz[] jtzArray;
        Object object;
        krn krn2 = null;
        int n2 = 0;
        try {
            krn2 = new krn(string);
            object = new fjp();
            krn2.addChoosableFileFilter((FileFilter)object);
            krn2.setAcceptAllFileFilterUsed(false);
            krn2.setFileSelectionMode(2);
            krn2.setMultiSelectionEnabled(true);
            n2 = krn2.showDialog(this, string2);
        }
        catch (Exception exception) {
            return kvs.cgy();
        }
        object = kvs.cgy();
        if (n2 == 0 && (jtzArray = krn2.cft()) != null) {
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                this.a(jtzArray[i2], (List)object);
            }
        }
        return object;
    }

    private void a(jtz jtz2, List list) {
        if (jtz2.isDirectory()) {
            jtz[] jtzArray = jtz2.a(this.gPK);
            for (int i2 = 0; i2 < jtzArray.length; ++i2) {
                this.a(jtzArray[i2], list);
            }
        } else {
            list.add(jtz2);
        }
    }

    public awf aVE() {
        JComponent jComponent = null;
        for (int i2 = 0; i2 < this.fsO.getComponentCount(); ++i2) {
            Component component = this.fsO.getComponent(i2);
            if (!(component instanceof awf)) continue;
            jComponent = (awf)component;
        }
        if (jComponent == null) {
            jComponent = new awf(this, this.aFv);
            this.aVC().add(jComponent);
        }
        jComponent.setVisible(true);
        ((JInternalFrame)jComponent).moveToFront();
        ((awf)jComponent).focus();
        cms cms2 = (cms)this.g(2839);
        cms2.a(new ffh(4, 29, 0, 0));
        cms2.hD(bvd.cVT);
        cms2.l(bvd.cUO);
        this.a(cms2);
        cms2 = (cms)this.g(2839);
        cms2.a(new ffh(4, 42, 0, 0));
        cms2.hD(bvd.cVT);
        cms2.l(bvd.cUO);
        this.a(cms2);
        return jComponent;
    }

    public jyb aVF() {
        JComponent jComponent = null;
        for (int i2 = 0; i2 < this.fsO.getComponentCount(); ++i2) {
            Component component = this.fsO.getComponent(i2);
            if (!(component instanceof jyb)) continue;
            jComponent = (jyb)component;
            break;
        }
        if (jComponent == null) {
            jComponent = new jyb(this);
            this.aVC().add(jComponent);
        }
        jComponent.setVisible(true);
        ((JInternalFrame)jComponent).moveToFront();
        return jComponent;
    }

    public lsg aVG() {
        JComponent jComponent = null;
        for (int i2 = 0; i2 < this.fsO.getComponentCount(); ++i2) {
            Component component = this.fsO.getComponent(i2);
            if (!(component instanceof lsg)) continue;
            jComponent = (lsg)component;
        }
        if (jComponent == null) {
            jComponent = new lsg(this);
            this.aVC().add(jComponent);
        }
        jComponent.setVisible(true);
        ((JInternalFrame)jComponent).moveToFront();
        ((lsg)jComponent).focus();
        cms cms2 = (cms)this.g(2839);
        cms2.a(new ffh(4, 29, 0, 0));
        cms2.hD(bvd.cVT);
        cms2.l(bvd.cUO);
        this.a(cms2);
        return jComponent;
    }

    private void aVH() {
        String string = null;
        if (act.ahk == null || !act.agG) {
            string = hip.igT + "xml-files/objectspace/";
        }
        dbg dbg2 = new dbg(this.aVC(), string);
        dbg2.a(this);
        this.aVC().add(dbg2);
        dbg2.setVisible(true);
    }

    private void aVI() {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(2);
        String string = hip.igT + hip.ieP;
        gky2.setFileName(string);
        this.a(gky2);
    }

    private void aVJ() {
        int n2 = JOptionPane.showInternalConfirmDialog(this.getContentPane(), "Exit WorldBuilder?", "Exit Dialog", 0);
        if (n2 == 0) {
            act.agZ = false;
        }
    }

    public void a(dst dst2) {
        if (this.gPR != null) {
            this.gPR.b(dst2);
        }
    }

    public void a(bim bim2) {
        if (this.gPR != null) {
            this.gPR.c(bim2);
        }
    }

    public void b(bim bim2) {
        if (this.gPT == null) {
            this.aVK();
        }
        this.gPT.b(bim2.cuI, bim2.cuH, bim2.NI());
        if (bim2.cuI == bim2.cuH && bim2.cuH != 0 && bim2.cuG) {
            this.gPT = null;
            return;
        }
    }

    private void aVK() {
        this.gPT = new hmu((Frame)this, false);
        this.gPT.setLocationRelativeTo(this);
        this.gPT.setVisible(true);
    }

    public SFMessageBase g(int n2) {
        return this.aFr.bV(n2);
    }

    public egv eh(int n2) {
        return this.aFo.xa(n2);
    }

    public SFGUID DT() {
        return this.fVR.DT();
    }

    public SFGUID bk(SFGUID sFGUID) {
        return this.fVR.bk(sFGUID);
    }

    public final fro aVL() {
        return this.fVR;
    }

    public Map yw() {
        return this.aFv;
    }

    public kof br(SFGUID sFGUID) {
        guv guv2;
        kof kof2 = null;
        Iterator iterator = this.aFv.values().iterator();
        while (iterator.hasNext() && (kof2 = (guv2 = (guv)iterator.next()).br(sFGUID)) == null) {
        }
        return kof2;
    }

    public void a(esw esw2) {
        for (guv guv2 : this.aFv.values()) {
            if (!guv2.getGUID().equalsObjectSpace(esw2.getGUID())) continue;
            guv2.a(esw2);
            break;
        }
    }

    public exv hn(SFGUID sFGUID) {
        for (guv guv2 : this.aFv.values()) {
            if (!guv2.getGUID().equalsObjectSpace(sFGUID)) continue;
            return guv2;
        }
        return null;
    }

    public void undo() {
        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH) {
            cah cah2 = (cah)this.uk(4099);
            cah2.duY = false;
            this.a(cah2, null, null);
        } else {
            lvd.crd().undo();
        }
    }

    public void redo() {
        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH) {
            cah cah2 = (cah)this.uk(4099);
            cah2.duY = true;
            this.a(cah2, null, null);
        } else {
            lvd.crd().redo();
        }
    }

    public void a(kap kap2) {
        Toolkit toolkit = this.getToolkit();
        Clipboard clipboard = toolkit.getSystemClipboard();
        clipboard.setContents(new StringSelection(kap2.jXW), this);
    }

    private void ja(boolean bl2) {
        lo lo2 = (lo)this.uk(4102);
        lo2.sd = bl2;
        this.a(lo2, null, null);
    }

    public SFGameTime yx() {
        guv guv2 = (guv)this.aFv.values().iterator().next();
        if (guv2 != null) {
            return guv2.yx();
        }
        return null;
    }

    @Override
    public void lostOwnership(Clipboard clipboard, Transferable transferable) {
    }

    public void a(jad jad2, jlq jlq2, Object object) {
        fqn fqn2 = (fqn)this.aFr.bV(4126);
        fqn2.d(jad2);
        fqn2.a(jlq2);
        fqn2.ad(object);
        this.a(fqn2);
    }

    public void d(egv egv2) {
        fqn fqn2 = (fqn)this.aFr.bV(4126);
        fqn2.c(egv2);
        this.a(fqn2);
    }

    public void e(ayp ayp2) {
        fqn fqn2 = (fqn)this.aFr.bV(4126);
        fqn2.d(ayp2);
        this.a(fqn2);
    }

    public jad uk(int n2) {
        return this.gPG.uk(n2);
    }

    private void aVM() {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(46);
        gky2.hD(bvd.cVT);
        gky2.l(bvd.cUO);
        this.a(gky2);
    }

    private void aVN() {
        gky gky2 = (gky)this.g(4097);
        gky2.wu(47);
        gky2.hD(bvd.cVT);
        gky2.l(bvd.cUO);
        this.a(gky2);
    }

    private void aVO() {
        String string = hip.ca(act.agL);
        SFVector3 sFVector3 = hip.lI(string);
        goh goh2 = (goh)this.g(4104);
        goh2.gz(2);
        if (this.gPV == null) {
            this.gPV = this.bk(bvd.cUF);
        }
        if (this.gPW) {
            aon aon2 = (aon)this.g(1027);
            aon2.c(this.gPV);
            aon2.hD(this.gPV);
            aon2.l(bvd.cVT);
            aon2.eE(aon.aMk);
            this.a(aon2);
        } else {
            goh2.c(this.gPV);
            goh2.setWidth(1024.0f);
            goh2.bT(512.0f);
            goh2.bU(1024.0f);
            sFVector3.x += 512.0f;
            sFVector3.y += 256.0f;
            sFVector3.z += 512.0f;
            goh2.setPosition(sFVector3);
            goh2.setRotation(new SFVector3(0.0f, 0.0f, 0.0f));
            this.a(goh2);
        }
        this.gPW = !this.gPW;
    }

    static /* synthetic */ void c(frh frh2) {
        frh2.aVO();
    }

    static /* synthetic */ void d(frh frh2) {
        frh2.aVN();
    }

    static /* synthetic */ void e(frh frh2) {
        frh2.aTi();
    }

    static /* synthetic */ void f(frh frh2) {
        frh2.aTk();
    }

    static /* synthetic */ void g(frh frh2) {
        frh2.aTl();
    }

    static /* synthetic */ cjy h(frh frh2) {
        return frh2.fsO;
    }

    static /* synthetic */ void i(frh frh2) {
        frh2.aTj();
    }

    static /* synthetic */ void j(frh frh2) {
        frh2.aVM();
    }

    static /* synthetic */ void a(frh frh2, boolean bl2, boolean bl3, float f2, boa boa2, boolean bl4, boolean bl5, boolean bl6, List list) {
        frh2.a(bl2, bl3, f2, boa2, bl4, bl5, bl6, list);
    }

    static /* synthetic */ void k(frh frh2) {
        frh2.aVJ();
    }
}

