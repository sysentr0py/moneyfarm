package com.moneyfarm.ds.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: Countdown.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ds/composables/CountdownElementData;", "", "header", "", MediaCallbackResultReceiver.KEY_COUNT, "", "range", "Lkotlin/ranges/IntRange;", "<init>", "(Ljava/lang/String;ILkotlin/ranges/IntRange;)V", "getHeader", "()Ljava/lang/String;", "getCount", "()I", "getRange", "()Lkotlin/ranges/IntRange;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class CountdownElementData {
    public static final int $stable = 0;
    private final int count;
    private final String header;
    private final IntRange range;

    public static /* synthetic */ CountdownElementData copy$default(CountdownElementData countdownElementData, String str, int i, IntRange intRange, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = countdownElementData.header;
        }
        if ((i2 & 2) != 0) {
            i = countdownElementData.count;
        }
        if ((i2 & 4) != 0) {
            intRange = countdownElementData.range;
        }
        return countdownElementData.copy(str, i, intRange);
    }

    /* renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: component3, reason: from getter */
    public final IntRange getRange() {
        return this.range;
    }

    public final CountdownElementData copy(String header, int count, IntRange range) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(range, "range");
        return new CountdownElementData(header, count, range);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountdownElementData)) {
            return false;
        }
        CountdownElementData countdownElementData = (CountdownElementData) other;
        return Intrinsics.areEqual(this.header, countdownElementData.header) && this.count == countdownElementData.count && Intrinsics.areEqual(this.range, countdownElementData.range);
    }

    public int hashCode() {
        return (((this.header.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + this.range.hashCode();
    }

    public String toString() {
        return "CountdownElementData(header=" + this.header + ", count=" + this.count + ", range=" + this.range + ")";
    }

    public CountdownElementData(String header, int i, IntRange range) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(range, "range");
        this.header = header;
        this.count = i;
        this.range = range;
    }

    public /* synthetic */ CountdownElementData(String str, int i, IntRange intRange, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? CountdownDefaults.INSTANCE.getRange() : intRange);
    }

    public final int getCount() {
        return this.count;
    }

    public final String getHeader() {
        return this.header;
    }

    public final IntRange getRange() {
        return this.range;
    }
}
