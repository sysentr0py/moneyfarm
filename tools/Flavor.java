package com.moneyfarm.tools;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DevelopmentTools.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/tools/Flavor;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey$tools_playStoreRelease", "()Ljava/lang/String;", "PlayStore", "QaDev", "QaStaging", "Staging", "tools_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class Flavor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Flavor[] $VALUES;
    public static final Flavor PlayStore = new Flavor("PlayStore", 0, "playStore");
    public static final Flavor QaDev = new Flavor("QaDev", 1, "qaDev");
    public static final Flavor QaStaging = new Flavor("QaStaging", 2, "qaStaging");
    public static final Flavor Staging = new Flavor("Staging", 3, "staging");
    private final String key;

    private static final /* synthetic */ Flavor[] $values() {
        return new Flavor[]{PlayStore, QaDev, QaStaging, Staging};
    }

    public static EnumEntries<Flavor> getEntries() {
        return $ENTRIES;
    }

    public static Flavor valueOf(String str) {
        return (Flavor) Enum.valueOf(Flavor.class, str);
    }

    public static Flavor[] values() {
        return (Flavor[]) $VALUES.clone();
    }

    private Flavor(String str, int i, String str2) {
        this.key = str2;
    }

    /* renamed from: getKey$tools_playStoreRelease, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    static {
        Flavor[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
