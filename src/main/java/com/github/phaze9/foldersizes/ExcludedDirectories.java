package com.github.phaze9.foldersizes;

import java.nio.file.Path;

/** Directories that are never counted by FolderSizes. */
final class ExcludedDirectories {
    static final String SPOTLIGHT_NAME = ".Spotlight-V100";

    private ExcludedDirectories() {
    }

    static boolean isExcluded(Path path) {
        if (path == null) {
            return false;
        }
        for (Path segment : path) {
            if (SPOTLIGHT_NAME.equals(segment.toString())) {
                return true;
            }
        }
        return false;
    }

    static boolean isExcludedDirectory(Path directory) {
        Path name = directory.getFileName();
        return name != null && SPOTLIGHT_NAME.equals(name.toString());
    }
}
