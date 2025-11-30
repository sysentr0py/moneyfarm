package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.caverock.androidsvg.SVGParser;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPerformanceEntity.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\"B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity;", "", TypedValues.CycleType.S_WAVE_PERIOD, "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "performanceType", "Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;", "startDate", "", "endDate", "value", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;)V", "getPeriod", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "getPerformanceType", "()Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;", "getStartDate", "()Ljava/lang/String;", "getEndDate", "getValue", "()Ljava/lang/Number;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Period", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioPerformanceEntity {
    private final String endDate;
    private final PerformanceTypeEntity performanceType;
    private final Period period;
    private final String startDate;
    private final Number value;

    public static /* synthetic */ PortfolioPerformanceEntity copy$default(PortfolioPerformanceEntity portfolioPerformanceEntity, Period period, PerformanceTypeEntity performanceTypeEntity, String str, String str2, Number number, int i, Object obj) {
        if ((i & 1) != 0) {
            period = portfolioPerformanceEntity.period;
        }
        if ((i & 2) != 0) {
            performanceTypeEntity = portfolioPerformanceEntity.performanceType;
        }
        if ((i & 4) != 0) {
            str = portfolioPerformanceEntity.startDate;
        }
        if ((i & 8) != 0) {
            str2 = portfolioPerformanceEntity.endDate;
        }
        if ((i & 16) != 0) {
            number = portfolioPerformanceEntity.value;
        }
        Number number2 = number;
        String str3 = str;
        return portfolioPerformanceEntity.copy(period, performanceTypeEntity, str3, str2, number2);
    }

    /* renamed from: component1, reason: from getter */
    public final Period getPeriod() {
        return this.period;
    }

    /* renamed from: component2, reason: from getter */
    public final PerformanceTypeEntity getPerformanceType() {
        return this.performanceType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* renamed from: component5, reason: from getter */
    public final Number getValue() {
        return this.value;
    }

    public final PortfolioPerformanceEntity copy(Period period, PerformanceTypeEntity performanceType, String startDate, String endDate, Number value) {
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(performanceType, "performanceType");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return new PortfolioPerformanceEntity(period, performanceType, startDate, endDate, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioPerformanceEntity)) {
            return false;
        }
        PortfolioPerformanceEntity portfolioPerformanceEntity = (PortfolioPerformanceEntity) other;
        return Intrinsics.areEqual(this.period, portfolioPerformanceEntity.period) && this.performanceType == portfolioPerformanceEntity.performanceType && Intrinsics.areEqual(this.startDate, portfolioPerformanceEntity.startDate) && Intrinsics.areEqual(this.endDate, portfolioPerformanceEntity.endDate) && Intrinsics.areEqual(this.value, portfolioPerformanceEntity.value);
    }

    public int hashCode() {
        int hashCode = ((((((this.period.hashCode() * 31) + this.performanceType.hashCode()) * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31;
        Number number = this.value;
        return hashCode + (number == null ? 0 : number.hashCode());
    }

    public String toString() {
        return "PortfolioPerformanceEntity(period=" + this.period + ", performanceType=" + this.performanceType + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", value=" + this.value + ")";
    }

    public PortfolioPerformanceEntity(Period period, PerformanceTypeEntity performanceType, String startDate, String endDate, Number number) {
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(performanceType, "performanceType");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        this.period = period;
        this.performanceType = performanceType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.value = number;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final PerformanceTypeEntity getPerformanceType() {
        return this.performanceType;
    }

    public final Period getPeriod() {
        return this.period;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final Number getValue() {
        return this.value;
    }

    /* compiled from: PortfolioPerformanceEntity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "", "key", "", "<init>", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Days", "Weeks", "Months", "Years", "YTD", "All", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$All;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$Days;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$Months;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$Weeks;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$YTD;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$Years;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class Period {
        private final String key;

        public /* synthetic */ Period(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        /* compiled from: PortfolioPerformanceEntity.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$Days;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "value", "", "<init>", "(I)V", "getValue", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Days extends Period {
            private final int value;

            public static /* synthetic */ Days copy$default(Days days, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = days.value;
                }
                return days.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getValue() {
                return this.value;
            }

            public final Days copy(int value) {
                return new Days(value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Days) && this.value == ((Days) other).value;
            }

            public int hashCode() {
                return Integer.hashCode(this.value);
            }

            public String toString() {
                return "Days(value=" + this.value + ")";
            }

            public Days(int i) {
                super(i + "D", null);
                this.value = i;
            }

            public final int getValue() {
                return this.value;
            }
        }

        private Period(String str) {
            this.key = str;
        }

        public final String getKey() {
            return this.key;
        }

        /* compiled from: PortfolioPerformanceEntity.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$Weeks;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "value", "", "<init>", "(I)V", "getValue", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Weeks extends Period {
            private final int value;

            public static /* synthetic */ Weeks copy$default(Weeks weeks, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = weeks.value;
                }
                return weeks.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getValue() {
                return this.value;
            }

            public final Weeks copy(int value) {
                return new Weeks(value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Weeks) && this.value == ((Weeks) other).value;
            }

            public int hashCode() {
                return Integer.hashCode(this.value);
            }

            public String toString() {
                return "Weeks(value=" + this.value + ")";
            }

            public Weeks(int i) {
                super(i + ExifInterface.LONGITUDE_WEST, null);
                this.value = i;
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* compiled from: PortfolioPerformanceEntity.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$Months;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "value", "", "<init>", "(I)V", "getValue", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Months extends Period {
            private final int value;

            public static /* synthetic */ Months copy$default(Months months, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = months.value;
                }
                return months.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getValue() {
                return this.value;
            }

            public final Months copy(int value) {
                return new Months(value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Months) && this.value == ((Months) other).value;
            }

            public int hashCode() {
                return Integer.hashCode(this.value);
            }

            public String toString() {
                return "Months(value=" + this.value + ")";
            }

            public Months(int i) {
                super(i + "M", null);
                this.value = i;
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* compiled from: PortfolioPerformanceEntity.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$Years;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "value", "", "<init>", "(I)V", "getValue", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Years extends Period {
            private final int value;

            public static /* synthetic */ Years copy$default(Years years, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = years.value;
                }
                return years.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getValue() {
                return this.value;
            }

            public final Years copy(int value) {
                return new Years(value);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Years) && this.value == ((Years) other).value;
            }

            public int hashCode() {
                return Integer.hashCode(this.value);
            }

            public String toString() {
                return "Years(value=" + this.value + ")";
            }

            public Years(int i) {
                super(i + "Y", null);
                this.value = i;
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* compiled from: PortfolioPerformanceEntity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$YTD;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class YTD extends Period {
            public static final YTD INSTANCE = new YTD();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof YTD)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -512073391;
            }

            public String toString() {
                return "YTD";
            }

            private YTD() {
                super("ytd", null);
            }
        }

        /* compiled from: PortfolioPerformanceEntity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period$All;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class All extends Period {
            public static final All INSTANCE = new All();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof All)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -512095671;
            }

            public String toString() {
                return "All";
            }

            private All() {
                super(SVGParser.XML_STYLESHEET_ATTR_MEDIA_ALL, null);
            }
        }
    }
}
