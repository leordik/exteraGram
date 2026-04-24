package com.exteragram.messenger.boost.filter;

/**
 * Stub for ZalgoFilter. Closed-source feature in upstream exteraGram.
 * Pass-through implementation that returns input unchanged.
 */
public class ZalgoFilter {
    public static CharSequence filterMessage(CharSequence s) {
        return s;
    }
}
