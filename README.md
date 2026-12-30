# Git Practice: Task Tracker

Run the app:

    javac -d out src/*.java
    java -cp out Main

Do the levels in order. Run `git status` often.

## Level 1: First commit
    git config --global user.name "Your Name"
    git config --global user.email "you@example.com"
    git init -b main
    git status
    git add .
    git commit -m "Initial commit"
    git log --oneline
Check: `out/` is not listed, because of `.gitignore`.

## Level 2: Change, compare, commit
Add a third task in `src/Main.java`, then:

    git diff
    git add src/Main.java
    git diff --staged
    git commit -m "Add third task"

## Level 3: Push to GitHub
On GitHub, create an EMPTY repository named `git-practice` (no README, no .gitignore).

    git remote add origin https://github.com/YOUR-USERNAME/git-practice.git
    git push -u origin main

## Level 4: Branch, fix a bug, open a Pull Request
`pendingCount()` in `TaskService.java` also counts completed tasks.

    git switch -c bugfix/pending-count

Replace `return tasks.size();` with:

    return tasks.stream().filter(t -> !t.isDone()).count();

Then:

    git commit -am "Fix pending count"
    git push -u origin bugfix/pending-count

On GitHub: open a Pull Request, read the changes, merge it. Then:

    git switch main
    git pull
    git branch -d bugfix/pending-count

## Level 5: Merge conflict (on purpose)
    git switch -c feature/title
Change `APP_NAME` to "My Task Tracker", then:

    git commit -am "Rename app on feature branch"
    git switch main
Change `APP_NAME` to "Team Task Tracker", then:

    git commit -am "Rename app on main"
    git merge feature/title
Git reports a CONFLICT. Open `Main.java`, keep the line you want, delete the `<<<<<<<`, `=======` and `>>>>>>>` lines, then:

    git add src/Main.java
    git commit -m "Resolve title conflict"
    git push

## Level 6: Undo mistakes
Discard an edit: change any file, then

    git restore README.md

(change README.md for this one). Unstage a file:

    git add README.md
    git restore --staged README.md
    git restore README.md

Undo a commit safely (keeps history):

    echo "bad line" >> README.md
    git commit -am "Bad commit"
    git revert --no-edit HEAD

## Level 7: Stash
Edit `Task.java` without committing.

    git stash
    git stash list
    git stash pop
    git restore src/Task.java

## Level 8: Pull changes made on GitHub
    git push
Edit README.md on the GitHub website and commit there. Then:

    git pull
    git log --oneline --graph --all

## Level 9: Tag a release
    git tag -a v1.0 -m "First release"
    git push origin v1.0
On GitHub, create a Release from tag `v1.0`.

## Challenges (no commands given)
1. Create a GitHub Issue "Add delete task". Build it on a branch and close the issue from the PR with `Closes #<issue number>`.
2. Add a `priority` field to `Task` using at least 3 small commits.
3. Clone your repo into a second folder, change the same line in both, and resolve the conflict when you push.
