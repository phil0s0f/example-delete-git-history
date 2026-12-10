# Commands
No build/test/run targets exist; only git and Serena tooling apply.

Git:
- `git status --short`, `git log --oneline`
- History rewrite (repo purpose): orphan-branch + commit approach, or git-filter-repo (not installed by default; check `git filter-repo --version`).

Serena, from project root:
- `serena project health-check` — fails with "No analyzable files found" until sources and a language server exist; expected, not a defect.
- `serena memories check` — validates memory references.
- `serena download-ls-dependencies` — pre-download language servers.
- `serena --version` → 2.1.0.