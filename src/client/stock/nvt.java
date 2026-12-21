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
import java.sql.SQLException;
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
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.fortresssystem.SFFortressSystemType;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.util.SFTilePropertyFinder;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFObjectConvertType;
import spenefett.worldbuilder.SFObjectConvertType$ConvertTypes;
import spenefett.worldbuilder.SFObjectConvertType$PhysicsTypes;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;
import spenefett.worldbuilder.gui.darkfall.environment.SFEnvironmentControllerDialog;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorTrainerDialog;
import spenefett.worldbuilder.managers.SFObjectPreprocessor;

public class nvt
extends JFrame
implements KeyEventDispatcher,
ClipboardOwner,
ActionListener {
    private mfq bwaa = new mfq();
    private ekn juf = new ekn();
    private mpv aagv = new mpv();
    private final nga bwab;
    nvg bvzi = new nvg();
    private opp bwac = null;
    private nzx bwad = null;
    private owu bwae = null;
    private SFVector3 apq = null;
    private SFVector3 bdq = null;
    private lrb bwaf = new lrb("xml");
    private lrb bwag = new lrb("x");
    private pyi bwah = new pyi();
    private String adz = "Worldbuilder Desktop." + String.valueOf(SFWorldbuilderGlobals.bvxp) + " (Go worldbuilders go!)";
    private nvk bvzb = null;
    private nvx bwai = null;
    private nvy bwaj = null;
    private Map aahb = null;
    private pvq bwak = null;
    private pvh bwal = null;
    private ojj bwam;
    private prf bwan = null;
    private pnd bwao;
    private omo bwap;
    private pyb bwaq = new pyb();
    private static nvt cyon = null;
    private SFGUID bwar = null;
    private boolean bwas = false;

    public static nvt ysv() {
        return cyon;
    }

    public nvt() {
        cyon = this;
        this.bwab = ngb.sbn().dwy(1);
        this.bwai = new nvx(this);
        this.bwaj = new nvy(this);
        JScrollPane jScrollPane = new JScrollPane();
        jScrollPane.getViewport().add(this.bvzi);
        this.getContentPane().setLayout(new BorderLayout());
        this.getContentPane().add((Component)jScrollPane, "Center");
        this.setTitle(this.adz);
        if (SFWorldbuilderGlobals.bvyb != null) {
            this.setLocation(SFWorldbuilderGlobals.bvyb);
        } else {
            this.setLocation(50, 50);
            SFWorldbuilderGlobals.bvyb = new Point(this.getLocation());
        }
        this.addWindowListener(new nvz(this));
        this.addComponentListener(new nvu(this));
        if (SFWorldbuilderGlobals.MainWindowSize != null) {
            this.setPreferredSize(SFWorldbuilderGlobals.MainWindowSize);
        } else {
            this.setPreferredSize(new Dimension(1024, 768));
            SFWorldbuilderGlobals.MainWindowSize = new Dimension(this.getPreferredSize());
        }
        KeyboardFocusManager.getCurrentKeyboardFocusManager().addKeyEventDispatcher(this);
        this.addKeyListener(this.bwai);
        this.addMouseListener(this.bwaj);
        this.bwad = new nzx();
        this.getContentPane().add((Component)this.bwad, "South");
        this.bwae = new owu(this);
        this.getContentPane().add((Component)this.bwae, "North");
        this.bwac = new opp(this);
        this.setJMenuBar(this.bwac);
        this.setDefaultCloseOperation(0);
        this.pack();
        this.szd();
        this.szc();
        this.sza();
        pyo.uhv().aad(this);
    }

    private void syv() {
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/";
        ooe ooe2 = new ooe(this.tdt(), string);
        ooe2.aaa(this);
        ooe2.setLocation(new Point(100, 0));
        this.tdt().add(ooe2);
        ooe2.setVisible(true);
        string = SFDarkfallConfig.bprh + "xml/prop/";
        ooe2 = new ooe(this.tdt(), string);
        ooe2.aaa(this);
        ooe2.setLocation(new Point(0, 350));
        this.tdt().add(ooe2);
        ooe2.setVisible(true);
        string = SFDarkfallConfig.bprh + "xml/nature/";
        ooe2 = new ooe(this.tdt(), string);
        ooe2.aaa(this);
        ooe2.setLocation(new Point(550, 350));
        this.tdt().add(ooe2);
        ooe2.setVisible(true);
        string = SFDarkfallConfig.bprh + "xml/building/";
        ooe2 = new ooe(this.tdt(), string);
        ooe2.aaa(this);
        ooe2.setLocation(new Point(550, 0));
        this.tdt().add(ooe2);
        ooe2.setVisible(true);
    }

    void syw() {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(43);
        this.aaa(hge2);
    }

    void syx() {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(38);
        this.aaa(hge2);
    }

    void syy() {
        if (SFWorldbuilderGlobals.zvd == null) {
            return;
        }
        hgg hgg2 = new hgg();
        hge hge2 = hgg2.cvl(4097);
        hge2.cvj(115);
        hge2.ahm(SFWorldbuilderGlobals.zvd);
        hge2.akpo = true;
        this.bvzb.aaa(hge2);
    }

    public void byg(SFGUID sFGUID) {
        if (sFGUID == null || this.bvzi == null) {
            return;
        }
        SFGUID sFGUID2 = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 0);
        for (int i = 0; i < this.bvzi.getComponentCount(); ++i) {
            prf prf2;
            Component component = this.bvzi.getComponent(i);
            if (!(component instanceof prf) || !sFGUID2.equals((prf2 = (prf)component).kev())) continue;
            if (!prf2.isVisible()) {
                return;
            }
            prf2.bdu(sFGUID);
            return;
        }
    }

    void syz() {
        SFGUID sFGUID = SFWorldbuilderGlobals.zvd;
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 0);
        JComponent jComponent = null;
        for (int i = 0; i < this.bvzi.getComponentCount(); ++i) {
            prf prf2;
            Component component = this.bvzi.getComponent(i);
            if (!(component instanceof prf) || !sFGUID2.equals((prf2 = (prf)component).kev())) continue;
            jComponent = prf2;
            break;
        }
        if (jComponent == null) {
            dxg dxg2 = (dxg)this.aahb.get(sFGUID2);
            jComponent = new prf(dxg2.kbr(), dxg2.getObjectDescriptionFilename(), dxg2.getGUID());
            ((prf)jComponent).aaa(this);
            this.bvzi.aaa((JInternalFrame)jComponent);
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
        ((prf)jComponent).bdu(sFGUID);
        ftg ftg2 = (ftg)this.aac(2839);
        ftg2.aaa(new pwy(4, 29, 0, 0));
        ftg2.bfa(net.boyu);
        ftg2.aal(net.bowf);
        this.aaa(ftg2);
        ftg2 = (ftg)this.aac(2839);
        ftg2.aaa(new pwy(4, 57, 0, 0));
        ftg2.bfa(net.boyu);
        ftg2.aal(net.bowf);
        this.aaa(ftg2);
    }

    private void sza() {
        ArrayList arrayList = ner.rzj();
        this.bwan = new prf(arrayList, "none", new SFGUID(0, 0, 0));
        this.bwan.aaa(this);
        this.tdt().add(this.bwan);
        this.bwan.setVisible(true);
        this.bwan.setClosable(false);
    }

    public prf szb() {
        return this.bwan;
    }

    private void szc() {
        this.bwam = new ojj();
        this.bwam.setLocation(0, 600);
        this.tdt().add(this.bwam);
        this.bwam.setVisible(true);
    }

    private void szd() {
        if (this.bwap == null) {
            this.bwap = new omo();
            this.tdt().add(this.bwap);
            this.bwap.setVisible(true);
        } else {
            this.bwap.show();
        }
    }

    public void aaa(nvk nvk2) {
        this.bvzb = nvk2;
    }

    public void aaa(SFMessageBase sFMessageBase) {
        this.bvzb.aaa(sFMessageBase);
    }

    public void buv(String string) {
        this.bwad.bvo(string);
    }

    public void abo(Map map2) {
        this.aahb = map2;
        this.tdc();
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
            this.tdz();
        } else if (actionEvent.getActionCommand().equals("Save Worlddata")) {
            this.tds();
        } else if (actionEvent.getActionCommand().equals("Save All")) {
            this.ytc();
        } else if (actionEvent.getActionCommand().equals("Save As..")) {
            this.bqo(false);
        } else if (actionEvent.getActionCommand().equals("Save Finalized Worldfile")) {
            this.bqo(true);
        } else if (actionEvent.getActionCommand().equals("Prepare Standalone")) {
            this.tbf();
        } else if (actionEvent.getActionCommand().equals("Exit")) {
            this.teb();
        } else if (actionEvent.getActionCommand().equals("Undo(Ctrl+Z)")) {
            this.tee();
        } else if (actionEvent.getActionCommand().equals("Redo(Ctrl+Y)")) {
            this.tef();
        } else if (actionEvent.getActionCommand().equals("Find Object(Ctrl+Shift+F)")) {
            this.tdw();
        } else if (actionEvent.getActionCommand().equals("Find Resource(Ctrl+F)")) {
            this.tdy();
        } else if (actionEvent.getActionCommand().equals("Show Selected Object(Ctrl+Space)")) {
            this.syz();
        } else if (actionEvent.getActionCommand().equals("Center Selected Object(Home)")) {
            this.syy();
        } else if (actionEvent.getActionCommand().equals("View Initialized ObjectSpaces")) {
            if (this.bwal == null) {
                if (this.aahb != null) {
                    this.tdc();
                }
            } else if (this.bwal.isIcon()) {
                try {
                    this.bwal.setIcon(false);
                }
                catch (PropertyVetoException propertyVetoException) {
                    System.out.println("SFWorldbuilderDesktop Exception: " + String.valueOf(propertyVetoException));
                    propertyVetoException.printStackTrace();
                }
            }
        } else if (actionEvent.getActionCommand().equals("MeshObject")) {
            if (this.bwak == null) {
                this.bwak = new pvq(new lqo(SFDarkfallConfig.bprh + "worldbuilder/ObjectTemplate.xml"));
                this.tdt().add(this.bwak);
            } else if (this.bwak.isIcon()) {
                try {
                    this.bwak.setIcon(false);
                }
                catch (PropertyVetoException propertyVetoException) {
                    propertyVetoException.printStackTrace();
                }
            }
        } else if (actionEvent.getActionCommand().equals("PointLight")) {
            this.tdf();
        } else if (actionEvent.getActionCommand().equals("DirectionalLight")) {
            this.tdg();
        } else if (actionEvent.getActionCommand().equals("Old ParticleObject")) {
            this.tdi();
        } else if (actionEvent.getActionCommand().equals("Insert Global Event")) {
            this.tdk();
        } else if (actionEvent.getActionCommand().equals("Insert Road")) {
            this.tdm();
        } else if (actionEvent.getActionCommand().equals("Insert Sound Emitter")) {
            this.tdl();
        } else if (actionEvent.getActionCommand().equals("Insert Trigger Volume")) {
            this.ytb();
        } else if (actionEvent.getActionCommand().equals("Tri1 ParticleObject")) {
            this.tdj();
        } else if (actionEvent.getActionCommand().equals("Skybox")) {
            this.tdh();
        } else if (actionEvent.getActionCommand().equals("XML Editor")) {
            this.tdp();
        } else if (actionEvent.getActionCommand().equals("Terrain Editor")) {
            this.tdb();
        } else if (actionEvent.getActionCommand().equals("Cave Tool")) {
            this.yta();
        } else if (actionEvent.getActionCommand().equals("Snap Objects")) {
            this.ysy();
        } else if (actionEvent.getActionCommand().equals("Resize Object")) {
            this.ysz();
        } else if (actionEvent.getActionCommand().equals("Bake Level")) {
            this.ysx();
        } else if (actionEvent.getActionCommand().equals("Effects Editor")) {
            this.tcz();
        } else if (actionEvent.getActionCommand().equals("MaintenanceHamlet Dialog")) {
            this.tda();
        } else if (actionEvent.getActionCommand().equals("AttachPoint Dialog")) {
            this.tax();
        } else if (actionEvent.getActionCommand().equals("Camera Path Dialog")) {
            this.taw();
        } else if (actionEvent.getActionCommand().equals("Camera Parameters")) {
            this.tav();
        } else if (actionEvent.getActionCommand().equals("Edit Terrain")) {
            this.tau();
        } else if (actionEvent.getActionCommand().equals("Interactive Map(Ctrl+W)")) {
            this.tdx();
        } else if (actionEvent.getActionCommand().equals("Name Generator Dialog")) {
            this.tao();
        } else if (actionEvent.getActionCommand().equals("City Converter Dialog")) {
            this.tan();
        } else if (actionEvent.getActionCommand().equals("Convert Village")) {
            this.szg();
        } else if (actionEvent.getActionCommand().equals("Convert Fortress System")) {
            this.szf();
        } else if (actionEvent.getActionCommand().equals("Convert Traderoute System")) {
            this.sze();
        } else if (actionEvent.getActionCommand().equals("Change ResourceType for Mesh")) {
            this.tam();
        } else if (actionEvent.getActionCommand().equals("World Overview Dialog")) {
            this.tap();
        } else if (actionEvent.getActionCommand().equals("Object Reflector")) {
            this.tde();
        } else if (actionEvent.getActionCommand().equals("Relation Setup")) {
            this.tdd();
        } else if (actionEvent.getActionCommand().equals("Create Modular Collection")) {
            this.tcy();
        } else if (actionEvent.getActionCommand().equals("Create Composite Collection")) {
            this.tcx();
        } else if (actionEvent.getActionCommand().equals("Create Loose Collection")) {
            this.tcx();
        } else if (actionEvent.getActionCommand().equals("Group(` or Ctrl+M)")) {
            this.teg();
        } else if (actionEvent.getActionCommand().equals("Ungroup(Ctrl+` or Ctrl+U)")) {
            this.teh();
        } else if (actionEvent.getActionCommand().equals("GroupMode")) {
            object = (JToggleButton)actionEvent.getSource();
            SFWorldbuilderGlobals.bvwd = ((AbstractButton)object).isSelected();
        } else if (actionEvent.getActionCommand().equals("Create ObjectSpace")) {
            this.tcw();
        } else if (actionEvent.getActionCommand().equals("Configuration")) {
            this.mti();
        } else if (actionEvent.getActionCommand().equals("Object Scatter Tool")) {
            this.tcv();
        } else if (actionEvent.getActionCommand().equals("Convert Animation")) {
            this.tcm();
        } else if (actionEvent.getActionCommand().equals("Animation Player")) {
            this.szi();
        } else if (actionEvent.getActionCommand().equals("Spawnpoint Setup")) {
            this.tcn();
        } else if (actionEvent.getActionCommand().equals("Vendor Setup")) {
            this.tco();
        } else if (actionEvent.getActionCommand().equals("Weapon Property Editor")) {
            this.tcp();
        } else if (actionEvent.getActionCommand().equals("Gun Cannon Tool")) {
            this.tcr();
        } else if (actionEvent.getActionCommand().equals("Structures Tool")) {
            this.tcs();
        } else if (actionEvent.getActionCommand().equals("Vehicles Tool")) {
            this.tct();
        } else if (actionEvent.getActionCommand().equals("Missile Info Editor")) {
            this.tcu();
        } else if (actionEvent.getActionCommand().equals("Collision PreProcess")) {
            this.tcd();
        } else if (actionEvent.getActionCommand().equals("Mesh Texel Statistics")) {
            this.tcq();
        } else if (actionEvent.getActionCommand().equals("Change Collision Scheme in File(s)")) {
            assert (false) : "Depricated!";
            this.tcf();
        } else if (actionEvent.getActionCommand().equals("Create XML File(s)")) {
            this.tca();
        } else if (actionEvent.getActionCommand().equals("Process XML File(s)")) {
            this.tcb();
        } else if (actionEvent.getActionCommand().equals("Optimize Mesh File(s)")) {
            this.tcc();
        } else if (actionEvent.getActionCommand().equals("Process Mesh Scene")) {
            this.tcg();
        } else if (actionEvent.getActionCommand().equals("Process Convex Hull for Scene")) {
            this.tch();
        } else if (actionEvent.getActionCommand().equals("PreProcess Level(s)")) {
            this.tci();
        } else if (actionEvent.getActionCommand().equals("PreProcess Dungeon(s)")) {
            this.tcj();
        } else if (actionEvent.getActionCommand().equals("PreProcess Level MANUAL")) {
            this.tck();
        } else if (actionEvent.getActionCommand().equals("Change Shader in File(s)")) {
            this.tby();
        } else if (actionEvent.getActionCommand().equals("Add Extra Tile Info")) {
            this.tar();
        } else if (actionEvent.getActionCommand().equals("Fix OS Files")) {
            this.tat();
        } else if (actionEvent.getActionCommand().equals("Validate Mesh")) {
            this.tbw();
        } else if (actionEvent.getActionCommand().equals("Full Preprocessing")) {
            this.tbz();
        } else if (actionEvent.getActionCommand().equals("Convert Meshes")) {
            this.tbb();
        } else if (actionEvent.getActionCommand().equals("Apply texture Blending")) {
            this.tbx();
        } else if (actionEvent.getActionCommand().equals("AutoScale Mesh(es)")) {
            this.tbv();
        } else if (actionEvent.getActionCommand().equals("Resolve OS GUID Conflicts")) {
            this.tbr();
        } else if (actionEvent.getActionCommand().equals("Reorganize GUIDs for ObjectSpaces")) {
            this.szs();
        } else if (actionEvent.getActionCommand().equals("Update used OS GUIDs to Used List")) {
            this.tbs();
        } else if (actionEvent.getActionCommand().equals("Move and Sort new XML files")) {
            this.tbu();
        } else if (actionEvent.getActionCommand().equals("Reposition ObjectSpaces")) {
            this.tbt();
        } else if (actionEvent.getActionCommand().equals("Default")) {
            this.tdn();
        } else if (actionEvent.getActionCommand().equals("Elevator")) {
            this.tdo();
        } else if (actionEvent.getActionCommand().equals("Insert NPC City")) {
            this.taf();
        } else if (actionEvent.getActionCommand().equals("Insert Bindstone")) {
            this.tag();
        } else if (actionEvent.getActionCommand().equals("Insert Gambling Machine")) {
            this.tah();
        } else if (actionEvent.getActionCommand().equals("Insert Guard Tower")) {
            this.tai();
        } else if (actionEvent.getActionCommand().equals("Insert Portal")) {
            this.taj();
        } else if (actionEvent.getActionCommand().equals("Box")) {
            this.tbp();
        } else if (actionEvent.getActionCommand().equals("Sphere")) {
            this.tbq();
        } else if (actionEvent.getActionCommand().equals("Make a Worldata File-dump")) {
            this.tbj();
        } else if (actionEvent.getActionCommand().equals("FILE DUMP")) {
            this.tbn();
        } else if (actionEvent.getActionCommand().equals("Delete Backup Directories")) {
            this.tbo();
        } else if (actionEvent.getActionCommand().equals("Generate Vegetation")) {
            this.tbc();
        } else if (actionEvent.getActionCommand().equals("Quick Load")) {
            this.tea();
        } else if (actionEvent.getActionCommand().equals("Reload Textures")) {
            this.tbd();
        } else if (actionEvent.getActionCommand().equals("Reload Shaders")) {
            this.tbe();
        } else if (actionEvent.getActionCommand().equals("Build Info")) {
            this.szd();
        } else if (actionEvent.getActionCommand().equals("New Object Palette")) {
            this.tbh();
        } else if (actionEvent.getActionCommand().equals("Load Object Palette")) {
            this.tbi();
        } else if (actionEvent.getActionCommand().equals("Load Tile")) {
            this.szp();
        } else if (actionEvent.getActionCommand().equals("Reload SFX")) {
            this.szq();
        } else if (actionEvent.getActionCommand().equals("Generate AI Nodes")) {
            this.tba();
        } else if (actionEvent.getActionCommand().equals("Training Rules Editor")) {
            this.tac();
        } else if (actionEvent.getActionCommand().equals("Create new quest target")) {
            this.szo();
        } else if (actionEvent.getActionCommand().equals("Item Creator")) {
            this.tbg();
        } else if (actionEvent.getActionCommand().equals("Generate Worlddata from Directory(s)")) {
            this.tbk();
        } else if (actionEvent.getActionCommand().equals("Add Coastal Planes & Surf water")) {
            this.tbl();
        } else if (actionEvent.getActionCommand().equals("Water Quad Editor")) {
            this.ysw();
        } else if (actionEvent.getActionCommand().equals("Set TerrainMeshType on Tiles")) {
            this.tbm();
        } else if (actionEvent.getActionCommand().equals("Check mesh size(s)")) {
            this.tas();
        } else if (actionEvent.getActionCommand().equals("Combine Mesh")) {
            this.taz();
        } else if (actionEvent.getActionCommand().equals("Set ResourceType For Tile Object")) {
            this.tay();
        } else if (actionEvent.getActionCommand().equals("Get Used Shaders")) {
            this.tcl();
        } else if (actionEvent.getActionCommand().equals("Add spawn position for tile")) {
            this.taq();
        } else if (actionEvent.getActionCommand().equals("MAKE LEVEL FROM CURRENT DATA")) {
            this.tdr();
        } else if (actionEvent.getActionCommand().equals("Setup VendorTest")) {
            this.tdq();
        } else if (actionEvent.getActionCommand().equals("Edit Structure Info List File")) {
            this.tal();
        } else if (actionEvent.getActionCommand().equals("Preprocess Structures")) {
            this.tce();
        } else if (actionEvent.getActionCommand().equals("Check Tile Terrain Properties")) {
            this.tak();
        } else if (actionEvent.getActionCommand().equals("Set Spawn position")) {
            this.tad();
        } else if (actionEvent.getActionCommand().equals("Set Camera Position")) {
            this.tae();
        } else if (actionEvent.getActionCommand().equals("BlackList Tool")) {
            this.tab();
        } else if (actionEvent.getActionCommand().equals("Edit Quests")) {
            this.szw();
        } else if (actionEvent.getActionCommand().equals("Export all quests")) {
            this.szz();
        } else if (actionEvent.getActionCommand().equals("Import all quests")) {
            this.szy();
        } else if (actionEvent.getActionCommand().equals("Export quest targets")) {
            this.taa();
        } else if (actionEvent.getActionCommand().equals("Check quests")) {
            this.szx();
        } else if (actionEvent.getActionCommand().equals("Minimap Generation Setup")) {
            this.szv();
        } else if (actionEvent.getActionCommand().equals("Merge Anim SFX into SFX file")) {
            this.szu();
        } else if (actionEvent.getActionCommand().equals("Create All Zones for World")) {
            this.szt();
        } else if (actionEvent.getActionCommand().equals("Create Environment Configs")) {
            this.szm();
        } else if (actionEvent.getActionCommand().equals("Show Environment Controller")) {
            this.szl();
        } else if (actionEvent.getActionCommand().equals("Music Distributor")) {
            this.bqn(false);
        } else if (actionEvent.getActionCommand().equals("Weather Distributor")) {
            this.bqn(true);
        } else if (actionEvent.getActionCommand().equals("Select Shader Model")) {
            this.szn();
        } else if (actionEvent.getActionCommand().equals("Convert Minimap coords")) {
            this.szj();
        } else if (actionEvent.getActionCommand().equals("AI Notification Config")) {
            this.szk();
        } else if (actionEvent.getActionCommand().equals("Convert Long to GUID")) {
            this.szh();
        } else if (actionEvent.getActionCommand().equals("Wireframe")) {
            this.bqp(((JCheckBox)actionEvent.getSource()).isSelected());
        } else if (actionEvent.getActionCommand().equals("Set durations for audio effects")) {
            try {
                this.szr();
            }
            catch (acf acf2) {
                acf2.printStackTrace();
            }
        }
        if (actionEvent.getActionCommand().equals("Use Audio Cache")) {
            object = actionEvent.getSource();
            assert (object instanceof JCheckBox);
            boolean bl = ((JCheckBox)object).isSelected();
            hge hge2 = (hge)this.aac(4097);
            hge2.cvj(117);
            hge2.azr(bl);
            this.bvzb.aaa(hge2);
            this.buv("Use Audio Cache = " + bl);
        }
    }

    private void sze() {
        Object object;
        Object object2;
        Object object32;
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/objectspace/", "Convert TradeRouteSystem");
        if (list.isEmpty()) {
            return;
        }
        luo luo2 = new luo();
        Map map2 = luo2.aac((lqo)list.get(0), false);
        dra dra2 = new dra();
        for (Object object32 : map2.values()) {
            object2 = new lqo(SFDarkfallConfig.bprh + "xml/" + ((SFObject)object32).getObjectDescriptionFilename());
            object = new lul();
            String string = ((lul)object).aay((lqo)object2);
            assert (string != null) : "ResourceName is null for Object = " + ((SFObject)object32).getObjectDescriptionFilename();
            int n = SFGamelogicInfo.sby().arm(string);
            dqz dqz2 = null;
            if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.vgh)) continue;
            assert (object32 instanceof duw);
            duw duw2 = (duw)object32;
            dqz2 = new dqz();
            dqz2.bcr(duw2.getGUID());
            dqz2.cdi(n);
            dqz2.arq(SFGamelogicInfo.sby().dww(n));
            dqz2.afy(duw2.getPosition());
            dqz2.abo(duw2.getRotation());
            dra2.aaa(dqz2);
        }
        if (!dra2.jlm()) {
            assert (false);
            return;
        }
        if (!dra2.jlk()) {
            assert (false);
            return;
        }
        ngk ngk2 = SFDarkfallConfig.ajg(dra2.jlh().jlf());
        object32 = SFDarkfallConfig.aag(ngk2);
        object2 = object32 = (String)SFGamelogicInfo.sdw().get(((String)object32).toLowerCase());
        dra2.arr((String)object2 + ".xml");
        dra2.ars((String)object2);
        dra2.bcs(dra2.jlh().jlc());
        object = new lwh();
        ((lwh)object).aaa(dra2.jlp(), dra2);
    }

    private void szf() {
        Object object;
        Object object2;
        Object object32;
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/objectspace/", "Convert Fortress System");
        if (list.isEmpty()) {
            return;
        }
        luo luo2 = new luo();
        Map map2 = luo2.aac((lqo)list.get(0), false);
        bvn bvn2 = new bvn();
        bvn2.aaa(SFFortressSystemType.SEA_FORTRESS);
        bvl bvl2 = null;
        for (Object object32 : map2.values()) {
            object2 = new lqo(SFDarkfallConfig.bprh + "xml/" + ((SFObject)object32).getObjectDescriptionFilename());
            object = new lul();
            String string = ((lul)object).aay((lqo)object2);
            assert (string != null) : "ResourceName is null for Object = " + ((SFObject)object32).getObjectDescriptionFilename();
            int n = SFGamelogicInfo.sby().arm(string);
            if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.vgd) && !SFGamelogicInfo.sby().adz(n, SFResourceConstants.vgg)) continue;
            assert (object32 instanceof duw);
            duw duw2 = (duw)object32;
            bvl2 = new bvl();
            bvl2.apk(duw2.getGUID());
            bvl2.ayk(n);
            bvl2.akw(SFGamelogicInfo.sby().dww(n));
            bvl2.adb(duw2.getPosition());
            bvl2.aad(duw2.getRotation());
            bvn2.aaa(bvl2);
        }
        if (!bvn2.far()) {
            assert (false);
            return;
        }
        ngk ngk2 = SFDarkfallConfig.ajg(bvn2.fas().fam());
        object32 = SFDarkfallConfig.aag(ngk2);
        object2 = object32 = (String)SFGamelogicInfo.sdw().get(((String)object32).toLowerCase());
        bvn2.aky((String)object2 + ".xml");
        bvn2.akx((String)object2);
        bvn2.apl(bvn2.fas().faj());
        object = new lvw();
        ((lvw)object).aaa(bvn2.fax(), bvn2);
    }

    private void szg() {
        Object object;
        Object object2;
        Object object32;
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/objectspace/", "Convert Village");
        if (list.isEmpty()) {
            return;
        }
        luo luo2 = new luo();
        Map map2 = luo2.aac((lqo)list.get(0), false);
        czt czt2 = new czt();
        czt2.aaa(SFPlayerVillageType.NORMAL_VILLAGE);
        czr czr2 = null;
        for (Object object32 : map2.values()) {
            Object object4;
            Object object5;
            object2 = new lqo(SFDarkfallConfig.bprh + "xml/" + ((SFObject)object32).getObjectDescriptionFilename());
            object = new lul();
            String string = ((lul)object).aay((lqo)object2);
            assert (string != null) : "ResourceName is null for Object = " + ((SFObject)object32).getObjectDescriptionFilename();
            int n = SFGamelogicInfo.sby().arm(string);
            if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vde)) {
                assert (object32 instanceof duw);
                object5 = (duw)object32;
                czr2 = new czr();
                czr2.azf(((SFObject)object5).getGUID());
                czr2.bml(n);
                czr2.apk(SFGamelogicInfo.sby().dww(n));
                czr2.afd(((duw)object5).getPosition());
                czr2.abe(((duw)object5).getRotation());
                czt2.aad(czr2);
            }
            if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vdf)) {
                assert (object32 instanceof duw);
                object5 = (duw)object32;
                czr2 = new czr();
                czr2.azf(((SFObject)object5).getGUID());
                czr2.bml(n);
                czr2.apk(SFGamelogicInfo.sby().dww(n));
                czr2.afd(((duw)object5).getPosition());
                czr2.abe(((duw)object5).getRotation());
                czt2.aad(czr2);
                continue;
            }
            if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.vdg)) continue;
            object5 = SFGamelogicInfo.sby().dww(n);
            if (((String)object5).toLowerCase().endsWith("_base")) {
                object4 = ((String)object5).toLowerCase().replace("_base", "");
                n = SFGamelogicInfo.sby().arm((String)object4);
                assert (n > 0);
            }
            assert (object32 instanceof duw);
            object4 = (duw)object32;
            czr2 = new czr();
            czr2.azf(((SFObject)object4).getGUID());
            czr2.bml(n);
            czr2.apk(SFGamelogicInfo.sby().dww(n));
            czr2.afd(((duw)object4).getPosition());
            czr2.abe(((duw)object4).getRotation());
            czt2.aad(czr2);
        }
        if (!czt2.hxi()) {
            // empty if block
        }
        if (!czt2.hxj()) {
            assert (false);
            return;
        }
        if (czt2.hxk() <= 0) {
            assert (false);
            return;
        }
        ngk ngk2 = SFDarkfallConfig.ajg(czt2.hxl().hxc());
        object32 = SFDarkfallConfig.aag(ngk2);
        object2 = object32 = (String)SFGamelogicInfo.sdw().get(((String)object32).toLowerCase());
        czt2.apm((String)object2 + ".xml");
        czt2.apl((String)object2);
        czt2.azg(czt2.hxl().hxa());
        object = new lwd();
        ((lwd)object).aaa(czt2.hxp(), czt2);
    }

    private void szh() {
        opl opl2 = new opl((Frame)this, false);
        opl2.setLocationRelativeTo(this);
        opl2.setVisible(true);
    }

    private void bqn(boolean bl) {
        pbs pbs2 = new pbs(bl);
        pbs2.setLocation(50, 50);
        pbs2.aaa(this);
        this.tdt().add(pbs2);
        pbs2.setVisible(true);
    }

    private void szi() {
        oen oen2 = new oen();
        oen2.setLocation(50, 50);
        oen2.aaa(this);
        this.tdt().add(oen2);
        oen2.setVisible(true);
    }

    private void szj() {
        nwg nwg2 = new nwg();
        nwg2.setLocation(50, 50);
        this.tdt().add(nwg2);
        nwg2.setVisible(true);
    }

    private void szk() {
        ozc ozc2 = new ozc();
        ozc2.setLocation(50, 50);
        this.tdt().add(ozc2);
        ozc2.setVisible(true);
    }

    private void szl() {
        SFEnvironmentControllerDialog sFEnvironmentControllerDialog = new SFEnvironmentControllerDialog();
        sFEnvironmentControllerDialog.setLocation(50, 50);
        sFEnvironmentControllerDialog.aaa(this);
        this.tdt().add(sFEnvironmentControllerDialog);
        sFEnvironmentControllerDialog.setVisible(true);
    }

    private void szm() {
        pck pck2 = new pck();
        pck2.setLocation(50, 50);
        this.tdt().add(pck2);
        pck2.setVisible(true);
    }

    private void szn() {
        Object[] objectArray = new String[]{"ShaderModel 1", "ShaderModel 2", "ShaderModel 3"};
        String string = (String)JOptionPane.showInputDialog(this.tdt(), "Choose shader model", "Change shader model", 3, null, objectArray, objectArray[0]);
        if (string == null) {
            return;
        }
        mpx mpx2 = (mpx)this.aag(24);
        mpx2.bmwk = 1;
        if (string.equals("ShaderModel 1")) {
            mpx2.bmwl = 1;
        } else if (string.equals("ShaderModel 2")) {
            mpx2.bmwl = 2;
        } else if (string.equals("ShaderModel 3")) {
            mpx2.bmwl = 3;
        }
        this.aad(mpx2);
    }

    private void szo() {
        orr orr2 = new orr();
        orr2.setLocation(50, 50);
        orr2.aaa(this);
        this.tdt().add(orr2);
        orr2.setVisible(true);
    }

    private void szp() {
        opi opi2 = new opi();
        opi2.aaa(this);
        this.tdt().add(opi2);
        opi2.setVisible(true);
    }

    private synchronized void szq() {
        String string = "xml-files/common/specialeffect/specialeffects.xml";
        try {
            new lzj().aaf(string, SFGamelogicInfo.jde());
        }
        catch (acf acf2) {
            acf2.printStackTrace();
            assert (false);
            return;
        }
    }

    private void szr() {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + File.separator + "xml-files/common/specialeffect/effects_for_objects/");
        lqo[] lqoArray = lqo2.aaa(new lrb("xml"));
        DecimalFormat decimalFormat = new DecimalFormat("##");
        decimalFormat.setMinimumIntegerDigits(2);
        lzj lzj2 = new lzj();
        lvn lvn2 = new lvn();
        lvo lvo2 = new lvo(false);
        for (lqo lqo3 : lqoArray) {
            lqo lqo4;
            if (!lqo3.isFile() || !lqo3.getName().endsWith(".xml") || !(lqo4 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/animation/" + lqo3.getName())).exists()) continue;
            String string = lvo2.bjh(lqo3.getName());
            lvn2.aet(lqo3.getName());
            nni nni2 = lvn2.bjg(string);
            assert (nni2 != null);
            List list = nni2.sow();
            for (nnh nnh2 : list) {
                String string2 = nnk.dzk(nnh2.soi());
                double d = nnh2.sok();
                int n = 4;
                for (int i = 0; i < n; ++i) {
                    String string3 = decimalFormat.format(i);
                    String string4 = this.adc(lqo3.getName(), string2) + string3;
                    lzj2.aaa(lqo3.getName(), string4, d);
                }
            }
        }
        JOptionPane.showMessageDialog(null, "Finished Setting AudioEffect Durations");
    }

    private String adc(String string, String string2) {
        int n = string.lastIndexOf(".");
        string = string.substring(0, n);
        String string3 = "se_animaudio:" + string + ":" + string2 + ":";
        return string3;
    }

    private void szs() {
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/objectspace/", "Resolve Conflicts");
        if (!list.isEmpty()) {
            pxl pxl2 = new pxl();
            for (lqo lqo2 : list) {
                if (!lqo2.isFile()) continue;
                pxl2.acq(lqo2);
            }
        }
    }

    private void szt() {
        luo luo2 = new luo();
        lvi lvi2 = new lvi();
        Map map2 = null;
        try {
            lvi2.qoa();
            map2 = ahe.dhd;
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        if (map2 == null) {
            assert (false);
            return;
        }
        int n = 32;
        int n2 = 0;
        int n3 = 0;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                String string = SFDarkfallConfig.aag(new ngk(i, j)).toLowerCase();
                int n4 = this.aaa(string, luo2);
                ArrayList arrayList = ner.rzj();
                arrayList.add(new cfp(string + ".lvl", n4));
                cgb cgb2 = new cgb();
                cgb2.ach(arrayList);
                cgb2.amg(string);
                map2.put(cgb2.fuy(), cgb2);
                ++n2;
                arrayList = ner.rzj();
                arrayList.add(new cfp("empty/" + string + "_empty.lvl", n4));
                cgb2 = new cgb();
                cgb2.ach(arrayList);
                cgb2.amg(string + "_empty");
                map2.put(cgb2.fuy(), cgb2);
                ++n3;
            }
        }
        lwl lwl2 = new lwl();
        lwl2.abd(map2);
        JOptionPane.showMessageDialog(this, "Generated New Zone entries for [" + n2 + "] Levels, and new Empty Zones for [" + n3 + "] Empty Levels");
    }

    private int aaa(String string, luo luo2) {
        int n = 0;
        String string2 = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/";
        String string3 = string2 + string + "/" + string + ".xml";
        Document document = null;
        try {
            document = lrq.aan(new lqo(string3));
        }
        catch (acn acn2) {
            // empty catch block
        }
        if (document != null) {
            SFGUID sFGUID = luo2.aar(document);
            n = sFGUID.getObjectSpaceGUID();
        }
        return n;
    }

    private void szu() {
    }

    private void szv() {
        oqh oqh2 = new oqh();
        this.tdt().add(oqh2);
        oqh2.aaa(this);
        oqh2.setVisible(true);
    }

    private void szw() {
        pug pug2 = new pug((Frame)this, false);
        pug2.setLocationRelativeTo(this);
        pug2.aaa(this);
        pug2.setVisible(true);
    }

    private void szx() {
        prr prr2 = new prr(this, false, this);
        prr2.setLocationRelativeTo(this);
        prr2.setVisible(true);
    }

    private void szy() {
        this.setCursor(new Cursor(3));
        psa psa2 = new psa();
        boolean bl = psa2.ruf();
        if (!bl) {
            JOptionPane.showMessageDialog(this, "Error Connecting to Database! Check Log!", "Database Error", 0);
            return;
        }
        int n = JOptionPane.showConfirmDialog(this, "Are you sure you want to import quest XML files into the database?", "Quest Import", 0, 3);
        if (n != 0) {
            return;
        }
        lsq lsq2 = new lsq();
        List list = lsq2.qnr();
        for (int i = 0; i < list.size(); ++i) {
            try {
                SFQuestDefinition sFQuestDefinition = (SFQuestDefinition)list.get(i);
                if (n != 0) continue;
                psa2.aab(sFQuestDefinition);
                continue;
            }
            catch (SQLException sQLException) {
                sQLException.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error saving Quest! Error = " + sQLException.getMessage(), "Save Error", 0);
            }
        }
    }

    private void szz() {
        int n = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete all quests and re-export them to XML files?", "Quest Export", 0, 3);
        if (n != 0) {
            return;
        }
        this.setCursor(new Cursor(3));
        psa psa2 = new psa();
        boolean bl = psa2.ruf();
        if (!bl) {
            JOptionPane.showMessageDialog(this, "Error Connecting to Database! Check Log!", "Database Error", 0);
            return;
        }
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/quests/simple/");
        lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/quests/complex/");
        assert (lqo2.exists()) : "SimpleQuest directory does not exist -> " + lqo2.getAbsolutePath();
        assert (lqo3.exists()) : "ComplexQuest directory does not exist -> " + lqo3.getAbsolutePath();
        lqq.aaj(lqo2);
        lqq.aaj(lqo3);
        List list = psa2.qnr();
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        Object object = "";
        Object object2 = "";
        Object object3 = "";
        lsp lsp2 = new lsp();
        for (SFQuestDefinition sFQuestDefinition : list) {
            if (sFQuestDefinition.Filename != null && sFQuestDefinition.Filename.length() > 0) {
                if (sFQuestDefinition.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
                    if (arrayList.contains(sFQuestDefinition.Filename)) {
                        object3 = (String)object3 + "ERROR: ComplexQuest Filename  [" + sFQuestDefinition.Filename + "] already exists. Will be overwritten!\n";
                    }
                    arrayList.add(sFQuestDefinition.Filename);
                } else {
                    if (arrayList2.contains(sFQuestDefinition.Filename)) {
                        object2 = (String)object2 + "ERROR: SimpleQuest Filename  [" + sFQuestDefinition.Filename + "] already exists. Will be overwritten!\n";
                    }
                    arrayList2.add(sFQuestDefinition.Filename);
                }
                try {
                    lsp2.aaa(sFQuestDefinition, sFQuestDefinition.Filename);
                }
                catch (acf acf2) {
                    nhv.aav(5, this.getClass().getSimpleName(), "exportQuestsToFile() : Error saving Quest [" + sFQuestDefinition.Filename + "] -->");
                    acf2.printStackTrace();
                }
                continue;
            }
            object = (String)object + "[" + sFQuestDefinition.Type.name() + "] ---- " + sFQuestDefinition.Name + "\n";
        }
        lsp2.aad(arrayList2, arrayList);
        object = (String)object + (String)object3;
        object = (String)object + (String)object2;
        if (((String)object).length() > 0) {
            nzh nzh2 = new nzh((Frame)this, false);
            nzh2.bvl((String)object);
            nzh2.bvm("These quests were not exported because they do not have a filename.\nPlease edit the quests and set a filename!");
            nzh2.setLocationRelativeTo(this);
            nzh2.setVisible(true);
            this.setCursor(new Cursor(0));
            return;
        }
        this.setCursor(new Cursor(0));
        JOptionPane.showMessageDialog(this, "All Quests Were Exported.");
    }

    private void taa() {
        pur pur2 = new pur();
        pur2.uex();
        JOptionPane.showMessageDialog(this, "All quest targets were exported.");
    }

    private void tab() {
        nyx nyx2 = new nyx((Frame)this, false);
        nyx2.setLocationRelativeTo(this);
        nyx2.setVisible(true);
    }

    private void tac() {
        pjx pjx2 = new pjx();
        this.tdt().add(pjx2);
        pjx2.aaa(this);
        pjx2.setVisible(true);
    }

    private void tad() {
        olg olg2 = new olg();
        this.tdt().add(olg2);
        olg2.aaa(this);
        olg2.setVisible(true);
    }

    private void tae() {
        oti oti2 = new oti();
        this.tdt().add(oti2);
        oti2.aaa(this);
        oti2.setVisible(true);
    }

    private void taf() {
        oqm oqm2 = new oqm();
        this.tdt().add(oqm2);
        oqm2.aaa(this);
        oqm2.setVisible(true);
    }

    private void tag() {
        omk omk2 = new omk();
        this.tdt().add(omk2);
        omk2.aaa(this);
        omk2.setVisible(true);
    }

    private void tah() {
        oom oom2 = new oom();
        this.tdt().add(oom2);
        oom2.aaa(this);
        oom2.setVisible(true);
    }

    private void tai() {
        oot oot2 = new oot();
        this.tdt().add(oot2);
        oot2.aaa(this);
        oot2.setVisible(true);
    }

    private void taj() {
        oqw oqw2 = new oqw();
        this.tdt().add(oqw2);
        oqw2.aaa(this);
        oqw2.setVisible(true);
    }

    private void tak() {
        SFTilePropertyFinder sFTilePropertyFinder = new SFTilePropertyFinder();
        this.aac(sFTilePropertyFinder);
    }

    private void tal() {
        ouc ouc2 = new ouc();
        ouc2.aaa(this);
        this.tdt().add(ouc2);
        ouc2.setVisible(true);
    }

    private void tam() {
        osi osi2 = new osi();
        osi2.aaa(this);
        this.tdt().add(osi2);
        osi2.setVisible(true);
    }

    private void tan() {
        onf onf2 = new onf();
        this.tdt().add(onf2);
        onf2.setVisible(true);
    }

    private void tao() {
        orv orv2 = new orv();
        this.tdt().add(orv2);
        orv2.setVisible(true);
    }

    private void tap() {
        oxh oxh2 = new oxh(this);
        oxh2.aaa(this);
        this.tdt().add(oxh2);
        oxh2.setVisible(true);
    }

    private void taq() {
        int n = JOptionPane.showInternalConfirmDialog(this.tdt(), "Do you want to set the camera position as a spawn position for a tile?");
        if (n != 0) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3(SFWorldbuilderGlobals.bvxf);
        String string = JOptionPane.showInternalInputDialog(this.tdt(), "Name of tile to set Camera position on:");
        if (string == null) {
            return;
        }
        lvb lvb2 = new lvb();
        Map map2 = lvb2.qpj();
        List list = (List)map2.get(string = string.toLowerCase());
        if (list == null) {
            list = ner.rzj();
        }
        list.clear();
        list.add(sFVector3);
        map2.put(string, list);
        lwg lwg2 = new lwg();
        lwg2.abc(map2);
    }

    private void tar() {
        List list = this.add(SFDarkfallConfig.bprh + "xml/_newxmlfiles/", "Add Terrain Info");
        if (!list.isEmpty()) {
            lul lul2 = new lul();
            lqo lqo2 = null;
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                lqo2 = (lqo)list.get(i);
                lul2.aaw(lqo2);
            }
            String string = "Added <Extras> info to [" + list.size() + "] XML file(s)";
            this.buv(string);
            JOptionPane.showMessageDialog(this, string);
        }
    }

    private void tas() {
        float f = 1000.0f;
        List list = this.add(SFDarkfallConfig.bprh + "xml/_newxmlfiles/", "Add Terrain Info");
        if (!list.isEmpty()) {
            lul lul2 = new lul();
            lqo lqo2 = null;
            int n = 0;
            int n2 = list.size();
            for (int i = 0; i < n2; ++i) {
                lqo2 = (lqo)list.get(i);
                float f2 = lul2.aax(lqo2);
                if (!(f2 > 1000.0f)) continue;
                ++n;
                String string = "File [" + String.valueOf(lqo2) + "] Has Radius [" + f2 + " > 1000.0]";
                this.buv(string);
            }
            String string = "Checked radius of [" + list.size() + "] XML file(s). Found [" + n + "] bad files.";
            this.buv(string);
            JOptionPane.showMessageDialog(this, string);
        }
    }

    private synchronized void tat() {
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/objectspace/", "Fix OS Files");
        if (!list.isEmpty()) {
            pxd pxd2 = new pxd();
            lqo lqo2 = null;
            boolean bl = false;
            int n = 0;
            int n2 = list.size();
            for (int i = 0; i < n2; ++i) {
                lqo2 = (lqo)list.get(i);
                bl = pxd2.acm(lqo2);
                if (!bl) continue;
                ++n;
            }
            String string = "Added <SFObjectSpaceType> Node to [" + n + "] of [" + list.size() + "] XML file(s)";
            this.buv(string);
            JOptionPane.showMessageDialog(this, string);
        }
    }

    private void tau() {
        if (ovg.tsg() == null) {
            ovg ovg2 = new ovg();
            ovg2.aad(this);
            this.tdt().add(ovg2);
            ovg2.tes();
            if (ovg2.tsc()) {
                ovg2.setVisible(true);
            } else {
                ovg2.close();
            }
        }
    }

    private void tav() {
        omp omp2 = new omp();
        this.tdt().add(omp2);
        omp2.aaa(this);
        omp2.setVisible(true);
    }

    private void taw() {
        oms oms2 = new oms();
        oms2.aaa(this);
        this.tdt().add(oms2);
        oms2.setVisible(true);
    }

    private void tax() {
        olw olw2 = new olw(this);
        this.tdt().add(olw2);
        olw2.setVisible(true);
    }

    private void tay() {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/objectspace/");
            nwx2.setMultiSelectionEnabled(true);
            nwx2.setFileSelectionMode(2);
            n = nwx2.showDialog(this, "Change Resource Type");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqo[] lqoArray = nwx2.tfc();
        if (lqoArray != null && n == 0) {
            ArrayList arrayList = ner.rzj();
            for (int i = 0; i < lqoArray.length; ++i) {
                if (!lqoArray[i].isDirectory()) continue;
                lqq.aaa(lqoArray[i], null, arrayList, true);
            }
            for (lqo lqo2 : arrayList) {
                String string = lqq.bfj(lqo2.getAbsolutePath());
                if (!lqo2.isDirectory() && string.length() == 3 && !lqq.aaa(lqo2, 24)) continue;
            }
        }
    }

    private void taz() {
        if (SFWorldbuilderGlobals.zvd != null) {
            String string;
            lqo lqo2;
            lul lul2;
            String string2;
            SFObject sFObject = this.aad(SFWorldbuilderGlobals.zvd);
            if (sFObject != null && (string2 = (lul2 = new lul()).aas(lqo2 = new lqo(SFDarkfallConfig.bprh + "xml/" + sFObject.getObjectDescriptionFilename()))) != null && lqo2.exists() && (string = JOptionPane.showInputDialog(this, "Selected Object Mesh = " + string2 + ", GUID " + String.valueOf(sFObject.getGUID()) + ". Input OutFilename: ", string2)) != null) {
                hgp hgp2 = (hgp)this.aac(4121);
                hgp2.bfa(net.bowf);
                hgp2.aal(net.bowf);
                hgp2.cvs(1);
                hgp2.setMeshName(SFDarkfallConfig.bprh + "mesh/" + string2);
                hgp2.aww(SFDarkfallConfig.bprh + "mesh/" + string);
                hgp2.ahm(sFObject.getGUID());
                this.aaa(hgp2);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Must select object!");
        }
    }

    private void tba() {
    }

    private void tbb() {
        oyy oyy2 = new oyy();
        oyy2.aae(this);
        this.tdt().add(oyy2);
        oyy2.setVisible(true);
    }

    private void tbc() {
        pvf pvf2 = new pvf();
        pvf2.aaa(this);
        this.tdt().add(pvf2);
        pvf2.setVisible(true);
    }

    private void tbd() {
    }

    private void tbe() {
        hgw hgw2 = (hgw)this.aac(4115);
        hgw2.cwc(4);
        hgw2.setShaderName("");
        this.bvzb.aaa(hgw2);
        String string = "Reloading all shaders";
        this.buv(string);
    }

    private void tbf() {
        pxx pxx2 = new pxx();
        pxx2.ugw();
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "/xml-files/worlddata/worldata_preview.xml");
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(3);
        hge2.aac(lqo2);
        hge2.azn(true);
        this.bvzb.aaa(hge2);
        String string = "Saving Finalized Worlddata [" + String.valueOf(lqo2) + "]";
        this.buv(string);
        int n = JOptionPane.showConfirmDialog(this, "Preprocess whole scene? (Can take a few minutes)");
        if (n == 0) {
            ArrayList arrayList = ner.rzj();
            arrayList.add(lqo2);
            this.afv(arrayList);
        }
        JOptionPane.showMessageDialog(this, "Data Prepared for Running Standalone. Quit and run Standalone application.");
    }

    private void tbg() {
        JInternalFrame[] jInternalFrameArray = this.bvzi.getAllFrames();
        for (int i = 0; i < jInternalFrameArray.length; ++i) {
            if (!(jInternalFrameArray[i] instanceof ped) || !SFWorldbuilderGlobals.bvxd) continue;
            jInternalFrameArray[i].moveToFront();
            return;
        }
        ped ped2 = new ped();
        ped2.aaa(this);
        this.tdt().add(ped2);
        ped2.setVisible(true);
    }

    private void tbh() {
        pqx pqx2 = new pqx(ner.rzj(), "Not saved yet!");
        pqx2.aaa(this);
        this.tdt().add(pqx2);
        pqx2.setVisible(true);
    }

    private void tbi() {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "worldbuilder/palette-configs/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            lup lup2 = new lup();
            List list = lup2.abg((lqo)object);
            pqx pqx2 = new pqx(list, ((File)object).getName());
            pqx2.aaa(this);
            this.tdt().add(pqx2);
            pqx2.setVisible(true);
        }
    }

    private void tbj() {
        lqo[] lqoArray;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/worlddata/");
            lqoArray = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)lqoArray);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setMultiSelectionEnabled(true);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqoArray = nwx2.tfc();
        if (lqoArray != null && n == 0) {
            oog oog2 = new oog(lqoArray);
            this.tdt().add(oog2);
            oog2.setVisible(true);
        }
    }

    private void tbk() {
        String string = SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles";
        lqo[] lqoArray = new lqo(string).aaa(new lra());
        if (lqoArray != null && lqoArray.length != 0) {
            pyh pyh2 = new pyh();
            ArrayList arrayList = ner.rzj();
            for (int i = 0; i < lqoArray.length; ++i) {
                arrayList.add(lqoArray[i]);
            }
            pyh2.agu(arrayList);
            JOptionPane.showMessageDialog(this, "WorldData Generated for [" + arrayList.size() + "] Worlddata files!");
        }
    }

    private void ysw() {
        spr spr2 = new spr();
        this.tdt().add(spr2);
        spr2.setVisible(true);
    }

    private void tbl() {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/objectspace/");
            nwx2.setMultiSelectionEnabled(true);
            nwx2.setFileSelectionMode(1);
            n = nwx2.showDialog(this, "Add Coastal Planes");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqo[] lqoArray = nwx2.tfc();
        if (lqoArray != null && n == 0) {
            pxd pxd2 = new pxd();
            for (int i = 0; i < lqoArray.length; ++i) {
                pxd2.ach(lqoArray[i]);
            }
        }
    }

    private void tbm() {
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/objectspace/");
            nwx2.setMultiSelectionEnabled(true);
            nwx2.setFileSelectionMode(1);
            n = nwx2.showDialog(this, "Set TerrainTile MeshType");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqo[] lqoArray = nwx2.tfc();
        if (lqoArray != null && n == 0) {
            pxd pxd2 = new pxd();
            for (int i = 0; i < lqoArray.length; ++i) {
                pxd2.acg(lqoArray[i]);
            }
        }
    }

    private void tbn() {
        lqo[] lqoArray;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml/_newxmlfiles/");
            lqoArray = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)lqoArray);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            nwx2.setMultiSelectionEnabled(true);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqoArray = nwx2.tfc();
        if (lqoArray != null && n == 0) {
            oog oog2 = new oog(lqoArray);
            this.tdt().add(oog2);
            oog2.setVisible(true);
        }
    }

    private void tbo() {
        lqo[] lqoArray;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml/_newxmlfiles/");
            lqoArray = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)lqoArray);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(2);
            nwx2.setMultiSelectionEnabled(true);
            n = nwx2.showDialog(this, "Delete Backup Dirs");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        lqoArray = nwx2.tfc();
        String string = "wb-backup/".substring(0, "wb-backup/".length() - 1);
        if (lqoArray != null && n == 0) {
            int n2;
            ArrayList arrayList = ner.rzj();
            for (n2 = 0; n2 < lqoArray.length; ++n2) {
                if (!lqoArray[n2].isDirectory()) continue;
                lqq.aaa(lqoArray[n2], (java.io.FileFilter)new lra(), arrayList, true);
            }
            n2 = 0;
            for (lqo lqo2 : arrayList) {
                if (!lqo2.isDirectory() || !lqo2.getAbsolutePath().toLowerCase().contains(string)) continue;
                lqq.aaa(lqo2, true);
                ++n2;
            }
            JOptionPane.showMessageDialog(this, n2 + "Backup directories removed.");
        }
    }

    private void tbp() {
        hgm hgm2 = (hgm)this.aac(4104);
        hgm2.cvr(2);
        hgm2.apk(80.0f);
        hgm2.apl(10.0f);
        hgm2.apm(50.0f);
        this.aaa(hgm2);
    }

    private void tbq() {
        hgm hgm2 = (hgm)this.aac(4104);
        hgm2.cvr(1);
        hgm2.setRadius(5.0f);
        hgm2.cez(100);
        hgm2.cfa(100);
        this.aaa(hgm2);
    }

    private void tbr() {
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/objectspace/", "Resolve Conflicts");
        if (!list.isEmpty()) {
            pxl pxl2 = new pxl();
            pxl2.agr(list);
        }
    }

    private void tbs() {
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/objectspace/", "Add Used OS GUIDs");
        if (!list.isEmpty()) {
            pxl pxl2 = new pxl();
            pxl2.ags(list);
        }
    }

    private void tbt() {
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/objectspace/", "Scale and Move");
        if (!list.isEmpty()) {
            pxq pxq2 = new pxq();
            lqo[] lqoArray = list.toArray(new lqo[list.size()]);
            int n = JOptionPane.showConfirmDialog(this, "Translate to new Origo?", "Translate to new Origo?", 1);
            double d = 1.0;
            boolean bl = false;
            if (n == 2) {
                return;
            }
            if (n == 0) {
                bl = true;
            }
            float f = 20324.047f;
            float f2 = -228.70865f;
            float f3 = 2334.496f;
            if (bl) {
                f = -((float)((double)SFDarkfallConfig.bpkf.W * 78.7401574 * (double)SFDarkfallConfig.bpkg.x / 2.0)) + (float)((double)SFDarkfallConfig.bpkg.x * 78.7401574 / 2.0);
                f3 = -((float)((double)SFDarkfallConfig.bpkf.H * 78.7401574 * (double)SFDarkfallConfig.bpkg.z / 2.0)) + (float)((double)SFDarkfallConfig.bpkg.z * 78.7401574 / 2.0);
            }
            SFVector3 sFVector3 = new SFVector3(f, f2, f3);
            List list2 = pxq2.aaa(lqoArray, d, sFVector3);
            boolean bl2 = false;
            if (list2 == null || list2.isEmpty() || bl2) {
                // empty if block
            }
        }
    }

    private void afu(List list) {
        if (!list.isEmpty()) {
            String string = null;
            String string2 = null;
            float f = 1.0f;
            lul lul2 = new lul();
            duw duw2 = null;
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                duw2 = (duw)list.get(i);
                Object object = SFDarkfallConfig.bprh + "xml/" + duw2.getObjectDescriptionFilename();
                object = lul2.aas(new lqo((String)object));
                string = SFDarkfallConfig.bprh + "mesh/scaled/" + (String)object;
                string2 = SFDarkfallConfig.bprh + "mesh/" + (String)object;
                hgq hgq2 = (hgq)this.aac(4105);
                hgq2.cvt(1);
                hgq2.ata(string2);
                hgq2.awx(string);
                hgq2.azt(true);
                hgq2.azu(false);
                hgq2.setScale(f);
                hgq2.asr(f);
                this.aaa(hgq2);
            }
            String string3 = list.size() + " SFFile(s) Scaled with factor [" + f + "] !";
            this.buv(string3);
        }
    }

    private void tbu() {
        int n = 0;
        List list = this.add(SFDarkfallConfig.bprh + "xml/_newxmlfiles/", "Make it so!");
        if (!list.isEmpty()) {
            lqo[] lqoArray = list.toArray(new lqo[list.size()]);
            lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml/");
            lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "xml/_newxmlfiles/");
            lqo[] lqoArray2 = lqo2.aaa(this.bwaf);
            ArrayList arrayList = ner.rzj();
            if (lqoArray2 != null) {
                for (int i = 0; i < lqoArray2.length; ++i) {
                    if (lqoArray2[i].isDirectory() && lqoArray2[i].equals(lqo3)) continue;
                    this.aaa(lqoArray2[i], arrayList, true);
                }
            }
            if (!arrayList.isEmpty()) {
                lqo[] lqoArray3 = arrayList.toArray(new lqo[arrayList.size()]);
                lqo lqo4 = null;
                lqo lqo5 = null;
                boolean bl = false;
                for (int i = 0; i < lqoArray.length; ++i) {
                    lqo4 = lqoArray[i];
                    for (int j = 0; j < lqoArray3.length; ++j) {
                        lqo5 = lqoArray3[j];
                        if (!lqo4.getName().equals(lqo5.getName())) continue;
                        ++n;
                        bl = lqo5.delete();
                        if (!bl) {
                            // empty if block
                        }
                        if (bl = lqo4.renameTo(lqo5)) continue;
                    }
                }
            }
            String string = "::: [" + n + "] of [" + lqoArray.length + "] files have been resorted";
            JOptionPane.showInternalMessageDialog(this.getContentPane(), string, "Sort and Replace Files", -1);
        }
    }

    private void tbv() {
        List list = this.ade(SFDarkfallConfig.bprh + "mesh/_newmeshfiles/", "Scale Mesh(es)");
        if (!list.isEmpty()) {
            lqo lqo2 = null;
            String string = null;
            String string2 = null;
            float f = 0.0127f;
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                lqo2 = (lqo)list.get(i);
                string = SFDarkfallConfig.bprh + "mesh/scaled/" + lqo2.getName();
                string2 = lqo2.getAbsolutePath();
                hgq hgq2 = (hgq)this.aac(4105);
                hgq2.cvt(1);
                hgq2.ata(string2);
                hgq2.awx(string);
                hgq2.azt(true);
                hgq2.azu(false);
                hgq2.setScale(f);
                hgq2.asr(f);
                this.aaa(hgq2);
            }
            String string3 = list.size() + " SFFile(s) Scaled with factor [" + f + "] !";
            this.buv(string3);
        }
    }

    private void tbw() {
        List list = this.add(SFDarkfallConfig.bprh + "xml/", "Create New XMLFiles");
        lqo lqo2 = null;
        String string = null;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            lqo2 = (lqo)list.get(i);
            string = lqo2.getAbsolutePath();
            string = string.toLowerCase();
            hgr hgr2 = (hgr)this.aac(4106);
            hgr2.cvu(1);
            hgr2.awy(lqo2.getName());
            String string2 = lqo2.getName() + ".blend";
            hgr2.awz(string2);
            hgr2.axb("shadertblend.xml");
            hgr2.axd("ShaderTBlendTex3.xml");
            hgr2.axc("shadertblenddef.xml");
            hgr2.axa("");
            this.aaa(hgr2);
        }
    }

    private void tbx() {
        List list = this.add(SFDarkfallConfig.bprh + "xml/", "Create New XMLFiles");
        lqo lqo2 = null;
        String string = null;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            lqo2 = (lqo)list.get(i);
            string = lqo2.getAbsolutePath();
            string = string.toLowerCase();
            hgr hgr2 = (hgr)this.aac(4106);
            hgr2.cvu(2);
            hgr2.awy(lqo2.getName());
            String string2 = lqo2.getName() + ".blend";
            hgr2.awz(string2);
            Object[] objectArray = new String[]{"Preview Blend", "Preview PS Blend", "Shadow PS Blend", "Shadow Blend"};
            String string3 = (String)JOptionPane.showInternalInputDialog(this.getContentPane(), "Choose Blend Method", "Blend Method", 3, null, objectArray, objectArray[0]);
            if (string3 == null) continue;
            if (string3.equals(objectArray[0])) {
                hgr2.axb("shadertblend.xml");
                hgr2.axd("ShaderTBlendTex3.xml");
                hgr2.axc("shadertblenddef.xml");
            }
            if (string3.equals(objectArray[1])) {
                hgr2.axb("shadertblendtex.xml");
                hgr2.axd("ShaderTBlendTex3.xml");
                hgr2.axc("shadertblenddef.xml");
                hgr2.azv(true);
            } else if (string3.equals(objectArray[2])) {
                hgr2.axb("shadertblendshtex.xml");
                hgr2.axd("ShaderTBlendSHTex3.xml");
                hgr2.axc("shadertblenddefsh.xml");
                hgr2.azv(true);
            } else if (string3.equals(objectArray[3])) {
                hgr2.axb("shadertblendsh.xml");
                hgr2.axd("ShaderTBlendTex3.xml");
                hgr2.axc("shadertblenddefsh.xml");
            } else {
                return;
            }
            hgr2.axa("");
            this.aaa(hgr2);
        }
        this.buv(list.size() + " new XML file(s) to be processed");
    }

    private void tby() {
        List list;
        nzl nzl2 = new nzl((Frame)this, true);
        nzl2.setLocationRelativeTo(this);
        nzl2.setVisible(true);
        String string = nzl2.tgi();
        if (string != null && !(list = this.add(SFDarkfallConfig.bprh + "xml/", "Change Shader")).isEmpty()) {
            lqo lqo2 = null;
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                lqo2 = (lqo)list.get(i);
                this.bwah.acy(lqo2);
                this.bwah.adr("Normal", string);
                this.bwah.uhb();
                System.runFinalization();
            }
            String string2 = "Shaders changed in " + list.size() + " XML file(s)";
            this.buv(string2);
        }
    }

    private void tbz() {
        int n;
        orl orl2 = new orl((Frame)this, true);
        orl2.setLocationRelativeTo(this);
        orl2.setVisible(true);
        if (!orl2.tqs() || orl2.tqn() == -1) {
            return;
        }
        boolean bl = false;
        boolean bl2 = false;
        float f = orl2.getScale();
        SFObjectConvertType sFObjectConvertType = SFWorldbuilderGlobals.bvyf[orl2.tqn()];
        boolean bl3 = orl2.tqo();
        boolean bl4 = orl2.tqp();
        boolean bl5 = orl2.tqq();
        boolean bl6 = orl2.tqr();
        if (sFObjectConvertType == null) {
            return;
        }
        if (sFObjectConvertType.syb() == SFObjectConvertType$ConvertTypes.DUMMY) {
            bl = true;
        }
        if (sFObjectConvertType.syb() == SFObjectConvertType$ConvertTypes.SPAWNABLE) {
            bl2 = true;
        }
        boolean bl7 = bl;
        boolean bl8 = bl2;
        List list = this.adf(SFDarkfallConfig.bprh + "mesh/_newmeshfiles/", "Full preprocessing");
        if (list.isEmpty()) {
            return;
        }
        if (bl5 && (n = JOptionPane.showConfirmDialog(this, "Do you want to reset collision schemes to default?", "Reset Collision Schemes?", 0)) != 0) {
            return;
        }
        if (bl6) {
            lqo lqo2 = new lqo(".\\dump\\dfdata\\");
            this.aae("Deleting files..", "Full preprocessing", 0, 0);
            lqq.aaa(lqo2, true);
        }
        nvv nvv2 = new nvv(this, bl7, bl8, f, sFObjectConvertType, bl3, bl4, bl5, list);
        nvv2.bmb();
    }

    void aaa(boolean bl, boolean bl2, float f, SFObjectConvertType sFObjectConvertType, boolean bl3, boolean bl4, boolean bl5, List list) {
        if (bl3) {
            this.aae("Finding files..", "Full preprocessing", 0, 0);
        } else {
            this.aae("Creating files..", "Full preprocessing", 0, 0);
        }
        ArrayList arrayList = ner.rzj();
        boolean bl6 = false;
        lqo lqo2 = null;
        String string = null;
        this.bwaq.bsn(true);
        String string2 = SFDarkfallConfig.bprh + "xml/_newxmlfiles/";
        lqo lqo3 = new lqo(string2);
        if (list.size() > 0 && bl3) {
            this.aae("Populating cache..", "Full preprocessing", 0, 0);
            this.bwaq.acv(new lqo(SFDarkfallConfig.bprh + File.separator + "xml/"));
            this.aae("Populating cache.. *DONE*", "Full preprocessing", 0, 0);
        }
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            lqo2 = (lqo)list.get(i);
            string = lqo2.getAbsolutePath();
            List list2 = this.bwaq.aaa(lqo2, lqo3, sFObjectConvertType, bl3);
            assert (list2 != null) : "XMLTempFiles are null! Check MeshConverter Errors.";
            for (lqo lqo4 : list2) {
                assert (lqo4 != null) : "XMLTempFile is null.";
                if (sFObjectConvertType.syb() == SFObjectConvertType$ConvertTypes.TERRAIN) {
                    if (!this.buw(lqo2.getName())) {
                        return;
                    }
                    string = lqo2.getName();
                    if (!this.buy(string = string.toLowerCase())) {
                        return;
                    }
                    try {
                        Thread.sleep(500L);
                    }
                    catch (InterruptedException interruptedException) {
                        interruptedException.printStackTrace();
                    }
                    if (!this.bux(string)) {
                        lul lul2 = new lul();
                        Object object = lqo2.getName();
                        int n2 = ((String)object).lastIndexOf(".");
                        if (n2 == -1) assert (false);
                        object = ((String)object).substring(0, n2);
                        object = (String)object + ".xml";
                        lqo lqo5 = new lqo(String.valueOf(lqo3) + "/" + (String)object);
                        lul2.aab(lqo5, false);
                    }
                }
                arrayList.add(lqo4);
                if (bl3) {
                    this.aae("Found file [" + String.valueOf(lqo4) + "]", "Full preprocessing", list.size(), i + 1);
                    continue;
                }
                this.aae("Created file [" + String.valueOf(lqo4) + "]", "Full preprocessing", list.size(), i + 1);
            }
        }
        this.bwaq.bsn(false);
        this.bwaq.ugy();
        assert (!arrayList.isEmpty());
        SFObjectPreprocessor sFObjectPreprocessor = new SFObjectPreprocessor();
        sFObjectPreprocessor.bzdp = arrayList;
        sFObjectPreprocessor.aksv = bl;
        sFObjectPreprocessor.aksw = bl2;
        sFObjectPreprocessor.cbxq = f;
        sFObjectPreprocessor.cbxp = bl4;
        sFObjectPreprocessor.cbxt = bl5;
        sFObjectPreprocessor.akdz = sFObjectConvertType.sya() == SFObjectConvertType$PhysicsTypes.PHY_SPAWNABLE ? SFObjectConvertType$PhysicsTypes.PHY_ELEVATOR.getValue() : sFObjectConvertType.sya().getValue();
        hfy hfy2 = (hfy)this.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = sFObjectPreprocessor;
        this.aaa(hfy2);
    }

    private void aae(String string, String string2, int n, int n2) {
        hhc hhc2 = (hhc)this.aac(4098);
        hhc2.ayd(string);
        hhc2.ctw(3);
        hhc2.aye(string2);
        hhc2.bak(true);
        hhc2.akvn = n2;
        hhc2.akvm = n;
        hhc2.akvl = false;
        this.aac(hhc2);
    }

    private boolean buw(String string) {
        String string2;
        String string3 = SFDarkfallConfig.bprh + "worldbuilder/vegetation/";
        String string4 = SFDarkfallConfig.bprh + "xml/detailtexture/";
        lqo lqo2 = new lqo(string4 + (string2 = (string = string.substring(0, string.lastIndexOf("."))) + "_detail_textures.xml"));
        if (!lqo2.exists()) {
            JOptionPane.showMessageDialog(this.tdt(), "Cannot process as terrain tile. Detail texture file [" + String.valueOf(lqo2) + "] is missing!", "Processing Failed", 0);
            return false;
        }
        lqo lqo3 = new lqo(string3 + string + ".xml");
        if (!lqo3.exists()) {
            JOptionPane.showMessageDialog(this.tdt(), "Cannot process as terrain tile. Vegetation XML file [" + String.valueOf(lqo3) + "] is missing!", "Processing Failed", 0);
            return false;
        }
        return true;
    }

    private boolean bux(String string) {
        String string2 = SFDarkfallConfig.bprh + "veg/";
        lqo lqo2 = new lqo(string2 + (string = string.substring(0, string.lastIndexOf("."))) + ".sfv");
        if (!lqo2.exists()) {
            String string3 = "Cannot process as terrain tile. Vegetation file [" + String.valueOf(lqo2) + "] is missing!";
            return false;
        }
        return true;
    }

    private boolean buy(String object) {
        lqo lqo2;
        String string = SFDarkfallConfig.bprh + "worldbuilder/vegetation/";
        int n = ((String)object).lastIndexOf(".");
        if (n != -1) {
            object = ((String)object).substring(0, n);
            object = (String)object + ".xml";
        }
        if (!(lqo2 = new lqo(string + (String)object)).exists()) {
            JOptionPane.showMessageDialog(this.tdt(), "Vegetation SFFile [" + String.valueOf(lqo2) + "] does not exist!");
            return false;
        }
        hgv hgv2 = (hgv)this.aac(4116);
        hgv2.cwb(hgv.aktm);
        hgv2.axl("");
        hgv2.axm("axaxa.sfm");
        hgv2.ast(1.0f);
        hgv2.axk(string + "vegetation.xml");
        hgv2.axp("nature/");
        hgv2.axq(string + "region_material.xml");
        hgv2.axo(lqo2.getPath());
        hgv2.axn("terrain/" + lqo2.getName());
        nec nec2 = new nec();
        nec2.setMeshName("");
        nec2.bqh("");
        hgv2.aaa(new nec[]{nec2});
        this.aaa(hgv2);
        return true;
    }

    private void tca() {
        assert (false) : "disabled!";
    }

    public void tcb() {
        List list = this.add(SFDarkfallConfig.bprh + "xml/", "Process XMLFiles");
        lqo lqo2 = null;
        String string = null;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            lqo2 = (lqo)list.get(i);
            string = lqo2.getAbsolutePath();
            string = string.toLowerCase();
            hgs hgs2 = (hgs)this.aac(4107);
            hgs2.cvv(32);
            hgs2.azy(false);
            hgs2.setXMLFileName(lqo2.getAbsolutePath());
            hgs2.ata(lqo2.getAbsolutePath());
            hgs2.bju(this.kbu());
            hgs2.azx(true);
            hgs2.axf("1");
            hgs2.axg(lqo2.getAbsolutePath());
            hgs2.axh(lqo2.getAbsolutePath());
            hgs2.axe(lqo2.getAbsolutePath());
            hgs2.azw(false);
            this.aaa(hgs2);
        }
        this.buv(list.size() + " new XML file(s) to be processed");
    }

    private void tcc() {
        List list = this.ade(SFDarkfallConfig.bprh + "mesh/", "Optimize Meshes");
        if (!list.isEmpty()) {
            lqo lqo2 = null;
            String string = SFDarkfallConfig.bprh + "mesh/";
            String string2 = null;
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                lqo2 = (lqo)list.get(i);
                string2 = lqo2.getName();
                string2 = string2.toLowerCase();
                hgs hgs2 = (hgs)this.aac(4107);
                hgs2.cvv(1);
                hgs2.setXMLFileName(string2);
                hgs2.ata(lqo2.getAbsolutePath());
                hgs2.bju(this.kbu());
                hgs2.azx(false);
                hgs2.axf("Normal");
                hgs2.axg(string2);
                String string3 = string + "optimized/" + lqo2.getName();
                hgs2.axh(string3);
                hgs2.axe(string3);
                hgs2.azw(true);
                this.aaa(hgs2);
            }
            this.buv(list.size() + " SFFile(s) Optimized!");
        }
    }

    private void tcd() {
        assert (false) : "DISABLED!";
    }

    private void tce() {
        List list = this.add(SFDarkfallConfig.bprh + "xml/building/all/clan_cities/", "PreProcess Structues");
        if (!list.isEmpty()) {
            lul lul2 = new lul();
            Object var3_3 = null;
            Object var4_4 = null;
            nvw nvw2 = new nvw(this, list);
            nvw2.bmb();
        }
    }

    private void tcf() {
        assert (false) : "disabled!";
    }

    private void tcg() {
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/worlddata/", "Preprocess SCENE");
        this.afv(list);
    }

    private void tch() {
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/worlddata/", "Preprocess SCENE");
        this.afw(list);
    }

    private void afv(List list) {
        if (!list.isEmpty()) {
            String string = JOptionPane.showInputDialog(this, "Enter Number of rays", "Light rays", 3);
            int n = 128;
            try {
                n = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                JOptionPane.showInternalMessageDialog(this.getContentPane(), "Wrong Number format!", "Error", 0);
                return;
            }
            string = JOptionPane.showInputDialog(this, "Enter Number of Bounces", "Ray Bounces", 3);
            int n2 = 0;
            try {
                n2 = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                JOptionPane.showInternalMessageDialog(this.getContentPane(), "Wrong Number format!", "Error", 0);
                return;
            }
            lqo lqo2 = null;
            String string2 = SFDarkfallConfig.bprh + "xml-files/worlddata/";
            String string3 = null;
            int n3 = list.size();
            for (int i = 0; i < n3; ++i) {
                lqo2 = (lqo)list.get(i);
                string3 = lqo2.getAbsolutePath();
                string3 = string3.substring(string2.length());
                hgt hgt2 = (hgt)this.aac(4108);
                hgt2.cvy(1);
                hgt2.aaf(lqo2);
                hgt2.cvx(n2);
                hgt2.cvw(n);
                this.aaa(hgt2);
            }
            this.buv(list.size() + " Scene(s) Preprocessed!");
        }
    }

    private void afw(List list) {
        if (!list.isEmpty()) {
            lqo lqo2 = null;
            String string = SFDarkfallConfig.bprh + "xml-files/worlddata/";
            String string2 = null;
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                lqo2 = (lqo)list.get(i);
                string2 = lqo2.getAbsolutePath();
                string2 = string2.substring(string.length());
                hgt hgt2 = (hgt)this.aac(4108);
                hgt2.cvy(2);
                hgt2.aaf(lqo2);
                hgt2.cvx(0);
                hgt2.cvw(0);
                this.aaa(hgt2);
            }
            String string3 = list.size() + " Scene(s) Preprocessed for Convex HULL!";
            this.buv(string3);
        }
    }

    private void ysx() {
        snq snq2 = new snq();
        snq2.aaa(this);
        this.tdt().add(snq2);
        snq2.setVisible(true);
    }

    public void ysy() {
        sog sog2 = new sog();
        sog2.aaa(this);
        this.tdt().add(sog2);
        sog2.setVisible(true);
    }

    private void ysz() {
        soa soa2 = new soa();
        soa2.aaa(this);
        this.tdt().add(soa2);
        soa2.setVisible(true);
    }

    private void yta() {
        snv snv2 = new snv();
        snv2.aaa(this);
        this.tdt().add(snv2);
        snv2.setVisible(true);
    }

    private void tci() {
        opa opa2 = new opa();
        opa2.aaa(this);
        this.tdt().add(opa2);
        opa2.setVisible(true);
    }

    private void tcj() {
        ony ony2 = new ony();
        ony2.aaa(this);
        this.tdt().add(ony2);
        ony2.setVisible(true);
    }

    private void tck() {
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/worlddata/", "Preprocess Level");
        lqo lqo2 = null;
        String string = SFDarkfallConfig.bprh + "xml-files/worlddata/";
        String string2 = null;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            lqo2 = (lqo)list.get(i);
            string2 = lqo2.getAbsolutePath();
            string2 = string2.substring(string.length());
            hgo hgo2 = (hgo)this.aac(4118);
            hgo2.aad(lqo2);
            this.aaa(hgo2);
        }
        this.buv(list.size() + " Level(s) Preprocessed!");
    }

    private void tcl() {
        List list = this.add(SFDarkfallConfig.bprh + "xml-files/worlddata/", "Preprocess Level");
        lul lul2 = new lul();
        lqo lqo2 = null;
        TreeSet treeSet = ner.rzu();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            lqo2 = (lqo)list.get(i);
            String string = lul2.aaq(lqo2);
            string = string.toLowerCase();
            treeSet.add(string);
        }
        String string = list.size() + " file(s) processed. " + treeSet.size() + " shaders found.";
        this.buv(string);
        String[] stringArray = treeSet.toArray(new String[treeSet.size()]);
        JOptionPane.showMessageDialog(this.tdt(), new JList<String>(stringArray), string, 1);
    }

    private void tcm() {
        obj obj2 = new obj();
        obj2.aaa(this);
        this.tdt().add(obj2);
        obj2.setVisible(true);
    }

    private void tcn() {
        pmr pmr2 = new pmr();
        pmr2.aaa(this);
        this.tdt().add(pmr2);
        pmr2.setVisible(true);
    }

    private void tco() {
        SFVendorTrainerDialog sFVendorTrainerDialog = new SFVendorTrainerDialog(this);
        sFVendorTrainerDialog.aaa(this);
        this.tdt().add(sFVendorTrainerDialog);
        sFVendorTrainerDialog.setVisible(true);
    }

    private void tcp() {
        pgr pgr2 = new pgr();
        pgr2.aaa(this);
        this.tdt().add(pgr2);
        pgr2.setVisible(true);
    }

    private void tcq() {
        ops ops2 = new ops();
        this.tdt().add(ops2);
        ops2.aaa(this);
        ops2.setVisible(true);
    }

    private void tcr() {
        pcr pcr2 = new pcr();
        pcr2.aaa(this);
        this.tdt().add(pcr2);
        pcr2.setVisible(true);
    }

    private void tcs() {
        JOptionPane.showMessageDialog(this, "Tool removed.");
    }

    private void tct() {
        pfv pfv2 = new pfv();
        pfv2.aaa(this);
        this.tdt().add(pfv2);
        pfv2.setVisible(true);
    }

    private void tcu() {
        pev pev2 = new pev();
        pev2.aaa(this);
        this.tdt().add(pev2);
        pev2.setVisible(true);
    }

    private void tcv() {
        oka oka2 = new oka();
        oka2.aaa(this);
        this.tdt().add(oka2);
        oka2.setVisible(true);
    }

    private void mti() {
        oya oya2 = new oya();
        this.tdt().add(oya2);
        oya2.setVisible(true);
    }

    private void tcw() {
        hgj hgj2 = (hgj)this.aac(4102);
        hgj2.cvo(3);
        this.bvzb.aaa(hgj2);
    }

    private void tcx() {
        hgb hgb2 = (hgb)this.aac(4099);
        hgb2.bfa(net.boyu);
        hgb2.aal(net.bowf);
        hgb2.aiz(true);
        hgb2.cvi(1);
        this.bvzb.aaa(hgb2);
    }

    private void tcy() {
        hgb hgb2 = (hgb)this.aac(4099);
        hgb2.bfa(net.boyu);
        hgb2.aal(net.bowf);
        hgb2.aiz(true);
        Object object = JOptionPane.showInputDialog(this, "Enter cellsize in Meters", "CellSize", 3);
        if (object == null) {
            return;
        }
        float f = 0.0f;
        try {
            f = Float.parseFloat((String)object);
        }
        catch (NumberFormatException numberFormatException) {
            return;
        }
        hgb2.aga(f);
        object = new nwu();
        ngl ngl2 = ((nwu)object).aaa(this, "Enter Grid Dimensions", "Enter X,Y,Z dimensions of grid");
        if (ngl2 != null) {
            hgb2.aac(new ngl(ngl2));
            hgb2.cvi(3);
            this.bvzb.aaa(hgb2);
        }
    }

    private void tcz() {
        ozk ozk2 = new ozk();
        ozk2.setLocation(20, 10);
        ozk2.aaf(this);
        this.tdt().add(ozk2);
        ozk2.setVisible(true);
    }

    private void tda() {
        oyh oyh2 = new oyh(this);
        oyh2.setLocation(10, 10);
        oyh2.aaa(this);
        this.tdt().add(oyh2);
        oyh2.setVisible(true);
    }

    private void tdb() {
        ojl ojl2 = new ojl();
        ojl2.setLocation(20, 10);
        ojl2.aaa(this);
        this.tdt().add(ojl2);
        ojl2.setVisible(true);
    }

    private void tdc() {
        this.bwal = new pvh(this.aahb);
        this.bwal.aaa(this);
        this.bwal.setLocation(1100, 0);
        this.tdt().add(this.bwal);
        this.bwal.setVisible(true);
    }

    private void tdd() {
        oip oip2 = new oip();
        oip2.aaa(this);
        this.tdt().add(oip2);
        oip2.setVisible(true);
    }

    private void tde() {
        plv plv2 = new plv();
        this.tdt().add(plv2);
        plv2.setVisible(true);
    }

    protected void tdf() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(9);
        this.bvzb.aaa(hge2);
        this.buv("PointLight Created");
    }

    protected void tdg() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(8);
        this.bvzb.aaa(hge2);
        this.buv("DirectionalLight Created");
    }

    private void tdh() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(6);
        hge2.setFileName("spheremapbox2.xml");
        this.bvzb.aaa(hge2);
        this.buv("Skybox Created");
    }

    private void tdi() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(7);
        this.bvzb.aaa(hge2);
        this.buv("ParticleSystem Created");
    }

    private void tdj() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(32);
        this.bvzb.aaa(hge2);
        this.buv("Tri1ParticleSystem Created");
    }

    private void tdk() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(44);
        this.bvzb.aaa(hge2);
        this.buv("Global Event Created");
    }

    private void tdl() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(48);
        this.bvzb.aaa(hge2);
        this.buv("Sound Emitter Created");
    }

    private void ytb() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(118);
        this.bvzb.aaa(hge2);
        this.buv("Trigger Volume Created - open its properties to name and size it");
    }

    private void tdm() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(45);
        this.bvzb.aaa(hge2);
        this.buv("Road Object Created");
    }

    private void tdn() {
        hge hge2 = (hge)this.aac(4097);
        hge2.bfa(net.bowf);
        hge2.aal(net.bowf);
        hge2.cvj(35);
        this.bvzb.aaa(hge2);
        this.buv("SpawnPoint Created");
    }

    private void tdo() {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml/prop/all/elevators/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showDialog(this, "Select Elevator platform object");
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            String string = lqq.bfe(SFDarkfallConfig.bprh + "xml/");
            String string2 = lqq.bfe(((File)object).getAbsolutePath());
            if (string2.startsWith(string)) {
                string2 = string2.substring(string.length());
            }
            hge hge2 = (hge)this.aac(4097);
            hge2.bfa(net.bowf);
            hge2.aal(net.bowf);
            hge2.cvj(41);
            hge2.setFileName(string2);
            this.bvzb.aaa(hge2);
            this.buv("Elevator Created");
        }
    }

    private void tdp() {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showOpenDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            pvq pvq2 = new pvq((lqo)object);
            this.tdt().add(pvq2);
            pvq2.setVisible(true);
        }
    }

    private void tdq() {
        String string = "gamelogic_test_vendors";
        lvb lvb2 = new lvb();
        Map map2 = lvb2.qpj();
        List list = (List)map2.get(string);
        if (list == null || list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Position for zone [" + string + "] does not exist!");
            return;
        }
        this.aad(string, (SFVector3)list.get(0));
        String string2 = SFDarkfallConfig.bprh + "xml-files/worlddata/" + string + ".xml";
        hgo hgo2 = (hgo)this.aac(4118);
        hgo2.aad(new lqo(string2));
        this.aaa(hgo2);
    }

    private void tdr() {
        String string = JOptionPane.showInternalInputDialog(this.tdt(), "Enter name of the Tile:");
        if (string == null) {
            return;
        }
        string = string.toLowerCase();
        boolean bl = false;
        int n = JOptionPane.showInternalConfirmDialog(this.tdt(), "Do you want to set the camera position as spawn position for the tile?");
        if (n == 0) {
            bl = true;
        } else if (n == 2) {
            return;
        }
        boolean bl2 = false;
        n = JOptionPane.showInternalConfirmDialog(this.tdt(), "Setup the DEV Standalone to use this tile and spawn position?");
        if (n == 0) {
            bl2 = true;
        } else if (n == 2) {
            return;
        }
        if (bl) {
            lvb lvb2 = new lvb();
            Map map2 = lvb2.qpj();
            List list = (List)map2.get(string);
            if (list == null) {
                list = ner.rzj();
            }
            list.clear();
            list.add(new SFVector3(SFWorldbuilderGlobals.bvxf));
            map2.put(string, list);
            lwg lwg2 = new lwg();
            lwg2.abc(map2);
        }
        this.aaa(string, bl2, null);
    }

    private void aaa(String string, boolean bl, SFVector3 sFVector3) {
        String string2 = SFDarkfallConfig.bprh + "xml-files/worlddata/" + string + ".xml";
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(3);
        hge2.aac(new lqo(string2));
        hge2.azn(false);
        this.bvzb.aaa(hge2);
        String string3 = "Saving Finalized Worlddata [" + string2 + "]";
        this.buv(string3);
        if (sFVector3 == null) {
            sFVector3 = new SFVector3(SFWorldbuilderGlobals.bvxf);
        }
        Map map2 = null;
        lvi lvi2 = new lvi();
        try {
            lvi2.qoa();
            map2 = ahe.dhd;
        }
        catch (acn acn2) {
            acn2.printStackTrace();
            return;
        }
        SFVector3 sFVector32 = new SFVector3();
        aaa.aab(string, map2, 0, new cfo());
        if (bl) {
            this.aad(string, sFVector3);
        }
        hgo hgo2 = (hgo)this.aac(4118);
        hgo2.aad(new lqo(string2));
        this.aaa(hgo2);
    }

    private void aad(String string, SFVector3 sFVector3) {
        aac aac2 = new aac();
        aac2.aad();
        aac2.aab(string);
        aac2.aac("dflauncher df");
        aac2.aae();
        aab aab2 = new aab();
        aab2.aad();
        aab2.aaa(sFVector3);
    }

    public void ytc() {
        Object object;
        Object object22;
        int n = 0;
        int n2 = 0;
        if (this.aahb != null) {
            for (Object object22 : new ArrayList(this.aahb.values())) {
                if (object22 == null) continue;
                object = ((SFObject)object22).getObjectDescriptionFilename();
                if (object == null || ((String)object).length() == 0 || ((String)object).equals("n/a")) {
                    ++n2;
                    continue;
                }
                hgj hgj2 = (hgj)this.aac(4102);
                hgj2.cvo(5);
                hgj2.bjs(((SFObject)object22).getGUID());
                this.aaa(hgj2);
                ++n;
            }
        }
        Object object3 = ", no terrain editor open";
        object22 = ovg.tsg();
        if (object22 != null) {
            object3 = ((ovg)object22).ytw() ? ", terrain mesh saved" : ", terrain skipped (no meshes selected in the Terrain Editor)";
        }
        this.tds();
        object = "Save All: " + n + " object space(s) + worlddata saved" + (String)object3 + (String)(n2 > 0 ? ", " + n2 + " skipped (no filename - use Save As)" : "");
        this.buv((String)object);
        nhv.aav(2, this.getClass().getSimpleName(), "saveEverything() : " + (String)object);
    }

    protected void tds() {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(3);
        this.bvzb.aaa(hge2);
        this.buv("Worldfile saved!");
    }

    protected void bqo(boolean bl) {
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(SFDarkfallConfig.bprh + "xml-files/worlddata/");
            object = new pxa("xml", "XML Files");
            nwx2.bve(".xml");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(0);
            n = nwx2.showSaveDialog(this);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            return;
        }
        object = nwx2.tfa();
        if (object != null && n == 0) {
            String string = ((File)object).toString();
            String string2 = string.substring(0, SFDarkfallConfig.bprh.length());
            string = string.substring(SFDarkfallConfig.bprh.length() - 1);
            if (string2.equalsIgnoreCase(SFDarkfallConfig.bprh)) {
                hge hge2 = (hge)this.aac(4097);
                hge2.cvj(3);
                try {
                    hge2.aac((lqo)object);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                hge2.azn(bl);
                this.bvzb.aaa(hge2);
                String string3 = "Saving Finalized Worlddata [" + String.valueOf(object) + "]";
                this.buv(string3);
            } else {
                JOptionPane.showInternalMessageDialog(this, "Cannot save outside of Install Directory!", "Error: Wrong save area", 0);
            }
        }
    }

    public JDesktopPane tdt() {
        return this.bvzi;
    }

    public SFVector3 getCameraPosition() {
        return this.apq;
    }

    public void adn(SFVector3 sFVector3) {
        this.apq = sFVector3;
    }

    public SFVector3 tdu() {
        return this.bdq;
    }

    public void akx(SFVector3 sFVector3) {
        this.bdq = sFVector3;
    }

    public void bdu(SFGUID sFGUID) {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(13);
        hge2.ahm(sFGUID);
        this.aaa(hge2);
    }

    public void bnn(SFGUID sFGUID) {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(14);
        hge2.ahm(sFGUID);
        this.aaa(hge2);
    }

    public void bno(SFGUID sFGUID) {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(22);
        hge2.ahm(sFGUID);
        this.aaa(hge2);
    }

    public SFGUID tdv() {
        return SFWorldbuilderGlobals.bvwo;
    }

    public void bnp(SFGUID sFGUID) {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(37);
        hge2.ahm(sFGUID);
        this.aaa(hge2);
    }

    public List add(String string, String string2) {
        lqo[] lqoArray;
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            object = new pxa("xml", "XML Files");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(2);
            nwx2.setMultiSelectionEnabled(true);
            n = nwx2.showDialog(this, string2);
        }
        catch (Exception exception) {
            return ner.rzj();
        }
        object = ner.rzj();
        if (n == 0 && (lqoArray = nwx2.tfc()) != null) {
            for (int i = 0; i < lqoArray.length; ++i) {
                this.aaa(lqoArray[i], (List)object, true);
            }
        }
        return object;
    }

    private void aaa(lqo lqo2, List list, boolean bl) {
        if (lqo2.isDirectory()) {
            lqo[] lqoArray = lqo2.aaa(this.bwaf);
            for (int i = 0; i < lqoArray.length; ++i) {
                this.aaa(lqoArray[i], list, bl);
            }
        } else {
            list.add(lqo2);
        }
    }

    public List ade(String string, String string2) {
        lqo[] lqoArray;
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            object = new pxa("sfm", "Mesh Files (*.sfm)");
            nwx2.addChoosableFileFilter((FileFilter)object);
            object = new pxa("x", "Mesh Files (*.x)");
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(2);
            nwx2.setMultiSelectionEnabled(true);
            n = nwx2.showDialog(this, string2);
        }
        catch (Exception exception) {
            return ner.rzj();
        }
        object = ner.rzj();
        if (n == 0 && (lqoArray = nwx2.tfc()) != null) {
            for (int i = 0; i < lqoArray.length; ++i) {
                this.aaa(lqoArray[i], (List)object);
            }
        }
        return object;
    }

    public List adf(String string, String string2) {
        lqo[] lqoArray;
        Object object;
        nwx nwx2 = null;
        int n = 0;
        try {
            nwx2 = new nwx(string);
            object = new pxb();
            nwx2.addChoosableFileFilter((FileFilter)object);
            nwx2.setAcceptAllFileFilterUsed(false);
            nwx2.setFileSelectionMode(2);
            nwx2.setMultiSelectionEnabled(true);
            n = nwx2.showDialog(this, string2);
        }
        catch (Exception exception) {
            return ner.rzj();
        }
        object = ner.rzj();
        if (n == 0 && (lqoArray = nwx2.tfc()) != null) {
            for (int i = 0; i < lqoArray.length; ++i) {
                this.aaa(lqoArray[i], (List)object);
            }
        }
        return object;
    }

    private void aaa(lqo lqo2, List list) {
        if (lqo2.isDirectory()) {
            lqo[] lqoArray = lqo2.aaa(this.bwag);
            for (int i = 0; i < lqoArray.length; ++i) {
                this.aaa(lqoArray[i], list);
            }
        } else {
            list.add(lqo2);
        }
    }

    public oqq tdw() {
        JComponent jComponent = null;
        for (int i = 0; i < this.bvzi.getComponentCount(); ++i) {
            Component component = this.bvzi.getComponent(i);
            if (!(component instanceof oqq)) continue;
            jComponent = (oqq)component;
        }
        if (jComponent == null) {
            jComponent = new oqq(this, this.aahb);
            this.tdt().add(jComponent);
        }
        jComponent.setVisible(true);
        ((JInternalFrame)jComponent).moveToFront();
        ((oqq)jComponent).tqf();
        ftg ftg2 = (ftg)this.aac(2839);
        ftg2.aaa(new pwy(4, 29, 0, 0));
        ftg2.bfa(net.boyu);
        ftg2.aal(net.bowf);
        this.aaa(ftg2);
        ftg2 = (ftg)this.aac(2839);
        ftg2.aaa(new pwy(4, 42, 0, 0));
        ftg2.bfa(net.boyu);
        ftg2.aal(net.bowf);
        this.aaa(ftg2);
        return jComponent;
    }

    public oac tdx() {
        JComponent jComponent = null;
        for (int i = 0; i < this.bvzi.getComponentCount(); ++i) {
            Component component = this.bvzi.getComponent(i);
            if (!(component instanceof oac)) continue;
            jComponent = (oac)component;
            break;
        }
        if (jComponent == null) {
            jComponent = new oac(this);
            this.tdt().add(jComponent);
        }
        jComponent.setVisible(true);
        ((JInternalFrame)jComponent).moveToFront();
        return jComponent;
    }

    public orx tdy() {
        JComponent jComponent = null;
        for (int i = 0; i < this.bvzi.getComponentCount(); ++i) {
            Component component = this.bvzi.getComponent(i);
            if (!(component instanceof orx)) continue;
            jComponent = (orx)component;
        }
        if (jComponent == null) {
            jComponent = new orx(this);
            this.tdt().add(jComponent);
        }
        jComponent.setVisible(true);
        ((JInternalFrame)jComponent).moveToFront();
        ((orx)jComponent).tqf();
        ftg ftg2 = (ftg)this.aac(2839);
        ftg2.aaa(new pwy(4, 29, 0, 0));
        ftg2.bfa(net.boyu);
        ftg2.aal(net.bowf);
        this.aaa(ftg2);
        return jComponent;
    }

    private void tdz() {
        String string = null;
        if (SFWorldbuilderGlobals.bvyd == null || !SFWorldbuilderGlobals.bvxa) {
            string = SFDarkfallConfig.bprh + "xml-files/objectspace/";
        }
        ooe ooe2 = new ooe(this.tdt(), string);
        ooe2.aaa(this);
        this.tdt().add(ooe2);
        ooe2.setVisible(true);
    }

    private void tea() {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(2);
        String string = SFDarkfallConfig.bprh + SFDarkfallConfig.bpmi;
        hge2.setFileName(string);
        this.aaa(hge2);
    }

    void teb() {
        int n = JOptionPane.showInternalConfirmDialog(this.getContentPane(), "Exit WorldBuilder?", "Exit Dialog", 0);
        if (n == 0) {
            SFWorldbuilderGlobals.bvxs = false;
        }
    }

    public void aab(gxh gxh2) {
        if (this.bwam != null) {
            this.bwam.aac(gxh2);
        }
    }

    public void aab(hhc hhc2) {
        if (this.bwam != null) {
            this.bwam.aad(hhc2);
        }
    }

    public void aac(hhc hhc2) {
        if (this.bwao == null) {
            this.tec();
        }
        this.bwao.aai(hhc2.akvn, hhc2.akvm, hhc2.lvz());
        if (hhc2.akvn == hhc2.akvm && hhc2.akvm != 0 && hhc2.akvl) {
            this.bwao = null;
            return;
        }
    }

    private void tec() {
        this.bwao = new pnd((Frame)this, false);
        this.bwao.setLocationRelativeTo(this);
        this.bwao.setVisible(true);
    }

    public SFMessageBase aac(int n) {
        return this.juf.chs(n);
    }

    public mpu aag(int n) {
        return this.aagv.duh(n);
    }

    public SFGUID kbu() {
        return this.bwab.kbu();
    }

    public SFGUID azx(SFGUID sFGUID) {
        return this.bwab.azx(sFGUID);
    }

    public final nga ted() {
        return this.bwab;
    }

    public Map aby() {
        return this.aahb;
    }

    public SFObject aad(SFGUID sFGUID) {
        dxg dxg2;
        SFObject sFObject = null;
        Iterator iterator = this.aahb.values().iterator();
        while (iterator.hasNext() && (sFObject = (dxg2 = (dxg)iterator.next()).aad(sFGUID)) == null) {
        }
        return sFObject;
    }

    public void aac(cgf cgf2) {
        for (dxg dxg2 : this.aahb.values()) {
            if (!dxg2.getGUID().equalsObjectSpace(cgf2.getGUID())) continue;
            dxg2.aaa(cgf2);
            break;
        }
    }

    public ekm bnq(SFGUID sFGUID) {
        for (dxg dxg2 : this.aahb.values()) {
            if (!dxg2.getGUID().equalsObjectSpace(sFGUID)) continue;
            return dxg2;
        }
        return null;
    }

    public void tee() {
        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH) {
            mos mos2 = (mos)this.atj(4099);
            mos2.bmqe = false;
            this.aaa(mos2, null, null);
        } else {
            pyo.uhv().tee();
        }
    }

    public void tef() {
        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH) {
            mos mos2 = (mos)this.atj(4099);
            mos2.bmqe = true;
            this.aaa(mos2, null, null);
        } else {
            pyo.uhv().tef();
        }
    }

    public void aaa(hga hga2) {
        Toolkit toolkit = this.getToolkit();
        Clipboard clipboard = toolkit.getSystemClipboard();
        clipboard.setContents(new StringSelection(hga2.aknk), this);
    }

    private void bqp(boolean bl) {
        moq moq2 = (moq)this.atj(4102);
        moq2.bmpu = bl;
        this.aaa(moq2, null, null);
    }

    public SFGameTime fcs() {
        dxg dxg2 = (dxg)this.aahb.values().iterator().next();
        if (dxg2 != null) {
            return dxg2.fcs();
        }
        return null;
    }

    public void aaa(Clipboard clipboard, Transferable transferable) {
    }

    public void aaa(mfr mfr2, hgd hgd2, Object object) {
        hgc hgc2 = (hgc)this.juf.chs(4126);
        hgc2.aad(mfr2);
        hgc2.aaa(hgd2);
        hgc2.aaw(object);
        this.aaa(hgc2);
    }

    public void aad(mpu mpu2) {
        hgc hgc2 = (hgc)this.juf.chs(4126);
        hgc2.aac(mpu2);
        this.aaa(hgc2);
    }

    public void aaf(mez mez2) {
        hgc hgc2 = (hgc)this.juf.chs(4126);
        hgc2.aad(mez2);
        this.aaa(hgc2);
    }

    public mfr atj(int n) {
        return this.bwaa.atj(n);
    }

    void teg() {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(46);
        hge2.bfa(net.boyu);
        hge2.aal(net.bowf);
        this.aaa(hge2);
    }

    void teh() {
        hge hge2 = (hge)this.aac(4097);
        hge2.cvj(47);
        hge2.bfa(net.boyu);
        hge2.aal(net.bowf);
        this.aaa(hge2);
    }

    void tei() {
        String string = SFDarkfallConfig.ajj(SFWorldbuilderGlobals.bvxf);
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(string);
        hgm hgm2 = (hgm)this.aac(4104);
        hgm2.cvr(2);
        if (this.bwar == null) {
            this.bwar = this.azx(net.bovw);
        }
        if (this.bwas) {
            gdg gdg2 = (gdg)this.aac(1027);
            gdg2.ahm(this.bwar);
            gdg2.bfa(this.bwar);
            gdg2.aal(net.boyu);
            gdg2.cqn(gdg.aiuy);
            this.aaa(gdg2);
        } else {
            hgm2.ahm(this.bwar);
            hgm2.apk(1024.0f);
            hgm2.apl(512.0f);
            hgm2.apm(1024.0f);
            sFVector3.x += 512.0f;
            sFVector3.y += 256.0f;
            sFVector3.z += 512.0f;
            hgm2.setPosition(sFVector3);
            hgm2.setRotation(new SFVector3(0.0f, 0.0f, 0.0f));
            this.aaa(hgm2);
        }
        this.bwas = !this.bwas;
    }
}

