# YOLO Responsibly

Companion repo for the blog series on running a fully local coding agent
(Gemma 4 via Docker Model Runner) inside a Docker Sandbox microVM:

- Part 1: https://aboullaite.me/gemma-docker-sandboxes-part1/
- Part 2: https://aboullaite.me/gemma-docker-sandboxes-part2/

## What's in here

- `src/` — a tiny Java stats library used as the guinea pig. The git history
  tells the story: a planted bug (`median` never sorts), the fix authored by
  Gemma 4 running sandboxed and unsupervised, then a multi-file percentiles
  refactor, also authored by Gemma.
- `coder-gemma.yaml` — the whole trick: a cagent agent definition pointing an
  OpenAI-compatible provider at the host's Docker Model Runner.
- `opencode.json` — same wiring for opencode, used in the harness comparison.

## Branches

- `main` — the cagent + Gemma journey
- `comparison/opencode-gemma` — same bug fixed by opencode driving the same local Gemma
- `comparison/claude-code` — same bug fixed by Claude Code (frontier baseline)

## Quick start

```bash
# model
docker desktop enable model-runner
docker model pull ai/gemma4

# sandbox runtime
brew trust docker/tap
brew install docker/tap/sbx
sbx login
sbx policy init balanced

# run the agent in a sandbox
sbx run --detached --name demo docker-agent .
sbx exec demo -- sh -c 'OPENAI_API_KEY=dummy docker-agent run ./coder-gemma.yaml \
  --exec --yolo "Run java src/StatsTest.java, find the bug in src/Stats.java, fix it."'
```

Tests run with plain `java src/StatsTest.java` (and `java src/PercentilesTest.java`),
no build tool needed.
