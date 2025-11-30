package com.moneyfarm.ds.components.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LinkStyle.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/ds/components/models/LinkStyle;", "", "<init>", "(Ljava/lang/String;I)V", "Normal", "NormalNegative", "Small", "SmallNegative", "OnFeedbackLight", "OnFeedbackLightest", "SmallOnFeedbackLightest", "OnFeedbackRegular", "OnFeedbackStrong", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class LinkStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LinkStyle[] $VALUES;
    public static final LinkStyle Normal = new LinkStyle("Normal", 0);
    public static final LinkStyle NormalNegative = new LinkStyle("NormalNegative", 1);
    public static final LinkStyle Small = new LinkStyle("Small", 2);
    public static final LinkStyle SmallNegative = new LinkStyle("SmallNegative", 3);
    public static final LinkStyle OnFeedbackLight = new LinkStyle("OnFeedbackLight", 4);
    public static final LinkStyle OnFeedbackLightest = new LinkStyle("OnFeedbackLightest", 5);
    public static final LinkStyle SmallOnFeedbackLightest = new LinkStyle("SmallOnFeedbackLightest", 6);
    public static final LinkStyle OnFeedbackRegular = new LinkStyle("OnFeedbackRegular", 7);
    public static final LinkStyle OnFeedbackStrong = new LinkStyle("OnFeedbackStrong", 8);

    private static final /* synthetic */ LinkStyle[] $values() {
        return new LinkStyle[]{Normal, NormalNegative, Small, SmallNegative, OnFeedbackLight, OnFeedbackLightest, SmallOnFeedbackLightest, OnFeedbackRegular, OnFeedbackStrong};
    }

    public static EnumEntries<LinkStyle> getEntries() {
        return $ENTRIES;
    }

    public static LinkStyle valueOf(String str) {
        return (LinkStyle) Enum.valueOf(LinkStyle.class, str);
    }

    public static LinkStyle[] values() {
        return (LinkStyle[]) $VALUES.clone();
    }

    private LinkStyle(String str, int i) {
    }

    static {
        LinkStyle[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
