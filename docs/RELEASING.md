# RC16 · Releasing RC16c

1. Prepare a clean checkout and both installed products as in [Building](BUILDING.md). Pick a unique tag. Build both installers with the same tag. For a full rebuild package both ready folders. For a compatible update follow the incremental procedure below. Keep the RC16 part filenames for compatibility.
2. Put the matching setup from each local setup directory beside its numbered parts and role JSON under RC16c Client or RC16c Server. Set each manifest URL to the tagged release directory. Recreate the checksums after every change. The installer derives its download origin from the compiled tag.
3. Test both roles offline, then test the download path on loopback. Review the privacy report and distribution rights. Create and push the matching Git tag from the reviewed revision only after authorization.
4. Authenticate GitHub CLI with release permissions. The script checks the role manifests and local hashes, combines the two checksum lists under one asset name and creates a draft. Inspect the assets before publishing the draft in Releases.

~~~powershell
$tag = 'v1.0.0-rc16c'
./build.ps1 -Client '.\Installed Client' -Server '.\Installed Server' -Setup -ReleaseTag $tag
python installer/checksums.py '.\Packages\RC16c Client' '.\Packages\RC16c Server'
./tools/release/upload.ps1 -Packages .\Packages -Tag $tag
~~~

The equivalent draft command from a flat staging folder with one combined checksum list is

~~~powershell
$files = (Get-ChildItem -File -Path *.exe,*.json,*.bin,SHA256SUMS.txt).FullName
gh release create $tag --repo darkfallroa/darkfall-roa --verify-tag --draft --generate-notes @files
~~~

Players download just the appropriate setup. Offline users also need the role JSON and all matching parts. The installer checks SHA-256 before extraction and keeps partial downloads beside setup. On a tagged asset 404 it tries the latest release. Keep the latest stable assets compatible and publish checksums through a trusted channel.

## Incremental title release

Use an isolated staging copy of the previous ready folders and RC16b setup parts. Copy the old bin files into RC16c Client and RC16c Server. Never link them. Publish the desktop app, copy its executable and DLL into both ready folders, run the executable with --title and apply tools/title.py to the client data directory and local/title.dds. Run the following before publishing setup.

~~~powershell
python installer/branding.py .\Packages '.\local\Account proof' installer
~~~

Rebuild both installers with the generated role delta resources present. Each installer replaces two ZIP record ranges during assembly. The role manifest requires this operation. The executable, DLL, file hashes and central directory then match the new version without changing the final download part. Only client part 11 changes. Keep the matching setup and manifest together. A fresh full-package build without incremental manifests does not require delta resources.
