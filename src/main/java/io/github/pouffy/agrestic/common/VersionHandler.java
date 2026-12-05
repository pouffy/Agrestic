/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common;

import io.github.pouffy.agrestic.Agrestic;
import net.neoforged.fml.ModList;
import net.neoforged.fml.VersionChecker;
import net.neoforged.fml.i18n.MavenVersionTranslator;
import net.neoforged.neoforgespi.language.IModInfo;
import org.apache.maven.artifact.versioning.ComparableVersion;

import javax.annotation.Nullable;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Objects;

import static net.neoforged.fml.VersionChecker.Status.FAILED;
import static net.neoforged.fml.VersionChecker.Status.PENDING;

public class VersionHandler {

    @Nullable
    private static IModInfo getAgresticInfo() {
        return ModList.get().getMods().stream().filter((i) -> Objects.equals(i.getModId(), Agrestic.MODID)).findFirst().orElse(null);
    }

    public static String getCurrentVersion() {
        if (getAgresticInfo() != null)
            return MavenVersionTranslator.artifactVersionToString(getAgresticInfo().getVersion());
        return "1";
    }

    public static VersionChecker.CheckResult getVersionCheck() {
        if (getAgresticInfo() != null)
            return VersionChecker.getResult(getAgresticInfo());
        return new VersionChecker.CheckResult(PENDING, null, null, null);
    }

    public static VersionChecker.Status getStatus() {
        return getVersionCheck().status();
    }

    public static ComparableVersion getTarget() {
        return getVersionCheck().target();
    }

    public static String getChanges() {
        return getVersionCheck().changes().get(getTarget());
    }

    public static boolean suspiciousStatus() {
        if (getStatus() == FAILED && !netIsAvailable()) return false;
        return switch (getStatus()) {
            case FAILED, PENDING, AHEAD -> true;
            default -> false;
        };
    }

    private static boolean netIsAvailable() {
        try {
            final URL url = new URL("https://github.com/pouffy/Agrestic");
            final URLConnection conn = url.openConnection();
            conn.connect();
            conn.getInputStream().close();
            return true;
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            return false;
        }
    }
}
