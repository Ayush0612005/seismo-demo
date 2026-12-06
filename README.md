# Seismo demo: a small Spring Boot API with dependency upgrades merged behind "Seismo verdict"

A library API on Spring Boot 3.5 (MockMvc tests, a test without security filters, and a real-server test) that runs
[Seismo](https://github.com/Ayush0612005/seismo-action) on every pull request.

- `.github/workflows/seismo.yml` and `seismo-comment.yml`: the two Seismo workflows, with `min-coverage: 50`.
- `.github/dependabot.yml`: daily Maven updates.
- `.github/workflows/dependabot-automerge.yml`: turns on GitHub auto-merge for Dependabot's minor and patch upgrades.
- Branch protection on `main` requires the "Seismo verdict" check.

So a Dependabot upgrade that changes none of the HTTP responses the tests receive is merged by GitHub; one that
changes a response, fails a test or leaves too few endpoints called waits for a person, with one comment saying what
changed. Seismo never merges anything itself.
