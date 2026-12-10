# Task completion
No linter/formatter/test runner exists (no build system), so no automated gate.
- Docs/config-only changes: verify `git status --short` lists only intended paths.
- Once Java sources appear: add a build tool first, then record its verify commands here.