# example-delete-git-history

Scratch/demo repository (name: "delete git history"); no application code.
Branch `main`, single commit "Initial commit". Remote: https://github.com/phil0s0f/example-delete-git-history.git (origin).

## Source map
- Tracked: `README.md` (catalog of project OpenCode skills), `LICENSE`, `.gitignore` (stock Java/IntelliJ template).
- Present but untracked: `.idea/` (IntelliJ config), `.serena/` (Serena config), `.opencode/skills/` (8 Spring Boot/Java skills copied from github/awesome-copilot, MIT; provenance in `SOURCES.txt`, license in `LICENSE-awesome-copilot.txt`).
- No `pom.xml`/`build.gradle`, no `src/`, no sources/tests: nothing to compile, run or test.

## Serena invariant
`.serena/project.yml` has `language_servers: []`, so symbolic tools (`find_symbol`, `get_symbols_overview`, `find_referencing_symbols`, ...) fail with "Active language servers: []". File/pattern tools (`search_for_pattern`, `read_file`) work. Before symbol-level work: add a language (java fits the IDE module) to `language_servers` and run `serena download-ls-dependencies`.

Tech stack: `mem:tech_stack`. Commands: `mem:suggested_commands`.