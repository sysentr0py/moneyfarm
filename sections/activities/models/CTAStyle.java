package com.moneyfarm.sections.activities.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CTAStyle.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/activities/models/CTAStyle;", "", "<init>", "(Ljava/lang/String;I)V", HttpHeaders.LINK, "Button", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CTAStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CTAStyle[] $VALUES;
    public static final CTAStyle Link = new CTAStyle(HttpHeaders.LINK, 0);
    public static final CTAStyle Button = new CTAStyle("Button", 1);

    private static final /* synthetic */ CTAStyle[] $values() {
        return new CTAStyle[]{Link, Button};
    }

    public static EnumEntries<CTAStyle> getEntries() {
        return $ENTRIES;
    }

    public static CTAStyle valueOf(String str) {
        return (CTAStyle) Enum.valueOf(CTAStyle.class, str);
    }

    public static CTAStyle[] values() {
        return (CTAStyle[]) $VALUES.clone();
    }

    static {
        CTAStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CTAStyle(String str, int i) {
    }
}
