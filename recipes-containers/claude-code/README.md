# Claude Code

Run Claude Code in Podman with `claude-code`.

## Interactive use

Run as root or a member of the `podman` group. Use the same user for login
and later sessions:

```sh
cd /path/to/project
claude-code auth login
claude-code
```

The image is built by Yocto and loaded automatically on first use.
Open the login URL on your computer. The current directory is mounted at
`/workspace`. Login state is saved in the `claude-code-<uid>` volume.

## Jobs

Set `ANTHROPIC_API_KEY` through your job's secret settings, then run:

```sh
cd /path/to/project
claude-code -p 'Summarize this repository'
```

## Checks

```sh
claude-code --version
claude-code auth status
```
