package com.moneyfarm.ui.models;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.tab.TabItemUi;
import io.sentry.protocol.Request;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeFrame.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/models/TimeFrame;", "Lcom/moneyfarm/ui/tab/TabItemUi;", "days", "", "getDays", "()I", "Preset", TypedValues.Custom.NAME, "Lcom/moneyfarm/ui/models/TimeFrame$Custom;", "Lcom/moneyfarm/ui/models/TimeFrame$Preset;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface TimeFrame extends TabItemUi {
    int getDays();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TimeFrame.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ui/models/TimeFrame$Preset;", "Lcom/moneyfarm/ui/models/TimeFrame;", "", "<init>", "(Ljava/lang/String;I)V", "ONE_DAY", "ONE_WEEK", "ONE_MONTH", "THREE_MONTHS", "SIX_MONTHS", "ONE_YEAR", "YTD", "ALL", "days", "", "getDays", "()I", "getLabel", "", "visibilityByType", "", "type", "Lcom/moneyfarm/ui/models/TimeFrameType;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Preset implements TimeFrame {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Preset[] $VALUES;
        public static final Preset ONE_DAY = new Preset("ONE_DAY", 0);
        public static final Preset ONE_WEEK = new Preset("ONE_WEEK", 1);
        public static final Preset ONE_MONTH = new Preset("ONE_MONTH", 2);
        public static final Preset THREE_MONTHS = new Preset("THREE_MONTHS", 3);
        public static final Preset SIX_MONTHS = new Preset("SIX_MONTHS", 4);
        public static final Preset ONE_YEAR = new Preset("ONE_YEAR", 5);
        public static final Preset YTD = new Preset("YTD", 6);
        public static final Preset ALL = new Preset("ALL", 7);

        /* compiled from: TimeFrame.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Preset.values().length];
                try {
                    iArr[Preset.ONE_DAY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Preset.ONE_WEEK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Preset.ONE_MONTH.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Preset.THREE_MONTHS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Preset.SIX_MONTHS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Preset.ONE_YEAR.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Preset.YTD.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Preset.ALL.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private static final /* synthetic */ Preset[] $values() {
            return new Preset[]{ONE_DAY, ONE_WEEK, ONE_MONTH, THREE_MONTHS, SIX_MONTHS, ONE_YEAR, YTD, ALL};
        }

        public static EnumEntries<Preset> getEntries() {
            return $ENTRIES;
        }

        public static Preset valueOf(String str) {
            return (Preset) Enum.valueOf(Preset.class, str);
        }

        public static Preset[] values() {
            return (Preset[]) $VALUES.clone();
        }

        private Preset(String str, int i) {
        }

        static {
            Preset[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        @Override // com.moneyfarm.ui.models.TimeFrame
        public int getDays() {
            Calendar calendar = Calendar.getInstance();
            long timeInMillis = calendar.getTimeInMillis();
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    calendar.add(5, -1);
                    break;
                case 2:
                    calendar.add(5, -7);
                    break;
                case 3:
                    calendar.add(2, -1);
                    break;
                case 4:
                    calendar.add(2, -3);
                    break;
                case 5:
                    calendar.add(2, -6);
                    break;
                case 6:
                    calendar.add(1, -1);
                    break;
                case 7:
                    calendar.set(6, 1);
                    break;
                case 8:
                    return -1;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return (int) TimeUnit.MILLISECONDS.toDays(timeInMillis - calendar.getTimeInMillis());
        }

        @Override // com.moneyfarm.ui.tab.TabItemUi
        public String getLabel() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13233getCommonChartRangeDayJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, 1));
                case 2:
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13235getCommonChartRangeWeekJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, 1));
                case 3:
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13234getCommonChartRangeMonthJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, 1));
                case 4:
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13234getCommonChartRangeMonthJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, 3));
                case 5:
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13234getCommonChartRangeMonthJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, 6));
                case 6:
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13236getCommonChartRangeYearJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, 1));
                case 7:
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13237getCommonChartRangeYearToDateJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, Calendar.getInstance().get(1)));
                case 8:
                    return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13232getCommonChartRangeAllJxLJQgU(), new MfSParam[0]);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public static /* synthetic */ boolean visibilityByType$default(Preset preset, TimeFrameType timeFrameType, AssetTypeEntity assetTypeEntity, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: visibilityByType");
            }
            if ((i & 1) != 0) {
                timeFrameType = TimeFrameType.Discretionary;
            }
            return preset.visibilityByType(timeFrameType, assetTypeEntity);
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0014. Please report as an issue. */
        public final boolean visibilityByType(TimeFrameType type, AssetTypeEntity assetType) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return type == TimeFrameType.XO && assetType != AssetTypeEntity.MUTUAL_FUND;
                case 2:
                    return type == TimeFrameType.XO && assetType != AssetTypeEntity.MUTUAL_FUND;
                case 4:
                    if (type != TimeFrameType.Discretionary && (type != TimeFrameType.XO || assetType != AssetTypeEntity.MUTUAL_FUND)) {
                        return false;
                    }
                    break;
                case 3:
                    return true;
                case 6:
                    if (type != TimeFrameType.Discretionary && (type != TimeFrameType.XO || assetType != AssetTypeEntity.MUTUAL_FUND)) {
                        return false;
                    }
                    break;
                case 5:
                    return true;
                case 7:
                case 8:
                    return true;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* compiled from: TimeFrame.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0018\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/ui/models/TimeFrame$Custom;", "Lcom/moneyfarm/ui/models/TimeFrame;", "startDateMillis", "", "endDateMillis", "<init>", "(JJ)V", "getStartDateMillis", "()J", "getEndDateMillis", "days", "", "getDays", "()I", "getLabel", "", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Custom implements TimeFrame {
        public static final int $stable = 0;
        private final long endDateMillis;
        private final long startDateMillis;

        public static /* synthetic */ Custom copy$default(Custom custom, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = custom.startDateMillis;
            }
            if ((i & 2) != 0) {
                j2 = custom.endDateMillis;
            }
            return custom.copy(j, j2);
        }

        /* renamed from: component1, reason: from getter */
        public final long getStartDateMillis() {
            return this.startDateMillis;
        }

        /* renamed from: component2, reason: from getter */
        public final long getEndDateMillis() {
            return this.endDateMillis;
        }

        public final Custom copy(long startDateMillis, long endDateMillis) {
            return new Custom(startDateMillis, endDateMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Custom)) {
                return false;
            }
            Custom custom = (Custom) other;
            return this.startDateMillis == custom.startDateMillis && this.endDateMillis == custom.endDateMillis;
        }

        public int hashCode() {
            return (Long.hashCode(this.startDateMillis) * 31) + Long.hashCode(this.endDateMillis);
        }

        public String toString() {
            return "Custom(startDateMillis=" + this.startDateMillis + ", endDateMillis=" + this.endDateMillis + ")";
        }

        public Custom(long j, long j2) {
            this.startDateMillis = j;
            this.endDateMillis = j2;
        }

        public final long getEndDateMillis() {
            return this.endDateMillis;
        }

        public final long getStartDateMillis() {
            return this.startDateMillis;
        }

        @Override // com.moneyfarm.ui.models.TimeFrame
        public int getDays() {
            return (int) TimeUnit.MILLISECONDS.toDays(this.endDateMillis - this.startDateMillis);
        }

        @Override // com.moneyfarm.ui.tab.TabItemUi
        public String getLabel() {
            return "";
        }
    }
}
