# =====================================================================
#  generar-imagenes.ps1 - Convierte todos los .svg del proyecto a .png
#  Usa Microsoft Edge o Google Chrome en modo "headless" (sin ventana).
#  Uso:  .\scripts\generar-imagenes.ps1
#  Cada archivo .png queda junto a su .svg (mismo nombre).
# =====================================================================
$ErrorActionPreference = 'Stop'
$raiz = Split-Path -Parent $PSScriptRoot

# 1) Buscar un navegador instalado.
$navegadores = @(
    "${env:ProgramFiles(x86)}\Microsoft\Edge\Application\msedge.exe",
    "$env:ProgramFiles\Microsoft\Edge\Application\msedge.exe",
    "$env:ProgramFiles\Google\Chrome\Application\chrome.exe"
)
$navegador = $navegadores | Where-Object { Test-Path $_ } | Select-Object -First 1
if (-not $navegador) { Write-Host 'No se encontró Edge ni Chrome.'; exit 1 }

# El navegador escribe avisos en stderr que no son errores reales: no detenerse por ellos.
$ErrorActionPreference = 'Continue'

# Perfil temporal para no interferir con el navegador del usuario.
$perfil = Join-Path $env:TEMP 'reino-patrones-perfil'

# 2) Recorrer las carpetas de imágenes.
$carpetas = @('diagramas-uml', 'documentacion\infografia', 'flujo-agentico')
foreach ($carpeta in $carpetas) {
    $ruta = Join-Path $raiz $carpeta
    if (-not (Test-Path $ruta)) { continue }
    Get-ChildItem -Recurse -Filter *.svg $ruta | ForEach-Object {
        # Leer ancho y alto declarados en la etiqueta <svg>.
        $contenido = Get-Content $_.FullName -Raw -Encoding UTF8
        $ancho = [regex]::Match($contenido, 'width="(\d+)"').Groups[1].Value
        $alto = [regex]::Match($contenido, 'height="(\d+)"').Groups[1].Value
        $png = [IO.Path]::ChangeExtension($_.FullName, '.png')
        $url = ([Uri]$_.FullName).AbsoluteUri

        # Captura de pantalla del SVG con su tamaño exacto (escala 2x para mayor nitidez).
        & $navegador --headless=new --disable-gpu --hide-scrollbars --force-device-scale-factor=2 `
            "--user-data-dir=$perfil" "--window-size=$ancho,$alto" "--screenshot=$png" $url 2>&1 | Out-Null
        Write-Host "PNG generado: $($_.Name) -> $([IO.Path]::GetFileName($png))"
    }
}
