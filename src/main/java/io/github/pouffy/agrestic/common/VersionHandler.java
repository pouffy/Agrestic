/*
 * Copyright (c) 2026. PouffyDev. All Rights Reserved
 */

package io.github.pouffy.agrestic.common;

import io.github.pouffy.agrestic.Agrestic;
import net.neoforged.fml.ModList;
import net.neoforged.fml.VersionChecker;
import net.neoforged.fml.i18n.MavenVersionTranslator;
import net.neoforged.fml.loading.moddiscovery.ModFileInfo;
import net.neoforged.neoforgespi.language.IModFileInfo;
import net.neoforged.neoforgespi.language.IModInfo;
import org.apache.maven.artifact.versioning.ComparableVersion;

import javax.annotation.Nullable;
import java.util.Objects;

import static net.neoforged.fml.VersionChecker.Status.PENDING;

public class VersionHandler {

    private static final String OFFICIAL_FINGERPRINT = "42:12:7B:49:E3:D1:1E:E7:34:63:AC:41:CD:D7:10:C9:D9:33:97:26:88:C2:C8:79:57:EE:59:50:70:72:91:39";

    @Nullable
    private static IModInfo getAgresticInfo() {
        return ModList.get().getMods().stream().filter((i) -> Objects.equals(i.getModId(), Agrestic.MODID)).findFirst().orElse(null);
    }

    public static boolean isOfficialBuild() {
        try {
            if (getAgresticInfo() == null) {
                Agrestic.LOGGER.error("Agrestic mod info is null. This should not happen!");
                return false;
            }
            IModFileInfo fileInfo = getAgresticInfo().getOwningFile();
            if (((ModFileInfo) fileInfo).getCodeSigningFingerprint().isPresent()) {
                return !((ModFileInfo) fileInfo).getCodeSigningFingerprint().get().equals(OFFICIAL_FINGERPRINT);
            }

            return false;
        } catch (Exception e) {
            return false;
        }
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
}
