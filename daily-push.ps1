
# Daily GitHub Auto Push

$repo = "C:\Users\ATHI NARAYANAN\Videos\codeforce"
$log = Join-Path $repo "git-auto.log"

Set-Location $repo

function Write-Log($message) {
    "$(Get-Date -Format 'yyyy-MM-dd HH:mm:ss') $message" |
        Out-File -FilePath $log -Append
}

Write-Log "Starting daily GitHub backup"

# Stage all changes
git add -A

if ($LASTEXITCODE -ne 0) {
    Write-Log "Git add failed"
    exit 1
}

# Check staged changes
git diff --cached --quiet

if ($LASTEXITCODE -eq 0) {
    Write-Log "No changes found"
    exit 0
}

$date = Get-Date -Format "yyyy-MM-dd"

# Commit changes
git commit -m "Codeforces daily update $date"

if ($LASTEXITCODE -ne 0) {
    Write-Log "Commit failed"
    exit 1
}

# Push to GitHub
git push -u origin main

if ($LASTEXITCODE -eq 0) {
    Write-Log "Push successful"
} else {
    Write-Log "Push failed"
    exit 1
}
