package com.exteragram.messenger.boost.encryption;

import org.telegram.messenger.MessageObject;

public class EncryptionHelper {

    public static String[] names = new String[]{};

    public static BaseEncryptor getEncryptorBy(long dialogId) {
        return new BaseEncryptor();
    }

    public static int getEncryptorTypeFor(long dialogId) {
        return 0;
    }

    public static void setEncryptorTypeFor(long dialogId, int type) {
    }

    public static boolean isEncrypted(String message) {
        return false;
    }

    public static boolean isEncrypted(MessageObject messageObject, Object group) {
        return false;
    }

    public interface EncryptCallback {
        void onEncrypted(String message);
    }

    public static String encryptMessage(String text, long dialogId, int encryptorType, EncryptCallback callback) {
        if (callback != null) {
            callback.onEncrypted(text);
        }
        return text;
    }

    public static String encryptMessage(String text, long dialogId, BaseEncryptor encryptor) {
        return text;
    }

    public static MessageObject decryptMessage(MessageObject messageObject) {
        return messageObject;
    }

    public static MessageObject decryptMessage(MessageObject messageObject, Object group) {
        return messageObject;
    }
}
