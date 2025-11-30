package com.moneyfarm.sections.portfolio.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.models.TimeFrame;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeFramesData.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JW\u0010!\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/moneyfarm/sections/portfolio/common/TimeFramesData;", "", "timeFrames", "", "Lcom/moneyfarm/ui/models/TimeFrame;", "selectedTimeFrame", "selectedTimeFrameDates", "", "minDateMillis", "", "maxDateMillis", "onTimeFrameSelected", "Lkotlin/Function1;", "", "<init>", "(Ljava/util/List;Lcom/moneyfarm/ui/models/TimeFrame;Ljava/lang/String;JJLkotlin/jvm/functions/Function1;)V", "getTimeFrames", "()Ljava/util/List;", "getSelectedTimeFrame", "()Lcom/moneyfarm/ui/models/TimeFrame;", "getSelectedTimeFrameDates", "()Ljava/lang/String;", "getMinDateMillis", "()J", "getMaxDateMillis", "getOnTimeFrameSelected", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class TimeFramesData {
    public static final int $stable = 8;
    private final long maxDateMillis;
    private final long minDateMillis;
    private final Function1<TimeFrame, Unit> onTimeFrameSelected;
    private final TimeFrame selectedTimeFrame;
    private final String selectedTimeFrameDates;
    private final List<TimeFrame> timeFrames;

    public TimeFramesData() {
        this(null, null, null, 0L, 0L, null, 63, null);
    }

    public static /* synthetic */ TimeFramesData copy$default(TimeFramesData timeFramesData, List list, TimeFrame timeFrame, String str, long j, long j2, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            list = timeFramesData.timeFrames;
        }
        if ((i & 2) != 0) {
            timeFrame = timeFramesData.selectedTimeFrame;
        }
        if ((i & 4) != 0) {
            str = timeFramesData.selectedTimeFrameDates;
        }
        if ((i & 8) != 0) {
            j = timeFramesData.minDateMillis;
        }
        if ((i & 16) != 0) {
            j2 = timeFramesData.maxDateMillis;
        }
        if ((i & 32) != 0) {
            function1 = timeFramesData.onTimeFrameSelected;
        }
        Function1 function12 = function1;
        long j3 = j2;
        String str2 = str;
        return timeFramesData.copy(list, timeFrame, str2, j, j3, function12);
    }

    public final List<TimeFrame> component1() {
        return this.timeFrames;
    }

    /* renamed from: component2, reason: from getter */
    public final TimeFrame getSelectedTimeFrame() {
        return this.selectedTimeFrame;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSelectedTimeFrameDates() {
        return this.selectedTimeFrameDates;
    }

    /* renamed from: component4, reason: from getter */
    public final long getMinDateMillis() {
        return this.minDateMillis;
    }

    /* renamed from: component5, reason: from getter */
    public final long getMaxDateMillis() {
        return this.maxDateMillis;
    }

    public final Function1<TimeFrame, Unit> component6() {
        return this.onTimeFrameSelected;
    }

    public final TimeFramesData copy(List<? extends TimeFrame> timeFrames, TimeFrame selectedTimeFrame, String selectedTimeFrameDates, long minDateMillis, long maxDateMillis, Function1<? super TimeFrame, Unit> onTimeFrameSelected) {
        Intrinsics.checkNotNullParameter(timeFrames, "timeFrames");
        Intrinsics.checkNotNullParameter(selectedTimeFrame, "selectedTimeFrame");
        Intrinsics.checkNotNullParameter(selectedTimeFrameDates, "selectedTimeFrameDates");
        Intrinsics.checkNotNullParameter(onTimeFrameSelected, "onTimeFrameSelected");
        return new TimeFramesData(timeFrames, selectedTimeFrame, selectedTimeFrameDates, minDateMillis, maxDateMillis, onTimeFrameSelected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeFramesData)) {
            return false;
        }
        TimeFramesData timeFramesData = (TimeFramesData) other;
        return Intrinsics.areEqual(this.timeFrames, timeFramesData.timeFrames) && Intrinsics.areEqual(this.selectedTimeFrame, timeFramesData.selectedTimeFrame) && Intrinsics.areEqual(this.selectedTimeFrameDates, timeFramesData.selectedTimeFrameDates) && this.minDateMillis == timeFramesData.minDateMillis && this.maxDateMillis == timeFramesData.maxDateMillis && Intrinsics.areEqual(this.onTimeFrameSelected, timeFramesData.onTimeFrameSelected);
    }

    public int hashCode() {
        return (((((((((this.timeFrames.hashCode() * 31) + this.selectedTimeFrame.hashCode()) * 31) + this.selectedTimeFrameDates.hashCode()) * 31) + Long.hashCode(this.minDateMillis)) * 31) + Long.hashCode(this.maxDateMillis)) * 31) + this.onTimeFrameSelected.hashCode();
    }

    public String toString() {
        return "TimeFramesData(timeFrames=" + this.timeFrames + ", selectedTimeFrame=" + this.selectedTimeFrame + ", selectedTimeFrameDates=" + this.selectedTimeFrameDates + ", minDateMillis=" + this.minDateMillis + ", maxDateMillis=" + this.maxDateMillis + ", onTimeFrameSelected=" + this.onTimeFrameSelected + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TimeFramesData(List<? extends TimeFrame> timeFrames, TimeFrame selectedTimeFrame, String selectedTimeFrameDates, long j, long j2, Function1<? super TimeFrame, Unit> onTimeFrameSelected) {
        Intrinsics.checkNotNullParameter(timeFrames, "timeFrames");
        Intrinsics.checkNotNullParameter(selectedTimeFrame, "selectedTimeFrame");
        Intrinsics.checkNotNullParameter(selectedTimeFrameDates, "selectedTimeFrameDates");
        Intrinsics.checkNotNullParameter(onTimeFrameSelected, "onTimeFrameSelected");
        this.timeFrames = timeFrames;
        this.selectedTimeFrame = selectedTimeFrame;
        this.selectedTimeFrameDates = selectedTimeFrameDates;
        this.minDateMillis = j;
        this.maxDateMillis = j2;
        this.onTimeFrameSelected = onTimeFrameSelected;
    }

    public /* synthetic */ TimeFramesData(List list, TimeFrame.Preset preset, String str, long j, long j2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? TimeFrame.Preset.ALL : preset, (i & 4) != 0 ? "" : str, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? 0L : j2, (i & 32) != 0 ? new Function1() { // from class: com.moneyfarm.sections.portfolio.common.TimeFramesData$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = TimeFramesData._init_$lambda$0((TimeFrame) obj);
                return _init_$lambda$0;
            }
        } : function1);
    }

    public final List<TimeFrame> getTimeFrames() {
        return this.timeFrames;
    }

    public final TimeFrame getSelectedTimeFrame() {
        return this.selectedTimeFrame;
    }

    public final String getSelectedTimeFrameDates() {
        return this.selectedTimeFrameDates;
    }

    public final long getMinDateMillis() {
        return this.minDateMillis;
    }

    public final long getMaxDateMillis() {
        return this.maxDateMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(TimeFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final Function1<TimeFrame, Unit> getOnTimeFrameSelected() {
        return this.onTimeFrameSelected;
    }
}
