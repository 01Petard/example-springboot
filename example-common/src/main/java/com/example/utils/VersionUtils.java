package com.example.utils;

import java.util.Optional;

/**
 * 版本比较效验和比较
 *
 * @author zhaoweikang0818@airdoc.com
 * @since  2023/08/24
 */
public class VersionUtils {

    private int major = 0;

    private int minor = 0;

    private int patch = 0;

    public static VersionUtils parse(String version) {
        return new VersionUtils(version);
    }

    private VersionUtils(String version) {
        Optional.ofNullable(version).map(s -> s.split("\\.")).ifPresent(parts -> {
            this.major = Optional.of(parts).filter(f -> (f.length > 0)).map(p -> p[0]).map(Integer::parseInt).orElse(0);
            this.minor = Optional.of(parts).filter(f -> (f.length > 1)).map(p -> p[1]).map(Integer::parseInt).orElse(0);
            this.patch = Optional.of(parts).filter(f -> (f.length > 2)).map(p -> p[2]).map(Integer::parseInt).orElse(0);
        });
    }

    public int compare(VersionUtils version) {
        if (this.major < version.major) {
            return -1;
        } else if (this.major > version.major) {
            return 1;
        }
        if (this.minor < version.minor) {
            return -1;
        } else if (this.minor > version.minor) {
            return 1;
        }
        if (this.patch < version.patch) {
            return -1;
        } else if (this.patch > version.patch) {
            return 1;
        }
        return 0;
    }

    public int numericVersion() {
        return this.major * 10000000 + this.minor * 1000000 + this.patch;
    }
}
