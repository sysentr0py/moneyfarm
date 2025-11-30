package com.moneyfarm.sections.certificates;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import com.moneyfarm.navigation.routing.RouteById;
import com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragmentArgs;
import com.moneyfarm.sections.certificates.buy.review.ProductReviewFragmentArgs;
import com.moneyfarm.sections.certificates.buy.totalEstimate.ProductPurchaseEstimateSheetFragmentArgs;
import com.moneyfarm.sections.certificates.foreignForm.GsW8BenFragmentArgs;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GsRoute.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00062\u00020\u0001:\u000e\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\r\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f ¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute;", "Lcom/moneyfarm/navigation/routing/RouteById;", "id", "", "<init>", "(I)V", "Companion", "ProductSelection", "ProductDetail", "ProductPurchase", "ProductPurchaseEstimate", "ProductPurchaseCashBreakdown", "ProductReview", "ProductExAnteReport", "ProductOrderExecution", "ProductSellAbout", "ProductSellConfirmation", "ProductSell", "ProductSellReview", "W8BenForm", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductExAnteReport;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductOrderExecution;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductPurchase;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductPurchaseCashBreakdown;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductPurchaseEstimate;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductReview;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductSelection;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductSell;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductSellAbout;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductSellConfirmation;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductSellReview;", "Lcom/moneyfarm/sections/certificates/GsRoute$W8BenForm;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class GsRoute extends RouteById {
    public static final int $stable = 0;
    public static final String INSTRUMENT_ID_KEY = "instrumentId";
    public static final String PORTFOLIO_ID_KEY = "portfolioId";
    public static final String PORTFOLIO_STATUS_KEY = "portfolioStatus";
    public static final String PRODUCT_DETAIL_KEY = "productBundle";
    public static final String QUANTITY_KEY = "quantity";
    public static final String SELECTED_TAB_KEY = "selectedTab";
    public static final String TRADING_ORDER_ID_KEY = "tradingOrderId";
    public static final String TRADING_SIDE_KEY = "tradingSide";

    public /* synthetic */ GsRoute(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private GsRoute(int i) {
        super(i);
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductSelection;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "portfolioId", "", "launchInstrumentId", GsRoute.SELECTED_TAB_KEY, "Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductSelection extends GsRoute {
        public static final int $stable = 0;
        private final String launchInstrumentId;
        private final String portfolioId;
        private final GSProductCategoryTab selectedTab;

        public ProductSelection(String str, String str2, GSProductCategoryTab gSProductCategoryTab) {
            super(R.id.gsProductSelection, null);
            this.portfolioId = str;
            this.launchInstrumentId = str2;
            this.selectedTab = gSProductCategoryTab;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to("portfolioId", this.portfolioId), TuplesKt.to("instrumentId", this.launchInstrumentId), TuplesKt.to(GsRoute.SELECTED_TAB_KEY, this.selectedTab));
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", GsRoute.PORTFOLIO_STATUS_KEY, "Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus;)V", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "PortfolioStatus", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ProductDetail extends GsRoute {
        public static final int $stable = 8;
        private final DetailedInstrumentEntity certificate;
        private final PortfolioStatus portfolioStatus;

        /* renamed from: component1, reason: from getter */
        private final DetailedInstrumentEntity getCertificate() {
            return this.certificate;
        }

        /* renamed from: component2, reason: from getter */
        private final PortfolioStatus getPortfolioStatus() {
            return this.portfolioStatus;
        }

        public static /* synthetic */ ProductDetail copy$default(ProductDetail productDetail, DetailedInstrumentEntity detailedInstrumentEntity, PortfolioStatus portfolioStatus, int i, Object obj) {
            if ((i & 1) != 0) {
                detailedInstrumentEntity = productDetail.certificate;
            }
            if ((i & 2) != 0) {
                portfolioStatus = productDetail.portfolioStatus;
            }
            return productDetail.copy(detailedInstrumentEntity, portfolioStatus);
        }

        public final ProductDetail copy(DetailedInstrumentEntity certificate, PortfolioStatus portfolioStatus) {
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            return new ProductDetail(certificate, portfolioStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductDetail)) {
                return false;
            }
            ProductDetail productDetail = (ProductDetail) other;
            return Intrinsics.areEqual(this.certificate, productDetail.certificate) && Intrinsics.areEqual(this.portfolioStatus, productDetail.portfolioStatus);
        }

        public int hashCode() {
            int hashCode = this.certificate.hashCode() * 31;
            PortfolioStatus portfolioStatus = this.portfolioStatus;
            return hashCode + (portfolioStatus == null ? 0 : portfolioStatus.hashCode());
        }

        public String toString() {
            return "ProductDetail(certificate=" + this.certificate + ", portfolioStatus=" + this.portfolioStatus + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductDetail(DetailedInstrumentEntity certificate, PortfolioStatus portfolioStatus) {
            super(R.id.gsProductDetail, null);
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            this.certificate = certificate;
            this.portfolioStatus = portfolioStatus;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(GsRoute.PRODUCT_DETAIL_KEY, this.certificate), TuplesKt.to(GsRoute.PORTFOLIO_STATUS_KEY, this.portfolioStatus));
        }

        /* compiled from: GsRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus;", "Landroid/os/Parcelable;", "Available", "PendingApplication", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus$Available;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus$PendingApplication;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface PortfolioStatus extends Parcelable {

            /* compiled from: GsRoute.kt */
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus$Available;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Available implements PortfolioStatus {
                public static final int $stable = 0;
                public static final Parcelable.Creator<Available> CREATOR = new Creator();
                private final String portfolioId;

                /* compiled from: GsRoute.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final class Creator implements Parcelable.Creator<Available> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Available createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new Available(parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Available[] newArray(int i) {
                        return new Available[i];
                    }
                }

                public static /* synthetic */ Available copy$default(Available available, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = available.portfolioId;
                    }
                    return available.copy(str);
                }

                /* renamed from: component1, reason: from getter */
                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                public final Available copy(String portfolioId) {
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    return new Available(portfolioId);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Available) && Intrinsics.areEqual(this.portfolioId, ((Available) other).portfolioId);
                }

                public int hashCode() {
                    return this.portfolioId.hashCode();
                }

                public String toString() {
                    return "Available(portfolioId=" + this.portfolioId + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.portfolioId);
                }

                public Available(String portfolioId) {
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    this.portfolioId = portfolioId;
                }

                public final String getPortfolioId() {
                    return this.portfolioId;
                }
            }

            /* compiled from: GsRoute.kt */
            @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0005J\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus$PendingApplication;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus;", "applicationId", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getApplicationId", "()Ljava/lang/String;", "describeContents", "", "describeContents-impl", "(Ljava/lang/String;)I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "toString-impl", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "writeToParcel-impl", "(Ljava/lang/String;Landroid/os/Parcel;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @JvmInline
            /* loaded from: classes10.dex */
            public static final class PendingApplication implements PortfolioStatus {
                public static final Parcelable.Creator<PendingApplication> CREATOR = new Creator();
                private final String applicationId;

                /* compiled from: GsRoute.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final class Creator implements Parcelable.Creator<PendingApplication> {
                    @Override // android.os.Parcelable.Creator
                    public /* bridge */ /* synthetic */ PendingApplication createFromParcel(Parcel parcel) {
                        return PendingApplication.m18389boximpl(m18398createFromParcelKWORFY0(parcel));
                    }

                    /* renamed from: createFromParcel-KWORFY0, reason: not valid java name */
                    public final String m18398createFromParcelKWORFY0(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return PendingApplication.m18390constructorimpl(parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final PendingApplication[] newArray(int i) {
                        return new PendingApplication[i];
                    }
                }

                /* renamed from: box-impl, reason: not valid java name */
                public static final /* synthetic */ PendingApplication m18389boximpl(String str) {
                    return new PendingApplication(str);
                }

                /* renamed from: constructor-impl, reason: not valid java name */
                public static String m18390constructorimpl(String applicationId) {
                    Intrinsics.checkNotNullParameter(applicationId, "applicationId");
                    return applicationId;
                }

                /* renamed from: describeContents-impl, reason: not valid java name */
                public static final int m18391describeContentsimpl(String str) {
                    return 0;
                }

                /* renamed from: equals-impl, reason: not valid java name */
                public static boolean m18392equalsimpl(String str, Object obj) {
                    return (obj instanceof PendingApplication) && Intrinsics.areEqual(str, ((PendingApplication) obj).m18397unboximpl());
                }

                /* renamed from: equals-impl0, reason: not valid java name */
                public static final boolean m18393equalsimpl0(String str, String str2) {
                    return Intrinsics.areEqual(str, str2);
                }

                /* renamed from: hashCode-impl, reason: not valid java name */
                public static int m18394hashCodeimpl(String str) {
                    return str.hashCode();
                }

                /* renamed from: toString-impl, reason: not valid java name */
                public static String m18395toStringimpl(String str) {
                    return "PendingApplication(applicationId=" + str + ")";
                }

                /* renamed from: writeToParcel-impl, reason: not valid java name */
                public static final void m18396writeToParcelimpl(String str, Parcel dest, int i) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(str);
                }

                public boolean equals(Object obj) {
                    return m18392equalsimpl(this.applicationId, obj);
                }

                public int hashCode() {
                    return m18394hashCodeimpl(this.applicationId);
                }

                public String toString() {
                    return m18395toStringimpl(this.applicationId);
                }

                /* renamed from: unbox-impl, reason: not valid java name */
                public final /* synthetic */ String m18397unboximpl() {
                    return this.applicationId;
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return m18391describeContentsimpl(this.applicationId);
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int i) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    m18396writeToParcelimpl(this.applicationId, dest, i);
                }

                private /* synthetic */ PendingApplication(String str) {
                    this.applicationId = str;
                }

                public final String getApplicationId() {
                    return this.applicationId;
                }
            }
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductPurchase;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "portfolioId", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;)V", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ProductPurchase extends GsRoute {
        public static final int $stable = 8;
        private final DetailedInstrumentEntity certificate;
        private final String portfolioId;

        /* renamed from: component1, reason: from getter */
        private final DetailedInstrumentEntity getCertificate() {
            return this.certificate;
        }

        /* renamed from: component2, reason: from getter */
        private final String getPortfolioId() {
            return this.portfolioId;
        }

        public static /* synthetic */ ProductPurchase copy$default(ProductPurchase productPurchase, DetailedInstrumentEntity detailedInstrumentEntity, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                detailedInstrumentEntity = productPurchase.certificate;
            }
            if ((i & 2) != 0) {
                str = productPurchase.portfolioId;
            }
            return productPurchase.copy(detailedInstrumentEntity, str);
        }

        public final ProductPurchase copy(DetailedInstrumentEntity certificate, String portfolioId) {
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new ProductPurchase(certificate, portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductPurchase)) {
                return false;
            }
            ProductPurchase productPurchase = (ProductPurchase) other;
            return Intrinsics.areEqual(this.certificate, productPurchase.certificate) && Intrinsics.areEqual(this.portfolioId, productPurchase.portfolioId);
        }

        public int hashCode() {
            return (this.certificate.hashCode() * 31) + this.portfolioId.hashCode();
        }

        public String toString() {
            return "ProductPurchase(certificate=" + this.certificate + ", portfolioId=" + this.portfolioId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductPurchase(DetailedInstrumentEntity certificate, String portfolioId) {
            super(R.id.gsProductPurchase, null);
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.certificate = certificate;
            this.portfolioId = portfolioId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(GsRoute.PRODUCT_DETAIL_KEY, this.certificate), TuplesKt.to("portfolioId", this.portfolioId));
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÂ\u0003J\t\u0010\f\u001a\u00020\u0003HÂ\u0003J'\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductPurchaseEstimate;", "Lcom/moneyfarm/sections/certificates/GsRoute;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "advisoryFeeAmount", "estimatedTotal", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ProductPurchaseEstimate extends GsRoute {
        public static final int $stable = 8;
        private final BigDecimal advisoryFeeAmount;
        private final BigDecimal amount;
        private final BigDecimal estimatedTotal;

        /* renamed from: component1, reason: from getter */
        private final BigDecimal getAmount() {
            return this.amount;
        }

        /* renamed from: component2, reason: from getter */
        private final BigDecimal getAdvisoryFeeAmount() {
            return this.advisoryFeeAmount;
        }

        /* renamed from: component3, reason: from getter */
        private final BigDecimal getEstimatedTotal() {
            return this.estimatedTotal;
        }

        public static /* synthetic */ ProductPurchaseEstimate copy$default(ProductPurchaseEstimate productPurchaseEstimate, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = productPurchaseEstimate.amount;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = productPurchaseEstimate.advisoryFeeAmount;
            }
            if ((i & 4) != 0) {
                bigDecimal3 = productPurchaseEstimate.estimatedTotal;
            }
            return productPurchaseEstimate.copy(bigDecimal, bigDecimal2, bigDecimal3);
        }

        public final ProductPurchaseEstimate copy(BigDecimal amount, BigDecimal advisoryFeeAmount, BigDecimal estimatedTotal) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(advisoryFeeAmount, "advisoryFeeAmount");
            Intrinsics.checkNotNullParameter(estimatedTotal, "estimatedTotal");
            return new ProductPurchaseEstimate(amount, advisoryFeeAmount, estimatedTotal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductPurchaseEstimate)) {
                return false;
            }
            ProductPurchaseEstimate productPurchaseEstimate = (ProductPurchaseEstimate) other;
            return Intrinsics.areEqual(this.amount, productPurchaseEstimate.amount) && Intrinsics.areEqual(this.advisoryFeeAmount, productPurchaseEstimate.advisoryFeeAmount) && Intrinsics.areEqual(this.estimatedTotal, productPurchaseEstimate.estimatedTotal);
        }

        public int hashCode() {
            return (((this.amount.hashCode() * 31) + this.advisoryFeeAmount.hashCode()) * 31) + this.estimatedTotal.hashCode();
        }

        public String toString() {
            return "ProductPurchaseEstimate(amount=" + this.amount + ", advisoryFeeAmount=" + this.advisoryFeeAmount + ", estimatedTotal=" + this.estimatedTotal + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductPurchaseEstimate(BigDecimal amount, BigDecimal advisoryFeeAmount, BigDecimal estimatedTotal) {
            super(R.id.gsProductPurchaseEstimate, null);
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(advisoryFeeAmount, "advisoryFeeAmount");
            Intrinsics.checkNotNullParameter(estimatedTotal, "estimatedTotal");
            this.amount = amount;
            this.advisoryFeeAmount = advisoryFeeAmount;
            this.estimatedTotal = estimatedTotal;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new ProductPurchaseEstimateSheetFragmentArgs.Builder(this.amount, this.advisoryFeeAmount, this.estimatedTotal).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\t\u0010\u000b\u001a\u00020\u0003HÂ\u0003J\t\u0010\f\u001a\u00020\u0003HÂ\u0003J\t\u0010\r\u001a\u00020\u0006HÂ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductPurchaseCashBreakdown;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "instrumentName", "", "portfolioId", "tradingRulesUIModel", "Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/trading/model/TradingRulesUIModel$Detailed;)V", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ProductPurchaseCashBreakdown extends GsRoute {
        public static final int $stable = 8;
        private final String instrumentName;
        private final String portfolioId;
        private final TradingRulesUIModel.Detailed tradingRulesUIModel;

        /* renamed from: component1, reason: from getter */
        private final String getInstrumentName() {
            return this.instrumentName;
        }

        /* renamed from: component2, reason: from getter */
        private final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component3, reason: from getter */
        private final TradingRulesUIModel.Detailed getTradingRulesUIModel() {
            return this.tradingRulesUIModel;
        }

        public static /* synthetic */ ProductPurchaseCashBreakdown copy$default(ProductPurchaseCashBreakdown productPurchaseCashBreakdown, String str, String str2, TradingRulesUIModel.Detailed detailed, int i, Object obj) {
            if ((i & 1) != 0) {
                str = productPurchaseCashBreakdown.instrumentName;
            }
            if ((i & 2) != 0) {
                str2 = productPurchaseCashBreakdown.portfolioId;
            }
            if ((i & 4) != 0) {
                detailed = productPurchaseCashBreakdown.tradingRulesUIModel;
            }
            return productPurchaseCashBreakdown.copy(str, str2, detailed);
        }

        public final ProductPurchaseCashBreakdown copy(String instrumentName, String portfolioId, TradingRulesUIModel.Detailed tradingRulesUIModel) {
            Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(tradingRulesUIModel, "tradingRulesUIModel");
            return new ProductPurchaseCashBreakdown(instrumentName, portfolioId, tradingRulesUIModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductPurchaseCashBreakdown)) {
                return false;
            }
            ProductPurchaseCashBreakdown productPurchaseCashBreakdown = (ProductPurchaseCashBreakdown) other;
            return Intrinsics.areEqual(this.instrumentName, productPurchaseCashBreakdown.instrumentName) && Intrinsics.areEqual(this.portfolioId, productPurchaseCashBreakdown.portfolioId) && Intrinsics.areEqual(this.tradingRulesUIModel, productPurchaseCashBreakdown.tradingRulesUIModel);
        }

        public int hashCode() {
            return (((this.instrumentName.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.tradingRulesUIModel.hashCode();
        }

        public String toString() {
            return "ProductPurchaseCashBreakdown(instrumentName=" + this.instrumentName + ", portfolioId=" + this.portfolioId + ", tradingRulesUIModel=" + this.tradingRulesUIModel + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductPurchaseCashBreakdown(String instrumentName, String portfolioId, TradingRulesUIModel.Detailed tradingRulesUIModel) {
            super(R.id.gsProductPurchaseCashBreakdown, null);
            Intrinsics.checkNotNullParameter(instrumentName, "instrumentName");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(tradingRulesUIModel, "tradingRulesUIModel");
            this.instrumentName = instrumentName;
            this.portfolioId = portfolioId;
            this.tradingRulesUIModel = tradingRulesUIModel;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new ProductPurchaseCashBreakdownSheetFragmentArgs.Builder(this.instrumentName, this.portfolioId, this.tradingRulesUIModel).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductReview;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "portfolioId", "", "quantity", "", "advisoryFees", "Lcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;ILcom/moneyfarm/domain/entities/trading/AdvisoryFeesEntity;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductReview extends GsRoute {
        public static final int $stable = 8;
        private final AdvisoryFeesEntity advisoryFees;
        private final DetailedInstrumentEntity certificate;
        private final String portfolioId;
        private final int quantity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductReview(DetailedInstrumentEntity certificate, String portfolioId, int i, AdvisoryFeesEntity advisoryFeesEntity) {
            super(R.id.gsProductReview, null);
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.certificate = certificate;
            this.portfolioId = portfolioId;
            this.quantity = i;
            this.advisoryFees = advisoryFeesEntity;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new ProductReviewFragmentArgs.Builder(this.certificate, this.portfolioId, this.quantity, this.advisoryFees).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductExAnteReport;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "orderId", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductExAnteReport extends GsRoute {
        public static final int $stable = 8;
        private final DetailedInstrumentEntity certificate;
        private final String orderId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductExAnteReport(DetailedInstrumentEntity certificate, String orderId) {
            super(R.id.gsProductOrderReport, null);
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            this.certificate = certificate;
            this.orderId = orderId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(GsRoute.TRADING_ORDER_ID_KEY, this.orderId), TuplesKt.to(GsRoute.PRODUCT_DETAIL_KEY, this.certificate));
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductOrderExecution;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "orderId", "", "side", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductOrderExecution$Side;", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;Lcom/moneyfarm/sections/certificates/GsRoute$ProductOrderExecution$Side;)V", "getBundle", "Landroid/os/Bundle;", "Side", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductOrderExecution extends GsRoute {
        public static final int $stable = 8;
        private final DetailedInstrumentEntity certificate;
        private final String orderId;
        private final Side side;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductOrderExecution(DetailedInstrumentEntity certificate, String orderId, Side side) {
            super(R.id.gsProductOrderExecution, null);
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            Intrinsics.checkNotNullParameter(side, "side");
            this.certificate = certificate;
            this.orderId = orderId;
            this.side = side;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(GsRoute.PRODUCT_DETAIL_KEY, this.certificate), TuplesKt.to(GsRoute.TRADING_ORDER_ID_KEY, this.orderId), TuplesKt.to(GsRoute.TRADING_SIDE_KEY, this.side));
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: GsRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductOrderExecution$Side;", "", "<init>", "(Ljava/lang/String;I)V", "BUY", "SELL", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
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
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductSellAbout;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "portfolioId", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductSellAbout extends GsRoute {
        public static final int $stable = 8;
        private final DetailedInstrumentEntity certificate;
        private final String portfolioId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductSellAbout(DetailedInstrumentEntity certificate, String portfolioId) {
            super(R.id.gsProductSellIntro, null);
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.certificate = certificate;
            this.portfolioId = portfolioId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(GsRoute.PRODUCT_DETAIL_KEY, this.certificate), TuplesKt.to("portfolioId", this.portfolioId));
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductSellConfirmation;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "portfolioId", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductSellConfirmation extends GsRoute {
        public static final int $stable = 8;
        private final DetailedInstrumentEntity certificate;
        private final String portfolioId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductSellConfirmation(DetailedInstrumentEntity certificate, String portfolioId) {
            super(R.id.gsProductSellConfirmation, null);
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.certificate = certificate;
            this.portfolioId = portfolioId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(GsRoute.PRODUCT_DETAIL_KEY, this.certificate), TuplesKt.to("portfolioId", this.portfolioId));
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductSell;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "portfolioId", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductSell extends GsRoute {
        public static final int $stable = 8;
        private final DetailedInstrumentEntity certificate;
        private final String portfolioId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductSell(DetailedInstrumentEntity certificate, String portfolioId) {
            super(R.id.gsProductSellQuantity, null);
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.certificate = certificate;
            this.portfolioId = portfolioId;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(GsRoute.PRODUCT_DETAIL_KEY, this.certificate), TuplesKt.to("portfolioId", this.portfolioId));
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$ProductSellReview;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "portfolioId", "", "quantity", "", "<init>", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;I)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductSellReview extends GsRoute {
        public static final int $stable = 8;
        private final DetailedInstrumentEntity certificate;
        private final String portfolioId;
        private final int quantity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductSellReview(DetailedInstrumentEntity certificate, String portfolioId, int i) {
            super(R.id.gsProductSellReview, null);
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.certificate = certificate;
            this.portfolioId = portfolioId;
            this.quantity = i;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(GsRoute.PRODUCT_DETAIL_KEY, this.certificate), TuplesKt.to("portfolioId", this.portfolioId), TuplesKt.to("quantity", Integer.valueOf(this.quantity)));
        }
    }

    /* compiled from: GsRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u000bHÖ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/certificates/GsRoute$W8BenForm;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "<init>", "()V", "getBundle", "Landroid/os/Bundle;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class W8BenForm extends GsRoute {
        public static final int $stable = 0;
        public static final W8BenForm INSTANCE = new W8BenForm();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof W8BenForm)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1353782726;
        }

        public String toString() {
            return "W8BenForm";
        }

        private W8BenForm() {
            super(R.id.gsW8BenFragment3, null);
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            Bundle bundle = new GsW8BenFragmentArgs.Builder(ForeignTaxFormActivity.ForeignTaxSource.FROM_GS_INSTRUMENT_PAGE).build().toBundle();
            Intrinsics.checkNotNullExpressionValue(bundle, "toBundle(...)");
            return bundle;
        }
    }
}
