param(
    [string]$Version
)

# Accept positional first argument as Version if not named
if (-not $Version -and $args.Count -gt 0) {
    $Version = $args[0]
}

$ErrorActionPreference = "Stop"
$buildFile = "app\build.gradle.kts"

# Prompt for version if not provided
if (-not $Version) {
    $current = (Select-String -LiteralPath $buildFile -Pattern 'versionName\s*=\s*"([^"]+)"').Matches.Groups[1].Value
    $Version = Read-Host "Version name [current: $current]"
    if (-not $Version) { $Version = $current }
}

# Update versionName in build.gradle.kts
Write-Host "Setting versionName to $Version..." -ForegroundColor Cyan
$content = Get-Content -LiteralPath $buildFile -Raw
$content = $content -replace '(versionName\s*=\s*)".*"', "`$1`"$Version`""
Set-Content -LiteralPath $buildFile -Value $content -NoNewline

# Build AAB
Write-Host "Building AAB..." -ForegroundColor Cyan
$result = & .\gradlew.bat bundleRelease 2>&1
if ($LASTEXITCODE -ne 0) {
    Write-Host "BUILD FAILED" -ForegroundColor Red
    Write-Host ($result -join "`n")
    exit 1
}

# Show output
$aab = Get-ChildItem -LiteralPath "app\build\outputs\bundle\release" -Filter "*.aab" | Sort-Object LastWriteTime -Descending | Select-Object -First 1
Write-Host "BUILD SUCCESSFUL" -ForegroundColor Green
Write-Host "AAB: $($aab.FullName)" -ForegroundColor Green
Write-Host "Size: $([math]::Round($aab.Length / 1MB, 2)) MB" -ForegroundColor Green
Write-Host ""
Write-Host "Next: git add app/build.gradle.kts && git commit -m 'chore: release v$Version'" -ForegroundColor Yellow
