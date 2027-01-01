Add-Type -AssemblyName System.Drawing

$bitmap = [System.Drawing.Bitmap]::new(512, 512, [System.Drawing.Imaging.PixelFormat]::Format32bppArgb)
$graphics = [System.Drawing.Graphics]::FromImage($bitmap)
$graphics.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::AntiAlias
$graphics.TextRenderingHint = [System.Drawing.Text.TextRenderingHint]::AntiAliasGridFit
$graphics.Clear([System.Drawing.Color]::Transparent)

$greenStart = [System.Drawing.ColorTranslator]::FromHtml('#477661')
$greenEnd = [System.Drawing.ColorTranslator]::FromHtml('#244b3d')
$greenCenter = [System.Drawing.ColorTranslator]::FromHtml('#315c4e')
$gold = [System.Drawing.ColorTranslator]::FromHtml('#d8c28d')

$rounded = [System.Drawing.Drawing2D.GraphicsPath]::new()
$rounded.AddArc(0, 0, 124, 124, 180, 90); $rounded.AddArc(388, 0, 124, 124, 270, 90)
$rounded.AddArc(388, 388, 124, 124, 0, 90); $rounded.AddArc(0, 388, 124, 124, 90, 90); $rounded.CloseFigure()
$background = [System.Drawing.Drawing2D.LinearGradientBrush]::new([System.Drawing.Point]::new(0, 0), [System.Drawing.Point]::new(512, 512), $greenStart, $greenEnd)
$graphics.FillPath($background, $rounded)

$circlePen = [System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(210, $gold), 3)
$innerCirclePen = [System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(70, $gold), 2)
$graphics.DrawEllipse($circlePen, 92, 92, 328, 328)
$graphics.DrawEllipse($innerCirclePen, 112, 112, 288, 288)

$starCoordinates = @(@(128,54),@(138,91),@(174,73),@(156,109),@(194,128),@(156,147),@(174,183),@(138,165),@(128,202),@(118,165),@(82,183),@(100,147),@(62,128),@(100,109),@(82,73),@(118,91))
$starPoints = @()
foreach ($point in $starCoordinates) { $starPoints += [System.Drawing.PointF]::new(($point[0] * 2), ($point[1] * 2)) }
$starPath = [System.Drawing.Drawing2D.GraphicsPath]::new()
$starPath.AddPolygon([System.Drawing.PointF[]]$starPoints)
$graphics.FillPath([System.Drawing.SolidBrush]::new([System.Drawing.Color]::FromArgb(32, $gold)), $starPath)
$graphics.DrawPath([System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(235, $gold), 4), $starPath)

$innerStarCoordinates = @(@(128,68),@(137,105),@(165,82),@(151,114),@(184,128),@(151,142),@(165,174),@(137,151),@(128,188),@(119,151),@(91,174),@(105,142),@(72,128),@(105,114),@(91,82),@(119,105))
$innerStarPoints = @()
foreach ($point in $innerStarCoordinates) { $innerStarPoints += [System.Drawing.PointF]::new(($point[0] * 2), ($point[1] * 2)) }
$innerStarPath = [System.Drawing.Drawing2D.GraphicsPath]::new()
$innerStarPath.AddPolygon([System.Drawing.PointF[]]$innerStarPoints)
$graphics.DrawPath([System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(245, $gold), 4), $innerStarPath)

$centerBrush = [System.Drawing.SolidBrush]::new($greenCenter)
$centerPen = [System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(245, $gold), 4)
$graphics.FillEllipse($centerBrush, 176, 176, 160, 160)
$graphics.DrawEllipse($centerPen, 176, 176, 160, 160)
$heh = ConvertFrom-Json '"\u0647"'
$hehFont = [System.Drawing.Font]::new('Arial', 100, [System.Drawing.FontStyle]::Regular, [System.Drawing.GraphicsUnit]::Pixel)
$format = [System.Drawing.StringFormat]::new()
$format.Alignment = [System.Drawing.StringAlignment]::Center
$format.LineAlignment = [System.Drawing.StringAlignment]::Center
$graphics.DrawString($heh, $hehFont, [System.Drawing.SolidBrush]::new([System.Drawing.ColorTranslator]::FromHtml('#f7f3e6')), [System.Drawing.RectangleF]::new(176, 176, 160, 160), $format)

$iconPath = Join-Path $PSScriptRoot 'store-icon.png'
$launcherPath = Join-Path $PSScriptRoot '..\app\src\main\res\drawable\launcher.png'
$bitmap.Save($iconPath, [System.Drawing.Imaging.ImageFormat]::Png)
$bitmap.Save($launcherPath, [System.Drawing.Imaging.ImageFormat]::Png)
$format.Dispose(); $hehFont.Dispose(); $centerPen.Dispose(); $centerBrush.Dispose(); $innerStarPath.Dispose(); $starPath.Dispose()
$circlePen.Dispose(); $innerCirclePen.Dispose(); $background.Dispose(); $rounded.Dispose(); $graphics.Dispose(); $bitmap.Dispose()
Write-Output $iconPath
