Add-Type -AssemblyName System.Drawing

$outputPath = Join-Path $PSScriptRoot 'feature-graphic.png'
$bitmap = [System.Drawing.Bitmap]::new(1024, 500, [System.Drawing.Imaging.PixelFormat]::Format24bppRgb)
$graphics = [System.Drawing.Graphics]::FromImage($bitmap)
$graphics.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::AntiAlias
$graphics.TextRenderingHint = [System.Drawing.Text.TextRenderingHint]::AntiAliasGridFit

$paper = [System.Drawing.ColorTranslator]::FromHtml('#f6f7f2')
$ink = [System.Drawing.ColorTranslator]::FromHtml('#273a33')
$green = [System.Drawing.ColorTranslator]::FromHtml('#315c4e')
$green2 = [System.Drawing.ColorTranslator]::FromHtml('#477661')
$gold = [System.Drawing.ColorTranslator]::FromHtml('#d3b77d')
$muted = [System.Drawing.ColorTranslator]::FromHtml('#87928b')
$white = [System.Drawing.Color]::White
$graphics.Clear($paper)

$greenBrush = [System.Drawing.SolidBrush]::new($green)
$green2Brush = [System.Drawing.SolidBrush]::new($green2)
$goldBrush = [System.Drawing.SolidBrush]::new($gold)
$inkBrush = [System.Drawing.SolidBrush]::new($ink)
$mutedBrush = [System.Drawing.SolidBrush]::new($muted)
$whiteBrush = [System.Drawing.SolidBrush]::new($white)
$paleBrush = [System.Drawing.SolidBrush]::new([System.Drawing.ColorTranslator]::FromHtml('#eaf1eb'))
$goldPen = [System.Drawing.Pen]::new($gold, 2)
$linePen = [System.Drawing.Pen]::new([System.Drawing.ColorTranslator]::FromHtml('#d9e4da'), 1)

# Forest panel with understated geometric ornament.
$graphics.FillRectangle($greenBrush, 590, 0, 434, 500)
$graphics.DrawEllipse([System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(65, $gold), 2), 790, -75, 310, 310)
$graphics.DrawEllipse([System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(42, $gold), 1), 818, -47, 254, 254)
$graphics.DrawEllipse([System.Drawing.Pen]::new([System.Drawing.Color]::FromArgb(55, $gold), 2), 470, 332, 350, 350)

# Draw the app's geometric mark at full resolution.
$markPath = [System.Drawing.Drawing2D.GraphicsPath]::new()
$markPath.AddArc(104, 117, 25, 25, 180, 90); $markPath.AddArc(183, 117, 25, 25, 270, 90)
$markPath.AddArc(183, 196, 25, 25, 0, 90); $markPath.AddArc(104, 196, 25, 25, 90, 90); $markPath.CloseFigure()
$graphics.FillPath($greenBrush, $markPath)
$graphics.DrawEllipse($goldPen, 119, 132, 74, 74)
$starCoordinates = @(@(128,68),@(137,105),@(165,82),@(151,114),@(184,128),@(151,142),@(165,174),@(137,151),@(128,188),@(119,151),@(91,174),@(105,142),@(72,128),@(105,114),@(91,82),@(119,105))
$starPoints = @()
foreach ($point in $starCoordinates) { $starPoints += [System.Drawing.PointF]::new((104 + ($point[0] * 104 / 256)), (117 + ($point[1] * 104 / 256))) }
$starPath = [System.Drawing.Drawing2D.GraphicsPath]::new()
$starPath.AddPolygon([System.Drawing.PointF[]]$starPoints)
$graphics.FillPath([System.Drawing.SolidBrush]::new([System.Drawing.Color]::FromArgb(38, $gold)), $starPath)
$graphics.DrawPath($goldPen, $starPath)
$graphics.FillEllipse($greenBrush, 140, 153, 32, 32)
$graphics.DrawEllipse($goldPen, 140, 153, 32, 32)

$titleFont = [System.Drawing.Font]::new('Georgia', 58, [System.Drawing.FontStyle]::Bold, [System.Drawing.GraphicsUnit]::Pixel)
$tagFont = [System.Drawing.Font]::new('Arial', 17, [System.Drawing.FontStyle]::Bold, [System.Drawing.GraphicsUnit]::Pixel)
$bodyFont = [System.Drawing.Font]::new('Arial', 20, [System.Drawing.FontStyle]::Regular, [System.Drawing.GraphicsUnit]::Pixel)
$smallFont = [System.Drawing.Font]::new('Arial', 11, [System.Drawing.FontStyle]::Bold, [System.Drawing.GraphicsUnit]::Pixel)
$phoneTitleFont = [System.Drawing.Font]::new('Arial', 17, [System.Drawing.FontStyle]::Bold, [System.Drawing.GraphicsUnit]::Pixel)
$phoneSubFont = [System.Drawing.Font]::new('Arial', 10, [System.Drawing.FontStyle]::Regular, [System.Drawing.GraphicsUnit]::Pixel)
$rowFont = [System.Drawing.Font]::new('Arial', 12, [System.Drawing.FontStyle]::Bold, [System.Drawing.GraphicsUnit]::Pixel)

$graphics.DrawString('Hidayet', $titleFont, $inkBrush, 104, 244)
$graphics.FillRectangle($goldBrush, 106, 311, 58, 3)
$graphics.DrawString((ConvertFrom-Json '"HER G\u00DCN HUZURA B\u0130R ADIM"'), $tagFont, $green2Brush, 104, 334)
$graphics.DrawString((ConvertFrom-Json '"Kur\u2019an-\u0131 Kerim \u00b7 K\u0131ble \u00b7 Namaz vakitleri"'), $bodyFont, $mutedBrush, 104, 384)

# Phone illustration featuring real app functions.
$phonePath = [System.Drawing.Drawing2D.GraphicsPath]::new()
$phonePath.AddArc(733, 38, 58, 58, 180, 90); $phonePath.AddArc(915, 38, 58, 58, 270, 90)
$phonePath.AddArc(915, 404, 58, 58, 0, 90); $phonePath.AddArc(733, 404, 58, 58, 90, 90); $phonePath.CloseFigure()
$graphics.FillPath([System.Drawing.SolidBrush]::new([System.Drawing.Color]::FromArgb(70, 20, 45, 35)), $phonePath)
$screenPath = [System.Drawing.Drawing2D.GraphicsPath]::new()
$screenPath.AddArc(740, 45, 54, 54, 180, 90); $screenPath.AddArc(910, 45, 54, 54, 270, 90)
$screenPath.AddArc(910, 397, 54, 54, 0, 90); $screenPath.AddArc(740, 397, 54, 54, 90, 90); $screenPath.CloseFigure()
$graphics.FillPath($whiteBrush, $screenPath)
$graphics.FillRectangle([System.Drawing.SolidBrush]::new([System.Drawing.ColorTranslator]::FromHtml('#d9ded7')), 814, 55, 76, 6)

$logoPath = [System.Drawing.Drawing2D.GraphicsPath]::new()
$logoPath.AddArc(758, 82, 18, 18, 180, 90); $logoPath.AddArc(768, 82, 18, 18, 270, 90)
$logoPath.AddArc(768, 92, 18, 18, 0, 90); $logoPath.AddArc(758, 92, 18, 18, 90, 90); $logoPath.CloseFigure()
$graphics.FillPath([System.Drawing.SolidBrush]::new($green2), $logoPath)
$graphics.DrawString('hidayet', $phoneTitleFont, $inkBrush, 792, 82)
$graphics.DrawString((ConvertFrom-Json '"BUG\u00DCN"'), $smallFont, $green2Brush, 758, 126)
$graphics.DrawString((ConvertFrom-Json '"Huzurla ba\u015fla."'), [System.Drawing.Font]::new('Georgia', 22, [System.Drawing.FontStyle]::Bold, [System.Drawing.GraphicsUnit]::Pixel), $inkBrush, 758, 146)
$graphics.DrawLine($linePen, 758, 184, 946, 184)
$graphics.DrawString('NAMAZ VAKİTLERİ', $smallFont, $mutedBrush, 758, 199)
$graphics.FillRectangle($paleBrush, 758, 221, 188, 137)

$graphics.DrawString((ConvertFrom-Json '"\u0130msak"'), $rowFont, $inkBrush, 773, 237)
$graphics.DrawString('--:--', $rowFont, $greenBrush, 882, 237)
$graphics.DrawLine($linePen, 773, 264, 931, 264)
$graphics.DrawString((ConvertFrom-Json '"\u00d6\u011fle"'), $rowFont, $inkBrush, 773, 276)
$graphics.DrawString('--:--', $rowFont, $greenBrush, 882, 276)
$graphics.DrawLine($linePen, 773, 303, 931, 303)
$graphics.DrawString((ConvertFrom-Json '"Ak\u015fam"'), $rowFont, $inkBrush, 773, 315)
$graphics.DrawString('--:--', $rowFont, $greenBrush, 882, 315)

$graphics.DrawRectangle([System.Drawing.Pen]::new([System.Drawing.ColorTranslator]::FromHtml('#e7ebe4'), 1), 758, 374, 188, 55)
$graphics.DrawEllipse([System.Drawing.Pen]::new($gold, 2), 772, 389, 24, 24)
$graphics.DrawLine([System.Drawing.Pen]::new($gold, 1.5), 784, 394, 784, 408)
$graphics.DrawLine([System.Drawing.Pen]::new($gold, 1.5), 777, 401, 791, 401)
$graphics.DrawString((ConvertFrom-Json '"K\u0131ble pusulas\u0131"'), $rowFont, $inkBrush, 808, 383)
$graphics.DrawString((ConvertFrom-Json '"Y\u00f6n\u00fcn\u00fc kolayca bul"'), $phoneSubFont, $mutedBrush, 808, 402)

$bitmap.Save($outputPath, [System.Drawing.Imaging.ImageFormat]::Png)
$graphics.Dispose()
$bitmap.Dispose()
Write-Output $outputPath

