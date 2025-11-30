package com.moneyfarm.ds.composables.models;

import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: HorizontalBarData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ds/composables/models/HorizontalBarData;", "", "value", "", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "<init>", "(FJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getValue", "()F", "getColor-0d7_KjU", "()J", "J", "component1", "component2", "component2-0d7_KjU", "copy", "copy-4WTKRHQ", "(FJ)Lcom/moneyfarm/ds/composables/models/HorizontalBarData;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class HorizontalBarData {
    public static final int $stable = 0;
    private final long color;
    private final float value;

    public /* synthetic */ HorizontalBarData(float f, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, j);
    }

    /* renamed from: copy-4WTKRHQ$default, reason: not valid java name */
    public static /* synthetic */ HorizontalBarData m12307copy4WTKRHQ$default(HorizontalBarData horizontalBarData, float f, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            f = horizontalBarData.value;
        }
        if ((i & 2) != 0) {
            j = horizontalBarData.color;
        }
        return horizontalBarData.m12309copy4WTKRHQ(f, j);
    }

    /* renamed from: component1, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* renamed from: copy-4WTKRHQ, reason: not valid java name */
    public final HorizontalBarData m12309copy4WTKRHQ(float value, long color) {
        return new HorizontalBarData(value, color, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HorizontalBarData)) {
            return false;
        }
        HorizontalBarData horizontalBarData = (HorizontalBarData) other;
        return Float.compare(this.value, horizontalBarData.value) == 0 && Color.m6105equalsimpl0(this.color, horizontalBarData.color);
    }

    public int hashCode() {
        return (Float.hashCode(this.value) * 31) + Color.m6111hashCodeimpl(this.color);
    }

    public String toString() {
        return "HorizontalBarData(value=" + this.value + ", color=" + Color.m6112toStringimpl(this.color) + ")";
    }

    private HorizontalBarData(float f, long j) {
        this.value = f;
        this.color = j;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m12310getColor0d7_KjU() {
        return this.color;
    }

    public final float getValue() {
        return this.value;
    }
}
