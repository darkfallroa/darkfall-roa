// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Map;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.filechooser.FileView;
import spenefett.util.SFDarkfallConfig;

class nxr
extends FileView {
    Map bwfd = ner.rzk();
    final /* synthetic */ nwx bwfe;

    nxr(nwx nwx2) {
        this.bwfe = nwx2;
    }

    public void tfg() {
        nwx.bwdu.clear();
        this.bwfe.bwdt.clear();
        this.bwfd.clear();
        this.bwfe.updateUI();
        this.bwfe.tex();
    }

    @Override
    public Icon getIcon(File file) {
        String string = this.bwfe.tfb().getAbsolutePath();
        if (!file.getParent().equals(string)) {
            return null;
        }
        ImageIcon imageIcon = (ImageIcon)nwx.bwdu.get(file.getName());
        if (imageIcon == null) {
            boolean bl;
            String string2 = SFDarkfallConfig.bprh + "worldbuilder/thumbnails/";
            Object object = file.getName();
            object = ((String)object).replace(".xlk", ".jpg");
            object = ((String)object).replace(".xml", ".jpg");
            object = string2 + (String)object;
            File file2 = new File((String)object);
            boolean bl2 = false;
            if (file.isDirectory()) {
                object = SFDarkfallConfig.bprh + "worldbuilder/icons/open.gif";
            } else if (!file2.exists()) {
                object = SFDarkfallConfig.bprh + "worldbuilder/icons/silk/brick.gif";
            }
            String string3 = file.getName();
            int n = string3.lastIndexOf(".");
            if (n != -1) {
                string3 = string3.substring(0, n);
            }
            imageIcon = new ImageIcon((String)object, "desc");
            nwx.bwdu.put(file.getName(), imageIcon);
            Image image = imageIcon.getImage();
            Graphics2D graphics2D = (Graphics2D)this.bwfe.getGraphics();
            FontRenderContext fontRenderContext = graphics2D.getFontRenderContext();
            Rectangle2D rectangle2D = nwx.bwdv.getStringBounds(string3, fontRenderContext);
            if (!bl2) {
                Image image2 = image;
                image = image2.getScaledInstance(this.bwfe.Size, this.bwfe.Size, 2);
                image2.flush();
            }
            int n2 = Math.max((int)rectangle2D.getWidth(), this.bwfe.Size);
            n2 = this.bwfe.Size;
            int n3 = this.bwfe.Size + (int)rectangle2D.getHeight();
            if (bl2) {
                n3 = (int)rectangle2D.getHeight();
            }
            BufferedImage bufferedImage = new BufferedImage(n2, n3, 6);
            graphics2D = (Graphics2D)bufferedImage.getGraphics();
            if (!bl2) {
                // empty if block
            }
            if (!(bl = graphics2D.drawImage(image, 0, 0, new nxs(this)))) {
                this.bwfd.put(image, bufferedImage);
            }
            imageIcon.setImage(bufferedImage);
            graphics2D.setColor(Color.black);
            graphics2D.setFont(nwx.bwdv);
            int n4 = 0;
            if (bl2) {
                n4 = 17;
            }
            graphics2D.drawString(string3, n4, n3 - 2);
        }
        return imageIcon;
    }

    @Override
    public String getDescription(File file) {
        return "";
    }

    @Override
    public String getName(File file) {
        String string = this.bwfe.tfb().getAbsolutePath();
        if (!file.getParent().equals(string)) {
            return null;
        }
        String string2 = file.getName();
        if (string2.length() > 1) {
            string2 = string2.substring(0, 2);
        }
        return string2;
    }
}

