You are helping the user commit their changes and open a GitHub pull request.

Follow these steps carefully:

## Step 1: Ask for commit message
Use the AskUserQuestion tool to ask: "What should the commit message be?"

Wait for their answer before proceeding.

## Step 2: Check current state
Run these in parallel:
- `git status` — see what's changed
- `git log --oneline -5` — see recent commits for style reference
- `git diff --stat` — summarise what will be committed

## Step 3: Stage and commit
Stage all changes (tracked + untracked, excluding what's in .gitignore):
```
git add -A
```
Commit using exactly the message the user provided, no extra trailers:
```
git commit -m "<user message>"
```

## Step 4: Check GitHub CLI
Check if `gh` is installed and authenticated:
```
gh auth status 2>&1
```

- If `gh` is not found: tell the user to run `! sudo apt install gh -y` in the prompt, then wait.
- If `gh` is found but not authenticated: tell the user to run `! gh auth login` in the prompt, then wait.
- If `gh` is authenticated: proceed to the next step.

## Step 5: Push the branch
Push the current branch to origin (set upstream if this is a new branch):
```
git push -u origin HEAD
```

## Step 6: Create the PR
Use `gh pr create` to open a pull request. Use the commit message the user gave as the PR title. Write a short summary body describing what changed based on the diff. Use a HEREDOC for the body:
```
gh pr create --title "<user message>" --body "$(cat <<'EOF'
## Summary
- <bullet points derived from the diff>

## Test plan
- [ ] Build passes
- [ ] Relevant endpoints/features tested manually
EOF
)"
```

## Step 7: Report back
Show the user the PR URL and confirm the commit SHA.