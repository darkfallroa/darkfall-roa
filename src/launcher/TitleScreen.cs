using System.Globalization;
using System.Windows;
using System.Windows.Media;
using System.Windows.Media.Imaging;

static class TitleScreen
{
    // Draw in a 1920 by 1080 design space. The client consumes one opaque BC3 surface.
    static SolidColorBrush Ink(string hex) => new((Color)ColorConverter.ConvertFromString(hex));
    static readonly Point Center=new(960,321);

    static void Draw(DrawingContext g, bool banner=false)
    {
        // Background scene and the Darkfall swirl come from an embedded 1920x1080 image.
        g.DrawImage(Art("title-art.png"),new Rect(0,0,1920,1080));
        var gold=Ink("#F6D699");
        if(banner)return;
        void Lettering(string value,double top,double size,double tracking,Brush color){
            var letters=value.Select(c=>new FormattedText(c.ToString(),CultureInfo.InvariantCulture,FlowDirection.LeftToRight,new Typeface("Constantia"),size,color,1)).ToArray();
            double x=960-(letters.Sum(t=>t.Width)+tracking*(letters.Length-1))/2;
            foreach(var letter in letters){g.DrawText(letter,new Point(x,top));x+=letter.Width+tracking;}
        }
        Lettering("DARKFALL",468,140,14,Ink("#25160E"));
        Lettering("DARKFALL",465,140,14,new LinearGradientBrush(Ink("#FFF3D1").Color,Ink("#DFB575").Color,90));
        Lettering("ROA",643,58,34,gold);
        foreach(int direction in new[]{-1,1}){
            g.DrawLine(new Pen(gold,1),new Point(960+direction*143,679),new Point(960+direction*355,679));
            g.DrawEllipse(gold,null,new Point(960+direction*143,679),3,3);
        }
    }

    public static Brush Banner(){
        var drawing=new DrawingGroup();
        using(var g=drawing.Open())Draw(g,true);
        drawing.Freeze();
        return new DrawingBrush(drawing){ViewboxUnits=BrushMappingMode.Absolute,Viewbox=new Rect(0,0,1920,1080),Stretch=Stretch.UniformToFill};
    }
    static readonly Dictionary<string,BitmapImage> art=new();
    static BitmapImage Art(string name){
        lock(art){
            if(art.TryGetValue(name,out var cached))return cached;
            using var stream=typeof(TitleScreen).Assembly.GetManifestResourceStream(name)??throw new InvalidOperationException("missing "+name);
            var image=new BitmapImage();
            image.BeginInit();image.CacheOption=BitmapCacheOption.OnLoad;image.StreamSource=stream;image.EndInit();image.Freeze();
            return art[name]=image;
        }
    }
    public static ImageSource Icon()=>Art("icon.png");
    public static void Render(){
        RenderOptions.ProcessRenderMode=System.Windows.Interop.RenderMode.SoftwareOnly;
        Directory.CreateDirectory("local/qa");
        var visual=new DrawingVisual();
        using(var g=visual.RenderOpen()){g.PushTransform(new ScaleTransform(2,2));Draw(g);g.Pop();}
        var image=new RenderTargetBitmap(3840,2160,96,96,PixelFormats.Pbgra32);
        image.Render(visual);
        var png=new PngBitmapEncoder();
        png.Frames.Add(BitmapFrame.Create(new TransformedBitmap(image,new ScaleTransform(.25,.25))));
        using(var file=File.Create("local/qa/title.png"))png.Save(file);
        int[] pixels=new int[3840*2160];
        image.CopyPixels(pixels,3840*4,0);
        using var output=new BinaryWriter(File.Create("local/title.dds"));
        foreach(int field in new[]{0x20534444,124,0x81007,2160,3840,8294400,0,0})output.Write(field);
        output.Write(new byte[44]);
        foreach(int field in new[]{32,4,0x35545844,0,0,0,0,0,4096,0,0,0,0})output.Write(field);
        for(int y=0;y<2160;y+=4)for(int x=0;x<3840;x+=4)WriteBlock(output,pixels,y*3840+x);
    }
    static void WriteBlock(BinaryWriter output,int[] pixels,int start){
        static int Lum(int rgb)=>((rgb>>16)&255)*3+((rgb>>8)&255)*6+(rgb&255);
        static ushort Pack(int rgb)=>(ushort)(((rgb>>8)&0xf800)|((rgb>>5)&0x7e0)|((rgb>>3)&31));
        int lo=2551,hi=-1,light=0,dark=0;
        Span<int> luma=stackalloc int[16];
        for(int i=0;i<16;i++){
            int pixel=pixels[start+i/4*3840+i%4],v=Lum(pixel);
            luma[i]=v;
            if(v<lo){lo=v;dark=pixel;}
            if(v>hi){hi=v;light=pixel;}
        }
        output.Write(255UL);output.Write(Pack(light));output.Write(Pack(dark));
        uint indices=0;
        for(int i=0;i<16;i++){
            int n=(int)Math.Round(3.0*(luma[i]-lo)/Math.Max(1,hi-lo));
            indices|=(n switch{0=>1u,1=>3u,2=>2u,_=>0u})<<(2*i);
        }
        output.Write(indices);
    }
}
