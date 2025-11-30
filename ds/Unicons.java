package com.moneyfarm.ds;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Unicons.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/ds/Unicons;", "", "<init>", "()V", "Common", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class Unicons {
    public static final int $stable = 0;
    public static final Unicons INSTANCE = new Unicons();

    private Unicons() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: Unicons.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/ds/Unicons$Common;", "", RRWebVideoEvent.JsonKeys.SIZE, "", "<init>", "(Ljava/lang/String;II)V", "getSize", "()I", "AngleDown", "AngleLeft", "AngleRight", "Check", "InfoCircleSmall", "InfoCircle", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Common {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Common[] $VALUES;
        private final int size;
        public static final Common AngleDown = new Common("AngleDown", 0, 12);
        public static final Common AngleLeft = new Common("AngleLeft", 1, 14);
        public static final Common AngleRight = new Common("AngleRight", 2, 14);
        public static final Common Check = new Common("Check", 3, 14);
        public static final Common InfoCircleSmall = new Common("InfoCircleSmall", 4, 16);
        public static final Common InfoCircle = new Common("InfoCircle", 5, 20);

        private static final /* synthetic */ Common[] $values() {
            return new Common[]{AngleDown, AngleLeft, AngleRight, Check, InfoCircleSmall, InfoCircle};
        }

        public static EnumEntries<Common> getEntries() {
            return $ENTRIES;
        }

        public static Common valueOf(String str) {
            return (Common) Enum.valueOf(Common.class, str);
        }

        public static Common[] values() {
            return (Common[]) $VALUES.clone();
        }

        private Common(String str, int i, int i2) {
            this.size = i2;
        }

        public final int getSize() {
            return this.size;
        }

        static {
            Common[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
