package com.moneyfarm.sections.quickactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XODiscoveryPickerUIModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel;", "", "privateMode", "", "items", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;", "<init>", "(ZLcom/moneyfarm/domain/entities/LiveDataResult;)V", "getPrivateMode", "()Z", "getItems", "()Lcom/moneyfarm/domain/entities/LiveDataResult;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class XODiscoveryPickerUIModel {
    public static final int $stable = 8;
    private final LiveDataResult<List<Item>> items;
    private final boolean privateMode;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XODiscoveryPickerUIModel copy$default(XODiscoveryPickerUIModel xODiscoveryPickerUIModel, boolean z, LiveDataResult liveDataResult, int i, Object obj) {
        if ((i & 1) != 0) {
            z = xODiscoveryPickerUIModel.privateMode;
        }
        if ((i & 2) != 0) {
            liveDataResult = xODiscoveryPickerUIModel.items;
        }
        return xODiscoveryPickerUIModel.copy(z, liveDataResult);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getPrivateMode() {
        return this.privateMode;
    }

    public final LiveDataResult<List<Item>> component2() {
        return this.items;
    }

    public final XODiscoveryPickerUIModel copy(boolean privateMode, LiveDataResult<List<Item>> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new XODiscoveryPickerUIModel(privateMode, items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XODiscoveryPickerUIModel)) {
            return false;
        }
        XODiscoveryPickerUIModel xODiscoveryPickerUIModel = (XODiscoveryPickerUIModel) other;
        return this.privateMode == xODiscoveryPickerUIModel.privateMode && Intrinsics.areEqual(this.items, xODiscoveryPickerUIModel.items);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.privateMode) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "XODiscoveryPickerUIModel(privateMode=" + this.privateMode + ", items=" + this.items + ")";
    }

    /* compiled from: XODiscoveryPickerUIModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;", "", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "Portfolio", "XoApplication", "AdviceXApplication", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item$AdviceXApplication;", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item$Portfolio;", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item$XoApplication;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class Item {
        public static final int $stable = 0;

        public /* synthetic */ Item(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract String getName();

        private Item() {
        }

        /* compiled from: XODiscoveryPickerUIModel.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JH\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item$Portfolio;", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;", "name", "", "portfolioId", "productId", "portfolioTypeLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "tradableCash", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/LiveDataResult;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getPortfolioId", "getProductId", "getPortfolioTypeLabel-JxLJQgU", "Ljava/lang/String;", "getTradableCash", "()Lcom/moneyfarm/domain/entities/LiveDataResult;", "component1", "component2", "component3", "component4", "component4-JxLJQgU", "component5", "copy", "copy-e2DTxcs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/LiveDataResult;)Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item$Portfolio;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Portfolio extends Item {
            public static final int $stable = 8;
            private final String name;
            private final String portfolioId;
            private final String portfolioTypeLabel;
            private final String productId;
            private final LiveDataResult<BigDecimal> tradableCash;

            public /* synthetic */ Portfolio(String str, String str2, String str3, String str4, LiveDataResult liveDataResult, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, liveDataResult);
            }

            /* renamed from: copy-e2DTxcs$default, reason: not valid java name */
            public static /* synthetic */ Portfolio m20634copye2DTxcs$default(Portfolio portfolio, String str, String str2, String str3, String str4, LiveDataResult liveDataResult, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = portfolio.name;
                }
                if ((i & 2) != 0) {
                    str2 = portfolio.portfolioId;
                }
                if ((i & 4) != 0) {
                    str3 = portfolio.productId;
                }
                if ((i & 8) != 0) {
                    str4 = portfolio.portfolioTypeLabel;
                }
                if ((i & 16) != 0) {
                    liveDataResult = portfolio.tradableCash;
                }
                LiveDataResult liveDataResult2 = liveDataResult;
                String str5 = str3;
                return portfolio.m20636copye2DTxcs(str, str2, str5, str4, liveDataResult2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPortfolioId() {
                return this.portfolioId;
            }

            /* renamed from: component3, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            /* renamed from: component4-JxLJQgU, reason: not valid java name and from getter */
            public final String getPortfolioTypeLabel() {
                return this.portfolioTypeLabel;
            }

            public final LiveDataResult<BigDecimal> component5() {
                return this.tradableCash;
            }

            /* renamed from: copy-e2DTxcs, reason: not valid java name */
            public final Portfolio m20636copye2DTxcs(String name, String portfolioId, String productId, String portfolioTypeLabel, LiveDataResult<BigDecimal> tradableCash) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(portfolioTypeLabel, "portfolioTypeLabel");
                Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
                return new Portfolio(name, portfolioId, productId, portfolioTypeLabel, tradableCash, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Portfolio)) {
                    return false;
                }
                Portfolio portfolio = (Portfolio) other;
                return Intrinsics.areEqual(this.name, portfolio.name) && Intrinsics.areEqual(this.portfolioId, portfolio.portfolioId) && Intrinsics.areEqual(this.productId, portfolio.productId) && MfSSmithersKey.m12706equalsimpl0(this.portfolioTypeLabel, portfolio.portfolioTypeLabel) && Intrinsics.areEqual(this.tradableCash, portfolio.tradableCash);
            }

            public int hashCode() {
                return (((((((this.name.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.productId.hashCode()) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.portfolioTypeLabel)) * 31) + this.tradableCash.hashCode();
            }

            public String toString() {
                return "Portfolio(name=" + this.name + ", portfolioId=" + this.portfolioId + ", productId=" + this.productId + ", portfolioTypeLabel=" + MfSSmithersKey.m12708toStringimpl(this.portfolioTypeLabel) + ", tradableCash=" + this.tradableCash + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private Portfolio(String name, String portfolioId, String productId, String portfolioTypeLabel, LiveDataResult<BigDecimal> tradableCash) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(portfolioTypeLabel, "portfolioTypeLabel");
                Intrinsics.checkNotNullParameter(tradableCash, "tradableCash");
                this.name = name;
                this.portfolioId = portfolioId;
                this.productId = productId;
                this.portfolioTypeLabel = portfolioTypeLabel;
                this.tradableCash = tradableCash;
            }

            @Override // com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel.Item
            public String getName() {
                return this.name;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }

            /* renamed from: getPortfolioTypeLabel-JxLJQgU, reason: not valid java name */
            public final String m20637getPortfolioTypeLabelJxLJQgU() {
                return this.portfolioTypeLabel;
            }

            public final String getProductId() {
                return this.productId;
            }

            public final LiveDataResult<BigDecimal> getTradableCash() {
                return this.tradableCash;
            }
        }

        /* compiled from: XODiscoveryPickerUIModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item$XoApplication;", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;", "name", "", "xoProductEntity", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/XOProductEntity;)V", "getName", "()Ljava/lang/String;", "getXoProductEntity", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class XoApplication extends Item {
            public static final int $stable = 0;
            private final String name;
            private final XOProductEntity xoProductEntity;

            public static /* synthetic */ XoApplication copy$default(XoApplication xoApplication, String str, XOProductEntity xOProductEntity, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = xoApplication.name;
                }
                if ((i & 2) != 0) {
                    xOProductEntity = xoApplication.xoProductEntity;
                }
                return xoApplication.copy(str, xOProductEntity);
            }

            /* renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* renamed from: component2, reason: from getter */
            public final XOProductEntity getXoProductEntity() {
                return this.xoProductEntity;
            }

            public final XoApplication copy(String name, XOProductEntity xoProductEntity) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(xoProductEntity, "xoProductEntity");
                return new XoApplication(name, xoProductEntity);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof XoApplication)) {
                    return false;
                }
                XoApplication xoApplication = (XoApplication) other;
                return Intrinsics.areEqual(this.name, xoApplication.name) && this.xoProductEntity == xoApplication.xoProductEntity;
            }

            public int hashCode() {
                return (this.name.hashCode() * 31) + this.xoProductEntity.hashCode();
            }

            public String toString() {
                return "XoApplication(name=" + this.name + ", xoProductEntity=" + this.xoProductEntity + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XoApplication(String name, XOProductEntity xoProductEntity) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(xoProductEntity, "xoProductEntity");
                this.name = name;
                this.xoProductEntity = xoProductEntity;
            }

            @Override // com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel.Item
            public String getName() {
                return this.name;
            }

            public final XOProductEntity getXoProductEntity() {
                return this.xoProductEntity;
            }
        }

        /* compiled from: XODiscoveryPickerUIModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item$AdviceXApplication;", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class AdviceXApplication extends Item {
            public static final int $stable = 0;
            private final String name;

            public static /* synthetic */ AdviceXApplication copy$default(AdviceXApplication adviceXApplication, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = adviceXApplication.name;
                }
                return adviceXApplication.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getName() {
                return this.name;
            }

            public final AdviceXApplication copy(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return new AdviceXApplication(name);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AdviceXApplication) && Intrinsics.areEqual(this.name, ((AdviceXApplication) other).name);
            }

            public int hashCode() {
                return this.name.hashCode();
            }

            public String toString() {
                return "AdviceXApplication(name=" + this.name + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AdviceXApplication(String name) {
                super(null);
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
            }

            @Override // com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel.Item
            public String getName() {
                return this.name;
            }
        }
    }

    public XODiscoveryPickerUIModel(boolean z, LiveDataResult<List<Item>> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.privateMode = z;
        this.items = items;
    }

    public final LiveDataResult<List<Item>> getItems() {
        return this.items;
    }

    public final boolean getPrivateMode() {
        return this.privateMode;
    }
}
