/*
 * Copyright (c) 2026 Abdelrahman A. Saeed. All rights reserved.
 * Repository: https://github.com/Abdelrahman1144/channel-editor
 * Ownership marker: ABDO-OWN-channel-editor-2026
 * No use, copying or redistribution without the owner's personal permission.
 * See the LICENSE file. Copies without the owner's permission mark are unauthorized.
 */
package com.abdo.sunedit;

import android.graphics.Paint;
import android.widget.TextView;

/** Owner signature supplied by Abdelrahman. Keep the styled strings unchanged. */
public class Brand {
    public static final String NAME = "عـــبـــدالـــرحـــمـــن  𝐀𝐁𝐃𝐄𝐋𝐑𝐀𝐇𝐌𝐀𝐍";
    public static final String CONTACT = "01029045206 ♥️";
    /** Ownership marker for this repository. Do not remove. */
    public static final String OWNERSHIP = "ABDO-OWN-channel-editor-2026";

    static final String NAME_PLAIN_LATIN = "عـــبـــدالـــرحـــمـــن  ABDELRAHMAN";
    static final String NAME_PLAIN = "عبدالرحمن عبدالونيس";
    static final String CONTACT_CHECK = "01029045206 ♥";
    static final String CONTACT_PLAIN = "01029045206";

    public static String name(Paint paint) {
        if (paint != null && paint.hasGlyph(NAME)) return NAME;
        if (paint != null && paint.hasGlyph(NAME_PLAIN_LATIN)) return NAME_PLAIN_LATIN;
        return NAME_PLAIN;
    }

    public static String contact(Paint paint) {
        if (paint != null && paint.hasGlyph(CONTACT_CHECK)) return CONTACT;
        return CONTACT_PLAIN;
    }

    public static void name(TextView view) {
        view.setText(name(view.getPaint()));
    }

    public static void contact(TextView view) {
        view.setText(contact(view.getPaint()));
    }
}
