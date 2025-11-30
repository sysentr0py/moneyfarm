package com.moneyfarm.domain.entities.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioBreakdownEntity.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/domain/entities/portfolio/BreakdownInstrument;", "", "id", "", "logo", "name", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)V", "getId", "()Ljava/lang/String;", "getLogo", "getName", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class BreakdownInstrument {
    private final AssetTypeEntity assetType;
    private final String id;
    private final String logo;
    private final String name;

    public static /* synthetic */ BreakdownInstrument copy$default(BreakdownInstrument breakdownInstrument, String str, String str2, String str3, AssetTypeEntity assetTypeEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            str = breakdownInstrument.id;
        }
        if ((i & 2) != 0) {
            str2 = breakdownInstrument.logo;
        }
        if ((i & 4) != 0) {
            str3 = breakdownInstrument.name;
        }
        if ((i & 8) != 0) {
            assetTypeEntity = breakdownInstrument.assetType;
        }
        return breakdownInstrument.copy(str, str2, str3, assetTypeEntity);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component4, reason: from getter */
    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final BreakdownInstrument copy(String id, String logo, String name, AssetTypeEntity assetType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        return new BreakdownInstrument(id, logo, name, assetType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BreakdownInstrument)) {
            return false;
        }
        BreakdownInstrument breakdownInstrument = (BreakdownInstrument) other;
        return Intrinsics.areEqual(this.id, breakdownInstrument.id) && Intrinsics.areEqual(this.logo, breakdownInstrument.logo) && Intrinsics.areEqual(this.name, breakdownInstrument.name) && this.assetType == breakdownInstrument.assetType;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.logo.hashCode()) * 31) + this.name.hashCode()) * 31) + this.assetType.hashCode();
    }

    public String toString() {
        return "BreakdownInstrument(id=" + this.id + ", logo=" + this.logo + ", name=" + this.name + ", assetType=" + this.assetType + ")";
    }

    public BreakdownInstrument(String id, String logo, String name, AssetTypeEntity assetType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(logo, "logo");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        this.id = id;
        this.logo = logo;
        this.name = name;
        this.assetType = assetType;
    }

    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }
}
