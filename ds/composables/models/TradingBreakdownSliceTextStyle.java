package com.moneyfarm.ds.composables.models;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TradingBreakdownSliceTextStyle.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle;", "", "bold", "", TypedValues.Custom.S_COLOR, "Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle$Color;", "<init>", "(ZLcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle$Color;)V", "getBold", "()Z", "getColor", "()Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle$Color;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Color", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TradingBreakdownSliceTextStyle {
    public static final int $stable = 0;
    private final boolean bold;
    private final Color color;

    /* JADX WARN: Multi-variable type inference failed */
    public TradingBreakdownSliceTextStyle() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TradingBreakdownSliceTextStyle copy$default(TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle, boolean z, Color color, int i, Object obj) {
        if ((i & 1) != 0) {
            z = tradingBreakdownSliceTextStyle.bold;
        }
        if ((i & 2) != 0) {
            color = tradingBreakdownSliceTextStyle.color;
        }
        return tradingBreakdownSliceTextStyle.copy(z, color);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getBold() {
        return this.bold;
    }

    /* renamed from: component2, reason: from getter */
    public final Color getColor() {
        return this.color;
    }

    public final TradingBreakdownSliceTextStyle copy(boolean bold, Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        return new TradingBreakdownSliceTextStyle(bold, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TradingBreakdownSliceTextStyle)) {
            return false;
        }
        TradingBreakdownSliceTextStyle tradingBreakdownSliceTextStyle = (TradingBreakdownSliceTextStyle) other;
        return this.bold == tradingBreakdownSliceTextStyle.bold && this.color == tradingBreakdownSliceTextStyle.color;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.bold) * 31) + this.color.hashCode();
    }

    public String toString() {
        return "TradingBreakdownSliceTextStyle(bold=" + this.bold + ", color=" + this.color + ")";
    }

    public TradingBreakdownSliceTextStyle(boolean z, Color color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.bold = z;
        this.color = color;
    }

    public /* synthetic */ TradingBreakdownSliceTextStyle(boolean z, Color color, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? Color.Regular : color);
    }

    public final boolean getBold() {
        return this.bold;
    }

    public final Color getColor() {
        return this.color;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TradingBreakdownSliceTextStyle.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/ds/composables/models/TradingBreakdownSliceTextStyle$Color;", "", "<init>", "(Ljava/lang/String;I)V", "Regular", "Positive", "Negative", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Color {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Color[] $VALUES;
        public static final Color Regular = new Color("Regular", 0);
        public static final Color Positive = new Color("Positive", 1);
        public static final Color Negative = new Color("Negative", 2);

        private static final /* synthetic */ Color[] $values() {
            return new Color[]{Regular, Positive, Negative};
        }

        public static EnumEntries<Color> getEntries() {
            return $ENTRIES;
        }

        public static Color valueOf(String str) {
            return (Color) Enum.valueOf(Color.class, str);
        }

        public static Color[] values() {
            return (Color[]) $VALUES.clone();
        }

        private Color(String str, int i) {
        }

        static {
            Color[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
