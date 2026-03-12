Write-Host "==================================" -ForegroundColor Cyan
Write-Host " Cleaning Gradle Build Files" -ForegroundColor Cyan
Write-Host "==================================" -ForegroundColor Cyan
Write-Host ""

function Remove-WithProgress($path) {

    if (!(Test-Path $path)) {
        Write-Host "$path not found. Skipping."
        return
    }

    $files = Get-ChildItem $path -Recurse -ErrorAction SilentlyContinue
    $total = $files.Count
    $count = 0

    foreach ($file in $files) {
        $count++
        $percent = ($count / $total) * 100

        Write-Progress `
            -Activity "Deleting $path" `
            -Status $file.FullName `
            -PercentComplete $percent
    }

    Remove-Item $path -Recurse -Force
}

Remove-WithProgress ".gradle"
Remove-WithProgress "build"
Remove-WithProgress "app\build"
Remove-WithProgress "C:\Users\AirysDark\.gradle\caches"

Write-Host ""
Write-Host "==================================" -ForegroundColor Green
Write-Host " Gradle cleanup complete." -ForegroundColor Green
Write-Host "==================================" -ForegroundColor Green
Pause