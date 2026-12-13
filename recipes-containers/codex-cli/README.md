# Codex CLI

Run Codex in Podman with `codex-cli`.

## Interactive use

Run as root or a member of the `podman` group. Use the same user for login
and later sessions:

```sh
cd /path/to/project
codex-cli login --device-auth
codex-cli
```

The image is built by Yocto and loaded automatically on first use.
Open the login URL on your computer. Enable device login in your account
or workspace settings. The current directory is mounted at `/workspace`.
Login state is saved in the `codex-cli-<uid>` volume.

## Jobs

Set `OPENAI_API_KEY` through your job's secret settings. Save the login for
the job's controller user, then run:

```sh
printenv OPENAI_API_KEY | codex-cli login --with-api-key
cd /path/to/project
codex-cli exec 'Summarize this repository'
```

## Checks

```sh
codex-cli --version
codex-cli login status
```
