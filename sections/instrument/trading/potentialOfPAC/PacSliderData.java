package com.moneyfarm.sections.instrument.trading.potentialOfPAC;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: PotentialOfPACState.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0004J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/potentialOfPAC/PacSliderData;", "", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "currentValue", AnalyticsPropertyKeys.STEP, "", "<init>", "(Lkotlin/ranges/ClosedFloatingPointRange;FI)V", "getRange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "getCurrentValue", "()F", "getStep", "()I", "roundValue", "value", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class PacSliderData {
    public static final int $stable = 0;
    private final float currentValue;
    private final ClosedFloatingPointRange<Float> range;
    private final int step;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PacSliderData copy$default(PacSliderData pacSliderData, ClosedFloatingPointRange closedFloatingPointRange, float f, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            closedFloatingPointRange = pacSliderData.range;
        }
        if ((i2 & 2) != 0) {
            f = pacSliderData.currentValue;
        }
        if ((i2 & 4) != 0) {
            i = pacSliderData.step;
        }
        return pacSliderData.copy(closedFloatingPointRange, f, i);
    }

    public final ClosedFloatingPointRange<Float> component1() {
        return this.range;
    }

    /* renamed from: component2, reason: from getter */
    public final float getCurrentValue() {
        return this.currentValue;
    }

    /* renamed from: component3, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    public final PacSliderData copy(ClosedFloatingPointRange<Float> range, float currentValue, int step) {
        Intrinsics.checkNotNullParameter(range, "range");
        return new PacSliderData(range, currentValue, step);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PacSliderData)) {
            return false;
        }
        PacSliderData pacSliderData = (PacSliderData) other;
        return Intrinsics.areEqual(this.range, pacSliderData.range) && Float.compare(this.currentValue, pacSliderData.currentValue) == 0 && this.step == pacSliderData.step;
    }

    public int hashCode() {
        return (((this.range.hashCode() * 31) + Float.hashCode(this.currentValue)) * 31) + Integer.hashCode(this.step);
    }

    public String toString() {
        return "PacSliderData(range=" + this.range + ", currentValue=" + this.currentValue + ", step=" + this.step + ")";
    }

    public PacSliderData(ClosedFloatingPointRange<Float> range, float f, int i) {
        Intrinsics.checkNotNullParameter(range, "range");
        this.range = range;
        this.currentValue = f;
        this.step = i;
    }

    public final float getCurrentValue() {
        return this.currentValue;
    }

    public final ClosedFloatingPointRange<Float> getRange() {
        return this.range;
    }

    public final int getStep() {
        return this.step;
    }

    public final int roundValue(float value) {
        return (MathKt.roundToInt((value - 100) / this.step) * this.step) + 100;
    }
}
