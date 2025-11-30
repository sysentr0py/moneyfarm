package com.moneyfarm.domain.entities.series;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: SeriesEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "", "from", "", TypedValues.TransitionType.S_TO, "series", "", "Lcom/moneyfarm/domain/entities/series/SeriesEntity$SeriesItemEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getFrom", "()Ljava/lang/String;", "getTo", "getSeries", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "SeriesItemEntity", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class SeriesEntity {
    private final String from;
    private final List<SeriesItemEntity> series;
    private final String to;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SeriesEntity copy$default(SeriesEntity seriesEntity, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = seriesEntity.from;
        }
        if ((i & 2) != 0) {
            str2 = seriesEntity.to;
        }
        if ((i & 4) != 0) {
            list = seriesEntity.series;
        }
        return seriesEntity.copy(str, str2, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    public final List<SeriesItemEntity> component3() {
        return this.series;
    }

    public final SeriesEntity copy(String from, String to, List<SeriesItemEntity> series) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(series, "series");
        return new SeriesEntity(from, to, series);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeriesEntity)) {
            return false;
        }
        SeriesEntity seriesEntity = (SeriesEntity) other;
        return Intrinsics.areEqual(this.from, seriesEntity.from) && Intrinsics.areEqual(this.to, seriesEntity.to) && Intrinsics.areEqual(this.series, seriesEntity.series);
    }

    public int hashCode() {
        return (((this.from.hashCode() * 31) + this.to.hashCode()) * 31) + this.series.hashCode();
    }

    public String toString() {
        return "SeriesEntity(from=" + this.from + ", to=" + this.to + ", series=" + this.series + ")";
    }

    public SeriesEntity(String from, String to, List<SeriesItemEntity> series) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(series, "series");
        this.from = from;
        this.to = to;
        this.series = series;
    }

    public final String getFrom() {
        return this.from;
    }

    public final List<SeriesItemEntity> getSeries() {
        return this.series;
    }

    public final String getTo() {
        return this.to;
    }

    /* compiled from: SeriesEntity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/domain/entities/series/SeriesEntity$SeriesItemEntity;", "", StringLookupFactory.KEY_DATE, "", "value", "", "<init>", "(Ljava/lang/String;D)V", "getDate", "()Ljava/lang/String;", "getValue", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class SeriesItemEntity {
        private final String date;
        private final double value;

        public static /* synthetic */ SeriesItemEntity copy$default(SeriesItemEntity seriesItemEntity, String str, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = seriesItemEntity.date;
            }
            if ((i & 2) != 0) {
                d = seriesItemEntity.value;
            }
            return seriesItemEntity.copy(str, d);
        }

        /* renamed from: component1, reason: from getter */
        public final String getDate() {
            return this.date;
        }

        /* renamed from: component2, reason: from getter */
        public final double getValue() {
            return this.value;
        }

        public final SeriesItemEntity copy(String date, double value) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new SeriesItemEntity(date, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SeriesItemEntity)) {
                return false;
            }
            SeriesItemEntity seriesItemEntity = (SeriesItemEntity) other;
            return Intrinsics.areEqual(this.date, seriesItemEntity.date) && Double.compare(this.value, seriesItemEntity.value) == 0;
        }

        public int hashCode() {
            return (this.date.hashCode() * 31) + Double.hashCode(this.value);
        }

        public String toString() {
            return "SeriesItemEntity(date=" + this.date + ", value=" + this.value + ")";
        }

        public SeriesItemEntity(String date, double d) {
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
            this.value = d;
        }

        public final String getDate() {
            return this.date;
        }

        public final double getValue() {
            return this.value;
        }
    }
}
