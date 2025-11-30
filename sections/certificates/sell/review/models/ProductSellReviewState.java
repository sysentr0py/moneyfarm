package com.moneyfarm.sections.certificates.sell.review.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.i18n.MfStringUtils;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSellReviewState.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/review/models/ProductSellReviewState;", "", "portfolioId", "", "instrumentId", "quantity", "", "maturityDate", "totalAmount", "latestPrice", "name", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "logoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "getQuantity", "()I", "getMaturityDate", "getTotalAmount", "getLatestPrice", "getName", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getLogoUrl", "quantityString", "getQuantityString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSellReviewState {
    public static final int $stable = 0;
    private final AssetTypeEntity assetType;
    private final String instrumentId;
    private final String latestPrice;
    private final String logoUrl;
    private final String maturityDate;
    private final String name;
    private final String portfolioId;
    private final int quantity;
    private final String totalAmount;

    public ProductSellReviewState(String portfolioId, String instrumentId, int i, String maturityDate, String str, String str2, String name, AssetTypeEntity assetType, String str3) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(maturityDate, "maturityDate");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.quantity = i;
        this.maturityDate = maturityDate;
        this.totalAmount = str;
        this.latestPrice = str2;
        this.name = name;
        this.assetType = assetType;
        this.logoUrl = str3;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getMaturityDate() {
        return this.maturityDate;
    }

    public final String getTotalAmount() {
        return this.totalAmount;
    }

    public final String getLatestPrice() {
        return this.latestPrice;
    }

    public final String getName() {
        return this.name;
    }

    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getQuantityString() {
        return MfStringUtils.INSTANCE.formatBigDecimalToString(new BigDecimal(this.quantity));
    }
}
