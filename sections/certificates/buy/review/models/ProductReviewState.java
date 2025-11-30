package com.moneyfarm.sections.certificates.buy.review.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductReviewState.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\bA\b\u0087\b\u0018\u00002\u00020\u0001:\u0001XB¥\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010#J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010F\u001a\u00020\fHÆ\u0003J\t\u0010G\u001a\u00020\u000eHÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\fHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0002\u00104J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0018HÆ\u0003J\t\u0010Q\u001a\u00020\u0018HÆ\u0003JÎ\u0001\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u0018HÆ\u0001¢\u0006\u0002\u0010SJ\u0013\u0010T\u001a\u00020\u00182\b\u0010U\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010V\u001a\u00020\fHÖ\u0001J\t\u0010W\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\n\n\u0002\u00105\u001a\u0004\b\u0017\u00104R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001fR\u0011\u0010\u001a\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u00107R\u0011\u0010\u001b\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u00107R\u0011\u00108\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b9\u0010+R\u0011\u0010:\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b;\u0010+R\u0011\u0010<\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0011\u0010?\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b?\u00107¨\u0006Y"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState;", "", "portfolioId", "", "assetTypeEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "nominalAmount", "", "instrumentId", "name", "logoUrl", "quantity", "", "pricePerUnit", "Ljava/math/BigDecimal;", "pricePerUnitFormatted", "issuerFormattedDate", "maturityFormattedDate", "timeHorizonInYears", "certificateOutcomeContent", "Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState$OutComeContent;", "advisoryFees", "Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;", "isComplexProductRiskNoticeChecked", "", "kiidUrl", "isTimeHorizonNoticeChecked", "isLoading", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState$OutComeContent;Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;Ljava/lang/Boolean;Ljava/lang/String;ZZ)V", "getPortfolioId", "()Ljava/lang/String;", "getAssetTypeEntity", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getNominalAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getInstrumentId", "getName", "getLogoUrl", "getQuantity", "()I", "getPricePerUnit", "()Ljava/math/BigDecimal;", "getPricePerUnitFormatted", "getIssuerFormattedDate", "getMaturityFormattedDate", "getTimeHorizonInYears", "getCertificateOutcomeContent", "()Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState$OutComeContent;", "getAdvisoryFees", "()Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getKiidUrl", "()Z", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "getAmount", "totalCost", "getTotalCost", "tradingRequestQuantity", "getTradingRequestQuantity", "()D", "isConfirmEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/math/BigDecimal;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState$OutComeContent;Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;Ljava/lang/Boolean;Ljava/lang/String;ZZ)Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "OutComeContent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductReviewState {
    public static final int $stable = 8;
    private final AdvisoryFeesEntity advisoryFees;
    private final AssetTypeEntity assetTypeEntity;
    private final OutComeContent certificateOutcomeContent;
    private final String instrumentId;
    private final Boolean isComplexProductRiskNoticeChecked;
    private final boolean isLoading;
    private final boolean isTimeHorizonNoticeChecked;
    private final String issuerFormattedDate;
    private final String kiidUrl;
    private final String logoUrl;
    private final String maturityFormattedDate;
    private final String name;
    private final Double nominalAmount;
    private final String portfolioId;
    private final BigDecimal pricePerUnit;
    private final String pricePerUnitFormatted;
    private final int quantity;
    private final int timeHorizonInYears;

    /* compiled from: ProductReviewState.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AssetTypeEntity.values().length];
            try {
                iArr[AssetTypeEntity.BOND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AssetTypeEntity.CERTIFICATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AssetTypeEntity.ETF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AssetTypeEntity.RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AssetTypeEntity.STOCK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ ProductReviewState copy$default(ProductReviewState productReviewState, String str, AssetTypeEntity assetTypeEntity, Double d, String str2, String str3, String str4, int i, BigDecimal bigDecimal, String str5, String str6, String str7, int i2, OutComeContent outComeContent, AdvisoryFeesEntity advisoryFeesEntity, Boolean bool, String str8, boolean z, boolean z2, int i3, Object obj) {
        boolean z3;
        boolean z4;
        String str9 = (i3 & 1) != 0 ? productReviewState.portfolioId : str;
        AssetTypeEntity assetTypeEntity2 = (i3 & 2) != 0 ? productReviewState.assetTypeEntity : assetTypeEntity;
        Double d2 = (i3 & 4) != 0 ? productReviewState.nominalAmount : d;
        String str10 = (i3 & 8) != 0 ? productReviewState.instrumentId : str2;
        String str11 = (i3 & 16) != 0 ? productReviewState.name : str3;
        String str12 = (i3 & 32) != 0 ? productReviewState.logoUrl : str4;
        int i4 = (i3 & 64) != 0 ? productReviewState.quantity : i;
        BigDecimal bigDecimal2 = (i3 & 128) != 0 ? productReviewState.pricePerUnit : bigDecimal;
        String str13 = (i3 & 256) != 0 ? productReviewState.pricePerUnitFormatted : str5;
        String str14 = (i3 & 512) != 0 ? productReviewState.issuerFormattedDate : str6;
        String str15 = (i3 & 1024) != 0 ? productReviewState.maturityFormattedDate : str7;
        int i5 = (i3 & 2048) != 0 ? productReviewState.timeHorizonInYears : i2;
        OutComeContent outComeContent2 = (i3 & 4096) != 0 ? productReviewState.certificateOutcomeContent : outComeContent;
        AdvisoryFeesEntity advisoryFeesEntity2 = (i3 & 8192) != 0 ? productReviewState.advisoryFees : advisoryFeesEntity;
        String str16 = str9;
        Boolean bool2 = (i3 & 16384) != 0 ? productReviewState.isComplexProductRiskNoticeChecked : bool;
        String str17 = (i3 & 32768) != 0 ? productReviewState.kiidUrl : str8;
        boolean z5 = (i3 & 65536) != 0 ? productReviewState.isTimeHorizonNoticeChecked : z;
        if ((i3 & 131072) != 0) {
            z4 = z5;
            z3 = productReviewState.isLoading;
        } else {
            z3 = z2;
            z4 = z5;
        }
        return productReviewState.copy(str16, assetTypeEntity2, d2, str10, str11, str12, i4, bigDecimal2, str13, str14, str15, i5, outComeContent2, advisoryFeesEntity2, bool2, str17, z4, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getIssuerFormattedDate() {
        return this.issuerFormattedDate;
    }

    /* renamed from: component11, reason: from getter */
    public final String getMaturityFormattedDate() {
        return this.maturityFormattedDate;
    }

    /* renamed from: component12, reason: from getter */
    public final int getTimeHorizonInYears() {
        return this.timeHorizonInYears;
    }

    /* renamed from: component13, reason: from getter */
    public final OutComeContent getCertificateOutcomeContent() {
        return this.certificateOutcomeContent;
    }

    /* renamed from: component14, reason: from getter */
    public final AdvisoryFeesEntity getAdvisoryFees() {
        return this.advisoryFees;
    }

    /* renamed from: component15, reason: from getter */
    public final Boolean getIsComplexProductRiskNoticeChecked() {
        return this.isComplexProductRiskNoticeChecked;
    }

    /* renamed from: component16, reason: from getter */
    public final String getKiidUrl() {
        return this.kiidUrl;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getIsTimeHorizonNoticeChecked() {
        return this.isTimeHorizonNoticeChecked;
    }

    /* renamed from: component18, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component2, reason: from getter */
    public final AssetTypeEntity getAssetTypeEntity() {
        return this.assetTypeEntity;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getNominalAmount() {
        return this.nominalAmount;
    }

    /* renamed from: component4, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLogoUrl() {
        return this.logoUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* renamed from: component8, reason: from getter */
    public final BigDecimal getPricePerUnit() {
        return this.pricePerUnit;
    }

    /* renamed from: component9, reason: from getter */
    public final String getPricePerUnitFormatted() {
        return this.pricePerUnitFormatted;
    }

    public final ProductReviewState copy(String portfolioId, AssetTypeEntity assetTypeEntity, Double nominalAmount, String instrumentId, String name, String logoUrl, int quantity, BigDecimal pricePerUnit, String pricePerUnitFormatted, String issuerFormattedDate, String maturityFormattedDate, int timeHorizonInYears, OutComeContent certificateOutcomeContent, AdvisoryFeesEntity advisoryFees, Boolean isComplexProductRiskNoticeChecked, String kiidUrl, boolean isTimeHorizonNoticeChecked, boolean isLoading) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(assetTypeEntity, "assetTypeEntity");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(pricePerUnitFormatted, "pricePerUnitFormatted");
        Intrinsics.checkNotNullParameter(issuerFormattedDate, "issuerFormattedDate");
        Intrinsics.checkNotNullParameter(maturityFormattedDate, "maturityFormattedDate");
        return new ProductReviewState(portfolioId, assetTypeEntity, nominalAmount, instrumentId, name, logoUrl, quantity, pricePerUnit, pricePerUnitFormatted, issuerFormattedDate, maturityFormattedDate, timeHorizonInYears, certificateOutcomeContent, advisoryFees, isComplexProductRiskNoticeChecked, kiidUrl, isTimeHorizonNoticeChecked, isLoading);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductReviewState)) {
            return false;
        }
        ProductReviewState productReviewState = (ProductReviewState) other;
        return Intrinsics.areEqual(this.portfolioId, productReviewState.portfolioId) && this.assetTypeEntity == productReviewState.assetTypeEntity && Intrinsics.areEqual((Object) this.nominalAmount, (Object) productReviewState.nominalAmount) && Intrinsics.areEqual(this.instrumentId, productReviewState.instrumentId) && Intrinsics.areEqual(this.name, productReviewState.name) && Intrinsics.areEqual(this.logoUrl, productReviewState.logoUrl) && this.quantity == productReviewState.quantity && Intrinsics.areEqual(this.pricePerUnit, productReviewState.pricePerUnit) && Intrinsics.areEqual(this.pricePerUnitFormatted, productReviewState.pricePerUnitFormatted) && Intrinsics.areEqual(this.issuerFormattedDate, productReviewState.issuerFormattedDate) && Intrinsics.areEqual(this.maturityFormattedDate, productReviewState.maturityFormattedDate) && this.timeHorizonInYears == productReviewState.timeHorizonInYears && Intrinsics.areEqual(this.certificateOutcomeContent, productReviewState.certificateOutcomeContent) && Intrinsics.areEqual(this.advisoryFees, productReviewState.advisoryFees) && Intrinsics.areEqual(this.isComplexProductRiskNoticeChecked, productReviewState.isComplexProductRiskNoticeChecked) && Intrinsics.areEqual(this.kiidUrl, productReviewState.kiidUrl) && this.isTimeHorizonNoticeChecked == productReviewState.isTimeHorizonNoticeChecked && this.isLoading == productReviewState.isLoading;
    }

    public int hashCode() {
        int hashCode = ((this.portfolioId.hashCode() * 31) + this.assetTypeEntity.hashCode()) * 31;
        Double d = this.nominalAmount;
        int hashCode2 = (((((hashCode + (d == null ? 0 : d.hashCode())) * 31) + this.instrumentId.hashCode()) * 31) + this.name.hashCode()) * 31;
        String str = this.logoUrl;
        int hashCode3 = (((((((((((((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.quantity)) * 31) + this.pricePerUnit.hashCode()) * 31) + this.pricePerUnitFormatted.hashCode()) * 31) + this.issuerFormattedDate.hashCode()) * 31) + this.maturityFormattedDate.hashCode()) * 31) + Integer.hashCode(this.timeHorizonInYears)) * 31;
        OutComeContent outComeContent = this.certificateOutcomeContent;
        int hashCode4 = (hashCode3 + (outComeContent == null ? 0 : outComeContent.hashCode())) * 31;
        AdvisoryFeesEntity advisoryFeesEntity = this.advisoryFees;
        int hashCode5 = (hashCode4 + (advisoryFeesEntity == null ? 0 : advisoryFeesEntity.hashCode())) * 31;
        Boolean bool = this.isComplexProductRiskNoticeChecked;
        int hashCode6 = (hashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.kiidUrl;
        return ((((hashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isTimeHorizonNoticeChecked)) * 31) + Boolean.hashCode(this.isLoading);
    }

    public String toString() {
        return "ProductReviewState(portfolioId=" + this.portfolioId + ", assetTypeEntity=" + this.assetTypeEntity + ", nominalAmount=" + this.nominalAmount + ", instrumentId=" + this.instrumentId + ", name=" + this.name + ", logoUrl=" + this.logoUrl + ", quantity=" + this.quantity + ", pricePerUnit=" + this.pricePerUnit + ", pricePerUnitFormatted=" + this.pricePerUnitFormatted + ", issuerFormattedDate=" + this.issuerFormattedDate + ", maturityFormattedDate=" + this.maturityFormattedDate + ", timeHorizonInYears=" + this.timeHorizonInYears + ", certificateOutcomeContent=" + this.certificateOutcomeContent + ", advisoryFees=" + this.advisoryFees + ", isComplexProductRiskNoticeChecked=" + this.isComplexProductRiskNoticeChecked + ", kiidUrl=" + this.kiidUrl + ", isTimeHorizonNoticeChecked=" + this.isTimeHorizonNoticeChecked + ", isLoading=" + this.isLoading + ")";
    }

    public ProductReviewState(String portfolioId, AssetTypeEntity assetTypeEntity, Double d, String instrumentId, String name, String str, int i, BigDecimal pricePerUnit, String pricePerUnitFormatted, String issuerFormattedDate, String maturityFormattedDate, int i2, OutComeContent outComeContent, AdvisoryFeesEntity advisoryFeesEntity, Boolean bool, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(assetTypeEntity, "assetTypeEntity");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(pricePerUnitFormatted, "pricePerUnitFormatted");
        Intrinsics.checkNotNullParameter(issuerFormattedDate, "issuerFormattedDate");
        Intrinsics.checkNotNullParameter(maturityFormattedDate, "maturityFormattedDate");
        this.portfolioId = portfolioId;
        this.assetTypeEntity = assetTypeEntity;
        this.nominalAmount = d;
        this.instrumentId = instrumentId;
        this.name = name;
        this.logoUrl = str;
        this.quantity = i;
        this.pricePerUnit = pricePerUnit;
        this.pricePerUnitFormatted = pricePerUnitFormatted;
        this.issuerFormattedDate = issuerFormattedDate;
        this.maturityFormattedDate = maturityFormattedDate;
        this.timeHorizonInYears = i2;
        this.certificateOutcomeContent = outComeContent;
        this.advisoryFees = advisoryFeesEntity;
        this.isComplexProductRiskNoticeChecked = bool;
        this.kiidUrl = str2;
        this.isTimeHorizonNoticeChecked = z;
        this.isLoading = z2;
    }

    public /* synthetic */ ProductReviewState(String str, AssetTypeEntity assetTypeEntity, Double d, String str2, String str3, String str4, int i, BigDecimal bigDecimal, String str5, String str6, String str7, int i2, OutComeContent outComeContent, AdvisoryFeesEntity advisoryFeesEntity, Boolean bool, String str8, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, assetTypeEntity, d, str2, str3, str4, i, bigDecimal, str5, str6, str7, i2, outComeContent, advisoryFeesEntity, bool, str8, z, (i3 & 131072) != 0 ? false : z2);
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final AssetTypeEntity getAssetTypeEntity() {
        return this.assetTypeEntity;
    }

    public final Double getNominalAmount() {
        return this.nominalAmount;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final BigDecimal getPricePerUnit() {
        return this.pricePerUnit;
    }

    public final String getPricePerUnitFormatted() {
        return this.pricePerUnitFormatted;
    }

    public final String getIssuerFormattedDate() {
        return this.issuerFormattedDate;
    }

    public final String getMaturityFormattedDate() {
        return this.maturityFormattedDate;
    }

    public final int getTimeHorizonInYears() {
        return this.timeHorizonInYears;
    }

    public final OutComeContent getCertificateOutcomeContent() {
        return this.certificateOutcomeContent;
    }

    public final AdvisoryFeesEntity getAdvisoryFees() {
        return this.advisoryFees;
    }

    public final Boolean isComplexProductRiskNoticeChecked() {
        return this.isComplexProductRiskNoticeChecked;
    }

    public final String getKiidUrl() {
        return this.kiidUrl;
    }

    public final boolean isTimeHorizonNoticeChecked() {
        return this.isTimeHorizonNoticeChecked;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final BigDecimal getAmount() {
        BigDecimal bigDecimal = this.pricePerUnit;
        BigDecimal valueOf = BigDecimal.valueOf(this.quantity);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        BigDecimal multiply = bigDecimal.multiply(valueOf);
        Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
        return multiply;
    }

    public final BigDecimal getTotalCost() {
        BigDecimal bigDecimal;
        BigDecimal amount = getAmount();
        AdvisoryFeesEntity advisoryFeesEntity = this.advisoryFees;
        if (advisoryFeesEntity == null || (bigDecimal = advisoryFeesEntity.getFeeAmount()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(bigDecimal);
        BigDecimal add = amount.add(bigDecimal);
        Intrinsics.checkNotNullExpressionValue(add, "add(...)");
        return add;
    }

    public final double getTradingRequestQuantity() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.assetTypeEntity.ordinal()]) {
            case 1:
            case 2:
                return this.quantity;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                throw new IllegalStateException("This flow doesn't support these instruments");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isConfirmEnabled() {
        if (!this.isTimeHorizonNoticeChecked) {
            return false;
        }
        Boolean bool = this.isComplexProductRiskNoticeChecked;
        return bool != null ? bool.booleanValue() : true;
    }

    /* compiled from: ProductReviewState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState$OutComeContent;", "", "label", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class OutComeContent {
        public static final int $stable = 0;
        private final String label;
        private final String value;

        public OutComeContent(String label, String value) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(value, "value");
            this.label = label;
            this.value = value;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getValue() {
            return this.value;
        }
    }
}
