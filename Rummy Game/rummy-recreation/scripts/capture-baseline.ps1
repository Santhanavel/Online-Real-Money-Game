param(
  [Parameter(Mandatory = $true)]
  [string]$ScreenName
)

$adb = Join-Path $env:LOCALAPPDATA "Android\Sdk\platform-tools\adb.exe"
$outDir = Join-Path $PSScriptRoot "..\tests\baselines\$ScreenName"
New-Item -ItemType Directory -Force -Path $outDir | Out-Null

$timestamp = Get-Date -Format "yyyyMMdd-HHmmss"
$localPath = Join-Path $outDir "$ScreenName-$timestamp.png"

& $adb exec-out screencap -p > $localPath
Write-Host "Saved screenshot baseline to $localPath"
