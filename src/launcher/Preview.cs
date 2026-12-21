using System.Windows;
using System.Windows.Media;
using System.Windows.Media.Imaging;
static class Preview
{
    public static void Save()
    {
        RenderOptions.ProcessRenderMode = System.Windows.Interop.RenderMode.SoftwareOnly;
        Directory.CreateDirectory("local/qa");
        foreach (bool host in new[] { true, false })
        {
            var w = new ConsoleWindow(host, true);
            var v = (FrameworkElement)w.Content;
            w.Content = null;
            var panel = new System.Windows.Controls.Border { Child = v, Background = w.Background };
            panel.SetValue(System.Windows.Documents.TextElement.ForegroundProperty, w.Foreground);
            panel.SetValue(System.Windows.Documents.TextElement.FontSizeProperty, w.FontSize);
            panel.SetValue(System.Windows.Documents.TextElement.FontFamilyProperty, w.FontFamily);
            foreach(int page in (host?new[]{0,1,2,3,4,5,10,11,12,13,14,15}:new[]{0,1,2,3,4,5})){
            foreach(int percent in new[]{100,125,150}){
            w.Sample(page);
            double scale=percent/100.0;
            int width=Math.Min(1346,(int)(1080*scale)),height=Math.Min(680,(int)(640*scale));
            var bounds=new Size(width/scale,height/scale);
            panel.Measure(bounds); panel.Arrange(new Rect(bounds)); panel.UpdateLayout();
            var image = new RenderTargetBitmap(width,height,96*scale,96*scale, PixelFormats.Pbgra32);
            image.Render(panel);
            var encoder = new PngBitmapEncoder(); encoder.Frames.Add(BitmapFrame.Create(image));
            string folder=percent==100?"local/qa/":"local/qa/"+percent+"/";
            Directory.CreateDirectory(folder);
            using var stream = File.Create(folder+(host?"server":"launcher")+(page==0?"":page.ToString())+".png");
            encoder.Save(stream);}}
            w.Close();
        }
    }
}
