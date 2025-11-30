package com.moneyfarm.data.p002enum;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TalkToUsMode.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/enum/TalkToUsMode;", "", "<init>", "(Ljava/lang/String;I)V", "EMAIL", "PHONE", "CHAT", "BOOK_CALL", "BOOK_GROUP_SESSION", "FAQs", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TalkToUsMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TalkToUsMode[] $VALUES;
    public static final TalkToUsMode EMAIL = new TalkToUsMode("EMAIL", 0);
    public static final TalkToUsMode PHONE = new TalkToUsMode("PHONE", 1);
    public static final TalkToUsMode CHAT = new TalkToUsMode("CHAT", 2);
    public static final TalkToUsMode BOOK_CALL = new TalkToUsMode("BOOK_CALL", 3);
    public static final TalkToUsMode BOOK_GROUP_SESSION = new TalkToUsMode("BOOK_GROUP_SESSION", 4);
    public static final TalkToUsMode FAQs = new TalkToUsMode("FAQs", 5);

    private static final /* synthetic */ TalkToUsMode[] $values() {
        return new TalkToUsMode[]{EMAIL, PHONE, CHAT, BOOK_CALL, BOOK_GROUP_SESSION, FAQs};
    }

    public static EnumEntries<TalkToUsMode> getEntries() {
        return $ENTRIES;
    }

    public static TalkToUsMode valueOf(String str) {
        return (TalkToUsMode) Enum.valueOf(TalkToUsMode.class, str);
    }

    public static TalkToUsMode[] values() {
        return (TalkToUsMode[]) $VALUES.clone();
    }

    private TalkToUsMode(String str, int i) {
    }

    static {
        TalkToUsMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
