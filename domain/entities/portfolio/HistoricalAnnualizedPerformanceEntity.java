package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.caverock.androidsvg.SVGParser;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HistoricalAnnualizedPerformanceEntity.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity;", "", "from", "", TypedValues.TransitionType.S_TO, TypedValues.CycleType.S_WAVE_PERIOD, "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;", "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;Ljava/lang/Number;)V", "getFrom", "()Ljava/lang/String;", "getTo", "getPeriod", "()Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;", "getValue", "()Ljava/lang/Number;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Period", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class HistoricalAnnualizedPerformanceEntity {
    private final String from;
    private final Period period;
    private final String to;
    private final Number value;

    public static /* synthetic */ HistoricalAnnualizedPerformanceEntity copy$default(HistoricalAnnualizedPerformanceEntity historicalAnnualizedPerformanceEntity, String str, String str2, Period period, Number number, int i, Object obj) {
        if ((i & 1) != 0) {
            str = historicalAnnualizedPerformanceEntity.from;
        }
        if ((i & 2) != 0) {
            str2 = historicalAnnualizedPerformanceEntity.to;
        }
        if ((i & 4) != 0) {
            period = historicalAnnualizedPerformanceEntity.period;
        }
        if ((i & 8) != 0) {
            number = historicalAnnualizedPerformanceEntity.value;
        }
        return historicalAnnualizedPerformanceEntity.copy(str, str2, period, number);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* renamed from: component3, reason: from getter */
    public final Period getPeriod() {
        return this.period;
    }

    /* renamed from: component4, reason: from getter */
    public final Number getValue() {
        return this.value;
    }

    public final HistoricalAnnualizedPerformanceEntity copy(String from, String to, Period period, Number value) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(value, "value");
        return new HistoricalAnnualizedPerformanceEntity(from, to, period, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoricalAnnualizedPerformanceEntity)) {
            return false;
        }
        HistoricalAnnualizedPerformanceEntity historicalAnnualizedPerformanceEntity = (HistoricalAnnualizedPerformanceEntity) other;
        return Intrinsics.areEqual(this.from, historicalAnnualizedPerformanceEntity.from) && Intrinsics.areEqual(this.to, historicalAnnualizedPerformanceEntity.to) && Intrinsics.areEqual(this.period, historicalAnnualizedPerformanceEntity.period) && Intrinsics.areEqual(this.value, historicalAnnualizedPerformanceEntity.value);
    }

    public int hashCode() {
        return (((((this.from.hashCode() * 31) + this.to.hashCode()) * 31) + this.period.hashCode()) * 31) + this.value.hashCode();
    }

    public String toString() {
        return "HistoricalAnnualizedPerformanceEntity(from=" + this.from + ", to=" + this.to + ", period=" + this.period + ", value=" + this.value + ")";
    }

    public HistoricalAnnualizedPerformanceEntity(String from, String to, Period period, Number value) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(period, "period");
        Intrinsics.checkNotNullParameter(value, "value");
        this.from = from;
        this.to = to;
        this.period = period;
        this.value = value;
    }

    public final String getFrom() {
        return this.from;
    }

    public final Period getPeriod() {
        return this.period;
    }

    public final String getTo() {
        return this.to;
    }

    public final Number getValue() {
        return this.value;
    }

    /* compiled from: HistoricalAnnualizedPerformanceEntity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;", "", "key", "", "<init>", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Years", "All", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period$All;", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period$Years;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class Period {
        private final String key;

        public /* synthetic */ Period(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        /* compiled from: HistoricalAnnualizedPerformanceEntity.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period$Years;", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;", "value", "", "<init>", "(I)V", "getValue", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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

        private Period(String str) {
            this.key = str;
        }

        public final String getKey() {
            return this.key;
        }

        /* compiled from: HistoricalAnnualizedPerformanceEntity.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period$All;", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
                return -286694922;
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
