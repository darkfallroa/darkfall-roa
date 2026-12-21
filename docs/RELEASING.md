# RC17 · Releasing RC17

1. Prepare a clean checkout and both installed products as in [Building](BUILDING.md). Pick a unique tag. Build both installers with the same tag. For a full rebuild package both ready folders. Use the full packaging commands in the build guide for a new baseline. Keep the RC17 part filenames for compatibility.
2. Put the matching setup from each local setup directory beside its numbered parts and role JSON under RC17 Client or RC17 Server. Set each manifest URL to the tagged release directory. Recreate the checksums after every change. The installer derives its download origin from the compiled tag.
3. Test both roles offline, then test the download path on loopback. Review the privacy report and distribution rights. Create and push the matching Git tag from the reviewed revision only after authorization.
4. Authenticate GitHub CLI with release permissions. The script checks the role manifests and local hashes, combines the two checksum lists under one asset name and creates a draft. Inspect the assets before publishing the draft in Releases.

~~~powershell
$tag = 'v1.0.0-rc17'
./build.ps1 -Client '.\Installed Client' -Server '.\Installed Server' -Setup -ReleaseTag $tag
python installer/checksums.py '.\Packages\RC17 Client' '.\Packages\RC17 Server'
./tools/release/upload.ps1 -Packages .\Packages -Tag $tag
~~~

The equivalent draft command from a flat staging folder with one combined checksum list is

~~~powershell
$files = (Get-ChildItem -File -Path *.exe,*.json,*.bin,SHA256SUMS.txt).FullName
gh release create $tag --repo darkfallroa/darkfall-roa --verify-tag --draft --generate-notes @files
~~~

Players download just the appropriate setup. Offline users also need the role JSON and all matching parts. The installer checks SHA-256 before extraction and keeps partial downloads beside setup. On a tagged asset 404 it tries the latest release. Keep the latest stable assets compatible and publish checksums through a trusted channel.
