/*
 * Stub implementation of the exteraGram "boost" feature gate.
 *
 * The upstream fork references a proprietary `BoostController` that was not
 * committed to the public source tree. This stub returns {@code false} from
 * {@link #isUserBooster()}, which keeps all boost-gated features disabled
 * while allowing the project to compile.
 */
package com.exteragram.messenger.boost;

public class BoostController {

    private BoostController() {
    }

    public static boolean isUserBooster() {
        return false;
    }
}
