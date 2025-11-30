package com.moneyfarm.domain.entities.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.text.lookup.StringLookupFactory;

/* compiled from: HistoryMarketPriceEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0011\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J4\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001b\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "", StringLookupFactory.KEY_DATE, "", "Lcom/moneyfarm/domain/entities/DateTime;", "price", "Ljava/math/BigDecimal;", "isDummy", "", "<init>", "(Ljava/lang/Long;Ljava/math/BigDecimal;Z)V", "getDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPrice", "()Ljava/math/BigDecimal;", "()Z", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/math/BigDecimal;Z)Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class HistoryMarketPriceEntity {
    private final Long date;
    private final boolean isDummy;
    private final BigDecimal price;

    public static /* synthetic */ HistoryMarketPriceEntity copy$default(HistoryMarketPriceEntity historyMarketPriceEntity, Long l, BigDecimal bigDecimal, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            l = historyMarketPriceEntity.date;
        }
        if ((i & 2) != 0) {
            bigDecimal = historyMarketPriceEntity.price;
        }
        if ((i & 4) != 0) {
            z = historyMarketPriceEntity.isDummy;
        }
        return historyMarketPriceEntity.copy(l, bigDecimal, z);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getDate() {
        return this.date;
    }

    /* renamed from: component2, reason: from getter */
    public final BigDecimal getPrice() {
        return this.price;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsDummy() {
        return this.isDummy;
    }

    public final HistoryMarketPriceEntity copy(Long date, BigDecimal price, boolean isDummy) {
        Intrinsics.checkNotNullParameter(price, "price");
        return new HistoryMarketPriceEntity(date, price, isDummy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoryMarketPriceEntity)) {
            return false;
        }
        HistoryMarketPriceEntity historyMarketPriceEntity = (HistoryMarketPriceEntity) other;
        return Intrinsics.areEqual(this.date, historyMarketPriceEntity.date) && Intrinsics.areEqual(this.price, historyMarketPriceEntity.price) && this.isDummy == historyMarketPriceEntity.isDummy;
    }

    public int hashCode() {
        Long l = this.date;
        return ((((l == null ? 0 : l.hashCode()) * 31) + this.price.hashCode()) * 31) + Boolean.hashCode(this.isDummy);
    }

    public String toString() {
        return "HistoryMarketPriceEntity(date=" + this.date + ", price=" + this.price + ", isDummy=" + this.isDummy + ")";
    }

    public HistoryMarketPriceEntity(Long l, BigDecimal price, boolean z) {
        Intrinsics.checkNotNullParameter(price, "price");
        this.date = l;
        this.price = price;
        this.isDummy = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ HistoryMarketPriceEntity(Long l, BigDecimal ZERO, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(l, ZERO, (i & 4) != 0 ? false : z);
        if ((i & 2) != 0) {
            ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        }
    }

    public final Long getDate() {
        return this.date;
    }

    public final BigDecimal getPrice() {
        return this.price;
    }

    public final boolean isDummy() {
        return this.isDummy;
    }
}
