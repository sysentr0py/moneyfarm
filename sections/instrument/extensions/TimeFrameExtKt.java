package com.moneyfarm.sections.instrument.extensions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.model.MarketStatus;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import com.moneyfarm.ui.models.TimeFrame;
import com.moneyfarm.utils.MfTimeUtil;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeFrameExt.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u001a\u001b\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\u0010\n\u001a\f\u0010\u0010\u001a\u00020\u0011*\u00020\u0002H\u0000\"\u000e\u0010\u000b\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\fX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"dateTimeFrom", "", "Lcom/moneyfarm/ui/models/TimeFrame;", "marketStatus", "Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;", "(Lcom/moneyfarm/ui/models/TimeFrame;Lcom/moneyfarm/sections/instrument/trading/model/UIMarketStatus;)Ljava/lang/Long;", "performanceLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "isMarkerClose", "", "(Lcom/moneyfarm/ui/models/TimeFrame;Z)Ljava/lang/String;", "TIME_FREQUENCY_10M", "", "TIME_FREQUENCY_1D", "TIME_FREQUENCY_7D", "TIME_FREQUENCY_1H", "toMarketPriceFrequency", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TimeFrameExtKt {
    public static final int TIME_FREQUENCY_10M = 10;
    public static final int TIME_FREQUENCY_1D = 1;
    public static final int TIME_FREQUENCY_1H = 1;
    public static final int TIME_FREQUENCY_7D = 7;

    /* compiled from: TimeFrameExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MarketStatus.values().length];
            try {
                iArr[MarketStatus.Open.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MarketStatus.Closed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final Long dateTimeFrom(TimeFrame timeFrame, UIMarketStatus marketStatus) {
        Intrinsics.checkNotNullParameter(timeFrame, "<this>");
        Intrinsics.checkNotNullParameter(marketStatus, "marketStatus");
        Calendar calendar = Calendar.getInstance();
        if (timeFrame == TimeFrame.Preset.ONE_MONTH) {
            calendar.add(2, -1);
        } else if (timeFrame == TimeFrame.Preset.THREE_MONTHS) {
            calendar.add(2, -3);
        } else if (timeFrame == TimeFrame.Preset.SIX_MONTHS) {
            calendar.add(2, -6);
        } else if (timeFrame == TimeFrame.Preset.ONE_YEAR) {
            calendar.add(1, -1);
        } else {
            if (timeFrame == TimeFrame.Preset.ALL) {
                return null;
            }
            if (timeFrame == TimeFrame.Preset.YTD) {
                calendar.set(6, 1);
            } else if (timeFrame == TimeFrame.Preset.ONE_DAY) {
                int i = WhenMappings.$EnumSwitchMapping$0[marketStatus.getStatus().ordinal()];
                if (i == 1) {
                    Date dateWithServerTimeStamp = MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(marketStatus.getMarketOpenTime());
                    if (dateWithServerTimeStamp != null) {
                        calendar.setTime(dateWithServerTimeStamp);
                    } else {
                        calendar.add(11, -12);
                    }
                } else if (i == 2) {
                    Date dateWithServerTimeStamp2 = MfTimeUtil.INSTANCE.getDateWithServerTimeStamp(marketStatus.getMarketCloseTime());
                    if (dateWithServerTimeStamp2 != null) {
                        calendar.setTime(dateWithServerTimeStamp2);
                    }
                    calendar.add(11, -12);
                } else {
                    calendar.add(11, -12);
                }
            } else {
                if (timeFrame != TimeFrame.Preset.ONE_WEEK) {
                    if (timeFrame instanceof TimeFrame.Custom) {
                        return Long.valueOf(((TimeFrame.Custom) timeFrame).getStartDateMillis());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                calendar.add(5, -7);
            }
        }
        return Long.valueOf(calendar.getTime().getTime());
    }

    public static /* synthetic */ String performanceLabel$default(TimeFrame timeFrame, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return performanceLabel(timeFrame, z);
    }

    public static final String performanceLabel(TimeFrame timeFrame, boolean z) {
        Intrinsics.checkNotNullParameter(timeFrame, "<this>");
        if (timeFrame == TimeFrame.Preset.ONE_MONTH) {
            return MfSSmithersKey.INSTANCE.m15099getPortfolioAssetsInstrumentChartLastMonthJxLJQgU();
        }
        if (timeFrame == TimeFrame.Preset.THREE_MONTHS) {
            return MfSSmithersKey.INSTANCE.m15097getPortfolioAssetsInstrumentChartLast3MonthsJxLJQgU();
        }
        if (timeFrame == TimeFrame.Preset.SIX_MONTHS) {
            return MfSSmithersKey.INSTANCE.m15098getPortfolioAssetsInstrumentChartLast6MonthsJxLJQgU();
        }
        if (timeFrame == TimeFrame.Preset.ONE_YEAR) {
            return MfSSmithersKey.INSTANCE.m15101getPortfolioAssetsInstrumentChartLastYearJxLJQgU();
        }
        if (timeFrame == TimeFrame.Preset.ALL) {
            return MfSSmithersKey.INSTANCE.m15083getPortfolioAssetsInstrumentChartAllJxLJQgU();
        }
        if (timeFrame == TimeFrame.Preset.YTD) {
            return MfSSmithersKey.INSTANCE.m15090getPortfolioAssetsInstrumentChartCurrentYearJxLJQgU();
        }
        if (timeFrame == TimeFrame.Preset.ONE_DAY) {
            MfSSmithersKey.Companion companion = MfSSmithersKey.INSTANCE;
            return !z ? companion.m15096getPortfolioAssetsInstrumentChartIntraDayJxLJQgU() : companion.m15084getPortfolioAssetsInstrumentChartAtCloseJxLJQgU();
        }
        if (timeFrame == TimeFrame.Preset.ONE_WEEK) {
            return MfSSmithersKey.INSTANCE.m15100getPortfolioAssetsInstrumentChartLastWeekJxLJQgU();
        }
        if (timeFrame instanceof TimeFrame.Custom) {
            return MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String toMarketPriceFrequency(TimeFrame timeFrame) {
        Intrinsics.checkNotNullParameter(timeFrame, "<this>");
        if (timeFrame == TimeFrame.Preset.ONE_MONTH || timeFrame == TimeFrame.Preset.THREE_MONTHS || timeFrame == TimeFrame.Preset.SIX_MONTHS || timeFrame == TimeFrame.Preset.ONE_YEAR || timeFrame == TimeFrame.Preset.YTD || (timeFrame instanceof TimeFrame.Custom)) {
            return "1D";
        }
        if (timeFrame == TimeFrame.Preset.ALL) {
            return "7D";
        }
        if (timeFrame == TimeFrame.Preset.ONE_DAY) {
            return "10m";
        }
        if (timeFrame == TimeFrame.Preset.ONE_WEEK) {
            return "1h";
        }
        throw new NoWhenBranchMatchedException();
    }
}
