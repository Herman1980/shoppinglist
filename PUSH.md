# PUSH TO GITHUB — manual steps

I scaffolded the project and the GitHub Actions workflow in this session, but the GitHub CLI (`gh`) isn't installed here, so you'll need to do these final steps yourself. They're quick — about 2 minutes.

## Option 1 — GitHub website (easiest, no CLI needed)

1. Go to https://github.com/new
2. Repository name: `shopping-list` (or anything you like)
3. Visibility: **Public** (required for free Actions minutes) or **Private** (also fine, free tier includes 2,000 min/month for private repos)
4. **Do NOT** check "Initialize with README" / .gitignore / license — leave everything unchecked
5. Click **Create repository**
6. Copy the HTTPS URL GitHub shows (looks like `https://github.com/YOUR_USERNAME/shopping-list.git`)

Then run these commands in PowerShell from `C:\Users\Jay\ShoppingList`:

```powershell
cd C:\Users\Jay\ShoppingList
git init
git add .
git commit -m "Initial commit: shopping list app with CI build"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/shopping-list.git
git push -u origin main
```

When GitHub asks for credentials, use a **Personal Access Token** (not your password):
- Create one at https://github.com/settings/tokens (classic, scope: `repo`)
- Use it as the password when prompted

## Option 2 — GitHub CLI (if you install it)

```powershell
winget install --id GitHub.cli
gh auth login
cd C:\Users\Jay\ShoppingList
gh repo create shopping-list --public --source=. --push
```

That's literally it — `gh` will init, commit, create the repo, and push in one go.

---

## After the push

1. Go to your new repo on GitHub → **Actions** tab
2. You'll see "Build Android APK" running (takes ~3-5 minutes)
3. When it's green, click the run → scroll to **Artifacts** → download `shopping-list-debug.zip`
4. Unzip it to get `app-debug.apk`
5. Transfer `app-debug.apk` to your phone (USB / Google Drive / email / etc.)
6. On the phone: tap the APK, allow **Install unknown apps** for whichever app opens it, done.

The APK will work for 30 days from the build, then expire (artifact retention). To get a fresh one, just `git push` again — Actions re-runs automatically.