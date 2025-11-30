package com.moneyfarm.sections.newproductintro;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import com.moneyfarm.R;
import com.moneyfarm.navigation.routing.RouteById;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.sections.newproductintro.lifeinsurance.data.LifeInsuranceBranch;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroRoute.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00062\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "Lcom/moneyfarm/navigation/routing/RouteById;", "id", "", "<init>", "(I)V", "Companion", "ProductIntroDetail", "ProductIntroName", "ProductIntroConfirmation", "LifeInsuranceBranchDetail", "LifeInsuranceCostsSheet", "LifeInsuranceConsent", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$LifeInsuranceBranchDetail;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$LifeInsuranceConsent;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$LifeInsuranceCostsSheet;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$ProductIntroConfirmation;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$ProductIntroDetail;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$ProductIntroName;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class ProductIntroRoute extends RouteById {
    public static final int $stable = 0;
    public static final String API_FAILED = "apiFailed";
    public static final String DIGITAL_SELLING_CONSENT = "digitalSellingConsent";
    public static final String DOCUMENTATION_TRANSMISSION_CONSENT = "documentationTransmissionConsent";
    public static final String INSTRUMENT_ID = "instrumentId";
    public static final String IS_RECURRING = "isRecurringId";
    public static final String LAUNCH_MODE = "launchMode";
    public static final String LIFE_INSURANCE_BRANCH = "lifeInsuranceBranch";
    public static final String PORTFOLIO_NAME = "portfolioName";
    public static final String PRODUCT_INTRO_TYPE = "productIntroType";

    public /* synthetic */ ProductIntroRoute(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private ProductIntroRoute(int i) {
        super(i);
    }

    /* compiled from: ProductIntroRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$ProductIntroDetail;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "forceApplicationCreation", "", "<init>", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Z)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductIntroDetail extends ProductIntroRoute {
        public static final int $stable = 0;
        private final boolean forceApplicationCreation;
        private final ProductIntroType productIntroType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductIntroDetail(ProductIntroType productIntroType, boolean z) {
            super(R.id.product_intro_detail, null);
            Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
            this.productIntroType = productIntroType;
            this.forceApplicationCreation = z;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to("productIntroType", this.productIntroType), TuplesKt.to(ProductIntroRoute.LAUNCH_MODE, Boolean.valueOf(this.forceApplicationCreation)));
        }
    }

    /* compiled from: ProductIntroRoute.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\t\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$ProductIntroName;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", ProductIntroName.IS_TRANSFER, "", ProductIntroName.IS_FIND_CHECK_TRANSFER, "instrumentId", "", "isRecurring", "<init>", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getInstrumentId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "getBundle", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductIntroName extends ProductIntroRoute {
        public static final int $stable = 0;
        public static final String INSTRUMENT_ID = "instrumentID";
        public static final String IS_FIND_CHECK_TRANSFER = "isFindCheckTransfer";
        public static final String IS_TRANSFER = "isTransfer";
        private final String instrumentId;
        private final Boolean isFindCheckTransfer;
        private final Boolean isRecurring;
        private final Boolean isTransfer;
        private final ProductIntroType productIntroType;

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: isRecurring, reason: from getter */
        public final Boolean getIsRecurring() {
            return this.isRecurring;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductIntroName(ProductIntroType productIntroType, Boolean bool, Boolean bool2, String str, Boolean bool3) {
            super(R.id.product_intro_name, null);
            Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
            this.productIntroType = productIntroType;
            this.isTransfer = bool;
            this.isFindCheckTransfer = bool2;
            this.instrumentId = str;
            this.isRecurring = bool3;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to("productIntroType", this.productIntroType), TuplesKt.to(IS_TRANSFER, this.isTransfer), TuplesKt.to(IS_FIND_CHECK_TRANSFER, this.isFindCheckTransfer), TuplesKt.to(INSTRUMENT_ID, this.instrumentId), TuplesKt.to(ProductIntroRoute.IS_RECURRING, this.isRecurring));
        }
    }

    /* compiled from: ProductIntroRoute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$ProductIntroConfirmation;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", ProductIntroConfirmation.APPLICATION, "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow;", "portfolioName", "", "<init>", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow;Ljava/lang/String;)V", "getBundle", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductIntroConfirmation extends ProductIntroRoute {
        public static final String APPLICATION = "application";
        private final PortfolioApplicationRow application;
        private final String portfolioName;
        private final ProductIntroType productIntroType;
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductIntroConfirmation(ProductIntroType productIntroType, PortfolioApplicationRow application, String portfolioName) {
            super(R.id.product_intro_confirmation, null);
            Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            this.productIntroType = productIntroType;
            this.application = application;
            this.portfolioName = portfolioName;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to("productIntroType", this.productIntroType), TuplesKt.to(APPLICATION, this.application), TuplesKt.to("portfolioName", this.portfolioName));
        }
    }

    /* compiled from: ProductIntroRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$LifeInsuranceBranchDetail;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", ProductIntroRoute.LIFE_INSURANCE_BRANCH, "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "<init>", "(Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class LifeInsuranceBranchDetail extends ProductIntroRoute {
        public static final int $stable = 0;
        private final LifeInsuranceBranch lifeInsuranceBranch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LifeInsuranceBranchDetail(LifeInsuranceBranch lifeInsuranceBranch) {
            super(R.id.life_insurance_branch_detail, null);
            Intrinsics.checkNotNullParameter(lifeInsuranceBranch, "lifeInsuranceBranch");
            this.lifeInsuranceBranch = lifeInsuranceBranch;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(ProductIntroRoute.LIFE_INSURANCE_BRANCH, this.lifeInsuranceBranch));
        }
    }

    /* compiled from: ProductIntroRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$LifeInsuranceCostsSheet;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", ProductIntroRoute.LIFE_INSURANCE_BRANCH, "Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;", "<init>", "(Lcom/moneyfarm/sections/newproductintro/lifeinsurance/data/LifeInsuranceBranch;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class LifeInsuranceCostsSheet extends ProductIntroRoute {
        public static final int $stable = 0;
        private final LifeInsuranceBranch lifeInsuranceBranch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LifeInsuranceCostsSheet(LifeInsuranceBranch lifeInsuranceBranch) {
            super(R.id.life_insurance_costs_sheet, null);
            Intrinsics.checkNotNullParameter(lifeInsuranceBranch, "lifeInsuranceBranch");
            this.lifeInsuranceBranch = lifeInsuranceBranch;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(ProductIntroRoute.LIFE_INSURANCE_BRANCH, this.lifeInsuranceBranch));
        }
    }

    /* compiled from: ProductIntroRoute.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J0\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$LifeInsuranceConsent;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", ProductIntroRoute.DIGITAL_SELLING_CONSENT, "", ProductIntroRoute.DOCUMENTATION_TRANSMISSION_CONSENT, ProductIntroRoute.API_FAILED, "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Z)V", "getDigitalSellingConsent", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDocumentationTransmissionConsent", "getApiFailed", "()Z", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Z)Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute$LifeInsuranceConsent;", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class LifeInsuranceConsent extends ProductIntroRoute {
        public static final int $stable = 0;
        private final boolean apiFailed;
        private final Boolean digitalSellingConsent;
        private final Boolean documentationTransmissionConsent;

        public static /* synthetic */ LifeInsuranceConsent copy$default(LifeInsuranceConsent lifeInsuranceConsent, Boolean bool, Boolean bool2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = lifeInsuranceConsent.digitalSellingConsent;
            }
            if ((i & 2) != 0) {
                bool2 = lifeInsuranceConsent.documentationTransmissionConsent;
            }
            if ((i & 4) != 0) {
                z = lifeInsuranceConsent.apiFailed;
            }
            return lifeInsuranceConsent.copy(bool, bool2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final Boolean getDigitalSellingConsent() {
            return this.digitalSellingConsent;
        }

        /* renamed from: component2, reason: from getter */
        public final Boolean getDocumentationTransmissionConsent() {
            return this.documentationTransmissionConsent;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getApiFailed() {
            return this.apiFailed;
        }

        public final LifeInsuranceConsent copy(Boolean digitalSellingConsent, Boolean documentationTransmissionConsent, boolean apiFailed) {
            return new LifeInsuranceConsent(digitalSellingConsent, documentationTransmissionConsent, apiFailed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LifeInsuranceConsent)) {
                return false;
            }
            LifeInsuranceConsent lifeInsuranceConsent = (LifeInsuranceConsent) other;
            return Intrinsics.areEqual(this.digitalSellingConsent, lifeInsuranceConsent.digitalSellingConsent) && Intrinsics.areEqual(this.documentationTransmissionConsent, lifeInsuranceConsent.documentationTransmissionConsent) && this.apiFailed == lifeInsuranceConsent.apiFailed;
        }

        public int hashCode() {
            Boolean bool = this.digitalSellingConsent;
            int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            Boolean bool2 = this.documentationTransmissionConsent;
            return ((hashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31) + Boolean.hashCode(this.apiFailed);
        }

        public String toString() {
            return "LifeInsuranceConsent(digitalSellingConsent=" + this.digitalSellingConsent + ", documentationTransmissionConsent=" + this.documentationTransmissionConsent + ", apiFailed=" + this.apiFailed + ")";
        }

        public LifeInsuranceConsent(Boolean bool, Boolean bool2, boolean z) {
            super(R.id.life_insurance_consent, null);
            this.digitalSellingConsent = bool;
            this.documentationTransmissionConsent = bool2;
            this.apiFailed = z;
        }

        public final boolean getApiFailed() {
            return this.apiFailed;
        }

        public final Boolean getDigitalSellingConsent() {
            return this.digitalSellingConsent;
        }

        public final Boolean getDocumentationTransmissionConsent() {
            return this.documentationTransmissionConsent;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(ProductIntroRoute.DIGITAL_SELLING_CONSENT, this.digitalSellingConsent), TuplesKt.to(ProductIntroRoute.DOCUMENTATION_TRANSMISSION_CONSENT, this.documentationTransmissionConsent), TuplesKt.to(ProductIntroRoute.API_FAILED, Boolean.valueOf(this.apiFailed)));
        }
    }
}
