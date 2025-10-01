This file contains:
Steps to install dependencies.
How to configure the emulator.
List of local and cloud file names used in the tests.


# Android Studio + Emulator Setup (Windows) — README

This guide gets you from zero to a working Android emulator on **Windows 10/11 (64-bit)**, plus the **environment variables and PATH** you need.

---

## 1) Prerequisites

- **OS:** Windows 10/11 64-bit  
- **RAM:** 8 GB minimum (16 GB recommended)  
- **CPU:** Intel or AMD with **virtualization** (VT-x / SVM) enabled in BIOS/UEFI  
- **Disk:** 8–10 GB free for SDK + images  
- **GPU:** Recent Intel/NVIDIA/AMD driver

---

## 2) Install Android Studio

1. Download from: <https://developer.android.com/studio>  
2. Run the installer (`.exe`). Keep defaults: **Android Studio** + **Android Virtual Device**.
3. Launch Android Studio.

On first launch (Setup Wizard):
- **Install type:** *Standard*  
- **Theme:** your choice  
- Let it **download SDK components** (SDK, Platform Tools, Emulator).

---

## 3) Confirm the SDK Location

In Android Studio:  
`File → Settings → Appearance & Behavior → System Settings → Android SDK`

Copy the **Android SDK Location** shown at the top.  
Typical path:
```
C:\Users\<your-username>\AppData\Local\Android\Sdk
```

---

## 4) Create an Emulator (AVD)

1. `Tools → Device Manager` → **+ Create Device**  
2. Pick a phone (e.g., **Pixel 6**/7/8) → **Next**  
3. **System Image:** choose a *stable* Google APIs x86_64 image (e.g., **API 34** or **API 36**).  
   - Avoid “**Pre-Release / 16 KB page size**” images unless you need them.  
   - Download if prompted, then select it → **Next** / **Finish**.
4. Edit the new device (pencil icon) → **Advanced settings**:  
   - **Graphics:** **Compatibility** (more reliable); later try **Hardware** for speed.  
   - **Boot option:** **Cold boot** (disable Quick Boot snapshots if you hit crashes).  
   - **RAM:** 1536–2048 MB is plenty.

Launch the AVD with the green **▶** button.

---

## 5) Set Environment Variables (User scope)

1. Press **Win + R** → `sysdm.cpl` → **Enter**  
2. **Advanced** tab → **Environment Variables…**  
3. Under **User variables for <you>**:
   - **New…**
     - **Variable name:** `ANDROID_SDK_ROOT`  
     - **Variable value:** `C:\Users\<your-username>\AppData\Local\Android\Sdk`
   - *(Optional legacy)* **New…**
     - **Variable name:** `ANDROID_HOME`  
     - **Variable value:** same as above
4. Edit **Path** (still under **User variables**) → **Edit…** → **New** and add:
   ```
   C:\Users\<your-username>\AppData\Local\Android\Sdk\platform-tools
   C:\Users\<your-username>\AppData\Local\Android\Sdk\emulator
   ```
5. **OK → OK → OK**, then restart Android Studio **and** any terminals.

### Verify in Command Prompt
```bat
echo %ANDROID_SDK_ROOT%
where adb
where emulator
```

---

## 6) Run a Sample App

1. **New Project** → *Empty Activity* → Finish  
2. Wait for Gradle sync/build  
3. Select your AVD in the device dropdown → **Run ▶**

---

## 7) Optional: Acceleration Paths (choose ONE)

- **WHPX / Hyper-V (recommended on Windows, incl. AMD CPUs):**  
  Windows Features → enable **Virtual Machine Platform** and **Windows Hypervisor Platform** (and optionally **Hyper-V**). Reboot.

- **Intel HAXM (Intel CPUs only):**  
  If you install HAXM, **disable Hyper-V / WSL2 / Virtual Machine Platform / Windows Hypervisor Platform** (they conflict). Reboot.

> On **AMD CPUs**, use the **WHPX/Hyper-V** path (HAXM isn’t supported).

---

## 8) Common Issues & Fixes

**A) “Emulator process has terminated” / Exit code 1**
- Device Manager → AVD **Edit** → **Graphics = Compatibility**  
- AVD menu → **Cold Boot Now** (or **Wipe Data**)  
- Update: **SDK Manager → SDK Tools** (Android Emulator, Platform Tools)

**B) “PANIC: Cannot find AVD system path. Please define ANDROID_SDK_ROOT”**
- Set `ANDROID_SDK_ROOT` to your *actual* SDK (see §3, §5)  
- Ensure the system image exists at:  
  ```
  %ANDROID_SDK_ROOT%\system-images\android-XX\google_apis\x86_64
  ```
- If your AVD was created pointing to a wrong SDK (e.g., `C:\Android`), **delete and recreate** it.

**C) Black screen / super slow**
- **Graphics = Compatibility** (ANGLE / D3D)  
- Update GPU drivers from vendor site  
- Reduce AVD **RAM** to ~1536–2048 MB

**D) Emulator won’t start, says virtualization disabled**
- Enable **Intel VT-x** / **AMD-V** in BIOS/UEFI  
- Disable other hypervisors if using HAXM (or enable Hyper-V/WHPX if using that path)


## 9) Quick Checklist

- [ ] Android Studio installed  
- [ ] SDK path confirmed (Settings → Android SDK)  
- [ ] `ANDROID_SDK_ROOT` set to that path  
- [ ] PATH includes `platform-tools` and `emulator`  
- [ ] AVD created with **Google APIs x86_64** on a stable API  
- [ ] Graphics set to **Compatibility** if you hit crashes  
- [ ] Virtualization enabled and correct acceleration path chosen

---

## 📦 Project Setup and Dependencies

### 1. Prerequisites
Make sure you have the following installed:
- **Java 17** (or higher)
- **Maven 3.8+**
- **Node.js + npm** (required for Appium)
- **Appium Server 2.x**
  ```bash
  npm install -g appium
  appium driver install uiautomator2
  ```
- **Android SDK** with:
  - `adb` in PATH
  - At least one emulator image (API level 30+ recommended)

### 2. Clone Repository
```bash
git clone <your-repo-url>
cd mobioffice-tests
```

### 3. Install Dependencies
The project uses Maven. All dependencies are defined in `pom.xml`. Run:
```bash
mvn clean install
```

This will fetch:
- Appium Java Client (`9.2.2`)
- Selenium (`4.23.0`)
- TestNG (`7.10.2`)
- AssertJ (`3.26.3`)
- SLF4J (`2.0.13`)

---

## ▶️ Running the Tests

##Check whether your computer can detect any Android devices or emulators connected via ADB
Make sure to check if your device is connected (physical or emulated)
Open a new command prompt and type:
adb devices
You should see something like this:

2872c4c8        device

For physical one, and:

emulator-5554   device

For emulated one.

### Default run for the tests
```bash
mvn test
```

### Run with custom device configuration
Override system properties defined in `pom.xml`:
```bash
mvn test -DplatformName=Android -DdeviceName=Pixel_8_API_33
```

---

## 📂 Test Scenarios

The following scenarios are automated (see `src/test/java`):
1. **Login**
   - Launch app and log in with:
     - Email: `testuser1@gmail.com`
     - Password: `1234test`
   - Verify login success via profile icon or username.

2. **Verify Recent Files**
   - Retrieve list of files in “Last opened”.
   - Assert expected file names are present.

3. **Sign Out**
   - Log out of the application.
   - Verify recent files only contain **local files** (cloud files hidden).

---

## 📑 Test Data

- **Account Credentials**:
  - Email: `testuser1@gmail.com`
  - Password: `1234test`

- **Local Files (examples)**:
    "Overview.docx"
    "Getting_Started.pdf"
    "MobiOffice_Key_Features.ppsx"
    "Budget_Overview.xlsx"

- **Cloud Files (examples)**:
    "AttachFilePDF.pdf",
    "Slideshow.pptx",
    "Bold Italic Underline.docx",
    "CellStyle.xlsx"

---

## 📝 Notes
- Make sure the **MobiOffice app** is installed from Google Play before running tests.
- You can update file names in the test data constants if they differ in your setup.



