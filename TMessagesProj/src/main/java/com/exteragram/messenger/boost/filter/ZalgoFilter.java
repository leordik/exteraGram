/*
 * Stub implementation of the exteraGram "boost" anti-zalgo filter.
 * The upstream fork references a proprietary ZalgoFilter class; this stub
 * returns the input unchanged so the rest of the code compiles with the
 * feature effectively disabled.
 */
package com.exteragram.messenger.boost.filter;

public class ZalgoFilter {

    private ZalgoFilter() {
    }

    public static CharSequence filterMessage(CharSequence input) {
        return input;
    }
}
