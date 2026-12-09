package com.urica.configserver;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Ensures config-repo is a local Git repository so Spring Cloud Config can pull YAML from Git.
 * Nested .git folders are not preserved when the parent repo is cloned, so this initializes one at startup.
 */
public final class LocalConfigRepoInitializer {

    private LocalConfigRepoInitializer() {
    }

    public static String prepareGitUri() {
        try {
            Path repo = resolveConfigRepo();
            Path gitDir = repo.resolve(".git");
            if (!Files.exists(gitDir)) {
                runGit(repo, "init", "-b", "main");
                runGit(repo, "config", "user.email", "urica@localhost");
                runGit(repo, "config", "user.name", "Urica Config");
                runGit(repo, "add", ".");
                runGit(repo, "commit", "-m", "Initial Urica config");
            }

            String uri = repo.toAbsolutePath().toUri().toString();
            if (uri.endsWith("/")) {
                uri = uri.substring(0, uri.length() - 1);
            }
            return uri;
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to initialize local config-repo Git repository", ex);
        }
    }

    private static Path resolveConfigRepo() {
        Path cwd = Path.of("").toAbsolutePath().normalize();
        Path candidate = cwd.resolve("config-repo");
        if (Files.isDirectory(candidate)) {
            return candidate;
        }
        if (cwd.getParent() != null) {
            candidate = cwd.getParent().resolve("config-repo");
            if (Files.isDirectory(candidate)) {
                return candidate;
            }
        }
        throw new IllegalStateException("config-repo directory not found near " + cwd);
    }

    private static void runGit(Path workingDir, String... args) throws Exception {
        String[] command = new String[args.length + 1];
        command[0] = "git";
        System.arraycopy(args, 0, command, 1, args.length);
        ProcessBuilder pb = new ProcessBuilder(command);
        pb.directory(workingDir.toFile());
        pb.redirectErrorStream(true);
        Process process = pb.start();
        String output = new String(process.getInputStream().readAllBytes());
        int code = process.waitFor();
        if (code != 0) {
            throw new IllegalStateException("git " + String.join(" ", args) + " failed: " + output);
        }
    }

}
