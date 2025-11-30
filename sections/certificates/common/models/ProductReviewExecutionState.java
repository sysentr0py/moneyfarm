package com.moneyfarm.sections.certificates.common.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.AnimationUtilsKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductReviewExecutionState.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u00029:BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\"\u001a\u00020\u0000J\u0006\u0010#\u001a\u00020\u0000J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&J\u001e\u0010(\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010.\u001a\u00020\rHÆ\u0003J\t\u0010/\u001a\u00020\u000fHÂ\u0003J\t\u00100\u001a\u00020\u0011HÂ\u0003J\t\u00101\u001a\u00020\u0005HÂ\u0003Jj\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\u000fHÖ\u0001J\t\u00108\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState;", "", "side", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;", "orderId", "", "product", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "assetTypeEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "nominalAmount", "", "orderStatus", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;", "quantity", "", "pricePerUnit", "Ljava/math/BigDecimal;", "certificateName", "<init>", "(Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/Double;Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;ILjava/math/BigDecimal;Ljava/lang/String;)V", "getSide", "()Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;", "getOrderId", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "getAssetTypeEntity", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getNominalAmount", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getOrderStatus", "()Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;", "copyOrderInLoading", "copyOrderInIdle", "copyOrderInFailure", "ctaListener", "Landroid/view/View$OnClickListener;", "copyOrderInPending", "copyOrderInSuccess", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/Double;Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;ILjava/math/BigDecimal;Ljava/lang/String;)Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "Side", "OrderExecutionStatus", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductReviewExecutionState {
    public static final int $stable = 8;
    private final AssetTypeEntity assetTypeEntity;
    private final String certificateName;
    private final Double nominalAmount;
    private final String orderId;
    private final OrderExecutionStatus orderStatus;
    private final BigDecimal pricePerUnit;
    private final DetailedInstrumentEntity product;
    private final int quantity;
    private final Side side;

    /* renamed from: component7, reason: from getter */
    private final int getQuantity() {
        return this.quantity;
    }

    /* renamed from: component8, reason: from getter */
    private final BigDecimal getPricePerUnit() {
        return this.pricePerUnit;
    }

    /* renamed from: component9, reason: from getter */
    private final String getCertificateName() {
        return this.certificateName;
    }

    public static /* synthetic */ ProductReviewExecutionState copy$default(ProductReviewExecutionState productReviewExecutionState, Side side, String str, DetailedInstrumentEntity detailedInstrumentEntity, AssetTypeEntity assetTypeEntity, Double d, OrderExecutionStatus orderExecutionStatus, int i, BigDecimal bigDecimal, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            side = productReviewExecutionState.side;
        }
        if ((i2 & 2) != 0) {
            str = productReviewExecutionState.orderId;
        }
        if ((i2 & 4) != 0) {
            detailedInstrumentEntity = productReviewExecutionState.product;
        }
        if ((i2 & 8) != 0) {
            assetTypeEntity = productReviewExecutionState.assetTypeEntity;
        }
        if ((i2 & 16) != 0) {
            d = productReviewExecutionState.nominalAmount;
        }
        if ((i2 & 32) != 0) {
            orderExecutionStatus = productReviewExecutionState.orderStatus;
        }
        if ((i2 & 64) != 0) {
            i = productReviewExecutionState.quantity;
        }
        if ((i2 & 128) != 0) {
            bigDecimal = productReviewExecutionState.pricePerUnit;
        }
        if ((i2 & 256) != 0) {
            str2 = productReviewExecutionState.certificateName;
        }
        BigDecimal bigDecimal2 = bigDecimal;
        String str3 = str2;
        OrderExecutionStatus orderExecutionStatus2 = orderExecutionStatus;
        int i3 = i;
        Double d2 = d;
        DetailedInstrumentEntity detailedInstrumentEntity2 = detailedInstrumentEntity;
        return productReviewExecutionState.copy(side, str, detailedInstrumentEntity2, assetTypeEntity, d2, orderExecutionStatus2, i3, bigDecimal2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final Side getSide() {
        return this.side;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* renamed from: component3, reason: from getter */
    public final DetailedInstrumentEntity getProduct() {
        return this.product;
    }

    /* renamed from: component4, reason: from getter */
    public final AssetTypeEntity getAssetTypeEntity() {
        return this.assetTypeEntity;
    }

    /* renamed from: component5, reason: from getter */
    public final Double getNominalAmount() {
        return this.nominalAmount;
    }

    /* renamed from: component6, reason: from getter */
    public final OrderExecutionStatus getOrderStatus() {
        return this.orderStatus;
    }

    public final ProductReviewExecutionState copy(Side side, String orderId, DetailedInstrumentEntity product, AssetTypeEntity assetTypeEntity, Double nominalAmount, OrderExecutionStatus orderStatus, int quantity, BigDecimal pricePerUnit, String certificateName) {
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(assetTypeEntity, "assetTypeEntity");
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(certificateName, "certificateName");
        return new ProductReviewExecutionState(side, orderId, product, assetTypeEntity, nominalAmount, orderStatus, quantity, pricePerUnit, certificateName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductReviewExecutionState)) {
            return false;
        }
        ProductReviewExecutionState productReviewExecutionState = (ProductReviewExecutionState) other;
        return this.side == productReviewExecutionState.side && Intrinsics.areEqual(this.orderId, productReviewExecutionState.orderId) && Intrinsics.areEqual(this.product, productReviewExecutionState.product) && this.assetTypeEntity == productReviewExecutionState.assetTypeEntity && Intrinsics.areEqual((Object) this.nominalAmount, (Object) productReviewExecutionState.nominalAmount) && Intrinsics.areEqual(this.orderStatus, productReviewExecutionState.orderStatus) && this.quantity == productReviewExecutionState.quantity && Intrinsics.areEqual(this.pricePerUnit, productReviewExecutionState.pricePerUnit) && Intrinsics.areEqual(this.certificateName, productReviewExecutionState.certificateName);
    }

    public int hashCode() {
        int hashCode = ((((((this.side.hashCode() * 31) + this.orderId.hashCode()) * 31) + this.product.hashCode()) * 31) + this.assetTypeEntity.hashCode()) * 31;
        Double d = this.nominalAmount;
        return ((((((((hashCode + (d == null ? 0 : d.hashCode())) * 31) + this.orderStatus.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.pricePerUnit.hashCode()) * 31) + this.certificateName.hashCode();
    }

    public String toString() {
        return "ProductReviewExecutionState(side=" + this.side + ", orderId=" + this.orderId + ", product=" + this.product + ", assetTypeEntity=" + this.assetTypeEntity + ", nominalAmount=" + this.nominalAmount + ", orderStatus=" + this.orderStatus + ", quantity=" + this.quantity + ", pricePerUnit=" + this.pricePerUnit + ", certificateName=" + this.certificateName + ")";
    }

    public ProductReviewExecutionState(Side side, String orderId, DetailedInstrumentEntity product, AssetTypeEntity assetTypeEntity, Double d, OrderExecutionStatus orderStatus, int i, BigDecimal pricePerUnit, String certificateName) {
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(assetTypeEntity, "assetTypeEntity");
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(certificateName, "certificateName");
        this.side = side;
        this.orderId = orderId;
        this.product = product;
        this.assetTypeEntity = assetTypeEntity;
        this.nominalAmount = d;
        this.orderStatus = orderStatus;
        this.quantity = i;
        this.pricePerUnit = pricePerUnit;
        this.certificateName = certificateName;
    }

    public final Side getSide() {
        return this.side;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final DetailedInstrumentEntity getProduct() {
        return this.product;
    }

    public final AssetTypeEntity getAssetTypeEntity() {
        return this.assetTypeEntity;
    }

    public final Double getNominalAmount() {
        return this.nominalAmount;
    }

    public /* synthetic */ ProductReviewExecutionState(Side side, String str, DetailedInstrumentEntity detailedInstrumentEntity, AssetTypeEntity assetTypeEntity, Double d, OrderExecutionStatus orderExecutionStatus, int i, BigDecimal bigDecimal, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(side, str, detailedInstrumentEntity, assetTypeEntity, d, (i2 & 32) != 0 ? OrderExecutionStatus.None.INSTANCE : orderExecutionStatus, i, bigDecimal, str2);
    }

    public final OrderExecutionStatus getOrderStatus() {
        return this.orderStatus;
    }

    public final ProductReviewExecutionState copyOrderInLoading() {
        return copy$default(this, null, null, null, null, null, new OrderExecutionStatus.Loading(this.side), 0, null, null, 479, null);
    }

    public final ProductReviewExecutionState copyOrderInIdle() {
        return copy$default(this, null, null, null, null, null, OrderExecutionStatus.None.INSTANCE, 0, null, null, 479, null);
    }

    public final ProductReviewExecutionState copyOrderInFailure(View.OnClickListener ctaListener) {
        Intrinsics.checkNotNullParameter(ctaListener, "ctaListener");
        return copy$default(this, null, null, null, null, null, new OrderExecutionStatus.Failure(ctaListener, this.side), 0, null, null, 479, null);
    }

    public final ProductReviewExecutionState copyOrderInPending(View.OnClickListener ctaListener) {
        Intrinsics.checkNotNullParameter(ctaListener, "ctaListener");
        return copy$default(this, null, null, null, null, null, new OrderExecutionStatus.Pending(ctaListener, this.side), 0, null, null, 479, null);
    }

    public final ProductReviewExecutionState copyOrderInSuccess(int quantity, BigDecimal pricePerUnit, View.OnClickListener ctaListener) {
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(ctaListener, "ctaListener");
        return copy$default(this, null, null, null, null, null, new OrderExecutionStatus.Success(this.certificateName, quantity, pricePerUnit, this.assetTypeEntity, this.side, ctaListener), 0, null, null, 479, null);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ProductReviewExecutionState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;", "", "<init>", "(Ljava/lang/String;I)V", "BUY", "SELL", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Side {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Side[] $VALUES;
        public static final Side BUY = new Side("BUY", 0);
        public static final Side SELL = new Side("SELL", 1);

        private static final /* synthetic */ Side[] $values() {
            return new Side[]{BUY, SELL};
        }

        public static EnumEntries<Side> getEntries() {
            return $ENTRIES;
        }

        public static Side valueOf(String str) {
            return (Side) Enum.valueOf(Side.class, str);
        }

        public static Side[] values() {
            return (Side[]) $VALUES.clone();
        }

        static {
            Side[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Side(String str, int i) {
        }
    }

    /* compiled from: ProductReviewExecutionState.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018B-\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0005\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;", "", "title", "", "message", "cta", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Cta;", "animation", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Cta;Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getCta", "()Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Cta;", "getAnimation", "()Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation;", "None", "Loading", "Success", "Pending", "Failure", "Cta", "Animation", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Failure;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Loading;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$None;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Pending;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Success;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class OrderExecutionStatus {
        public static final int $stable = 8;
        private final Animation animation;
        private final Cta cta;
        private final String message;
        private final String title;

        public /* synthetic */ OrderExecutionStatus(String str, String str2, Cta cta, Animation animation, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, cta, animation);
        }

        private OrderExecutionStatus(String str, String str2, Cta cta, Animation animation) {
            this.title = str;
            this.message = str2;
            this.cta = cta;
            this.animation = animation;
        }

        public final Animation getAnimation() {
            return this.animation;
        }

        public final Cta getCta() {
            return this.cta;
        }

        public final String getMessage() {
            return this.message;
        }

        public final String getTitle() {
            return this.title;
        }

        /* compiled from: ProductReviewExecutionState.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$None;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class None extends OrderExecutionStatus {
            public static final None INSTANCE = new None();
            public static final int $stable = 8;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof None)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1929193220;
            }

            public String toString() {
                return "None";
            }

            private None() {
                super("", "", null, null, null);
            }
        }

        /* compiled from: ProductReviewExecutionState.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Loading;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;", "side", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;", "<init>", "(Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Loading extends OrderExecutionStatus {
            public static final int $stable = 8;

            /* compiled from: ProductReviewExecutionState.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Side.values().length];
                    try {
                        iArr[Side.BUY.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Side.SELL.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Loading(Side side) {
                super(r5, r11, null, null, null);
                String m12700smithersCeaDx_A;
                String m12700smithersCeaDx_A2;
                Intrinsics.checkNotNullParameter(side, "side");
                int i = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i == 1) {
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13127getCertificateBuyPageConfirmationLoaderTitleJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13205getCertificateSellPageConfirmationLoaderTitleJxLJQgU(), new MfSParam[0]);
                }
                String str = m12700smithersCeaDx_A;
                int i2 = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i2 == 1) {
                    m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13126getCertificateBuyPageConfirmationLoaderMessageJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13204getCertificateSellPageConfirmationLoaderMessageJxLJQgU(), new MfSParam[0]);
                }
            }
        }

        /* compiled from: ProductReviewExecutionState.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Success;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;", "name", "", "quantity", "", "pricePerUnit", "Ljava/math/BigDecimal;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "side", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;", "ctaListener", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;ILjava/math/BigDecimal;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;Landroid/view/View$OnClickListener;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Success extends OrderExecutionStatus {
            public static final int $stable = 8;

            /* compiled from: ProductReviewExecutionState.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                static {
                    int[] iArr = new int[Side.values().length];
                    try {
                        iArr[Side.BUY.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Side.SELL.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                    int[] iArr2 = new int[AssetTypeEntity.values().length];
                    try {
                        iArr2[AssetTypeEntity.BOND.ordinal()] = 1;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr2[AssetTypeEntity.ETF.ordinal()] = 2;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr2[AssetTypeEntity.CERTIFICATE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr2[AssetTypeEntity.MUTUAL_FUND.ordinal()] = 4;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr2[AssetTypeEntity.RIGHT.ordinal()] = 5;
                    } catch (NoSuchFieldError unused7) {
                    }
                    try {
                        iArr2[AssetTypeEntity.STOCK.ordinal()] = 6;
                    } catch (NoSuchFieldError unused8) {
                    }
                    try {
                        iArr2[AssetTypeEntity.UNKNOWN.ordinal()] = 7;
                    } catch (NoSuchFieldError unused9) {
                    }
                    $EnumSwitchMapping$1 = iArr2;
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Success(String name, int i, BigDecimal pricePerUnit, AssetTypeEntity assetType, Side side, View.OnClickListener ctaListener) {
                super(r11, r0, r1, Animation.Confirmed.INSTANCE, null);
                String m12700smithersCeaDx_A;
                int i2;
                String m12700smithersCeaDx_A2;
                Cta cta;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
                Intrinsics.checkNotNullParameter(assetType, "assetType");
                Intrinsics.checkNotNullParameter(side, "side");
                Intrinsics.checkNotNullParameter(ctaListener, "ctaListener");
                int i3 = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i3 == 1) {
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13130getCertificateBuyPageConfirmationOrderCompleteTitleJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13207getCertificateSellPageConfirmationOrderCompleteTitleJxLJQgU(), new MfSParam[0]);
                }
                String str = m12700smithersCeaDx_A;
                switch (WhenMappings.$EnumSwitchMapping$1[assetType.ordinal()]) {
                    case 1:
                        i2 = 0;
                        int i4 = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                        if (i4 == 1) {
                            MfS.Companion companion = MfS.INSTANCE;
                            String m13128xa83e17cc = MfSSmithersKey.INSTANCE.m13128xa83e17cc();
                            MfSParam.Key.Amount amount = MfSParam.Key.Amount.INSTANCE;
                            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                            BigDecimal valueOf = BigDecimal.valueOf(i);
                            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                            BigDecimal multiply = pricePerUnit.multiply(valueOf);
                            Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                            m12700smithersCeaDx_A2 = companion.m12700smithersCeaDx_A(m13128xa83e17cc, new MfSParam(MfSParam.Key.Name.INSTANCE, name), new MfSParam((MfSParam.Key) MfSParam.Key.Quantity.INSTANCE, i), new MfSParam(amount, MfStringUtils.formatAmount$default(mfStringUtils, multiply, false, null, 6, null)));
                            break;
                        } else {
                            if (i4 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            MfS.Companion companion2 = MfS.INSTANCE;
                            String m13206getCertificateSellPageConfirmationOrderCompleteMessageJxLJQgU = MfSSmithersKey.INSTANCE.m13206getCertificateSellPageConfirmationOrderCompleteMessageJxLJQgU();
                            MfSParam.Key.Value value = MfSParam.Key.Value.INSTANCE;
                            MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
                            BigDecimal valueOf2 = BigDecimal.valueOf(i);
                            Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                            BigDecimal multiply2 = pricePerUnit.multiply(valueOf2);
                            Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
                            m12700smithersCeaDx_A2 = companion2.m12700smithersCeaDx_A(m13206getCertificateSellPageConfirmationOrderCompleteMessageJxLJQgU, new MfSParam(value, MfStringUtils.formatAmount$default(mfStringUtils2, multiply2, false, null, 6, null)));
                            break;
                        }
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        i2 = 0;
                        m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13129getCertificateBuyPageConfirmationOrderCompleteMessageJxLJQgU(), new MfSParam(MfSParam.Key.Name.INSTANCE, name), new MfSParam((MfSParam.Key) MfSParam.Key.Quantity.INSTANCE, i), new MfSParam(MfSParam.Key.Price.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, pricePerUnit, false, null, 6, null)));
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                int i5 = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i5 == 1) {
                    cta = new Cta(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13124getCertificateBuyPageConfirmationCtaGoToPortfolioJxLJQgU(), new MfSParam[i2]), ctaListener);
                } else {
                    if (i5 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    cta = new Cta(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13202getCertificateSellPageConfirmationCtaGoToPortfolioJxLJQgU(), new MfSParam[i2]), ctaListener);
                }
            }
        }

        /* compiled from: ProductReviewExecutionState.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Pending;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;", "ctaListener", "Landroid/view/View$OnClickListener;", "side", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;", "<init>", "(Landroid/view/View$OnClickListener;Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Pending extends OrderExecutionStatus {
            public static final int $stable = 8;

            /* compiled from: ProductReviewExecutionState.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Side.values().length];
                    try {
                        iArr[Side.BUY.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Side.SELL.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Pending(View.OnClickListener ctaListener, Side side) {
                super(r5, r6, new Cta(r12, ctaListener), Animation.Confirmed.INSTANCE, null);
                String m12700smithersCeaDx_A;
                String m12700smithersCeaDx_A2;
                String m12700smithersCeaDx_A3;
                Intrinsics.checkNotNullParameter(ctaListener, "ctaListener");
                Intrinsics.checkNotNullParameter(side, "side");
                int i = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i == 1) {
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13132getCertificateBuyPageConfirmationOrderPendingTitleJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13209getCertificateSellPageConfirmationOrderPendingTitleJxLJQgU(), new MfSParam[0]);
                }
                String str = m12700smithersCeaDx_A;
                int i2 = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i2 == 1) {
                    m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13131getCertificateBuyPageConfirmationOrderPendingMessageJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13208getCertificateSellPageConfirmationOrderPendingMessageJxLJQgU(), new MfSParam[0]);
                }
                String str2 = m12700smithersCeaDx_A2;
                int i3 = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i3 == 1) {
                    m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13124getCertificateBuyPageConfirmationCtaGoToPortfolioJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13202getCertificateSellPageConfirmationCtaGoToPortfolioJxLJQgU(), new MfSParam[0]);
                }
            }
        }

        /* compiled from: ProductReviewExecutionState.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Failure;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus;", "ctaListener", "Landroid/view/View$OnClickListener;", "side", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;", "<init>", "(Landroid/view/View$OnClickListener;Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$Side;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Failure extends OrderExecutionStatus {
            public static final int $stable = 8;

            /* compiled from: ProductReviewExecutionState.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Side.values().length];
                    try {
                        iArr[Side.BUY.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Side.SELL.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Failure(View.OnClickListener ctaListener, Side side) {
                super(r5, r6, new Cta(r12, ctaListener), Animation.Denied.INSTANCE, null);
                String m12700smithersCeaDx_A;
                String m12700smithersCeaDx_A2;
                String m12700smithersCeaDx_A3;
                Intrinsics.checkNotNullParameter(ctaListener, "ctaListener");
                Intrinsics.checkNotNullParameter(side, "side");
                int i = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i == 1) {
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13134getCertificateBuyPageConfirmationOrderRejectedTitleJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13211getCertificateSellPageConfirmationOrderRejectedTitleJxLJQgU(), new MfSParam[0]);
                }
                String str = m12700smithersCeaDx_A;
                int i2 = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i2 == 1) {
                    m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13133getCertificateBuyPageConfirmationOrderRejectedMessageJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13210getCertificateSellPageConfirmationOrderRejectedMessageJxLJQgU(), new MfSParam[0]);
                }
                String str2 = m12700smithersCeaDx_A2;
                int i3 = WhenMappings.$EnumSwitchMapping$0[side.ordinal()];
                if (i3 == 1) {
                    m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13125getCertificateBuyPageConfirmationCtaTryAgainJxLJQgU(), new MfSParam[0]);
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13203getCertificateSellPageConfirmationCtaTryAgainJxLJQgU(), new MfSParam[0]);
                }
            }
        }

        /* compiled from: ProductReviewExecutionState.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Cta;", "", "label", "", "clickEvent", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getLabel", "()Ljava/lang/String;", "getClickEvent", "()Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Cta {
            public static final int $stable = 8;
            private final View.OnClickListener clickEvent;
            private final String label;

            public Cta(String label, View.OnClickListener clickEvent) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
                this.label = label;
                this.clickEvent = clickEvent;
            }

            public final View.OnClickListener getClickEvent() {
                return this.clickEvent;
            }

            public final String getLabel() {
                return this.label;
            }
        }

        /* compiled from: ProductReviewExecutionState.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB!\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation;", "", "resourceId", "", "customAnimationParam", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "<init>", "(I[Lcom/moneyfarm/ds/LottieAnimationParam;)V", "getResourceId", "()I", "getCustomAnimationParam", "()[Lcom/moneyfarm/ds/LottieAnimationParam;", "[Lcom/moneyfarm/ds/LottieAnimationParam;", "Confirmed", "Denied", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation$Confirmed;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation$Denied;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static abstract class Animation {
            public static final int $stable = 8;
            private final LottieAnimationParam[] customAnimationParam;
            private final int resourceId;

            public /* synthetic */ Animation(int i, LottieAnimationParam[] lottieAnimationParamArr, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, lottieAnimationParamArr);
            }

            private Animation(int i, LottieAnimationParam[] lottieAnimationParamArr) {
                this.resourceId = i;
                this.customAnimationParam = lottieAnimationParamArr;
            }

            public final LottieAnimationParam[] getCustomAnimationParam() {
                return this.customAnimationParam;
            }

            public final int getResourceId() {
                return this.resourceId;
            }

            /* compiled from: ProductReviewExecutionState.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation$Confirmed;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Confirmed extends Animation {
                public static final Confirmed INSTANCE = new Confirmed();
                public static final int $stable = 8;

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Confirmed)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 1256109065;
                }

                public String toString() {
                    return "Confirmed";
                }

                private Confirmed() {
                    super(R.raw.ic_animated_confirmation, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackPositiveStrong, R.color.InterfaceFeedbackPositiveLightest), null);
                }
            }

            /* compiled from: ProductReviewExecutionState.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation$Denied;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState$OrderExecutionStatus$Animation;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Denied extends Animation {
                public static final Denied INSTANCE = new Denied();
                public static final int $stable = 8;

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Denied)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 1202641713;
                }

                public String toString() {
                    return "Denied";
                }

                private Denied() {
                    super(R.raw.ic_animated_error, AnimationUtilsKt.customAnimation(R.color.InterfaceFeedbackNegativeStrong, R.color.InterfaceFeedbackNegativeLightest), null);
                }
            }
        }
    }
}
