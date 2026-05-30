You are helping the user create a new git branch following the naming convention `feature/SC-*`.

## Step 1: Ask for branch details
Use the AskUserQuestion tool to ask two things:
1. "What is the SC ticket number?" (e.g. 1234)
2. "Give a short description for the branch" (e.g. add-user-auth) — will be lowercased and spaces replaced with hyphens

Wait for their answers before proceeding.

## Step 2: Build the branch name
Construct the branch name as:
```
feature/SC-<ticket-number>-<short-description>
```
- Lowercase the description
- Replace spaces with hyphens
- Remove any special characters except hyphens

Example: ticket `1234`, description `Add login endpoint` → `feature/SC-1234-add-login-endpoint`

## Step 3: Check current branch
```
git branch --show-current
```
Show the user the current branch so they are aware they are branching from it.

## Step 4: Create and switch to the branch
```
git checkout -b feature/SC-<ticket>-<description>
```

## Step 5: Report back
Confirm the branch was created and the user is now on it:
```
git branch --show-current
```
Tell the user the full branch name and that they are ready to start working.