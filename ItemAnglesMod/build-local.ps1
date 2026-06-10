$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$workspaceRoot = Split-Path -Parent $projectRoot

$jdkHome = Get-ChildItem -Path (Join-Path $workspaceRoot ".tools\jdk-21") -Directory | Select-Object -First 1 -ExpandProperty FullName
$gradleBin = Join-Path $workspaceRoot ".tools\gradle-8.14.5\bin"

$env:JAVA_HOME = $jdkHome
$env:PATH = "$jdkHome\bin;$gradleBin;$env:PATH"

Set-Location $projectRoot
gradle build -Djava.net.preferIPv4Stack=true

Write-Host ""
Write-Host "Daca build-ul a reusit, JAR-ul este in:"
Write-Host (Join-Path $projectRoot "build\libs\item-angles-1.0.0.jar")
