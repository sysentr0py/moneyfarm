package com.moneyfarm.sections.certificates.sell.quantity.models;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSellState.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001:\u00043456BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\u000fHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0012HÆ\u0003Jc\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u0010/\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u000bHÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState;", "", "isLoading", "", "portfolioId", "", "product", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Certificate;", "header", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Header;", "quantity", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "inputState", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState;", "hasLoadingError", "info", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Info;", "<init>", "(ZLjava/lang/String;Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Certificate;Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Header;ILjava/math/BigDecimal;Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState;ZLcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Info;)V", "()Z", "getPortfolioId", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Certificate;", "getHeader", "()Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Header;", "getQuantity", "()I", "getAmount", "()Ljava/math/BigDecimal;", "getInputState", "()Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState;", "getHasLoadingError", "getInfo", "()Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Info;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "Certificate", "InputState", "Header", "Info", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductSellState {
    public static final int $stable = 8;
    private final BigDecimal amount;
    private final boolean hasLoadingError;
    private final Header header;
    private final Info info;
    private final InputState inputState;
    private final boolean isLoading;
    private final String portfolioId;
    private final Certificate product;
    private final int quantity;

    public static /* synthetic */ ProductSellState copy$default(ProductSellState productSellState, boolean z, String str, Certificate certificate, Header header, int i, BigDecimal bigDecimal, InputState inputState, boolean z2, Info info, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = productSellState.isLoading;
        }
        if ((i2 & 2) != 0) {
            str = productSellState.portfolioId;
        }
        if ((i2 & 4) != 0) {
            certificate = productSellState.product;
        }
        if ((i2 & 8) != 0) {
            header = productSellState.header;
        }
        if ((i2 & 16) != 0) {
            i = productSellState.quantity;
        }
        if ((i2 & 32) != 0) {
            bigDecimal = productSellState.amount;
        }
        if ((i2 & 64) != 0) {
            inputState = productSellState.inputState;
        }
        if ((i2 & 128) != 0) {
            z2 = productSellState.hasLoadingError;
        }
        if ((i2 & 256) != 0) {
            info = productSellState.info;
        }
        boolean z3 = z2;
        Info info2 = info;
        BigDecimal bigDecimal2 = bigDecimal;
        InputState inputState2 = inputState;
        int i3 = i;
        Certificate certificate2 = certificate;
        return productSellState.copy(z, str, certificate2, header, i3, bigDecimal2, inputState2, z3, info2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    /* renamed from: component3, reason: from getter */
    public final Certificate getProduct() {
        return this.product;
    }

    /* renamed from: component4, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    /* renamed from: component5, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* renamed from: component6, reason: from getter */
    public final BigDecimal getAmount() {
        return this.amount;
    }

    /* renamed from: component7, reason: from getter */
    public final InputState getInputState() {
        return this.inputState;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getHasLoadingError() {
        return this.hasLoadingError;
    }

    /* renamed from: component9, reason: from getter */
    public final Info getInfo() {
        return this.info;
    }

    public final ProductSellState copy(boolean isLoading, String portfolioId, Certificate product, Header header, int quantity, BigDecimal amount, InputState inputState, boolean hasLoadingError, Info info) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        Intrinsics.checkNotNullParameter(info, "info");
        return new ProductSellState(isLoading, portfolioId, product, header, quantity, amount, inputState, hasLoadingError, info);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSellState)) {
            return false;
        }
        ProductSellState productSellState = (ProductSellState) other;
        return this.isLoading == productSellState.isLoading && Intrinsics.areEqual(this.portfolioId, productSellState.portfolioId) && Intrinsics.areEqual(this.product, productSellState.product) && Intrinsics.areEqual(this.header, productSellState.header) && this.quantity == productSellState.quantity && Intrinsics.areEqual(this.amount, productSellState.amount) && Intrinsics.areEqual(this.inputState, productSellState.inputState) && this.hasLoadingError == productSellState.hasLoadingError && Intrinsics.areEqual(this.info, productSellState.info);
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.isLoading) * 31) + this.portfolioId.hashCode()) * 31) + this.product.hashCode()) * 31) + this.header.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.amount.hashCode()) * 31) + this.inputState.hashCode()) * 31) + Boolean.hashCode(this.hasLoadingError)) * 31) + this.info.hashCode();
    }

    public String toString() {
        return "ProductSellState(isLoading=" + this.isLoading + ", portfolioId=" + this.portfolioId + ", product=" + this.product + ", header=" + this.header + ", quantity=" + this.quantity + ", amount=" + this.amount + ", inputState=" + this.inputState + ", hasLoadingError=" + this.hasLoadingError + ", info=" + this.info + ")";
    }

    public ProductSellState(boolean z, String portfolioId, Certificate product, Header header, int i, BigDecimal amount, InputState inputState, boolean z2, Info info) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(inputState, "inputState");
        Intrinsics.checkNotNullParameter(info, "info");
        this.isLoading = z;
        this.portfolioId = portfolioId;
        this.product = product;
        this.header = header;
        this.quantity = i;
        this.amount = amount;
        this.inputState = inputState;
        this.hasLoadingError = z2;
        this.info = info;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ ProductSellState(boolean z, String str, Certificate certificate, Header header, int i, BigDecimal bigDecimal, InputState inputState, boolean z2, Info info, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, certificate, header, i, bigDecimal, inputState, r10, r11);
        Info info2;
        boolean z3;
        z = (i2 & 1) != 0 ? false : z;
        if ((i2 & 128) != 0) {
            info2 = info;
            z3 = false;
        } else {
            info2 = info;
            z3 = z2;
        }
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final Certificate getProduct() {
        return this.product;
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

    public final InputState getInputState() {
        return this.inputState;
    }

    public final boolean getHasLoadingError() {
        return this.hasLoadingError;
    }

    public final Info getInfo() {
        return this.info;
    }

    /* compiled from: ProductSellState.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Certificate;", "", "id", "", "lotSize", "Ljava/math/BigDecimal;", "pricePerUnit", "maxAmount", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getId", "()Ljava/lang/String;", "getLotSize", "()Ljava/math/BigDecimal;", "getPricePerUnit", "getMaxAmount", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Certificate {
        public static final int $stable = 8;
        private final String id;
        private final BigDecimal lotSize;
        private final BigDecimal maxAmount;
        private final BigDecimal pricePerUnit;

        public static /* synthetic */ Certificate copy$default(Certificate certificate, String str, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = certificate.id;
            }
            if ((i & 2) != 0) {
                bigDecimal = certificate.lotSize;
            }
            if ((i & 4) != 0) {
                bigDecimal2 = certificate.pricePerUnit;
            }
            if ((i & 8) != 0) {
                bigDecimal3 = certificate.maxAmount;
            }
            return certificate.copy(str, bigDecimal, bigDecimal2, bigDecimal3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getLotSize() {
            return this.lotSize;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getPricePerUnit() {
            return this.pricePerUnit;
        }

        /* renamed from: component4, reason: from getter */
        public final BigDecimal getMaxAmount() {
            return this.maxAmount;
        }

        public final Certificate copy(String id, BigDecimal lotSize, BigDecimal pricePerUnit, BigDecimal maxAmount) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
            Intrinsics.checkNotNullParameter(maxAmount, "maxAmount");
            return new Certificate(id, lotSize, pricePerUnit, maxAmount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Certificate)) {
                return false;
            }
            Certificate certificate = (Certificate) other;
            return Intrinsics.areEqual(this.id, certificate.id) && Intrinsics.areEqual(this.lotSize, certificate.lotSize) && Intrinsics.areEqual(this.pricePerUnit, certificate.pricePerUnit) && Intrinsics.areEqual(this.maxAmount, certificate.maxAmount);
        }

        public int hashCode() {
            int hashCode = this.id.hashCode() * 31;
            BigDecimal bigDecimal = this.lotSize;
            return ((((hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.pricePerUnit.hashCode()) * 31) + this.maxAmount.hashCode();
        }

        public String toString() {
            return "Certificate(id=" + this.id + ", lotSize=" + this.lotSize + ", pricePerUnit=" + this.pricePerUnit + ", maxAmount=" + this.maxAmount + ")";
        }

        public Certificate(String id, BigDecimal bigDecimal, BigDecimal pricePerUnit, BigDecimal maxAmount) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
            Intrinsics.checkNotNullParameter(maxAmount, "maxAmount");
            this.id = id;
            this.lotSize = bigDecimal;
            this.pricePerUnit = pricePerUnit;
            this.maxAmount = maxAmount;
        }

        public final String getId() {
            return this.id;
        }

        public final BigDecimal getLotSize() {
            return this.lotSize;
        }

        public final BigDecimal getMaxAmount() {
            return this.maxAmount;
        }

        public final BigDecimal getPricePerUnit() {
            return this.pricePerUnit;
        }
    }

    /* compiled from: ProductSellState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState;", "", "<init>", "()V", "errorMessage", "", "getErrorMessage", "(Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "NoInput", "Valid", "AboveAvailable", "InvalidMultiple", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState$AboveAvailable;", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState$InvalidMultiple;", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState$NoInput;", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState$Valid;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class InputState {
        public static final int $stable = 0;

        public /* synthetic */ InputState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public String getErrorMessage(Composer composer, int i) {
            composer.startReplaceGroup(373221055);
            ComposerKt.sourceInformation(composer, "C(<get-errorMessage>):ProductSellState.kt#gc9ybc");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(373221055, i, -1, "com.moneyfarm.sections.certificates.sell.quantity.models.ProductSellState.InputState.<get-errorMessage> (ProductSellState.kt:26)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return null;
        }

        private InputState() {
        }

        /* compiled from: ProductSellState.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState$NoInput;", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
                return -1019965446;
            }

            public String toString() {
                return "NoInput";
            }

            private NoInput() {
                super(null);
            }
        }

        /* compiled from: ProductSellState.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState$Valid;", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
                return -101319251;
            }

            public String toString() {
                return "Valid";
            }

            private Valid() {
                super(null);
            }
        }

        /* compiled from: ProductSellState.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState$AboveAvailable;", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState;", "<init>", "()V", "errorMessage", "", "getErrorMessage", "(Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class AboveAvailable extends InputState {
            public static final int $stable = 0;
            public static final AboveAvailable INSTANCE = new AboveAvailable();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AboveAvailable)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1645785371;
            }

            public String toString() {
                return "AboveAvailable";
            }

            private AboveAvailable() {
                super(null);
            }

            @Override // com.moneyfarm.sections.certificates.sell.quantity.models.ProductSellState.InputState
            public String getErrorMessage(Composer composer, int i) {
                composer.startReplaceGroup(-292721219);
                ComposerKt.sourceInformation(composer, "C(<get-errorMessage>)35@1160L7:ProductSellState.kt#gc9ybc");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-292721219, i, -1, "com.moneyfarm.sections.certificates.sell.quantity.models.ProductSellState.InputState.AboveAvailable.<get-errorMessage> (ProductSellState.kt:35)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13196getCertificateSellPageAmountErrorNotEnoughMessageJxLJQgU(), new MfSParam[0]);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return mo10998smithersCeaDx_A;
            }
        }

        /* compiled from: ProductSellState.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState$InvalidMultiple;", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$InputState;", "lotSize", "Ljava/math/BigDecimal;", "<init>", "(Ljava/math/BigDecimal;)V", "getLotSize", "()Ljava/math/BigDecimal;", "errorMessage", "", "getErrorMessage", "(Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class InvalidMultiple extends InputState {
            public static final int $stable = 8;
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
                super(null);
                Intrinsics.checkNotNullParameter(lotSize, "lotSize");
                this.lotSize = lotSize;
            }

            public final BigDecimal getLotSize() {
                return this.lotSize;
            }

            @Override // com.moneyfarm.sections.certificates.sell.quantity.models.ProductSellState.InputState
            public String getErrorMessage(Composer composer, int i) {
                composer.startReplaceGroup(-1091698526);
                ComposerKt.sourceInformation(composer, "C(<get-errorMessage>)40@1424L7:ProductSellState.kt#gc9ybc");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1091698526, i, -1, "com.moneyfarm.sections.certificates.sell.quantity.models.ProductSellState.InputState.InvalidMultiple.<get-errorMessage> (ProductSellState.kt:40)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13195getCertificateSellPageAmountErrorMultipleValueMessageJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.INSTANCE.formatBigDecimalToString(this.lotSize)));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return mo10998smithersCeaDx_A;
            }
        }
    }

    /* compiled from: ProductSellState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J?\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Header;", "", "name", "", "subTitle", "logoUrl", "price", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;)V", "getName", "()Ljava/lang/String;", "getSubTitle", "getLogoUrl", "getPrice", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header {
        public static final int $stable = 0;
        private final AssetTypeEntity assetType;
        private final String logoUrl;
        private final String name;
        private final String price;
        private final String subTitle;

        public static /* synthetic */ Header copy$default(Header header, String str, String str2, String str3, String str4, AssetTypeEntity assetTypeEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                str = header.name;
            }
            if ((i & 2) != 0) {
                str2 = header.subTitle;
            }
            if ((i & 4) != 0) {
                str3 = header.logoUrl;
            }
            if ((i & 8) != 0) {
                str4 = header.price;
            }
            if ((i & 16) != 0) {
                assetTypeEntity = header.assetType;
            }
            AssetTypeEntity assetTypeEntity2 = assetTypeEntity;
            String str5 = str3;
            return header.copy(str, str2, str5, str4, assetTypeEntity2);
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

        /* renamed from: component4, reason: from getter */
        public final String getPrice() {
            return this.price;
        }

        /* renamed from: component5, reason: from getter */
        public final AssetTypeEntity getAssetType() {
            return this.assetType;
        }

        public final Header copy(String name, String subTitle, String logoUrl, String price, AssetTypeEntity assetType) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            return new Header(name, subTitle, logoUrl, price, assetType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.name, header.name) && Intrinsics.areEqual(this.subTitle, header.subTitle) && Intrinsics.areEqual(this.logoUrl, header.logoUrl) && Intrinsics.areEqual(this.price, header.price) && this.assetType == header.assetType;
        }

        public int hashCode() {
            int hashCode = ((this.name.hashCode() * 31) + this.subTitle.hashCode()) * 31;
            String str = this.logoUrl;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.price;
            return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.assetType.hashCode();
        }

        public String toString() {
            return "Header(name=" + this.name + ", subTitle=" + this.subTitle + ", logoUrl=" + this.logoUrl + ", price=" + this.price + ", assetType=" + this.assetType + ")";
        }

        public Header(String name, String subTitle, String str, String str2, AssetTypeEntity assetType) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(subTitle, "subTitle");
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            this.name = name;
            this.subTitle = subTitle;
            this.logoUrl = str;
            this.price = str2;
            this.assetType = assetType;
        }

        public final AssetTypeEntity getAssetType() {
            return this.assetType;
        }

        public final String getLogoUrl() {
            return this.logoUrl;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPrice() {
            return this.price;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }
    }

    /* compiled from: ProductSellState.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState$Info;", "", "lotSize", "", "maximumToSell", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLotSize", "()Ljava/lang/String;", "getMaximumToSell", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Info {
        public static final int $stable = 0;
        private final String lotSize;
        private final String maximumToSell;

        public static /* synthetic */ Info copy$default(Info info, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = info.lotSize;
            }
            if ((i & 2) != 0) {
                str2 = info.maximumToSell;
            }
            return info.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLotSize() {
            return this.lotSize;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMaximumToSell() {
            return this.maximumToSell;
        }

        public final Info copy(String lotSize, String maximumToSell) {
            return new Info(lotSize, maximumToSell);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info)) {
                return false;
            }
            Info info = (Info) other;
            return Intrinsics.areEqual(this.lotSize, info.lotSize) && Intrinsics.areEqual(this.maximumToSell, info.maximumToSell);
        }

        public int hashCode() {
            String str = this.lotSize;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.maximumToSell;
            return hashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Info(lotSize=" + this.lotSize + ", maximumToSell=" + this.maximumToSell + ")";
        }

        public Info(String str, String str2) {
            this.lotSize = str;
            this.maximumToSell = str2;
        }

        public final String getLotSize() {
            return this.lotSize;
        }

        public final String getMaximumToSell() {
            return this.maximumToSell;
        }
    }
}
