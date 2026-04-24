/*
 * Stub implementation of the exteraGram "boost" encryption helper.
 *
 * The upstream fork depends on a proprietary EncryptionHelper that was not
 * committed to the public source tree. This stub exposes the minimum surface
 * the rest of the code references — all methods are neutral no-ops so the
 * encryption features stay inactive while the project still compiles.
 */
package com.exteragram.messenger.boost.encryption;

import org.telegram.messenger.MessageObject;
import org.telegram.messenger.Utilities;

import java.util.ArrayList;

public class EncryptionHelper {

    public static final ArrayList<CharSequence> names = new ArrayList<>();

    private EncryptionHelper() {
    }

    public static boolean isEncrypted(String message) {
        return false;
    }

    public static boolean isEncrypted(MessageObject messageObject, Object ignored) {
        return false;
    }

    public static MessageObject decryptMessage(MessageObject messageObject) {
        return messageObject;
    }

    public static MessageObject decryptMessage(MessageObject messageObject, MessageObject.GroupedMessages group) {
        return messageObject;
    }

    public static String encryptMessage(String text, long dialogId, BaseEncryptor encryptor) {
        return text;
    }

    public static void encryptMessage(String text, long dialogId, int encryptorType, Utilities.Callback<String> callback) {
        if (callback != null) {
            callback.run(text);
        }
    }

    public static BaseEncryptor getEncryptorBy(long dialogId) {
        return new BaseEncryptor();
    }

    public static int getEncryptorTypeFor(long dialogId) {
        return 0;
    }

    public static void setEncryptorTypeFor(long dialogId, int encryptorType) {
    }
}
