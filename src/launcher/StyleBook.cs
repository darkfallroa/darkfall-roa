using System.Windows;
using System.Windows.Controls;
using System.Windows.Media;
using System.Windows.Markup;

static class StyleBook
{
    public static Brush Ink(string hex)=>new SolidColorBrush((Color)ColorConverter.ConvertFromString(hex));
    public static ResourceDictionary Create()=>(ResourceDictionary)XamlReader.Parse("""
<ResourceDictionary xmlns="http://schemas.microsoft.com/winfx/2006/xaml/presentation" xmlns:x="http://schemas.microsoft.com/winfx/2006/xaml">
<Style TargetType="Button">
 <Setter Property="Background" Value="#20394A"/><Setter Property="Foreground" Value="#F5F1E8"/>
 <Setter Property="Padding" Value="15,10"/><Setter Property="Margin" Value="0,5,8,5"/><Setter Property="Cursor" Value="Hand"/>
 <Setter Property="Template"><Setter.Value><ControlTemplate TargetType="Button">
 <Border x:Name="frame" CornerRadius="4" BorderBrush="Transparent" BorderThickness="1" Background="{TemplateBinding Background}" Padding="{TemplateBinding Padding}">
 <ContentPresenter VerticalAlignment="Center" HorizontalAlignment="{TemplateBinding HorizontalContentAlignment}" RecognizesAccessKey="True"/></Border>
 <ControlTemplate.Triggers>
 <Trigger Property="IsMouseOver" Value="True"><Setter TargetName="frame" Property="BorderBrush" Value="#CBA667"/></Trigger>
 <Trigger Property="IsKeyboardFocused" Value="True"><Setter TargetName="frame" Property="BorderBrush" Value="White"/></Trigger>
 <Trigger Property="IsPressed" Value="True"><Setter Property="Opacity" Value=".7"/></Trigger>
 <Trigger Property="IsEnabled" Value="False"><Setter Property="Opacity" Value=".45"/></Trigger>
 </ControlTemplate.Triggers></ControlTemplate></Setter.Value></Setter>
</Style>
<Style TargetType="CheckBox">
 <Setter Property="Foreground" Value="#DFEAF0"/><Setter Property="Margin" Value="0,9"/>
 <Setter Property="Template"><Setter.Value><ControlTemplate TargetType="CheckBox">
 <StackPanel Orientation="Horizontal"><Border Name="edge" BorderBrush="#678699" BorderThickness="1" Width="20" Height="20" CornerRadius="4" Background="#102432" Margin="0,0,10,0">
 <TextBlock Name="mark" Text="✓" Foreground="#FFE5AC" HorizontalAlignment="Center" Visibility="Hidden"/></Border>
 <ContentPresenter VerticalAlignment="Center"/></StackPanel><ControlTemplate.Triggers>
 <Trigger Property="IsChecked" Value="True"><Setter TargetName="mark" Property="Visibility" Value="Visible"/></Trigger>
 <Trigger Property="IsKeyboardFocused" Value="True"><Setter TargetName="edge" Property="BorderBrush" Value="White"/></Trigger>
 </ControlTemplate.Triggers></ControlTemplate></Setter.Value></Setter>
</Style>
<Style TargetType="TextBox"><Setter Property="Background" Value="#142937"/><Setter Property="Foreground" Value="White"/><Setter Property="CaretBrush" Value="White"/><Setter Property="Padding" Value="10,7"/><Setter Property="BorderBrush" Value="#3F5B6E"/></Style>
<Style TargetType="PasswordBox"><Setter Property="Background" Value="#142937"/><Setter Property="Foreground" Value="White"/><Setter Property="CaretBrush" Value="White"/><Setter Property="Padding" Value="10,7"/><Setter Property="BorderBrush" Value="#3F5B6E"/></Style>
<Style TargetType="ScrollBar"><Setter Property="Width" Value="9"/><Setter Property="Template"><Setter.Value>
 <ControlTemplate TargetType="ScrollBar"><Track Name="PART_Track" IsDirectionReversed="True" Orientation="Vertical"><Track.Thumb><Thumb><Thumb.Template>
 <ControlTemplate TargetType="Thumb"><Border Background="#466273" CornerRadius="4"/></ControlTemplate>
 </Thumb.Template></Thumb></Track.Thumb></Track></ControlTemplate></Setter.Value></Setter></Style>
<Style TargetType="ComboBox">
 <Setter Property="Foreground" Value="#F0E8D8"/><Setter Property="MinHeight" Value="38"/>
 <Setter Property="Template"><Setter.Value><ControlTemplate TargetType="ComboBox"><Grid>
 <ToggleButton IsChecked="{Binding IsDropDownOpen,Mode=TwoWay,RelativeSource={RelativeSource TemplatedParent}}" Focusable="False">
 <ToggleButton.Template><ControlTemplate TargetType="ToggleButton"><Border Background="#183041" BorderThickness="1" BorderBrush="#486678" CornerRadius="3"><TextBlock Text="▾" Foreground="#F3D39F" HorizontalAlignment="Right" VerticalAlignment="Center" Margin="12,0"/></Border></ControlTemplate></ToggleButton.Template>
 </ToggleButton><ContentPresenter Margin="12,0,32,0" IsHitTestVisible="False" Content="{TemplateBinding SelectionBoxItem}" VerticalAlignment="Center"/>
 <Popup Name="PART_Popup" IsOpen="{TemplateBinding IsDropDownOpen}" Placement="Bottom" AllowsTransparency="True">
 <Border Background="#1C3647" MinWidth="{Binding ActualWidth,RelativeSource={RelativeSource TemplatedParent}}"><StackPanel IsItemsHost="True"/></Border></Popup>
 </Grid></ControlTemplate></Setter.Value></Setter>
</Style>
<Style TargetType="ComboBoxItem"><Setter Property="Foreground" Value="White"/><Setter Property="Template"><Setter.Value><ControlTemplate TargetType="ComboBoxItem"><Border Name="bg" Background="#1C3647" Padding="12,8"><ContentPresenter/></Border><ControlTemplate.Triggers><Trigger Property="IsHighlighted" Value="True"><Setter TargetName="bg" Property="Background" Value="#426178"/></Trigger></ControlTemplate.Triggers></ControlTemplate></Setter.Value></Setter></Style>
</ResourceDictionary>
""");
}
