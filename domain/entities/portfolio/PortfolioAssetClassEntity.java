package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioCommons;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioAssetClassEntity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/PortfolioAssetClassEntity;", "", "id", "", "weight", "", "type", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;", "<init>", "(Ljava/lang/String;Ljava/lang/Number;Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;)V", "getId", "()Ljava/lang/String;", "getWeight", "()Ljava/lang/Number;", "getType", "()Lcom/moneyfarm/domain/entities/portfolio/PortfolioCommons$Category;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class PortfolioAssetClassEntity {
    private final String id;
    private final PortfolioCommons.Category type;
    private final Number weight;

    public static /* synthetic */ PortfolioAssetClassEntity copy$default(PortfolioAssetClassEntity portfolioAssetClassEntity, String str, Number number, PortfolioCommons.Category category, int i, Object obj) {
        if ((i & 1) != 0) {
            str = portfolioAssetClassEntity.id;
        }
        if ((i & 2) != 0) {
            number = portfolioAssetClassEntity.weight;
        }
        if ((i & 4) != 0) {
            category = portfolioAssetClassEntity.type;
        }
        return portfolioAssetClassEntity.copy(str, number, category);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final Number getWeight() {
        return this.weight;
    }

    /* renamed from: component3, reason: from getter */
    public final PortfolioCommons.Category getType() {
        return this.type;
    }

    public final PortfolioAssetClassEntity copy(String id, Number weight, PortfolioCommons.Category type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(weight, "weight");
        Intrinsics.checkNotNullParameter(type, "type");
        return new PortfolioAssetClassEntity(id, weight, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioAssetClassEntity)) {
            return false;
        }
        PortfolioAssetClassEntity portfolioAssetClassEntity = (PortfolioAssetClassEntity) other;
        return Intrinsics.areEqual(this.id, portfolioAssetClassEntity.id) && Intrinsics.areEqual(this.weight, portfolioAssetClassEntity.weight) && this.type == portfolioAssetClassEntity.type;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.weight.hashCode()) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "PortfolioAssetClassEntity(id=" + this.id + ", weight=" + this.weight + ", type=" + this.type + ")";
    }

    public PortfolioAssetClassEntity(String id, Number weight, PortfolioCommons.Category type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(weight, "weight");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.weight = weight;
        this.type = type;
    }

    public final String getId() {
        return this.id;
    }

    public final PortfolioCommons.Category getType() {
        return this.type;
    }

    public final Number getWeight() {
        return this.weight;
    }
}
