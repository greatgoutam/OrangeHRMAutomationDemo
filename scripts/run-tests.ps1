param(
  [string]$MavenVersion = "3.9.9",
  [string]$Goal = "test"
)

$ErrorActionPreference = "Stop"

function Ensure-Dir([string]$Path) {
  if (-not (Test-Path -LiteralPath $Path)) {
    New-Item -ItemType Directory -Path $Path | Out-Null
  }
}

$ProjectRoot = Split-Path -Parent $PSScriptRoot
$ToolsDir = Join-Path $ProjectRoot ".tools"
$MavenDir = Join-Path $ToolsDir ("apache-maven-" + $MavenVersion)
$MvnCmd = Join-Path $MavenDir "bin\mvn.cmd"

Ensure-Dir $ToolsDir

if (-not (Test-Path -LiteralPath $MvnCmd)) {
  Write-Host "Maven not found locally. Downloading Maven $MavenVersion..."
  $ZipName = "apache-maven-$MavenVersion-bin.zip"
  $ZipPath = Join-Path $ToolsDir $ZipName
  $Url = "https://archive.apache.org/dist/maven/maven-3/$MavenVersion/binaries/$ZipName"

  Invoke-WebRequest -Uri $Url -OutFile $ZipPath
  Expand-Archive -LiteralPath $ZipPath -DestinationPath $ToolsDir -Force
}

Write-Host "Running: $MvnCmd $Goal"
Push-Location $ProjectRoot
try {
  & $MvnCmd -q $Goal
  Write-Host "Done."
} finally {
  Pop-Location
}
