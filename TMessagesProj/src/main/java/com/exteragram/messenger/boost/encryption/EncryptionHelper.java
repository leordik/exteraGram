package com.exteragram.messenger.boost.encryption;

import org.telegram.messenger.MessageObject;

/**
 * Stub for EncryptionHelper. Closed-source feature in upstream exteraGram.
 * Methods here are unreachable at runtime because BoostController.isUserBooster() always returns false.
 */
public class EncryptionHelper {

    public static String[] names = new String[0];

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

    public static BaseEncryptor getEncryptorBy(long dialogId) {
        return new BaseEncryptor();
    }

    public static int getEncryptorTypeFor(long dialogId) {
        return 0;
    }

    public static void setEncryptorTypeFor(long dialogId, int type) {
    }

    public interface EncryptCallback {
        void onResult(CharSequence text);
    }

    public static void encryptMessage(String text, long dialogId, int type, EncryptCallback callback) {
        if (callback != null) callback.onResult(text);
    }

    public static CharSequence encryptMessage(String text, long dialogId, BaseEncryptor encryptor) {
        return text;
    }
}
