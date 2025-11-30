package com.moneyfarm.domain.entities.series;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimeFramedSeriesEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity;", "", "type", "", "from", TypedValues.TransitionType.S_TO, "series", "", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$TimeFramedSeriesItemEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getFrom", "getTo", "getSeries", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "TimeFramedSeriesItemEntity", "Exclusion", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class TimeFramedSeriesEntity {
    private final String from;
    private final List<TimeFramedSeriesItemEntity> series;
    private final String to;
    private final String type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimeFramedSeriesEntity copy$default(TimeFramedSeriesEntity timeFramedSeriesEntity, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = timeFramedSeriesEntity.type;
        }
        if ((i & 2) != 0) {
            str2 = timeFramedSeriesEntity.from;
        }
        if ((i & 4) != 0) {
            str3 = timeFramedSeriesEntity.to;
        }
        if ((i & 8) != 0) {
            list = timeFramedSeriesEntity.series;
        }
        return timeFramedSeriesEntity.copy(str, str2, str3, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    public final List<TimeFramedSeriesItemEntity> component4() {
        return this.series;
    }

    public final TimeFramedSeriesEntity copy(String type, String from, String to, List<TimeFramedSeriesItemEntity> series) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(series, "series");
        return new TimeFramedSeriesEntity(type, from, to, series);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeFramedSeriesEntity)) {
            return false;
        }
        TimeFramedSeriesEntity timeFramedSeriesEntity = (TimeFramedSeriesEntity) other;
        return Intrinsics.areEqual(this.type, timeFramedSeriesEntity.type) && Intrinsics.areEqual(this.from, timeFramedSeriesEntity.from) && Intrinsics.areEqual(this.to, timeFramedSeriesEntity.to) && Intrinsics.areEqual(this.series, timeFramedSeriesEntity.series);
    }

    public int hashCode() {
        return (((((this.type.hashCode() * 31) + this.from.hashCode()) * 31) + this.to.hashCode()) * 31) + this.series.hashCode();
    }

    public String toString() {
        return "TimeFramedSeriesEntity(type=" + this.type + ", from=" + this.from + ", to=" + this.to + ", series=" + this.series + ")";
    }

    public TimeFramedSeriesEntity(String type, String from, String to, List<TimeFramedSeriesItemEntity> series) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(series, "series");
        this.type = type;
        this.from = from;
        this.to = to;
        this.series = series;
    }

    public final String getFrom() {
        return this.from;
    }

    public final List<TimeFramedSeriesItemEntity> getSeries() {
        return this.series;
    }

    public final String getTo() {
        return this.to;
    }

    public final String getType() {
        return this.type;
    }

    /* compiled from: TimeFramedSeriesEntity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$TimeFramedSeriesItemEntity;", "", "from", "", TypedValues.TransitionType.S_TO, "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;D)V", "getFrom", "()Ljava/lang/String;", "getTo", "getValue", "()D", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class TimeFramedSeriesItemEntity {
        private final String from;
        private final String to;
        private final double value;

        public static /* synthetic */ TimeFramedSeriesItemEntity copy$default(TimeFramedSeriesItemEntity timeFramedSeriesItemEntity, String str, String str2, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = timeFramedSeriesItemEntity.from;
            }
            if ((i & 2) != 0) {
                str2 = timeFramedSeriesItemEntity.to;
            }
            if ((i & 4) != 0) {
                d = timeFramedSeriesItemEntity.value;
            }
            return timeFramedSeriesItemEntity.copy(str, str2, d);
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
        public final double getValue() {
            return this.value;
        }

        public final TimeFramedSeriesItemEntity copy(String from, String to, double value) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            return new TimeFramedSeriesItemEntity(from, to, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeFramedSeriesItemEntity)) {
                return false;
            }
            TimeFramedSeriesItemEntity timeFramedSeriesItemEntity = (TimeFramedSeriesItemEntity) other;
            return Intrinsics.areEqual(this.from, timeFramedSeriesItemEntity.from) && Intrinsics.areEqual(this.to, timeFramedSeriesItemEntity.to) && Double.compare(this.value, timeFramedSeriesItemEntity.value) == 0;
        }

        public int hashCode() {
            return (((this.from.hashCode() * 31) + this.to.hashCode()) * 31) + Double.hashCode(this.value);
        }

        public String toString() {
            return "TimeFramedSeriesItemEntity(from=" + this.from + ", to=" + this.to + ", value=" + this.value + ")";
        }

        public TimeFramedSeriesItemEntity(String from, String to, double d) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            this.from = from;
            this.to = to;
            this.value = d;
        }

        public final String getFrom() {
            return this.from;
        }

        public final String getTo() {
            return this.to;
        }

        public final double getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TimeFramedSeriesEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$Exclusion;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Taxes", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Exclusion implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Exclusion[] $VALUES;
        public static final Exclusion Taxes = new Exclusion("Taxes", 0, "taxes");
        private final String key;

        private static final /* synthetic */ Exclusion[] $values() {
            return new Exclusion[]{Taxes};
        }

        public static EnumEntries<Exclusion> getEntries() {
            return $ENTRIES;
        }

        public static Exclusion valueOf(String str) {
            return (Exclusion) Enum.valueOf(Exclusion.class, str);
        }

        public static Exclusion[] values() {
            return (Exclusion[]) $VALUES.clone();
        }

        private Exclusion(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            Exclusion[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
