package com.moneyfarm.sections.certificates.buy.quantity.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductPurchaseState.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001:\u0004FGHIB\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\t¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0006HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u00109\u001a\u00020\fHÆ\u0003J\t\u0010:\u001a\u00020\u000eHÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\u0011HÆ\u0003J\t\u0010=\u001a\u00020\u0013HÆ\u0003J\t\u0010>\u001a\u00020\u0015HÆ\u0003J\t\u0010?\u001a\u00020\u0015HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\tHÆ\u0003J\u0099\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\tHÆ\u0001J\u0013\u0010B\u001a\u00020\u00152\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020\u000eHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0016\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\t¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\t8F¢\u0006\u0006\u001a\u0004\b1\u0010\"R\u0011\u00102\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b3\u0010\u001c¨\u0006J"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState;", "", "portfolioId", "", "instrumentId", "pricePerUnit", "Ljava/math/BigDecimal;", "lotSize", "limits", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$TradingLimits;", "header", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$Header;", "quantity", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "inputMode", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputMode;", "inputState", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "allowInputSwitching", "", "hasLoadingError", "advisoryFees", "Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/LiveDataResult;Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$Header;ILjava/math/BigDecimal;Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputMode;Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;ZZLcom/moneyfarm/domain/entities/LiveDataResult;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "getPricePerUnit", "()Ljava/math/BigDecimal;", "getLotSize", "getLimits", "()Lcom/moneyfarm/domain/entities/LiveDataResult;", "getHeader", "()Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$Header;", "getQuantity", "()I", "getAmount", "getInputMode", "()Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputMode;", "getInputState", "()Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "getAllowInputSwitching", "()Z", "getHasLoadingError", "getAdvisoryFees", "totalAmount", "getTotalAmount", "inputLabel", "getInputLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "InputMode", "InputState", "TradingLimits", "Header", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductPurchaseState {
    public static final int $stable = 8;
    private final LiveDataResult<AdvisoryFeesEntity> advisoryFees;
    private final boolean allowInputSwitching;
    private final BigDecimal amount;
    private final boolean hasLoadingError;
    private final Header header;
    private final InputMode inputMode;
    private final InputState inputState;
    private final String instrumentId;
    private final LiveDataResult<TradingLimits> limits;
    private final BigDecimal lotSize;
    private final String portfolioId;
    private final BigDecimal pricePerUnit;
    private final int quantity;

    public static /* synthetic */ ProductPurchaseState copy$default(ProductPurchaseState productPurchaseState, String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, LiveDataResult liveDataResult, Header header, int i, BigDecimal bigDecimal3, InputMode inputMode, InputState inputState, boolean z, boolean z2, LiveDataResult liveDataResult2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = productPurchaseState.portfolioId;
        }
        return productPurchaseState.copy(str, (i2 & 2) != 0 ? productPurchaseState.instrumentId : str2, (i2 & 4) != 0 ? productPurchaseState.pricePerUnit : bigDecimal, (i2 & 8) != 0 ? productPurchaseState.lotSize : bigDecimal2, (i2 & 16) != 0 ? productPurchaseState.limits : liveDataResult, (i2 & 32) != 0 ? productPurchaseState.header : header, (i2 & 64) != 0 ? productPurchaseState.quantity : i, (i2 & 128) != 0 ? productPurchaseState.amount : bigDecimal3, (i2 & 256) != 0 ? productPurchaseState.inputMode : inputMode, (i2 & 512) != 0 ? productPurchaseState.inputState : inputState, (i2 & 1024) != 0 ? productPurchaseState.allowInputSwitching : z, (i2 & 2048) != 0 ? productPurchaseState.hasLoadingError : z2, (i2 & 4096) != 0 ? productPurchaseState.advisoryFees : liveDataResult2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component10, reason: from getter */
    public final InputState getInputState() {
        return this.inputState;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getAllowInputSwitching() {
        return this.allowInputSwitching;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getHasLoadingError() {
        return this.hasLoadingError;
    }

    public final LiveDataResult<AdvisoryFeesEntity> component13() {
        return this.advisoryFees;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component3, reason: from getter */
    public final BigDecimal getPricePerUnit() {
        return this.pricePerUnit;
    }

    /* renamed from: component4, reason: from getter */
    public final BigDecimal getLotSize() {
        return this.lotSize;
    }

    public final LiveDataResult<TradingLimits> component5() {
        return this.limits;
    }

    /* renamed from: component6, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* renamed from: component7, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* renamed from: component8, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component9, reason: from getter */
    public final InputMode getInputMode() {
        return this.inputMode;
    }

    public final ProductPurchaseState copy(String portfolioId, String instrumentId, BigDecimal pricePerUnit, BigDecimal lotSize, LiveDataResult<TradingLimits> limits, Header header, int quantity, BigDecimal amount, InputMode inputMode, InputState inputState, boolean allowInputSwitching, boolean hasLoadingError, LiveDataResult<AdvisoryFeesEntity> advisoryFees) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(lotSize, "lotSize");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(inputMode, "inputMode");
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        Intrinsics.checkNotNullParameter(advisoryFees, "advisoryFees");
        return new ProductPurchaseState(portfolioId, instrumentId, pricePerUnit, lotSize, limits, header, quantity, amount, inputMode, inputState, allowInputSwitching, hasLoadingError, advisoryFees);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductPurchaseState)) {
            return false;
        }
        ProductPurchaseState productPurchaseState = (ProductPurchaseState) other;
        return Intrinsics.areEqual(this.portfolioId, productPurchaseState.portfolioId) && Intrinsics.areEqual(this.instrumentId, productPurchaseState.instrumentId) && Intrinsics.areEqual(this.pricePerUnit, productPurchaseState.pricePerUnit) && Intrinsics.areEqual(this.lotSize, productPurchaseState.lotSize) && Intrinsics.areEqual(this.limits, productPurchaseState.limits) && Intrinsics.areEqual(this.header, productPurchaseState.header) && this.quantity == productPurchaseState.quantity && Intrinsics.areEqual(this.amount, productPurchaseState.amount) && this.inputMode == productPurchaseState.inputMode && Intrinsics.areEqual(this.inputState, productPurchaseState.inputState) && this.allowInputSwitching == productPurchaseState.allowInputSwitching && this.hasLoadingError == productPurchaseState.hasLoadingError && Intrinsics.areEqual(this.advisoryFees, productPurchaseState.advisoryFees);
    }

    public int hashCode() {
        int hashCode = ((((((this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode()) * 31) + this.pricePerUnit.hashCode()) * 31) + this.lotSize.hashCode()) * 31;
        LiveDataResult<TradingLimits> liveDataResult = this.limits;
        return ((((((((((((((((hashCode + (liveDataResult == null ? 0 : liveDataResult.hashCode())) * 31) + this.header.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.amount.hashCode()) * 31) + this.inputMode.hashCode()) * 31) + this.inputState.hashCode()) * 31) + Boolean.hashCode(this.allowInputSwitching)) * 31) + Boolean.hashCode(this.hasLoadingError)) * 31) + this.advisoryFees.hashCode();
    }

    public String toString() {
        return "ProductPurchaseState(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", pricePerUnit=" + this.pricePerUnit + ", lotSize=" + this.lotSize + ", limits=" + this.limits + ", header=" + this.header + ", quantity=" + this.quantity + ", amount=" + this.amount + ", inputMode=" + this.inputMode + ", inputState=" + this.inputState + ", allowInputSwitching=" + this.allowInputSwitching + ", hasLoadingError=" + this.hasLoadingError + ", advisoryFees=" + this.advisoryFees + ")";
    }

    public ProductPurchaseState(String portfolioId, String instrumentId, BigDecimal pricePerUnit, BigDecimal lotSize, LiveDataResult<TradingLimits> liveDataResult, Header header, int i, BigDecimal amount, InputMode inputMode, InputState inputState, boolean z, boolean z2, LiveDataResult<AdvisoryFeesEntity> advisoryFees) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(lotSize, "lotSize");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(inputMode, "inputMode");
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        Intrinsics.checkNotNullParameter(advisoryFees, "advisoryFees");
        this.portfolioId = portfolioId;
        this.instrumentId = instrumentId;
        this.pricePerUnit = pricePerUnit;
        this.lotSize = lotSize;
        this.limits = liveDataResult;
        this.header = header;
        this.quantity = i;
        this.amount = amount;
        this.inputMode = inputMode;
        this.inputState = inputState;
        this.allowInputSwitching = z;
        this.hasLoadingError = z2;
        this.advisoryFees = advisoryFees;
    }

    public /* synthetic */ ProductPurchaseState(String str, String str2, BigDecimal bigDecimal, BigDecimal bigDecimal2, LiveDataResult liveDataResult, Header header, int i, BigDecimal bigDecimal3, InputMode inputMode, InputState inputState, boolean z, boolean z2, LiveDataResult liveDataResult2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bigDecimal, bigDecimal2, liveDataResult, header, i, bigDecimal3, inputMode, inputState, z, (i2 & 2048) != 0 ? false : z2, liveDataResult2);
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final BigDecimal getPricePerUnit() {
        return this.pricePerUnit;
    }

    public final BigDecimal getLotSize() {
        return this.lotSize;
    }

    public final LiveDataResult<TradingLimits> getLimits() {
        return this.limits;
    }

    public final Header getHeader() {
        return this.header;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final BigDecimal getAmount() {
        return this.amount;
    }

    public final InputMode getInputMode() {
        return this.inputMode;
    }

    public final InputState getInputState() {
        return this.inputState;
    }

    public final boolean getAllowInputSwitching() {
        return this.allowInputSwitching;
    }

    public final boolean getHasLoadingError() {
        return this.hasLoadingError;
    }

    public final LiveDataResult<AdvisoryFeesEntity> getAdvisoryFees() {
        return this.advisoryFees;
    }

    public final LiveDataResult<BigDecimal> getTotalAmount() {
        LiveDataResult<AdvisoryFeesEntity> liveDataResult = this.advisoryFees;
        if (liveDataResult instanceof LiveDataResult.ErrorException) {
            return new LiveDataResult.ErrorException(((LiveDataResult.ErrorException) liveDataResult).getErr());
        }
        if (liveDataResult instanceof LiveDataResult.Failure) {
            return new LiveDataResult.Failure(((LiveDataResult.Failure) liveDataResult).getErr());
        }
        if (liveDataResult instanceof LiveDataResult.Loading) {
            LiveDataResult.Loading loading = (LiveDataResult.Loading) liveDataResult;
            return new LiveDataResult.Loading(loading.getLoading(), loading.getLoadingMessage());
        }
        if (liveDataResult instanceof LiveDataResult.Success) {
            AdvisoryFeesEntity advisoryFeesEntity = (AdvisoryFeesEntity) ((LiveDataResult.Success) liveDataResult).getData();
            BigDecimal bigDecimal = this.pricePerUnit;
            BigDecimal valueOf = BigDecimal.valueOf(this.quantity);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            BigDecimal multiply = bigDecimal.multiply(valueOf);
            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
            BigDecimal feeAmount = advisoryFeesEntity.getFeeAmount();
            if (feeAmount == null) {
                feeAmount = BigDecimal.valueOf(0L);
                Intrinsics.checkNotNullExpressionValue(feeAmount, "valueOf(...)");
            }
            BigDecimal add = multiply.add(feeAmount);
            Intrinsics.checkNotNullExpressionValue(add, "add(...)");
            return new LiveDataResult.Success(add);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String getInputLabel() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13156getCertificateBuyPageDetailsCertificateSegmentQuantityJxLJQgU(), new MfSParam[0]);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ProductPurchaseState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputMode;", "", "<init>", "(Ljava/lang/String;I)V", "QUANTITY", "AMOUNT", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class InputMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ InputMode[] $VALUES;
        public static final InputMode QUANTITY = new InputMode("QUANTITY", 0);
        public static final InputMode AMOUNT = new InputMode("AMOUNT", 1);

        private static final /* synthetic */ InputMode[] $values() {
            return new InputMode[]{QUANTITY, AMOUNT};
        }

        public static EnumEntries<InputMode> getEntries() {
            return $ENTRIES;
        }

        public static InputMode valueOf(String str) {
            return (InputMode) Enum.valueOf(InputMode.class, str);
        }

        public static InputMode[] values() {
            return (InputMode[]) $VALUES.clone();
        }

        private InputMode(String str, int i) {
        }

        static {
            InputMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: ProductPurchaseState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006\u0082\u0001\b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "", "isError", "", "<init>", "(Z)V", "()Z", "NoInput", "Valid", "BelowMinimumAmount", "NoAllowanceInsufficientRequirements", "AboveMaxAllowance", "NotEnoughCash", "InvalidMultiple", "LowQuantity", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$AboveMaxAllowance;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$BelowMinimumAmount;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$InvalidMultiple;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$LowQuantity;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$NoAllowanceInsufficientRequirements;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$NoInput;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$NotEnoughCash;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$Valid;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class InputState {
        public static final int $stable = 0;
        private final boolean isError;

        public /* synthetic */ InputState(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(z);
        }

        /* compiled from: ProductPurchaseState.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$NoInput;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NoInput extends InputState {
            public static final int $stable = 0;
            public static final NoInput INSTANCE = new NoInput();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoInput)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1315372145;
            }

            public String toString() {
                return "NoInput";
            }

            private NoInput() {
                super(false, null);
            }
        }

        private InputState(boolean z) {
            this.isError = z;
        }

        /* renamed from: isError, reason: from getter */
        public final boolean getIsError() {
            return this.isError;
        }

        /* compiled from: ProductPurchaseState.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$Valid;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Valid extends InputState {
            public static final int $stable = 0;
            public static final Valid INSTANCE = new Valid();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Valid)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -123972990;
            }

            public String toString() {
                return "Valid";
            }

            private Valid() {
                super(false, null);
            }
        }

        /* compiled from: ProductPurchaseState.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\n\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$BelowMinimumAmount;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "formattedValue", "", "<init>", "(Ljava/lang/String;)V", "getFormattedValue", "()Ljava/lang/String;", "errorMessageKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getErrorMessageKey-JxLJQgU", "Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class BelowMinimumAmount extends InputState {
            public static final int $stable = 0;
            private final String errorMessageKey;
            private final String formattedValue;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BelowMinimumAmount(String formattedValue) {
                super(true, null);
                Intrinsics.checkNotNullParameter(formattedValue, "formattedValue");
                this.formattedValue = formattedValue;
                this.errorMessageKey = MfSSmithersKey.INSTANCE.m13142xf4d116c0();
            }

            public final String getFormattedValue() {
                return this.formattedValue;
            }

            /* renamed from: getErrorMessageKey-JxLJQgU, reason: not valid java name and from getter */
            public final String getErrorMessageKey() {
                return this.errorMessageKey;
            }
        }

        /* compiled from: ProductPurchaseState.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$NoAllowanceInsufficientRequirements;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "<init>", "()V", "errorMessageKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getErrorMessageKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NoAllowanceInsufficientRequirements extends InputState {
            public static final int $stable = 0;
            public static final NoAllowanceInsufficientRequirements INSTANCE = new NoAllowanceInsufficientRequirements();
            private static final String errorMessageKey = MfSSmithersKey.INSTANCE.m13146xf650915();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoAllowanceInsufficientRequirements)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1721494192;
            }

            public String toString() {
                return "NoAllowanceInsufficientRequirements";
            }

            private NoAllowanceInsufficientRequirements() {
                super(true, null);
            }

            /* renamed from: getErrorMessageKey-JxLJQgU, reason: not valid java name */
            public final String m18411getErrorMessageKeyJxLJQgU() {
                return errorMessageKey;
            }
        }

        /* compiled from: ProductPurchaseState.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$AboveMaxAllowance;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "<init>", "()V", "errorMessageKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getErrorMessageKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class AboveMaxAllowance extends InputState {
            public static final int $stable = 0;
            public static final AboveMaxAllowance INSTANCE = new AboveMaxAllowance();
            private static final String errorMessageKey = MfSSmithersKey.INSTANCE.m13144xb3f3391a();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AboveMaxAllowance)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -2007105321;
            }

            public String toString() {
                return "AboveMaxAllowance";
            }

            private AboveMaxAllowance() {
                super(true, null);
            }

            /* renamed from: getErrorMessageKey-JxLJQgU, reason: not valid java name */
            public final String m18407getErrorMessageKeyJxLJQgU() {
                return errorMessageKey;
            }
        }

        /* compiled from: ProductPurchaseState.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$NotEnoughCash;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "<init>", "()V", "errorMessageKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getErrorMessageKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "errorCtaKey", "getErrorCtaKey-JxLJQgU", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NotEnoughCash extends InputState {
            public static final int $stable = 0;
            public static final NotEnoughCash INSTANCE = new NotEnoughCash();
            private static final String errorMessageKey = MfSSmithersKey.INSTANCE.m13141x2a965561();
            private static final String errorCtaKey = MfSSmithersKey.INSTANCE.m13140getCertificateBuyPageDetailsCertificateErrorAddFundsCtaJxLJQgU();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NotEnoughCash)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -813713284;
            }

            public String toString() {
                return "NotEnoughCash";
            }

            private NotEnoughCash() {
                super(true, null);
            }

            /* renamed from: getErrorMessageKey-JxLJQgU, reason: not valid java name */
            public final String m18413getErrorMessageKeyJxLJQgU() {
                return errorMessageKey;
            }

            /* renamed from: getErrorCtaKey-JxLJQgU, reason: not valid java name */
            public final String m18412getErrorCtaKeyJxLJQgU() {
                return errorCtaKey;
            }
        }

        /* compiled from: ProductPurchaseState.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$InvalidMultiple;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "lotSize", "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getLotSize", "()Ljava/math/BigDecimal;", "errorMessageKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getErrorMessageKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class InvalidMultiple extends InputState {
            public static final int $stable = 8;
            private final String errorMessageKey;
            private final BigDecimal lotSize;

            public static /* synthetic */ InvalidMultiple copy$default(InvalidMultiple invalidMultiple, BigDecimal bigDecimal, int i, Object obj) {
                if ((i & 1) != 0) {
                    bigDecimal = invalidMultiple.lotSize;
                }
                return invalidMultiple.copy(bigDecimal);
            }

            /* renamed from: component1, reason: from getter */
            public final BigDecimal getLotSize() {
                return this.lotSize;
            }

            public final InvalidMultiple copy(BigDecimal lotSize) {
                Intrinsics.checkNotNullParameter(lotSize, "lotSize");
                return new InvalidMultiple(lotSize);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InvalidMultiple) && Intrinsics.areEqual(this.lotSize, ((InvalidMultiple) other).lotSize);
            }

            public int hashCode() {
                return this.lotSize.hashCode();
            }

            public String toString() {
                return "InvalidMultiple(lotSize=" + this.lotSize + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InvalidMultiple(BigDecimal lotSize) {
                super(true, null);
                Intrinsics.checkNotNullParameter(lotSize, "lotSize");
                this.lotSize = lotSize;
                this.errorMessageKey = MfSSmithersKey.INSTANCE.m13145x99bf322b();
            }

            public final BigDecimal getLotSize() {
                return this.lotSize;
            }

            /* renamed from: getErrorMessageKey-JxLJQgU, reason: not valid java name and from getter */
            public final String getErrorMessageKey() {
                return this.errorMessageKey;
            }
        }

        /* compiled from: ProductPurchaseState.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState$LowQuantity;", "Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$InputState;", "<init>", "()V", "errorMessageKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "getErrorMessageKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class LowQuantity extends InputState {
            public static final int $stable = 0;
            public static final LowQuantity INSTANCE = new LowQuantity();
            private static final String errorMessageKey = MfSSmithersKey.INSTANCE.m13143xade9df6d();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LowQuantity)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 192880133;
            }

            public String toString() {
                return "LowQuantity";
            }

            private LowQuantity() {
                super(true, null);
            }

            /* renamed from: getErrorMessageKey-JxLJQgU, reason: not valid java name */
            public final String m18410getErrorMessageKeyJxLJQgU() {
                return errorMessageKey;
            }
        }
    }

    /* compiled from: ProductPurchaseState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$TradingLimits;", "", "availableCash", "Ljava/math/BigDecimal;", "minimumInvestmentQuantity", "maxAllowedInvestmentAmount", "maxSuitableInvestmentAmount", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getAvailableCash", "()Ljava/math/BigDecimal;", "getMinimumInvestmentQuantity", "getMaxAllowedInvestmentAmount", "getMaxSuitableInvestmentAmount", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class TradingLimits {
        public static final int $stable = 8;
        private final BigDecimal availableCash;
        private final BigDecimal maxAllowedInvestmentAmount;
        private final BigDecimal maxSuitableInvestmentAmount;
        private final BigDecimal minimumInvestmentQuantity;

        public static /* synthetic */ TradingLimits copy$default(TradingLimits tradingLimits, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, BigDecimal bigDecimal4, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = tradingLimits.availableCash;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = tradingLimits.minimumInvestmentQuantity;
            }
            if ((i & 4) != 0) {
                bigDecimal3 = tradingLimits.maxAllowedInvestmentAmount;
            }
            if ((i & 8) != 0) {
                bigDecimal4 = tradingLimits.maxSuitableInvestmentAmount;
            }
            return tradingLimits.copy(bigDecimal, bigDecimal2, bigDecimal3, bigDecimal4);
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getAvailableCash() {
            return this.availableCash;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getMinimumInvestmentQuantity() {
            return this.minimumInvestmentQuantity;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getMaxAllowedInvestmentAmount() {
            return this.maxAllowedInvestmentAmount;
        }

        /* renamed from: component4, reason: from getter */
        public final BigDecimal getMaxSuitableInvestmentAmount() {
            return this.maxSuitableInvestmentAmount;
        }

        public final TradingLimits copy(BigDecimal availableCash, BigDecimal minimumInvestmentQuantity, BigDecimal maxAllowedInvestmentAmount, BigDecimal maxSuitableInvestmentAmount) {
            Intrinsics.checkNotNullParameter(availableCash, "availableCash");
            Intrinsics.checkNotNullParameter(minimumInvestmentQuantity, "minimumInvestmentQuantity");
            Intrinsics.checkNotNullParameter(maxAllowedInvestmentAmount, "maxAllowedInvestmentAmount");
            Intrinsics.checkNotNullParameter(maxSuitableInvestmentAmount, "maxSuitableInvestmentAmount");
            return new TradingLimits(availableCash, minimumInvestmentQuantity, maxAllowedInvestmentAmount, maxSuitableInvestmentAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TradingLimits)) {
                return false;
            }
            TradingLimits tradingLimits = (TradingLimits) other;
            return Intrinsics.areEqual(this.availableCash, tradingLimits.availableCash) && Intrinsics.areEqual(this.minimumInvestmentQuantity, tradingLimits.minimumInvestmentQuantity) && Intrinsics.areEqual(this.maxAllowedInvestmentAmount, tradingLimits.maxAllowedInvestmentAmount) && Intrinsics.areEqual(this.maxSuitableInvestmentAmount, tradingLimits.maxSuitableInvestmentAmount);
        }

        public int hashCode() {
            return (((((this.availableCash.hashCode() * 31) + this.minimumInvestmentQuantity.hashCode()) * 31) + this.maxAllowedInvestmentAmount.hashCode()) * 31) + this.maxSuitableInvestmentAmount.hashCode();
        }

        public String toString() {
            return "TradingLimits(availableCash=" + this.availableCash + ", minimumInvestmentQuantity=" + this.minimumInvestmentQuantity + ", maxAllowedInvestmentAmount=" + this.maxAllowedInvestmentAmount + ", maxSuitableInvestmentAmount=" + this.maxSuitableInvestmentAmount + ")";
        }

        public TradingLimits(BigDecimal availableCash, BigDecimal minimumInvestmentQuantity, BigDecimal maxAllowedInvestmentAmount, BigDecimal maxSuitableInvestmentAmount) {
            Intrinsics.checkNotNullParameter(availableCash, "availableCash");
            Intrinsics.checkNotNullParameter(minimumInvestmentQuantity, "minimumInvestmentQuantity");
            Intrinsics.checkNotNullParameter(maxAllowedInvestmentAmount, "maxAllowedInvestmentAmount");
            Intrinsics.checkNotNullParameter(maxSuitableInvestmentAmount, "maxSuitableInvestmentAmount");
            this.availableCash = availableCash;
            this.minimumInvestmentQuantity = minimumInvestmentQuantity;
            this.maxAllowedInvestmentAmount = maxAllowedInvestmentAmount;
            this.maxSuitableInvestmentAmount = maxSuitableInvestmentAmount;
        }

        public final BigDecimal getAvailableCash() {
            return this.availableCash;
        }

        public final BigDecimal getMaxAllowedInvestmentAmount() {
            return this.maxAllowedInvestmentAmount;
        }

        public final BigDecimal getMaxSuitableInvestmentAmount() {
            return this.maxSuitableInvestmentAmount;
        }

        public final BigDecimal getMinimumInvestmentQuantity() {
            return this.minimumInvestmentQuantity;
        }
    }

    /* compiled from: ProductPurchaseState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/quantity/models/ProductPurchaseState$Header;", "", "name", "", "subTitle", "logoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getSubTitle", "getLogoUrl", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header {
        public static final int $stable = 0;
        private final String logoUrl;
        private final String name;
        private final String subTitle;

        public static /* synthetic */ Header copy$default(Header header, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = header.name;
            }
            if ((i & 2) != 0) {
                str2 = header.subTitle;
            }
            if ((i & 4) != 0) {
                str3 = header.logoUrl;
            }
            return header.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSubTitle() {
            return this.subTitle;
        }

        /* renamed from: component3, reason: from getter */
        public final String getLogoUrl() {
            return this.logoUrl;
        }

        public final Header copy(String name, String subTitle, String logoUrl) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            return new Header(name, subTitle, logoUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.name, header.name) && Intrinsics.areEqual(this.subTitle, header.subTitle) && Intrinsics.areEqual(this.logoUrl, header.logoUrl);
        }

        public int hashCode() {
            int hashCode = ((this.name.hashCode() * 31) + this.subTitle.hashCode()) * 31;
            String str = this.logoUrl;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Header(name=" + this.name + ", subTitle=" + this.subTitle + ", logoUrl=" + this.logoUrl + ")";
        }

        public Header(String name, String subTitle, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            this.name = name;
            this.subTitle = subTitle;
            this.logoUrl = str;
        }

        public final String getLogoUrl() {
            return this.logoUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }
    }
}
