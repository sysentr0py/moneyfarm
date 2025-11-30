package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.KeyEnum;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BenchmarkPerformanceHistoryEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity;", "", "items", "", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$Item;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Item", "TimeFrameSize", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class BenchmarkPerformanceHistoryEntity {
    private final List<Item> items;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BenchmarkPerformanceHistoryEntity copy$default(BenchmarkPerformanceHistoryEntity benchmarkPerformanceHistoryEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = benchmarkPerformanceHistoryEntity.items;
        }
        return benchmarkPerformanceHistoryEntity.copy(list);
    }

    public final List<Item> component1() {
        return this.items;
    }

    public final BenchmarkPerformanceHistoryEntity copy(List<Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new BenchmarkPerformanceHistoryEntity(items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BenchmarkPerformanceHistoryEntity) && Intrinsics.areEqual(this.items, ((BenchmarkPerformanceHistoryEntity) other).items);
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        return "BenchmarkPerformanceHistoryEntity(items=" + this.items + ")";
    }

    public BenchmarkPerformanceHistoryEntity(List<Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    public final List<Item> getItems() {
        return this.items;
    }

    /* compiled from: BenchmarkPerformanceHistoryEntity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$Item;", "", "from", "", TypedValues.TransitionType.S_TO, "value", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;)V", "getFrom", "()Ljava/lang/String;", "getTo", "getValue", "()Ljava/lang/Number;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Item {
        private final String from;
        private final String to;
        private final Number value;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.from;
            }
            if ((i & 2) != 0) {
                str2 = item.to;
            }
            if ((i & 4) != 0) {
                number = item.value;
            }
            return item.copy(str, str2, number);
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
        public final Number getValue() {
            return this.value;
        }

        public final Item copy(String from, String to, Number value) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            Intrinsics.checkNotNullParameter(value, "value");
            return new Item(from, to, value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.from, item.from) && Intrinsics.areEqual(this.to, item.to) && Intrinsics.areEqual(this.value, item.value);
        }

        public int hashCode() {
            return (((this.from.hashCode() * 31) + this.to.hashCode()) * 31) + this.value.hashCode();
        }

        public String toString() {
            return "Item(from=" + this.from + ", to=" + this.to + ", value=" + this.value + ")";
        }

        public Item(String from, String to, Number value) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            Intrinsics.checkNotNullParameter(value, "value");
            this.from = from;
            this.to = to;
            this.value = value;
        }

        public final String getFrom() {
            return this.from;
        }

        public final String getTo() {
            return this.to;
        }

        public final Number getValue() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: BenchmarkPerformanceHistoryEntity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$TimeFrameSize;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Year", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class TimeFrameSize implements KeyEnum {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TimeFrameSize[] $VALUES;
        public static final TimeFrameSize Year = new TimeFrameSize("Year", 0, "year");
        private final String key;

        private static final /* synthetic */ TimeFrameSize[] $values() {
            return new TimeFrameSize[]{Year};
        }

        public static EnumEntries<TimeFrameSize> getEntries() {
            return $ENTRIES;
        }

        public static TimeFrameSize valueOf(String str) {
            return (TimeFrameSize) Enum.valueOf(TimeFrameSize.class, str);
        }

        public static TimeFrameSize[] values() {
            return (TimeFrameSize[]) $VALUES.clone();
        }

        private TimeFrameSize(String str, int i, String str2) {
            this.key = str2;
        }

        @Override // com.moneyfarm.domain.KeyEnum
        public String getKey() {
            return this.key;
        }

        static {
            TimeFrameSize[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
