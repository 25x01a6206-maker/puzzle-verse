# Step-by-Step Guide: Publishing `PuzzleVerse` to GitHub

This beginner-friendly guide walks you through everything—from creating your GitHub account to copying your repository URL into your college PBL report.

---

## Step 1: Create a GitHub Account

1. Open your browser and go to [https://github.com](https://github.com).
2. Click **Sign up** in the top-right corner.
3. Enter your **email address** (your college or personal email works well).
4. Create a strong **password**.
5. Choose a professional **username** (for example: `swathi-b`, `bswathi-206`, or `swathi-cybersec`).
6. Complete the verification puzzle and click **Create account**.
7. Open your email inbox, copy the verification code sent by GitHub, and verify your account.

---

## Step 2: Create the `PuzzleVerse` Repository

1. Sign in to GitHub.
2. Click the **`+`** icon in the top-right corner and choose **New repository**.
3. Fill in the details:
   - **Repository name:** `PuzzleVerse`
   - **Description:** `Puzzle Verse – Global Puzzle Challenge Platform (Java PBL Project, CSE Cyber Security)`
   - **Visibility:** Select **Public** *(important so your faculty and evaluators can open your link without needing access permission).*
   - Leave **Add a README file**, **Add .gitignore**, and **Choose a license** **unchecked** (you already have `.gitignore` and `README.md` ready inside your folder!).
4. Click **Create repository**.

Keep this page open—you'll see your repository URL, which looks like:
```text
https://github.com/<your-username>/PuzzleVerse
```

---

## Step 3: Upload All Project Files to GitHub

Choose **either** Method A (no software installation required) **or** Method B (using Git command line).

### Method A: Upload Directly in the Browser (Easiest – No Git Needed)

1. On your newly created `PuzzleVerse` repository page, click the **uploading an existing file** link.
2. Open File Explorer and navigate inside your `PuzzleVerse` folder:
   ```text
   ...\swathi\PuzzleVerse\
   ```
3. **Important:** Drag and drop the **contents inside** `PuzzleVerse`—not the outer folder itself:
   - `.gitignore`
   - `README.md`
   - `docs` *(folder)*
   - `src` *(folder)*
   - `web` *(folder)*
   *(Do **not** upload `out/` or any `.class` files if you compiled locally.)*
4. Wait until every file finishes uploading. Check that GitHub lists `README.md`, `.gitignore`, `docs/GITHUB_UPLOAD_GUIDE.md`, and all files under `src/`.
   - *Tip:* If `.gitignore` is hidden in Windows File Explorer, turn on **View → Show → Hidden items** in File Explorer, or upload `.gitignore` separately by clicking **Add file → Create new file**, naming it `.gitignore`, pasting its contents, and committing.
5. Scroll to the **Commit changes** section at the bottom:
   - Commit summary: `Initial commit: Complete PuzzleVerse Java PBL project`
   - Keep **Commit directly to the `main` branch** selected.
6. Click **Commit changes**.

### Method B: Upload Using Git (Command Line)

1. Install **Git for Windows** from [https://git-scm.com/download/win](https://git-scm.com/download/win) (accept the default options during installation).
2. Open **Command Prompt** or **PowerShell** inside your `PuzzleVerse` folder.
3. Configure your name and email (one-time setup):
   ```bash
   git config --global user.name "B. Swathi"
   git config --global user.email "your-email@example.com"
   ```
4. Initialize Git, stage all files, and commit:
   ```bash
   git init -b main
   git add .
   git status
   git commit -m "Initial commit: Complete PuzzleVerse Java PBL project"
   ```
5. Connect your local repository to GitHub (replace `<your-username>` with your actual GitHub username):
   ```bash
   git remote add origin https://github.com/<your-username>/PuzzleVerse.git
   git push -u origin main
   ```
6. When prompted, sign in to GitHub in the browser pop-up window.

---

## Step 4: Verify Your Published Repository

1. Refresh your browser page: `https://github.com/<your-username>/PuzzleVerse`
2. Confirm all of the following appear properly:
   - [ ] `README.md` renders automatically on the repository home page with tables and sample outputs.
   - [ ] `.gitignore` is present in the root folder.
   - [ ] `src/Main.java`, `src/model/`, `src/data/`, and `src/service/` contain all `.java` source files.
   - [ ] No compiled `.class` files or `out/` folder were uploaded.
   - [ ] The repository is set to **Public** (no lock icon next to `PuzzleVerse`).
   - [ ] Test opening the link in an **Incognito / Private browser window** to confirm your faculty can view it without logging in.

---

## Step 5: Copy the Repository URL & Add It to Your College PBL Report

### How to Copy the URL

1. Go to your `PuzzleVerse` home page on GitHub.
2. Click the browser address bar at the top and copy the clean URL (**do not** copy a link ending in `.git` or pointing to a subfolder):
   ```text
   https://github.com/<your-username>/PuzzleVerse
   ```
   *(Alternatively, click the green **`<> Code`** button, copy the HTTPS URL, and remove `.git` from the end.)*

### Ready-to-Paste Snippet for Your PBL Report

Paste this into the **Source Code / Repository Details** section (or on your **Title / Appendix** page) of your college PBL report:

```text
Source Code Repository (GitHub)
--------------------------------
Project Title  : Puzzle Verse – Global Puzzle Challenge Platform
Developer      : B. Swathi (Roll No: 25X01A6206)
Department     : CSE (Cyber Security)
College        : Narsimha Reddy Engineering College
Academic Year  : 2026–27
GitHub URL     : https://github.com/<your-username>/PuzzleVerse
```

### Tip for Making the Link Clickable in MS Word / Google Docs

- **Microsoft Word:** Paste the URL, press **Enter** or **Space** after it so it turns blue and underlined (or select it → press `Ctrl + K` → paste the URL → click **OK**).
- **Google Docs:** Paste the URL, select it, press `Ctrl + K`, paste the link again, and click **Apply**.
- **Bonus:** You can also generate a QR code of your GitHub URL (using your browser's built-in **Share → Create QR Code** button) and place it next to the link in the report appendix so evaluators can scan it with their phone!

---

## Quick Troubleshooting

| Issue | Fix |
| --- | --- |
| Faculty sees "404 Not Found" | Check that your repository is **Public** under **Settings → General → Danger Zone → Change repository visibility**, and verify there are no typos in the username. |
| `.gitignore` did not upload via browser | Click **Add file → Create new file**, type `.gitignore`, paste the file contents, and click **Commit changes**. |
| Accidentally uploaded `src` nested inside `PuzzleVerse/PuzzleVerse/src` | Make sure you drag the **contents** inside `PuzzleVerse` (`src`, `docs`, `README.md`, `.gitignore`), not the outer `PuzzleVerse` folder. |
| `git` command not recognized | Close and reopen PowerShell/CMD after installing Git, or use **Method A** (browser upload). |
