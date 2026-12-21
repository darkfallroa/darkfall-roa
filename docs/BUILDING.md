# Building RC16c and developing with the RC17 kit

For single-class edits use [Developing Java changes](DEVELOPING.md). The comparisons below exercise the original source groups.

Use Windows x64, .NET SDK 8.0.422, Python 3.13, JDK 8 and JDK 21. Set JAVA8_HOME and JAVA21_HOME to their installation folders. Install both RC16 products. Start in a fresh checkout. The default NuGet configuration uses cached packages. On a connected build machine first run `dotnet restore src/launcher/Roa.csproj --source https://api.nuget.org/v3/index.json`.

~~~powershell
./build.ps1 -Client '.\Installed Client' -Server '.\Installed Server' -Setup
~~~

The app goes to local/Account proof. Role-specific installers go to local/Setup Client and local/Setup Server. Java comparisons require installed game jars. The source does not include proprietary game data. See BINARY-PARTS.md.

To prepare a release, stage pristine ready folders named Darkfall Roa Client and Darkfall Roa Server under a new distribution directory. Update installer/release.json before packaging. Run `python installer/package.py DISTRIBUTION Client` and repeat for Server. Copy the matching setup into each output directory. Run `python installer/checksums.py DIRECTORY` on each role directory. Allow space for both the payload and its extracted files. Setup restarts a partial part when the web server ignores Range. The download directory must be writable. Distribute the role JSON with its installer. Verify checksums using a trusted copy of SHA256SUMS.txt. Setup temporarily needs room for a joined payload in the install folder as well as the installed files.
