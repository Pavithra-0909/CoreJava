param(
    [switch]$Apply
)

$ErrorActionPreference = "Stop"
$ExpectedBranch = "organization/topic-wise-layout"
$ProjectRoot = (Get-Location).Path
$SourceRoot = Join-Path $ProjectRoot "src\corejava"

if (-not (Test-Path $SourceRoot)) {
    throw "Run this script from the CoreJava project root. Expected: $SourceRoot"
}

$branch = (git branch --show-current).Trim()
if ($branch -ne $ExpectedBranch) {
    throw "Safety check failed. Switch to '$ExpectedBranch' first. Current branch: '$branch'"
}

$status = git status --porcelain
if ($status) {
    throw "Safety check failed. Commit or stash local changes before running this script."
}

# Existing package folders -> topic-wise package folders.
$folderMap = [ordered]@{
    "assignments/exceptionhandling" = "exceptions/scenarios"
    "assignments/bankingaccountmanagementsystem" = "oop/projects/bankingaccountmanagementsystem"
    "assignments/constructorchaining" = "oop/constructors/constructorchaining"
    "assignments/classandobject" = "oop/classesandobjects"
    "assignments/incrementanddecrement" = "fundamentals/operators/incrementanddecrement"
    "assignments/logicaloperators" = "fundamentals/operators/logicaloperators"
    "assignments/scannerandvariables" = "fundamentals/variables"
    "assignments/switchcase" = "fundamentals/controlstatements/switchcase"
    "assignments/ifstatements" = "fundamentals/controlstatements/ifstatements"
    "assignments/typecasting" = "fundamentals/variables/typecasting"
    "assignments/inheritance" = "oop/inheritance/scenarios"
    "assignments/arrays" = "arrays/assignments"
    "assignments/constructors" = "oop/constructors"
    "assignments/loops" = "fundamentals/loops"
    "assignments/methods" = "fundamentals/methods"
    "abstraction" = "oop/abstraction"
    "collectionspractice" = "collections"
    "controlstatements" = "fundamentals/controlstatements"
    "encapsulation" = "oop/encapsulation"
    "inheritance" = "oop/inheritance"
    "interfaces" = "oop/interfaces"
    "logicalprograms" = "fundamentals/logicalprograms"
    "objectdemo" = "oop/classesandobjects/objectdemo"
    "operators" = "fundamentals/operators"
    "polymorphism" = "oop/polymorphism"
    "practice/constructors" = "oop/constructors/practice"
    "practice/insurancepolicy" = "oop/encapsulation/scenarios/insurancepolicy"
    "practice/oop/banking" = "oop/encapsulation/scenarios/banking"
    "atmsoftwaresystem" = "projects/atmsoftwaresystem"
    "tasks" = "projects"
    "arrays" = "arrays"
    "strings" = "strings"
    "multithreading" = "multithreading"
    "dsa" = "dsa"
}

$mapEntries = @($folderMap.GetEnumerator() | Sort-Object { $_.Key.Length } -Descending)
$files = @(Get-ChildItem -Path $SourceRoot -Recurse -File -Filter "*.java" | Where-Object { $_.Name -ne "module-info.java" })
$plan = @()

foreach ($file in $files) {
    $relative = $file.DirectoryName.Substring($SourceRoot.Length).TrimStart('\','/').Replace('\','/')
    $targetRelative = $null

    foreach ($entry in $mapEntries) {
        $oldPrefix = [string]$entry.Key
        if ($relative -eq $oldPrefix -or $relative.StartsWith($oldPrefix + "/")) {
            $targetRelative = [string]$entry.Value + $relative.Substring($oldPrefix.Length)
            break
        }
    }

    if ($null -eq $targetRelative) {
        throw "No destination mapping exists for: $($file.FullName)"
    }

    $targetDirectory = Join-Path $SourceRoot ($targetRelative.Replace('/', '\'))
    $targetPath = Join-Path $targetDirectory $file.Name
    $newPackage = "corejava." + $targetRelative.Replace('/', '.')
    $plan += [pscustomobject]@{
        Source = $file.FullName
        Target = $targetPath
        Package = $newPackage
        Relative = $relative
        TargetRelative = $targetRelative
    }
}

$duplicates = $plan | Group-Object Target | Where-Object Count -gt 1
if ($duplicates) {
    throw "Destination collision detected. No files were changed."
}

Write-Host ""
Write-Host "CORE JAVA TOPIC-WISE REORGANIZATION" -ForegroundColor Cyan
Write-Host "Java files found: $($plan.Count)"
Write-Host "Branch: $branch"
Write-Host "Mode: $(if ($Apply) { 'APPLY' } else { 'DRY RUN' })"
Write-Host ""

if (-not $Apply) {
    $plan | ForEach-Object {
        Write-Host ("{0}  ->  {1}" -f $_.Relative, $_.TargetRelative)
    }
    Write-Host ""
    Write-Host "No files were changed. Review the plan, then rerun with -Apply to perform it." -ForegroundColor Yellow
    return
}

# Rewrite package declarations and references in every Java file before moving.
$packageMap = @()
foreach ($entry in $mapEntries) {
    $packageMap += [pscustomobject]@{
        Old = "corejava." + ([string]$entry.Key).Replace('/', '.')
        New = "corejava." + ([string]$entry.Value).Replace('/', '.')
    }
}

foreach ($item in $plan) {
    $content = [System.IO.File]::ReadAllText($item.Source)
    $content = [regex]::Replace(
        $content,
        '(?m)^\s*package\s+[\w.]+\s*;',
        "package $($item.Package);"
    )

    foreach ($package in $packageMap) {
        $pattern = [regex]::Escape($package.Old) + '(?=\.|;)'
        $content = [regex]::Replace($content, $pattern, $package.New)
    }

    $targetDirectory = Split-Path -Parent $item.Target
    New-Item -ItemType Directory -Path $targetDirectory -Force | Out-Null
    [System.IO.File]::WriteAllText($item.Target, $content, [System.Text.UTF8Encoding]::new($false))

    if ($item.Source -ne $item.Target) {
        Remove-Item -LiteralPath $item.Source -Force
    }
}

Write-Host ""
Write-Host "Moved and updated $($plan.Count) Java files." -ForegroundColor Green
Write-Host "Next: refresh Eclipse, run Project > Clean, and inspect the Problems view."
Write-Host "Review the changes with: git status"
