package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPromotionInterestsEntity.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity;", "", "items", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity$Entry;", "<init>", "(Ljava/util/List;)V", "getItems", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Entry", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioPromotionInterestsEntity {
    private final List<Entry> items;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PortfolioPromotionInterestsEntity copy$default(PortfolioPromotionInterestsEntity portfolioPromotionInterestsEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = portfolioPromotionInterestsEntity.items;
        }
        return portfolioPromotionInterestsEntity.copy(list);
    }

    public final List<Entry> component1() {
        return this.items;
    }

    public final PortfolioPromotionInterestsEntity copy(List<Entry> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new PortfolioPromotionInterestsEntity(items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PortfolioPromotionInterestsEntity) && Intrinsics.areEqual(this.items, ((PortfolioPromotionInterestsEntity) other).items);
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        return "PortfolioPromotionInterestsEntity(items=" + this.items + ")";
    }

    /* compiled from: PortfolioPromotionInterestsEntity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity$Entry;", "", "startDate", "", "endDate", "rate", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;)V", "getStartDate", "()Ljava/lang/String;", "getEndDate", "getRate", "()Ljava/lang/Number;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Entry {
        private final String endDate;
        private final Number rate;
        private final String startDate;

        public static /* synthetic */ Entry copy$default(Entry entry, String str, String str2, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entry.startDate;
            }
            if ((i & 2) != 0) {
                str2 = entry.endDate;
            }
            if ((i & 4) != 0) {
                number = entry.rate;
            }
            return entry.copy(str, str2, number);
        }

        /* renamed from: component1, reason: from getter */
        public final String getStartDate() {
            return this.startDate;
        }

        /* renamed from: component2, reason: from getter */
        public final String getEndDate() {
            return this.endDate;
        }

        /* renamed from: component3, reason: from getter */
        public final Number getRate() {
            return this.rate;
        }

        public final Entry copy(String startDate, String endDate, Number rate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            Intrinsics.checkNotNullParameter(rate, "rate");
            return new Entry(startDate, endDate, rate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.startDate, entry.startDate) && Intrinsics.areEqual(this.endDate, entry.endDate) && Intrinsics.areEqual(this.rate, entry.rate);
        }

        public int hashCode() {
            return (((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + this.rate.hashCode();
        }

        public String toString() {
            return "Entry(startDate=" + this.startDate + ", endDate=" + this.endDate + ", rate=" + this.rate + ")";
        }

        public Entry(String startDate, String endDate, Number rate) {
            Intrinsics.checkNotNullParameter(startDate, "startDate");
            Intrinsics.checkNotNullParameter(endDate, "endDate");
            Intrinsics.checkNotNullParameter(rate, "rate");
            this.startDate = startDate;
            this.endDate = endDate;
            this.rate = rate;
        }

        public final String getEndDate() {
            return this.endDate;
        }

        public final Number getRate() {
            return this.rate;
        }

        public final String getStartDate() {
            return this.startDate;
        }
    }

    public PortfolioPromotionInterestsEntity(List<Entry> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    public final List<Entry> getItems() {
        return this.items;
    }
}
