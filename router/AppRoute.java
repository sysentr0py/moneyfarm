package com.moneyfarm.router;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.ActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.webkit.Profile;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.data.p002enum.PortfolioType;
import com.moneyfarm.dialogs.bottomsheets.StoryCarouselBottomSheet;
import com.moneyfarm.domain.KeyEnum;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.stories.AdvantagesMFM;
import com.moneyfarm.domain.stories.ProductAdvantagesMFM;
import com.moneyfarm.ds.delegators.Route;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity;
import com.moneyfarm.sections.cashbreakdown.CashBreakdownFragment;
import com.moneyfarm.sections.cashbreakdown.CashBreakdownUIModel;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.dashboard.shared.models.ExploreCustomHeaderRow;
import com.moneyfarm.sections.disinvestment.models.Reason;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyType;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroStories;
import com.moneyfarm.sections.portfolioUnlock.UnlockPortfolioCtaAction;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.productintro.ProductIntroType;
import com.moneyfarm.sections.stories.StoriesBottomSheetFragment;
import com.moneyfarm.sections.stories.StoriesContentType;
import com.moneyfarm.ui.StoryCardsSlider;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppRoute.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bo\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:o\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnop\u0082\u0001\u0001q¨\u0006rÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/router/AppRoute;", "Lcom/moneyfarm/ds/delegators/Route;", "RouteTo", "ModalRoute", "RouteToUnlockPortfolio", "RouteToActivities", "RouteToAddBankAccount", "RouteToAddBankAccountCallback", "RouteToAddMoney", "RouteToAddMoneyTopUp", "RouteToAddMoneyCallback", "RouteToAddMoneyTransfer", "RouteToAdvisoryCart", "RouteToAccount", "RouteToApplyPromo", "RouteToBlog", "RouteToChat", "RouteToConsultant", "RouteToCreatePipSkipIntro", "RouteToPortfolioDetail", "RouteToPortfolioDetailAsync", "RouteToRenamePortfolio", "RouteToDisinvestment", "RouteToDisinvestmentPartial", "RouteToFundingDetails", "RouteToFundingDetailsSection", "RouteToTransferPortfolio", "RouteToDashboard", "RouteToDocuments", "RouteToExplore", "RouteToExploreCustomHeader", "RouteToInvestibleCash", "RouteToInstrumentDetails", "RouteToInitialFunding", "RouteToDiscoverISA", "RouteToDiscoverXOProduct", "RouteToDiscoverGSProduct", "RouteToShareInvestingSearch", "RouteToShareInvestingCollection", "RouteToDiscoverXOPortfolio", "RouteToPortfolioInsight", "RouteToAssetTransfer", "RouteToInternalUrl", "RouteToJisaBeneficiaryUpdate", "RouteToInbox", "RouteToInvite", "RouteToJisaThirdPartyContributions", "RouteToOnBoarding", "RouteToOnBoardingCallback", "RouteToPaymentOrder", "RouteToPhoneAppointment", "RouteToPersonalDetailsUpdate", "RouteToIdentificationDocumentUpdate", "RouteToAdviceCentre", "RouteToRecommendationReview", "RouteToSuitability", "RouteToSuitabilityAssessment", "RouteToLifeInsurancePortfolioApplication", "RouteToPackages", "RouteToPerformanceBottomSheet", "RouteToProductIntroPage", "RouteToNewProductIntroPage", "RouteToProductList", "RouteToPension", "RouteToPensionInbox", "RouteToCreatePensionLandingPage", "RouteToFindCheckAndTransferJourney", "RouteToFindCheckAndTransferJourneyWithResult", "RouteToCreateSipp", "RouteToTransferOnly", "RouteToTransferOnlyCart", "RouteToMiniOnboarding", "RouteToBookAppointment", "RouteToDiscoverXoPortfolioDeeplink", "RouteToRequiredActions", "RouteToTransferOutMoney", "RouteToSecurityPage", "RouteToTransferSipp", "RouteToPensionMiniJourney", "RouteToContinuePortfolioApplication", "RouteToWithdrawalRequest", "RouteToWizardShareInvesting", "RouteToIntro", "RouteToGsInstrumentDetails", "RouteToGsSell", "RouteToGsPurchase", "RouteToSignUp", "RouteToThematicFlow", "RouteToLifeInsuranceTopUp", "RouteToExternalUri", "RouteToExternalUrl", "RouteToGuidedJourney", "RouteToForeignTaxForm", "RouteToRecurringOrderDetails", "RouteToInstrumentCorporateActionsDetails", "RouteToUpdateRecurringPaymentOrder", "RouteToSetupRecurringPayment", "RouteToRecurringPlan", "RouteToOrderDetail", "RouteToPortfolioApplicationDetail", "ModalRouteEsgStories", "ModalRouteJisaStories", "ModalRouteLiquidityPlusStories", "ModalRouteRecurringInvestmentStories", "ModalRouteContactUs", "ModalRouteThematicStory", "ModalRouteLifeInsuranceStories", "ModalRouteMfProductAdvantagesStories", "ModalRouteMfAdvantagesStories", "ModalRouteProductIntroStories", "ModalRouteShareInvestingStories", "ModalRouteNewStories", "ModalCashBreakdown", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface AppRoute extends Route {

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAccount;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToAccount extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToBlog;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToBlog extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToChat;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToChat extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToConsultant;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToConsultant extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToFundingDetails;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToFundingDetails extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToIdentificationDocumentUpdate;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToIdentificationDocumentUpdate extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return true;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToInbox;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToInbox extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToInvestibleCash;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToInvestibleCash extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToInvite;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToInvite extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToInvite> CREATOR = new Creator();

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToInvite> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToInvite createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new RouteToInvite();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToInvite[] newArray(int i) {
                return new RouteToInvite[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPackages;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToPackages extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToRequiredActions;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToRequiredActions extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToSecurityPage;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToSecurityPage extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToSuitabilityAssessment;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToSuitabilityAssessment extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToTransferPortfolio;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToTransferPortfolio extends RouteTo {
        public static final int $stable = 0;
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToWithdrawalRequest;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToWithdrawalRequest extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToWithdrawalRequest> CREATOR = new Creator();

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToWithdrawalRequest> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToWithdrawalRequest createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new RouteToWithdrawalRequest();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToWithdrawalRequest[] newArray(int i) {
                return new RouteToWithdrawalRequest[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0014\u0010\n\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteTo;", "Lcom/moneyfarm/router/AppRoute;", "<init>", "()V", "waitLogin", "", "isLogged", "canNavigate", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "navigateForced", "getNavigateForced", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class RouteTo implements AppRoute {
        public static final int $stable = 0;
        private final boolean navigateForced;

        public boolean canNavigate(UserEntity user) {
            return true;
        }

        public boolean waitLogin(boolean isLogged) {
            return !isLogged;
        }

        public boolean getNavigateForced() {
            return this.navigateForced;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRoute;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "navigateForced", "", "<init>", "(Z)V", "getNavigateForced", "()Z", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class ModalRoute extends RouteTo {
        public static final int $stable = 0;
        private final boolean navigateForced;

        public ModalRoute() {
            this(false, 1, null);
        }

        public abstract void onHandleRoute(FragmentActivity context);

        public ModalRoute(boolean z) {
            this.navigateForced = z;
        }

        public /* synthetic */ ModalRoute(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean getNavigateForced() {
            return this.navigateForced;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToUnlockPortfolio;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "portfolioId", "", "portfolioMaxValue", "", "portfolioRiskLevel", "", "portfolioIsSuitable", "", "portfolioInvestmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "timeHorizon", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "ctaAction", "Lcom/moneyfarm/sections/portfolioUnlock/UnlockPortfolioCtaAction;", "threshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "<init>", "(Ljava/lang/String;DIZLcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;Lcom/moneyfarm/sections/portfolioUnlock/UnlockPortfolioCtaAction;Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;)V", "getPortfolioId", "()Ljava/lang/String;", "getPortfolioMaxValue", "()D", "getPortfolioRiskLevel", "()I", "getPortfolioIsSuitable", "()Z", "getPortfolioInvestmentAllocation", "()Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "getTimeHorizon", "()Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "getCtaAction", "()Lcom/moneyfarm/sections/portfolioUnlock/UnlockPortfolioCtaAction;", "getThreshold", "()Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToUnlockPortfolio extends RouteTo {
        public static final int $stable = 8;
        private final UnlockPortfolioCtaAction ctaAction;
        private final String portfolioId;
        private final InvestmentAllocationEntity portfolioInvestmentAllocation;
        private final boolean portfolioIsSuitable;
        private final double portfolioMaxValue;
        private final int portfolioRiskLevel;
        private final PortfolioConstraintAmountRange threshold;
        private final TimeHorizonEntity timeHorizon;

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final double getPortfolioMaxValue() {
            return this.portfolioMaxValue;
        }

        public final int getPortfolioRiskLevel() {
            return this.portfolioRiskLevel;
        }

        public final boolean getPortfolioIsSuitable() {
            return this.portfolioIsSuitable;
        }

        public final InvestmentAllocationEntity getPortfolioInvestmentAllocation() {
            return this.portfolioInvestmentAllocation;
        }

        public final TimeHorizonEntity getTimeHorizon() {
            return this.timeHorizon;
        }

        public final UnlockPortfolioCtaAction getCtaAction() {
            return this.ctaAction;
        }

        public final PortfolioConstraintAmountRange getThreshold() {
            return this.threshold;
        }

        public RouteToUnlockPortfolio(String portfolioId, double d, int i, boolean z, InvestmentAllocationEntity portfolioInvestmentAllocation, TimeHorizonEntity timeHorizon, UnlockPortfolioCtaAction ctaAction, PortfolioConstraintAmountRange portfolioConstraintAmountRange) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioInvestmentAllocation, "portfolioInvestmentAllocation");
            Intrinsics.checkNotNullParameter(timeHorizon, "timeHorizon");
            Intrinsics.checkNotNullParameter(ctaAction, "ctaAction");
            this.portfolioId = portfolioId;
            this.portfolioMaxValue = d;
            this.portfolioRiskLevel = i;
            this.portfolioIsSuitable = z;
            this.portfolioInvestmentAllocation = portfolioInvestmentAllocation;
            this.timeHorizon = timeHorizon;
            this.ctaAction = ctaAction;
            this.threshold = portfolioConstraintAmountRange;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToActivities;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToActivities extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToActivities> CREATOR = new Creator();
        private final String portfolioId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToActivities> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToActivities createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToActivities(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToActivities[] newArray(int i) {
                return new RouteToActivities[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToActivities() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ RouteToActivities copy$default(RouteToActivities routeToActivities, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToActivities.portfolioId;
            }
            return routeToActivities.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final RouteToActivities copy(String portfolioId) {
            return new RouteToActivities(portfolioId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToActivities) && Intrinsics.areEqual(this.portfolioId, ((RouteToActivities) other).portfolioId);
        }

        public int hashCode() {
            String str = this.portfolioId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "RouteToActivities(portfolioId=" + this.portfolioId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
        }

        public /* synthetic */ RouteToActivities(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public RouteToActivities(String str) {
            this.portfolioId = str;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAddBankAccount;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToAddBankAccount extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R%\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAddBankAccountCallback;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "queryString", "", "<init>", "(Ljava/lang/String;)V", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "getParams", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToAddBankAccountCallback extends RouteTo {
        public static final int $stable = 8;
        private final Pair<String, String>[] params;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToAddBankAccountCallback() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public RouteToAddBankAccountCallback(String str) {
            this.params = RouteUtils.INSTANCE.paramsFromQueryString(str);
        }

        public /* synthetic */ RouteToAddBankAccountCallback(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final Pair<String, String>[] getParams() {
            return this.params;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAddMoney;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToAddMoney extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToAddMoney> CREATOR = new Creator();

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToAddMoney> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToAddMoney createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new RouteToAddMoney();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToAddMoney[] newArray(int i) {
                return new RouteToAddMoney[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 52\u00020\u00012\u00020\u0002:\u0003345BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003JV\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010'J\u0006\u0010(\u001a\u00020\nJ\u0013\u0010)\u001a\u00020\u001d2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\nHÖ\u0001J\t\u0010-\u001a\u00020\u0004HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\nR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u00066"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "destinationId", "", "fundingFrequency", "Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$FundingFrequency;", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "day", "", "method", "Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$Method;", "source", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$FundingFrequency;Ljava/lang/Number;Ljava/lang/Integer;Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$Method;Ljava/lang/String;)V", "getDestinationId", "()Ljava/lang/String;", "getFundingFrequency", "()Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$FundingFrequency;", "getAmount", "()Ljava/lang/Number;", "getDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMethod", "()Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$Method;", "getSource", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$FundingFrequency;Ljava/lang/Number;Ljava/lang/Integer;Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$Method;Ljava/lang/String;)Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp;", "describeContents", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "FundingFrequency", "Method", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToAddMoneyTopUp extends RouteTo implements Parcelable {
        public static final String AVAILABLE_CASH_SOURCE = "available-cash";
        private final Number amount;
        private final Integer day;
        private final String destinationId;
        private final FundingFrequency fundingFrequency;
        private final Method method;
        private final String source;
        public static final int $stable = 8;
        public static final Parcelable.Creator<RouteToAddMoneyTopUp> CREATOR = new Creator();

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToAddMoneyTopUp> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToAddMoneyTopUp createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToAddMoneyTopUp(parcel.readString(), parcel.readInt() == 0 ? null : FundingFrequency.valueOf(parcel.readString()), (Number) parcel.readSerializable(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Method.valueOf(parcel.readString()) : null, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToAddMoneyTopUp[] newArray(int i) {
                return new RouteToAddMoneyTopUp[i];
            }
        }

        public RouteToAddMoneyTopUp() {
            this(null, null, null, null, null, null, 63, null);
        }

        public static /* synthetic */ RouteToAddMoneyTopUp copy$default(RouteToAddMoneyTopUp routeToAddMoneyTopUp, String str, FundingFrequency fundingFrequency, Number number, Integer num, Method method, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToAddMoneyTopUp.destinationId;
            }
            if ((i & 2) != 0) {
                fundingFrequency = routeToAddMoneyTopUp.fundingFrequency;
            }
            if ((i & 4) != 0) {
                number = routeToAddMoneyTopUp.amount;
            }
            if ((i & 8) != 0) {
                num = routeToAddMoneyTopUp.day;
            }
            if ((i & 16) != 0) {
                method = routeToAddMoneyTopUp.method;
            }
            if ((i & 32) != 0) {
                str2 = routeToAddMoneyTopUp.source;
            }
            Method method2 = method;
            String str3 = str2;
            return routeToAddMoneyTopUp.copy(str, fundingFrequency, number, num, method2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getDestinationId() {
            return this.destinationId;
        }

        /* renamed from: component2, reason: from getter */
        public final FundingFrequency getFundingFrequency() {
            return this.fundingFrequency;
        }

        /* renamed from: component3, reason: from getter */
        public final Number getAmount() {
            return this.amount;
        }

        /* renamed from: component4, reason: from getter */
        public final Integer getDay() {
            return this.day;
        }

        /* renamed from: component5, reason: from getter */
        public final Method getMethod() {
            return this.method;
        }

        /* renamed from: component6, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public final RouteToAddMoneyTopUp copy(String destinationId, FundingFrequency fundingFrequency, Number amount, Integer day, Method method, String source) {
            return new RouteToAddMoneyTopUp(destinationId, fundingFrequency, amount, day, method, source);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToAddMoneyTopUp)) {
                return false;
            }
            RouteToAddMoneyTopUp routeToAddMoneyTopUp = (RouteToAddMoneyTopUp) other;
            return Intrinsics.areEqual(this.destinationId, routeToAddMoneyTopUp.destinationId) && this.fundingFrequency == routeToAddMoneyTopUp.fundingFrequency && Intrinsics.areEqual(this.amount, routeToAddMoneyTopUp.amount) && Intrinsics.areEqual(this.day, routeToAddMoneyTopUp.day) && this.method == routeToAddMoneyTopUp.method && Intrinsics.areEqual(this.source, routeToAddMoneyTopUp.source);
        }

        public int hashCode() {
            String str = this.destinationId;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            FundingFrequency fundingFrequency = this.fundingFrequency;
            int hashCode2 = (hashCode + (fundingFrequency == null ? 0 : fundingFrequency.hashCode())) * 31;
            Number number = this.amount;
            int hashCode3 = (hashCode2 + (number == null ? 0 : number.hashCode())) * 31;
            Integer num = this.day;
            int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
            Method method = this.method;
            int hashCode5 = (hashCode4 + (method == null ? 0 : method.hashCode())) * 31;
            String str2 = this.source;
            return hashCode5 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "RouteToAddMoneyTopUp(destinationId=" + this.destinationId + ", fundingFrequency=" + this.fundingFrequency + ", amount=" + this.amount + ", day=" + this.day + ", method=" + this.method + ", source=" + this.source + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.destinationId);
            FundingFrequency fundingFrequency = this.fundingFrequency;
            if (fundingFrequency == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(fundingFrequency.name());
            }
            dest.writeSerializable(this.amount);
            Integer num = this.day;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            Method method = this.method;
            if (method == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(method.name());
            }
            dest.writeString(this.source);
        }

        public /* synthetic */ RouteToAddMoneyTopUp(String str, FundingFrequency fundingFrequency, Number number, Integer num, Method method, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : fundingFrequency, (i & 4) != 0 ? null : number, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : method, (i & 32) != 0 ? null : str2);
        }

        public final String getDestinationId() {
            return this.destinationId;
        }

        public final FundingFrequency getFundingFrequency() {
            return this.fundingFrequency;
        }

        public final Number getAmount() {
            return this.amount;
        }

        public final Integer getDay() {
            return this.day;
        }

        public final Method getMethod() {
            return this.method;
        }

        public final String getSource() {
            return this.source;
        }

        public RouteToAddMoneyTopUp(String str, FundingFrequency fundingFrequency, Number number, Integer num, Method method, String str2) {
            this.destinationId = str;
            this.fundingFrequency = fundingFrequency;
            this.amount = number;
            this.day = num;
            this.method = method;
            this.source = str2;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$FundingFrequency;", "", "frequency", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getFrequency", "()Ljava/lang/String;", "ONE_OFF", "MONTHLY", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class FundingFrequency {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ FundingFrequency[] $VALUES;
            private final String frequency;
            public static final FundingFrequency ONE_OFF = new FundingFrequency("ONE_OFF", 0, "one-off");
            public static final FundingFrequency MONTHLY = new FundingFrequency("MONTHLY", 1, "monthly");

            private static final /* synthetic */ FundingFrequency[] $values() {
                return new FundingFrequency[]{ONE_OFF, MONTHLY};
            }

            public static EnumEntries<FundingFrequency> getEntries() {
                return $ENTRIES;
            }

            public static FundingFrequency valueOf(String str) {
                return (FundingFrequency) Enum.valueOf(FundingFrequency.class, str);
            }

            public static FundingFrequency[] values() {
                return (FundingFrequency[]) $VALUES.clone();
            }

            private FundingFrequency(String str, int i, String str2) {
                this.frequency = str2;
            }

            public final String getFrequency() {
                return this.frequency;
            }

            static {
                FundingFrequency[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTopUp$Method;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "DirectDebit", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Method implements KeyEnum {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Method[] $VALUES;
            public static final Method DirectDebit = new Method("DirectDebit", 0, "direct-debit");
            private final String key;

            private static final /* synthetic */ Method[] $values() {
                return new Method[]{DirectDebit};
            }

            public static EnumEntries<Method> getEntries() {
                return $ENTRIES;
            }

            public static Method valueOf(String str) {
                return (Method) Enum.valueOf(Method.class, str);
            }

            public static Method[] values() {
                return (Method[]) $VALUES.clone();
            }

            private Method(String str, int i, String str2) {
                this.key = str2;
            }

            @Override // com.moneyfarm.domain.KeyEnum
            public String getKey() {
                return this.key;
            }

            static {
                Method[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R%\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyCallback;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "queryString", "", "<init>", "(Ljava/lang/String;)V", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "getParams", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToAddMoneyCallback extends RouteTo {
        public static final int $stable = 8;
        private final Pair<String, String>[] params;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToAddMoneyCallback() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public RouteToAddMoneyCallback(String str) {
            this.params = RouteUtils.INSTANCE.paramsFromQueryString(str);
        }

        public /* synthetic */ RouteToAddMoneyCallback(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final Pair<String, String>[] getParams() {
            return this.params;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAddMoneyTransfer;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "destinationPortfolioId", "", "<init>", "(Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/String;)V", "getProduct", "()Lcom/moneyfarm/domain/entities/product/ProductEntity;", "getDestinationPortfolioId", "()Ljava/lang/String;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToAddMoneyTransfer extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToAddMoneyTransfer> CREATOR = new Creator();
        private final String destinationPortfolioId;
        private final ProductEntity product;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToAddMoneyTransfer> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToAddMoneyTransfer createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToAddMoneyTransfer(parcel.readInt() == 0 ? null : ProductEntity.valueOf(parcel.readString()), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToAddMoneyTransfer[] newArray(int i) {
                return new RouteToAddMoneyTransfer[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToAddMoneyTransfer() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            ProductEntity productEntity = this.product;
            if (productEntity == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(productEntity.name());
            }
            dest.writeString(this.destinationPortfolioId);
        }

        public /* synthetic */ RouteToAddMoneyTransfer(ProductEntity productEntity, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : productEntity, (i & 2) != 0 ? null : str);
        }

        public final String getDestinationPortfolioId() {
            return this.destinationPortfolioId;
        }

        public final ProductEntity getProduct() {
            return this.product;
        }

        public RouteToAddMoneyTransfer(ProductEntity productEntity, String str) {
            this.product = productEntity;
            this.destinationPortfolioId = str;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAdvisoryCart;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToAdvisoryCart extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToApplyPromo;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "promoCode", "", "<init>", "(Ljava/lang/String;)V", "getPromoCode", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToApplyPromo extends RouteTo {
        public static final int $stable = 0;
        private final String promoCode;

        public RouteToApplyPromo(String promoCode) {
            Intrinsics.checkNotNullParameter(promoCode, "promoCode");
            this.promoCode = promoCode;
        }

        public final String getPromoCode() {
            return this.promoCode;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToCreatePipSkipIntro;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "forced", "", "<init>", "(Z)V", "getForced", "()Z", "force", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToCreatePipSkipIntro extends RouteTo {
        public static final int $stable = 0;
        private final boolean forced;

        public RouteToCreatePipSkipIntro() {
            this(false, 1, null);
        }

        public RouteToCreatePipSkipIntro(boolean z) {
            this.forced = z;
        }

        public /* synthetic */ RouteToCreatePipSkipIntro(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getForced() {
            return this.forced;
        }

        public final RouteToCreatePipSkipIntro force() {
            return new RouteToCreatePipSkipIntro(true);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPortfolioDetail;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "portfolioName", "paymentStatus", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;)V", "getPortfolioId", "()Ljava/lang/String;", "getPortfolioName", "getPaymentStatus", "()Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToPortfolioDetail extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToPortfolioDetail> CREATOR = new Creator();
        private final PaymentEntity.Status paymentStatus;
        private final String portfolioId;
        private final String portfolioName;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToPortfolioDetail> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToPortfolioDetail createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToPortfolioDetail(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : PaymentEntity.Status.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToPortfolioDetail[] newArray(int i) {
                return new RouteToPortfolioDetail[i];
            }
        }

        public static /* synthetic */ RouteToPortfolioDetail copy$default(RouteToPortfolioDetail routeToPortfolioDetail, String str, String str2, PaymentEntity.Status status, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToPortfolioDetail.portfolioId;
            }
            if ((i & 2) != 0) {
                str2 = routeToPortfolioDetail.portfolioName;
            }
            if ((i & 4) != 0) {
                status = routeToPortfolioDetail.paymentStatus;
            }
            return routeToPortfolioDetail.copy(str, str2, status);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        /* renamed from: component3, reason: from getter */
        public final PaymentEntity.Status getPaymentStatus() {
            return this.paymentStatus;
        }

        public final RouteToPortfolioDetail copy(String portfolioId, String portfolioName, PaymentEntity.Status paymentStatus) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            return new RouteToPortfolioDetail(portfolioId, portfolioName, paymentStatus);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToPortfolioDetail)) {
                return false;
            }
            RouteToPortfolioDetail routeToPortfolioDetail = (RouteToPortfolioDetail) other;
            return Intrinsics.areEqual(this.portfolioId, routeToPortfolioDetail.portfolioId) && Intrinsics.areEqual(this.portfolioName, routeToPortfolioDetail.portfolioName) && this.paymentStatus == routeToPortfolioDetail.paymentStatus;
        }

        public int hashCode() {
            int hashCode = ((this.portfolioId.hashCode() * 31) + this.portfolioName.hashCode()) * 31;
            PaymentEntity.Status status = this.paymentStatus;
            return hashCode + (status == null ? 0 : status.hashCode());
        }

        public String toString() {
            return "RouteToPortfolioDetail(portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", paymentStatus=" + this.paymentStatus + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
            dest.writeString(this.portfolioName);
            PaymentEntity.Status status = this.paymentStatus;
            if (status == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(status.name());
            }
        }

        public /* synthetic */ RouteToPortfolioDetail(String str, String str2, PaymentEntity.Status status, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : status);
        }

        public final PaymentEntity.Status getPaymentStatus() {
            return this.paymentStatus;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public RouteToPortfolioDetail(String portfolioId, String portfolioName, PaymentEntity.Status status) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            this.portfolioId = portfolioId;
            this.portfolioName = portfolioName;
            this.paymentStatus = status;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPortfolioDetailAsync;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToPortfolioDetailAsync extends RouteTo {
        public static final int $stable = 0;
        private final String portfolioId;

        public RouteToPortfolioDetailAsync(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToRenamePortfolio;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "portfolioName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getPortfolioName", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToRenamePortfolio extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToRenamePortfolio> CREATOR = new Creator();
        private final String portfolioId;
        private final String portfolioName;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToRenamePortfolio> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToRenamePortfolio createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToRenamePortfolio(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToRenamePortfolio[] newArray(int i) {
                return new RouteToRenamePortfolio[i];
            }
        }

        public static /* synthetic */ RouteToRenamePortfolio copy$default(RouteToRenamePortfolio routeToRenamePortfolio, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToRenamePortfolio.portfolioId;
            }
            if ((i & 2) != 0) {
                str2 = routeToRenamePortfolio.portfolioName;
            }
            return routeToRenamePortfolio.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public final RouteToRenamePortfolio copy(String portfolioId, String portfolioName) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            return new RouteToRenamePortfolio(portfolioId, portfolioName);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToRenamePortfolio)) {
                return false;
            }
            RouteToRenamePortfolio routeToRenamePortfolio = (RouteToRenamePortfolio) other;
            return Intrinsics.areEqual(this.portfolioId, routeToRenamePortfolio.portfolioId) && Intrinsics.areEqual(this.portfolioName, routeToRenamePortfolio.portfolioName);
        }

        public int hashCode() {
            return (this.portfolioId.hashCode() * 31) + this.portfolioName.hashCode();
        }

        public String toString() {
            return "RouteToRenamePortfolio(portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
            dest.writeString(this.portfolioName);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public RouteToRenamePortfolio(String portfolioId, String portfolioName) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            this.portfolioId = portfolioId;
            this.portfolioName = portfolioName;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0015R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDisinvestment;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;)V", "getPortfolioId", "()Ljava/lang/String;", "getInvestmentStyle", "()Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "component2", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToDisinvestment extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToDisinvestment> CREATOR = new Creator();
        private final InvestmentStyleEntity investmentStyle;
        private final String portfolioId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToDisinvestment> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDisinvestment createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToDisinvestment(parcel.readString(), InvestmentStyleEntity.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDisinvestment[] newArray(int i) {
                return new RouteToDisinvestment[i];
            }
        }

        public static /* synthetic */ RouteToDisinvestment copy$default(RouteToDisinvestment routeToDisinvestment, String str, InvestmentStyleEntity investmentStyleEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToDisinvestment.portfolioId;
            }
            if ((i & 2) != 0) {
                investmentStyleEntity = routeToDisinvestment.investmentStyle;
            }
            return routeToDisinvestment.copy(str, investmentStyleEntity);
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return true;
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final RouteToDisinvestment copy(String portfolioId, InvestmentStyleEntity investmentStyle) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            return new RouteToDisinvestment(portfolioId, investmentStyle);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToDisinvestment)) {
                return false;
            }
            RouteToDisinvestment routeToDisinvestment = (RouteToDisinvestment) other;
            return Intrinsics.areEqual(this.portfolioId, routeToDisinvestment.portfolioId) && this.investmentStyle == routeToDisinvestment.investmentStyle;
        }

        public int hashCode() {
            return (this.portfolioId.hashCode() * 31) + this.investmentStyle.hashCode();
        }

        public String toString() {
            return "RouteToDisinvestment(portfolioId=" + this.portfolioId + ", investmentStyle=" + this.investmentStyle + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
            dest.writeString(this.investmentStyle.name());
        }

        public final InvestmentStyleEntity getInvestmentStyle() {
            return this.investmentStyle;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public RouteToDisinvestment(String portfolioId, InvestmentStyleEntity investmentStyle) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
            this.portfolioId = portfolioId;
            this.investmentStyle = investmentStyle;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0013\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0018R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006#"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDisinvestmentPartial;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "reason", "Lcom/moneyfarm/sections/disinvestment/models/Reason;", "startFromStep", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/disinvestment/models/Reason;Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getReason", "()Lcom/moneyfarm/sections/disinvestment/models/Reason;", "getStartFromStep", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToDisinvestmentPartial extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToDisinvestmentPartial> CREATOR = new Creator();
        private final String portfolioId;
        private final Reason reason;
        private final String startFromStep;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToDisinvestmentPartial> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDisinvestmentPartial createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToDisinvestmentPartial(parcel.readString(), Reason.valueOf(parcel.readString()), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDisinvestmentPartial[] newArray(int i) {
                return new RouteToDisinvestmentPartial[i];
            }
        }

        public static /* synthetic */ RouteToDisinvestmentPartial copy$default(RouteToDisinvestmentPartial routeToDisinvestmentPartial, String str, Reason reason, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToDisinvestmentPartial.portfolioId;
            }
            if ((i & 2) != 0) {
                reason = routeToDisinvestmentPartial.reason;
            }
            if ((i & 4) != 0) {
                str2 = routeToDisinvestmentPartial.startFromStep;
            }
            return routeToDisinvestmentPartial.copy(str, reason, str2);
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return true;
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final Reason getReason() {
            return this.reason;
        }

        /* renamed from: component3, reason: from getter */
        public final String getStartFromStep() {
            return this.startFromStep;
        }

        public final RouteToDisinvestmentPartial copy(String portfolioId, Reason reason, String startFromStep) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(startFromStep, "startFromStep");
            return new RouteToDisinvestmentPartial(portfolioId, reason, startFromStep);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToDisinvestmentPartial)) {
                return false;
            }
            RouteToDisinvestmentPartial routeToDisinvestmentPartial = (RouteToDisinvestmentPartial) other;
            return Intrinsics.areEqual(this.portfolioId, routeToDisinvestmentPartial.portfolioId) && this.reason == routeToDisinvestmentPartial.reason && Intrinsics.areEqual(this.startFromStep, routeToDisinvestmentPartial.startFromStep);
        }

        public int hashCode() {
            return (((this.portfolioId.hashCode() * 31) + this.reason.hashCode()) * 31) + this.startFromStep.hashCode();
        }

        public String toString() {
            return "RouteToDisinvestmentPartial(portfolioId=" + this.portfolioId + ", reason=" + this.reason + ", startFromStep=" + this.startFromStep + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
            dest.writeString(this.reason.name());
            dest.writeString(this.startFromStep);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final Reason getReason() {
            return this.reason;
        }

        public final String getStartFromStep() {
            return this.startFromStep;
        }

        public RouteToDisinvestmentPartial(String portfolioId, Reason reason, String startFromStep) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(startFromStep, "startFromStep");
            this.portfolioId = portfolioId;
            this.reason = reason;
            this.startFromStep = startFromStep;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToFundingDetailsSection;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "section", "Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsActivity$Section;", "<init>", "(Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsActivity$Section;)V", "getSection", "()Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsActivity$Section;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToFundingDetailsSection extends RouteTo {
        public static final int $stable = 0;
        private final FundingDetailsActivity.Section section;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToFundingDetailsSection() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public RouteToFundingDetailsSection(FundingDetailsActivity.Section section) {
            this.section = section;
        }

        public /* synthetic */ RouteToFundingDetailsSection(FundingDetailsActivity.Section section, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : section);
        }

        public final FundingDetailsActivity.Section getSection() {
            return this.section;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDashboard;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "variant", "Lcom/moneyfarm/router/AppRoute$RouteToDashboard$VariantType;", "<init>", "(Lcom/moneyfarm/router/AppRoute$RouteToDashboard$VariantType;)V", "getVariant", "()Lcom/moneyfarm/router/AppRoute$RouteToDashboard$VariantType;", "VariantType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToDashboard extends RouteTo {
        public static final int $stable = 0;
        private final VariantType variant;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToDashboard() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDashboard$VariantType;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "waitContentLoaded", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getKey", "()Ljava/lang/String;", "getWaitContentLoaded", "()Z", "InviteAFriend", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class VariantType implements KeyEnum {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ VariantType[] $VALUES;
            public static final VariantType InviteAFriend = new VariantType("InviteAFriend", 0, "invite-a-friend", true);
            private final String key;
            private final boolean waitContentLoaded;

            private static final /* synthetic */ VariantType[] $values() {
                return new VariantType[]{InviteAFriend};
            }

            public static EnumEntries<VariantType> getEntries() {
                return $ENTRIES;
            }

            public static VariantType valueOf(String str) {
                return (VariantType) Enum.valueOf(VariantType.class, str);
            }

            public static VariantType[] values() {
                return (VariantType[]) $VALUES.clone();
            }

            private VariantType(String str, int i, String str2, boolean z) {
                this.key = str2;
                this.waitContentLoaded = z;
            }

            @Override // com.moneyfarm.domain.KeyEnum
            public String getKey() {
                return this.key;
            }

            public final boolean getWaitContentLoaded() {
                return this.waitContentLoaded;
            }

            static {
                VariantType[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        public RouteToDashboard(VariantType variantType) {
            this.variant = variantType;
        }

        public /* synthetic */ RouteToDashboard(VariantType variantType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : variantType);
        }

        public final VariantType getVariant() {
            return this.variant;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDocuments;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToDocuments extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\fHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToExplore;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "clearCustomHeader", "", "<init>", "(Z)V", "getClearCustomHeader", "()Z", "component1", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToExplore extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToExplore> CREATOR = new Creator();
        private final boolean clearCustomHeader;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToExplore> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToExplore createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToExplore(parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToExplore[] newArray(int i) {
                return new RouteToExplore[i];
            }
        }

        public RouteToExplore() {
            this(false, 1, null);
        }

        public static /* synthetic */ RouteToExplore copy$default(RouteToExplore routeToExplore, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = routeToExplore.clearCustomHeader;
            }
            return routeToExplore.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getClearCustomHeader() {
            return this.clearCustomHeader;
        }

        public final RouteToExplore copy(boolean clearCustomHeader) {
            return new RouteToExplore(clearCustomHeader);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToExplore) && this.clearCustomHeader == ((RouteToExplore) other).clearCustomHeader;
        }

        public int hashCode() {
            return Boolean.hashCode(this.clearCustomHeader);
        }

        public String toString() {
            return "RouteToExplore(clearCustomHeader=" + this.clearCustomHeader + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.clearCustomHeader ? 1 : 0);
        }

        public /* synthetic */ RouteToExplore(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getClearCustomHeader() {
            return this.clearCustomHeader;
        }

        public RouteToExplore(boolean z) {
            this.clearCustomHeader = z;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToExploreCustomHeader;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "customHeader", "Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;", "<init>", "(Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;)V", "getCustomHeader", "()Lcom/moneyfarm/sections/dashboard/shared/models/ExploreCustomHeaderRow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToExploreCustomHeader extends RouteTo {
        public static final int $stable = 8;
        private final ExploreCustomHeaderRow customHeader;

        public RouteToExploreCustomHeader(ExploreCustomHeaderRow customHeader) {
            Intrinsics.checkNotNullParameter(customHeader, "customHeader");
            this.customHeader = customHeader;
        }

        public final ExploreCustomHeaderRow getCustomHeader() {
            return this.customHeader;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToInstrumentDetails;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "args", "Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;", "<init>", "(Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;)V", "getArgs", "()Lcom/moneyfarm/sections/instrument/model/InstrumentDetailsPageArgs;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToInstrumentDetails extends RouteTo {
        public static final int $stable = 0;
        private final InstrumentDetailsPageArgs args;

        public static /* synthetic */ RouteToInstrumentDetails copy$default(RouteToInstrumentDetails routeToInstrumentDetails, InstrumentDetailsPageArgs instrumentDetailsPageArgs, int i, Object obj) {
            if ((i & 1) != 0) {
                instrumentDetailsPageArgs = routeToInstrumentDetails.args;
            }
            return routeToInstrumentDetails.copy(instrumentDetailsPageArgs);
        }

        /* renamed from: component1, reason: from getter */
        public final InstrumentDetailsPageArgs getArgs() {
            return this.args;
        }

        public final RouteToInstrumentDetails copy(InstrumentDetailsPageArgs args) {
            Intrinsics.checkNotNullParameter(args, "args");
            return new RouteToInstrumentDetails(args);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToInstrumentDetails) && Intrinsics.areEqual(this.args, ((RouteToInstrumentDetails) other).args);
        }

        public int hashCode() {
            return this.args.hashCode();
        }

        public String toString() {
            return "RouteToInstrumentDetails(args=" + this.args + ")";
        }

        public RouteToInstrumentDetails(InstrumentDetailsPageArgs args) {
            Intrinsics.checkNotNullParameter(args, "args");
            this.args = args;
        }

        public final InstrumentDetailsPageArgs getArgs() {
            return this.args;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToInitialFunding;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToInitialFunding extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToInitialFunding> CREATOR = new Creator();
        private final String portfolioId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToInitialFunding> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToInitialFunding createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToInitialFunding(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToInitialFunding[] newArray(int i) {
                return new RouteToInitialFunding[i];
            }
        }

        public static /* synthetic */ RouteToInitialFunding copy$default(RouteToInitialFunding routeToInitialFunding, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToInitialFunding.portfolioId;
            }
            return routeToInitialFunding.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final RouteToInitialFunding copy(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new RouteToInitialFunding(portfolioId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToInitialFunding) && Intrinsics.areEqual(this.portfolioId, ((RouteToInitialFunding) other).portfolioId);
        }

        public int hashCode() {
            return this.portfolioId.hashCode();
        }

        public String toString() {
            return "RouteToInitialFunding(portfolioId=" + this.portfolioId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public RouteToInitialFunding(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDiscoverISA;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToDiscoverISA extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J+\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0013\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001aR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006&"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDiscoverXOProduct;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", ProductIntroRoute.LAUNCH_MODE, "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "<init>", "(Lcom/moneyfarm/domain/entities/product/XOProductEntity;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;)V", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getLaunchMode", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToDiscoverXOProduct extends RouteTo implements Parcelable {
        public static final int $stable = 8;
        public static final Parcelable.Creator<RouteToDiscoverXOProduct> CREATOR = new Creator();
        private final AssetTypeEntity assetType;
        private final XODiscoveryRootArgs.LaunchMode launchMode;
        private final XOProductEntity product;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToDiscoverXOProduct> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDiscoverXOProduct createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToDiscoverXOProduct(XOProductEntity.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : AssetTypeEntity.valueOf(parcel.readString()), (XODiscoveryRootArgs.LaunchMode) parcel.readParcelable(RouteToDiscoverXOProduct.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDiscoverXOProduct[] newArray(int i) {
                return new RouteToDiscoverXOProduct[i];
            }
        }

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PlatformEntity.values().length];
                try {
                    iArr[PlatformEntity.IT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlatformEntity.GB.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static /* synthetic */ RouteToDiscoverXOProduct copy$default(RouteToDiscoverXOProduct routeToDiscoverXOProduct, XOProductEntity xOProductEntity, AssetTypeEntity assetTypeEntity, XODiscoveryRootArgs.LaunchMode launchMode, int i, Object obj) {
            if ((i & 1) != 0) {
                xOProductEntity = routeToDiscoverXOProduct.product;
            }
            if ((i & 2) != 0) {
                assetTypeEntity = routeToDiscoverXOProduct.assetType;
            }
            if ((i & 4) != 0) {
                launchMode = routeToDiscoverXOProduct.launchMode;
            }
            return routeToDiscoverXOProduct.copy(xOProductEntity, assetTypeEntity, launchMode);
        }

        /* renamed from: component1, reason: from getter */
        public final XOProductEntity getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final AssetTypeEntity getAssetType() {
            return this.assetType;
        }

        /* renamed from: component3, reason: from getter */
        public final XODiscoveryRootArgs.LaunchMode getLaunchMode() {
            return this.launchMode;
        }

        public final RouteToDiscoverXOProduct copy(XOProductEntity product, AssetTypeEntity assetType, XODiscoveryRootArgs.LaunchMode launchMode) {
            Intrinsics.checkNotNullParameter(product, "product");
            return new RouteToDiscoverXOProduct(product, assetType, launchMode);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToDiscoverXOProduct)) {
                return false;
            }
            RouteToDiscoverXOProduct routeToDiscoverXOProduct = (RouteToDiscoverXOProduct) other;
            return this.product == routeToDiscoverXOProduct.product && this.assetType == routeToDiscoverXOProduct.assetType && Intrinsics.areEqual(this.launchMode, routeToDiscoverXOProduct.launchMode);
        }

        public int hashCode() {
            int hashCode = this.product.hashCode() * 31;
            AssetTypeEntity assetTypeEntity = this.assetType;
            int hashCode2 = (hashCode + (assetTypeEntity == null ? 0 : assetTypeEntity.hashCode())) * 31;
            XODiscoveryRootArgs.LaunchMode launchMode = this.launchMode;
            return hashCode2 + (launchMode != null ? launchMode.hashCode() : 0);
        }

        public String toString() {
            return "RouteToDiscoverXOProduct(product=" + this.product + ", assetType=" + this.assetType + ", launchMode=" + this.launchMode + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.product.name());
            AssetTypeEntity assetTypeEntity = this.assetType;
            if (assetTypeEntity == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(assetTypeEntity.name());
            }
            dest.writeParcelable(this.launchMode, flags);
        }

        public /* synthetic */ RouteToDiscoverXOProduct(XOProductEntity xOProductEntity, AssetTypeEntity assetTypeEntity, XODiscoveryRootArgs.LaunchMode launchMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(xOProductEntity, (i & 2) != 0 ? null : assetTypeEntity, (i & 4) != 0 ? null : launchMode);
        }

        public final AssetTypeEntity getAssetType() {
            return this.assetType;
        }

        public final XODiscoveryRootArgs.LaunchMode getLaunchMode() {
            return this.launchMode;
        }

        public final XOProductEntity getProduct() {
            return this.product;
        }

        public RouteToDiscoverXOProduct(XOProductEntity product, AssetTypeEntity assetTypeEntity, XODiscoveryRootArgs.LaunchMode launchMode) {
            Intrinsics.checkNotNullParameter(product, "product");
            this.product = product;
            this.assetType = assetTypeEntity;
            this.launchMode = launchMode;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            PlatformEntity platform = user != null ? user.getPlatform() : null;
            int i = platform == null ? -1 : WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i != -1) {
                if (i != 1) {
                    if (i == 2) {
                        return true;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (this.product == XOProductEntity.Gia) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDiscoverGSProduct;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", GsRoute.SELECTED_TAB_KEY, "Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "<init>", "(Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;)V", "getSelectedTab", "()Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToDiscoverGSProduct extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToDiscoverGSProduct> CREATOR = new Creator();
        private final GSProductCategoryTab selectedTab;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToDiscoverGSProduct> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDiscoverGSProduct createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToDiscoverGSProduct(parcel.readInt() == 0 ? null : GSProductCategoryTab.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDiscoverGSProduct[] newArray(int i) {
                return new RouteToDiscoverGSProduct[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToDiscoverGSProduct() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ RouteToDiscoverGSProduct copy$default(RouteToDiscoverGSProduct routeToDiscoverGSProduct, GSProductCategoryTab gSProductCategoryTab, int i, Object obj) {
            if ((i & 1) != 0) {
                gSProductCategoryTab = routeToDiscoverGSProduct.selectedTab;
            }
            return routeToDiscoverGSProduct.copy(gSProductCategoryTab);
        }

        /* renamed from: component1, reason: from getter */
        public final GSProductCategoryTab getSelectedTab() {
            return this.selectedTab;
        }

        public final RouteToDiscoverGSProduct copy(GSProductCategoryTab selectedTab) {
            return new RouteToDiscoverGSProduct(selectedTab);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToDiscoverGSProduct) && this.selectedTab == ((RouteToDiscoverGSProduct) other).selectedTab;
        }

        public int hashCode() {
            GSProductCategoryTab gSProductCategoryTab = this.selectedTab;
            if (gSProductCategoryTab == null) {
                return 0;
            }
            return gSProductCategoryTab.hashCode();
        }

        public String toString() {
            return "RouteToDiscoverGSProduct(selectedTab=" + this.selectedTab + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            GSProductCategoryTab gSProductCategoryTab = this.selectedTab;
            if (gSProductCategoryTab == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(gSProductCategoryTab.name());
            }
        }

        public /* synthetic */ RouteToDiscoverGSProduct(GSProductCategoryTab gSProductCategoryTab, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : gSProductCategoryTab);
        }

        public final GSProductCategoryTab getSelectedTab() {
            return this.selectedTab;
        }

        public RouteToDiscoverGSProduct(GSProductCategoryTab gSProductCategoryTab) {
            this.selectedTab = gSProductCategoryTab;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.IT;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToShareInvestingSearch;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "portfolioId", "", "<init>", "(Lcom/moneyfarm/domain/entities/product/XOProductEntity;Ljava/lang/String;)V", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getPortfolioId", "()Ljava/lang/String;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToShareInvestingSearch extends RouteTo {
        public static final int $stable = 0;
        private final String portfolioId;
        private final XOProductEntity product;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PlatformEntity.values().length];
                try {
                    iArr[PlatformEntity.IT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PlatformEntity.GB.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static /* synthetic */ RouteToShareInvestingSearch copy$default(RouteToShareInvestingSearch routeToShareInvestingSearch, XOProductEntity xOProductEntity, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                xOProductEntity = routeToShareInvestingSearch.product;
            }
            if ((i & 2) != 0) {
                str = routeToShareInvestingSearch.portfolioId;
            }
            return routeToShareInvestingSearch.copy(xOProductEntity, str);
        }

        /* renamed from: component1, reason: from getter */
        public final XOProductEntity getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final RouteToShareInvestingSearch copy(XOProductEntity product, String portfolioId) {
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new RouteToShareInvestingSearch(product, portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToShareInvestingSearch)) {
                return false;
            }
            RouteToShareInvestingSearch routeToShareInvestingSearch = (RouteToShareInvestingSearch) other;
            return this.product == routeToShareInvestingSearch.product && Intrinsics.areEqual(this.portfolioId, routeToShareInvestingSearch.portfolioId);
        }

        public int hashCode() {
            return (this.product.hashCode() * 31) + this.portfolioId.hashCode();
        }

        public String toString() {
            return "RouteToShareInvestingSearch(product=" + this.product + ", portfolioId=" + this.portfolioId + ")";
        }

        public RouteToShareInvestingSearch(XOProductEntity product, String portfolioId) {
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.product = product;
            this.portfolioId = portfolioId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final XOProductEntity getProduct() {
            return this.product;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            PlatformEntity platform = user != null ? user.getPlatform() : null;
            int i = platform == null ? -1 : WhenMappings.$EnumSwitchMapping$0[platform.ordinal()];
            if (i != -1) {
                if (i != 1) {
                    if (i == 2) {
                        return true;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (this.product == XOProductEntity.Gia) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToShareInvestingCollection;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "portfolioId", "", "collectionId", "collectionTitle", "<init>", "(Lcom/moneyfarm/domain/entities/product/XOProductEntity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getPortfolioId", "()Ljava/lang/String;", "getCollectionId", "getCollectionTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToShareInvestingCollection extends RouteTo {
        public static final int $stable = 0;
        private final String collectionId;
        private final String collectionTitle;
        private final String portfolioId;
        private final XOProductEntity product;

        public static /* synthetic */ RouteToShareInvestingCollection copy$default(RouteToShareInvestingCollection routeToShareInvestingCollection, XOProductEntity xOProductEntity, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                xOProductEntity = routeToShareInvestingCollection.product;
            }
            if ((i & 2) != 0) {
                str = routeToShareInvestingCollection.portfolioId;
            }
            if ((i & 4) != 0) {
                str2 = routeToShareInvestingCollection.collectionId;
            }
            if ((i & 8) != 0) {
                str3 = routeToShareInvestingCollection.collectionTitle;
            }
            return routeToShareInvestingCollection.copy(xOProductEntity, str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final XOProductEntity getProduct() {
            return this.product;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        /* renamed from: component4, reason: from getter */
        public final String getCollectionTitle() {
            return this.collectionTitle;
        }

        public final RouteToShareInvestingCollection copy(XOProductEntity product, String portfolioId, String collectionId, String collectionTitle) {
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            Intrinsics.checkNotNullParameter(collectionTitle, "collectionTitle");
            return new RouteToShareInvestingCollection(product, portfolioId, collectionId, collectionTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToShareInvestingCollection)) {
                return false;
            }
            RouteToShareInvestingCollection routeToShareInvestingCollection = (RouteToShareInvestingCollection) other;
            return this.product == routeToShareInvestingCollection.product && Intrinsics.areEqual(this.portfolioId, routeToShareInvestingCollection.portfolioId) && Intrinsics.areEqual(this.collectionId, routeToShareInvestingCollection.collectionId) && Intrinsics.areEqual(this.collectionTitle, routeToShareInvestingCollection.collectionTitle);
        }

        public int hashCode() {
            return (((((this.product.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.collectionId.hashCode()) * 31) + this.collectionTitle.hashCode();
        }

        public String toString() {
            return "RouteToShareInvestingCollection(product=" + this.product + ", portfolioId=" + this.portfolioId + ", collectionId=" + this.collectionId + ", collectionTitle=" + this.collectionTitle + ")";
        }

        public RouteToShareInvestingCollection(XOProductEntity product, String portfolioId, String collectionId, String collectionTitle) {
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            Intrinsics.checkNotNullParameter(collectionTitle, "collectionTitle");
            this.product = product;
            this.portfolioId = portfolioId;
            this.collectionId = collectionId;
            this.collectionTitle = collectionTitle;
        }

        public final String getCollectionId() {
            return this.collectionId;
        }

        public final String getCollectionTitle() {
            return this.collectionTitle;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final XOProductEntity getProduct() {
            return this.product;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDiscoverXOPortfolio;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "productId", "", "portfolioId", ProductIntroRoute.LAUNCH_MODE, "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;)V", "getProductId", "()Ljava/lang/String;", "getPortfolioId", "getLaunchMode", "()Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryRootArgs$LaunchMode;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToDiscoverXOPortfolio extends RouteTo implements Parcelable {
        public static final int $stable = 8;
        public static final Parcelable.Creator<RouteToDiscoverXOPortfolio> CREATOR = new Creator();
        private final XODiscoveryRootArgs.LaunchMode launchMode;
        private final String portfolioId;
        private final String productId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToDiscoverXOPortfolio> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDiscoverXOPortfolio createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToDiscoverXOPortfolio(parcel.readString(), parcel.readString(), (XODiscoveryRootArgs.LaunchMode) parcel.readParcelable(RouteToDiscoverXOPortfolio.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDiscoverXOPortfolio[] newArray(int i) {
                return new RouteToDiscoverXOPortfolio[i];
            }
        }

        public static /* synthetic */ RouteToDiscoverXOPortfolio copy$default(RouteToDiscoverXOPortfolio routeToDiscoverXOPortfolio, String str, String str2, XODiscoveryRootArgs.LaunchMode launchMode, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToDiscoverXOPortfolio.productId;
            }
            if ((i & 2) != 0) {
                str2 = routeToDiscoverXOPortfolio.portfolioId;
            }
            if ((i & 4) != 0) {
                launchMode = routeToDiscoverXOPortfolio.launchMode;
            }
            return routeToDiscoverXOPortfolio.copy(str, str2, launchMode);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component3, reason: from getter */
        public final XODiscoveryRootArgs.LaunchMode getLaunchMode() {
            return this.launchMode;
        }

        public final RouteToDiscoverXOPortfolio copy(String productId, String portfolioId, XODiscoveryRootArgs.LaunchMode launchMode) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            return new RouteToDiscoverXOPortfolio(productId, portfolioId, launchMode);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToDiscoverXOPortfolio)) {
                return false;
            }
            RouteToDiscoverXOPortfolio routeToDiscoverXOPortfolio = (RouteToDiscoverXOPortfolio) other;
            return Intrinsics.areEqual(this.productId, routeToDiscoverXOPortfolio.productId) && Intrinsics.areEqual(this.portfolioId, routeToDiscoverXOPortfolio.portfolioId) && Intrinsics.areEqual(this.launchMode, routeToDiscoverXOPortfolio.launchMode);
        }

        public int hashCode() {
            int hashCode = ((this.productId.hashCode() * 31) + this.portfolioId.hashCode()) * 31;
            XODiscoveryRootArgs.LaunchMode launchMode = this.launchMode;
            return hashCode + (launchMode == null ? 0 : launchMode.hashCode());
        }

        public String toString() {
            return "RouteToDiscoverXOPortfolio(productId=" + this.productId + ", portfolioId=" + this.portfolioId + ", launchMode=" + this.launchMode + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.productId);
            dest.writeString(this.portfolioId);
            dest.writeParcelable(this.launchMode, flags);
        }

        public /* synthetic */ RouteToDiscoverXOPortfolio(String str, String str2, XODiscoveryRootArgs.LaunchMode launchMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : launchMode);
        }

        public final XODiscoveryRootArgs.LaunchMode getLaunchMode() {
            return this.launchMode;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getProductId() {
            return this.productId;
        }

        public RouteToDiscoverXOPortfolio(String productId, String portfolioId, XODiscoveryRootArgs.LaunchMode launchMode) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.productId = productId;
            this.portfolioId = portfolioId;
            this.launchMode = launchMode;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\f\u001a\u00020\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rR\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPortfolioInsight;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioIds", "", "", "<init>", "(Ljava/util/List;)V", "getPortfolioIds", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToPortfolioInsight extends RouteTo implements Parcelable {
        public static final int $stable = 8;
        public static final Parcelable.Creator<RouteToPortfolioInsight> CREATOR = new Creator();
        private final List<String> portfolioIds;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToPortfolioInsight> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToPortfolioInsight createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToPortfolioInsight(parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToPortfolioInsight[] newArray(int i) {
                return new RouteToPortfolioInsight[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToPortfolioInsight() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RouteToPortfolioInsight copy$default(RouteToPortfolioInsight routeToPortfolioInsight, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = routeToPortfolioInsight.portfolioIds;
            }
            return routeToPortfolioInsight.copy(list);
        }

        public final List<String> component1() {
            return this.portfolioIds;
        }

        public final RouteToPortfolioInsight copy(List<String> portfolioIds) {
            return new RouteToPortfolioInsight(portfolioIds);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToPortfolioInsight) && Intrinsics.areEqual(this.portfolioIds, ((RouteToPortfolioInsight) other).portfolioIds);
        }

        public int hashCode() {
            List<String> list = this.portfolioIds;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            return "RouteToPortfolioInsight(portfolioIds=" + this.portfolioIds + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeStringList(this.portfolioIds);
        }

        public /* synthetic */ RouteToPortfolioInsight(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list);
        }

        public final List<String> getPortfolioIds() {
            return this.portfolioIds;
        }

        public RouteToPortfolioInsight(List<String> list) {
            this.portfolioIds = list;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAssetTransfer;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "userId", "", "userSign", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "getUserSign", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToAssetTransfer extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToAssetTransfer> CREATOR = new Creator();
        private final String userId;
        private final String userSign;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToAssetTransfer> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToAssetTransfer createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToAssetTransfer(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToAssetTransfer[] newArray(int i) {
                return new RouteToAssetTransfer[i];
            }
        }

        public static /* synthetic */ RouteToAssetTransfer copy$default(RouteToAssetTransfer routeToAssetTransfer, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToAssetTransfer.userId;
            }
            if ((i & 2) != 0) {
                str2 = routeToAssetTransfer.userSign;
            }
            return routeToAssetTransfer.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUserId() {
            return this.userId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getUserSign() {
            return this.userSign;
        }

        public final RouteToAssetTransfer copy(String userId, String userSign) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(userSign, "userSign");
            return new RouteToAssetTransfer(userId, userSign);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToAssetTransfer)) {
                return false;
            }
            RouteToAssetTransfer routeToAssetTransfer = (RouteToAssetTransfer) other;
            return Intrinsics.areEqual(this.userId, routeToAssetTransfer.userId) && Intrinsics.areEqual(this.userSign, routeToAssetTransfer.userSign);
        }

        public int hashCode() {
            return (this.userId.hashCode() * 31) + this.userSign.hashCode();
        }

        public String toString() {
            return "RouteToAssetTransfer(userId=" + this.userId + ", userSign=" + this.userSign + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.userId);
            dest.writeString(this.userSign);
        }

        public final String getUserId() {
            return this.userId;
        }

        public final String getUserSign() {
            return this.userSign;
        }

        public RouteToAssetTransfer(String userId, String userSign) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(userSign, "userSign");
            this.userId = userId;
            this.userSign = userSign;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToInternalUrl;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToInternalUrl extends RouteTo {
        public static final int $stable = 0;
        private final String url;

        public RouteToInternalUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToJisaBeneficiaryUpdate;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "externalPortfolioId", "", "<init>", "(Ljava/lang/String;)V", "getExternalPortfolioId", "()Ljava/lang/String;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToJisaBeneficiaryUpdate extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToJisaBeneficiaryUpdate> CREATOR = new Creator();
        private final String externalPortfolioId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToJisaBeneficiaryUpdate> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToJisaBeneficiaryUpdate createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToJisaBeneficiaryUpdate(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToJisaBeneficiaryUpdate[] newArray(int i) {
                return new RouteToJisaBeneficiaryUpdate[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.externalPortfolioId);
        }

        public final String getExternalPortfolioId() {
            return this.externalPortfolioId;
        }

        public RouteToJisaBeneficiaryUpdate(String externalPortfolioId) {
            Intrinsics.checkNotNullParameter(externalPortfolioId, "externalPortfolioId");
            this.externalPortfolioId = externalPortfolioId;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToJisaThirdPartyContributions;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "externalPortfolioId", "", "portfolioName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getExternalPortfolioId", "()Ljava/lang/String;", "getPortfolioName", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToJisaThirdPartyContributions extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToJisaThirdPartyContributions> CREATOR = new Creator();
        private final String externalPortfolioId;
        private final String portfolioName;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToJisaThirdPartyContributions> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToJisaThirdPartyContributions createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToJisaThirdPartyContributions(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToJisaThirdPartyContributions[] newArray(int i) {
                return new RouteToJisaThirdPartyContributions[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.externalPortfolioId);
            dest.writeString(this.portfolioName);
        }

        public final String getExternalPortfolioId() {
            return this.externalPortfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public RouteToJisaThirdPartyContributions(String externalPortfolioId, String portfolioName) {
            Intrinsics.checkNotNullParameter(externalPortfolioId, "externalPortfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            this.externalPortfolioId = externalPortfolioId;
            this.portfolioName = portfolioName;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R%\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToOnBoarding;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "queryString", "", "<init>", "(Ljava/lang/String;)V", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "getParams", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToOnBoarding extends RouteTo {
        public static final int $stable = 8;
        private final Pair<String, String>[] params;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToOnBoarding() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public RouteToOnBoarding(String str) {
            this.params = RouteUtils.INSTANCE.paramsFromQueryString(str);
        }

        public /* synthetic */ RouteToOnBoarding(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final Pair<String, String>[] getParams() {
            return this.params;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R%\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToOnBoardingCallback;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "queryString", "", "<init>", "(Ljava/lang/String;)V", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "getParams", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToOnBoardingCallback extends RouteTo {
        public static final int $stable = 8;
        private final Pair<String, String>[] params;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToOnBoardingCallback() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public RouteToOnBoardingCallback(String str) {
            this.params = RouteUtils.INSTANCE.paramsFromQueryString(str);
        }

        public /* synthetic */ RouteToOnBoardingCallback(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final Pair<String, String>[] getParams() {
            return this.params;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPaymentOrder;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "paymentOrderId", "", "<init>", "(Ljava/lang/String;)V", "getPaymentOrderId", "()Ljava/lang/String;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToPaymentOrder extends RouteTo {
        public static final int $stable = 0;
        private final String paymentOrderId;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return true;
        }

        public RouteToPaymentOrder(String paymentOrderId) {
            Intrinsics.checkNotNullParameter(paymentOrderId, "paymentOrderId");
            this.paymentOrderId = paymentOrderId;
        }

        public final String getPaymentOrderId() {
            return this.paymentOrderId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPhoneAppointment;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "appointmentCategory", "", "appointmentReason", "consultantUri", "Landroid/net/Uri;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;)V", "getAppointmentCategory", "()Ljava/lang/String;", "getAppointmentReason", "getConsultantUri", "()Landroid/net/Uri;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToPhoneAppointment extends RouteTo {
        public static final int $stable = 8;
        private final String appointmentCategory;
        private final String appointmentReason;
        private final Uri consultantUri;

        public RouteToPhoneAppointment(String appointmentCategory, String str, Uri uri) {
            Intrinsics.checkNotNullParameter(appointmentCategory, "appointmentCategory");
            this.appointmentCategory = appointmentCategory;
            this.appointmentReason = str;
            this.consultantUri = uri;
        }

        public /* synthetic */ RouteToPhoneAppointment(String str, String str2, Uri uri, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : uri);
        }

        public final String getAppointmentCategory() {
            return this.appointmentCategory;
        }

        public final String getAppointmentReason() {
            return this.appointmentReason;
        }

        public final Uri getConsultantUri() {
            return this.consultantUri;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPersonalDetailsUpdate;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "onCompleteDeeplink", "", "<init>", "(Ljava/lang/String;)V", "getOnCompleteDeeplink", "()Ljava/lang/String;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToPersonalDetailsUpdate extends RouteTo {
        public static final int $stable = 0;
        private final String onCompleteDeeplink;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToPersonalDetailsUpdate() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return true;
        }

        public RouteToPersonalDetailsUpdate(String str) {
            this.onCompleteDeeplink = str;
        }

        public /* synthetic */ RouteToPersonalDetailsUpdate(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final String getOnCompleteDeeplink() {
            return this.onCompleteDeeplink;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToAdviceCentre;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToAdviceCentre extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0015\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0010R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToRecommendationReview;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToRecommendationReview extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToRecommendationReview> CREATOR = new Creator();
        private final String portfolioId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToRecommendationReview> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToRecommendationReview createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToRecommendationReview(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToRecommendationReview[] newArray(int i) {
                return new RouteToRecommendationReview[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToRecommendationReview() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ RouteToRecommendationReview copy$default(RouteToRecommendationReview routeToRecommendationReview, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToRecommendationReview.portfolioId;
            }
            return routeToRecommendationReview.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final RouteToRecommendationReview copy(String portfolioId) {
            return new RouteToRecommendationReview(portfolioId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToRecommendationReview) && Intrinsics.areEqual(this.portfolioId, ((RouteToRecommendationReview) other).portfolioId);
        }

        public int hashCode() {
            String str = this.portfolioId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "RouteToRecommendationReview(portfolioId=" + this.portfolioId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
        }

        public /* synthetic */ RouteToRecommendationReview(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public RouteToRecommendationReview(String str) {
            this.portfolioId = str;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return isNotAttached.hasAccounts(user);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\f0\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001b\u0010\u0014R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001e\u0010\u0014R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001f\u0010\u0014R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b \u0010\u0014¨\u0006!"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToSuitability;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "toolbarTitle", "", "title", "introduction", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "introductionYears", "", "listHeader", "listItems", "", "Lkotlin/Pair;", "", "listFooter", "footer", "ctaReviewProfile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getToolbarTitle", "()Ljava/lang/String;", "getTitle", "getIntroduction-2ABpdfo", "Ljava/lang/String;", "getIntroductionYears", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getListHeader-2ABpdfo", "getListItems", "()Ljava/util/List;", "getListFooter-2ABpdfo", "getFooter-2ABpdfo", "getCtaReviewProfile-2ABpdfo", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToSuitability extends RouteTo {
        public static final int $stable = 8;
        private final String ctaReviewProfile;
        private final String footer;
        private final String introduction;
        private final Long introductionYears;
        private final String listFooter;
        private final String listHeader;
        private final List<Pair<Boolean, MfSSmithersKey>> listItems;
        private final String title;
        private final String toolbarTitle;

        public /* synthetic */ RouteToSuitability(String str, String str2, String str3, Long l, String str4, List list, String str5, String str6, String str7, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, l, str4, list, str5, str6, str7);
        }

        public final String getToolbarTitle() {
            return this.toolbarTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        /* renamed from: getIntroduction-2ABpdfo, reason: not valid java name and from getter */
        public final String getIntroduction() {
            return this.introduction;
        }

        public final Long getIntroductionYears() {
            return this.introductionYears;
        }

        /* renamed from: getListHeader-2ABpdfo, reason: not valid java name and from getter */
        public final String getListHeader() {
            return this.listHeader;
        }

        public final List<Pair<Boolean, MfSSmithersKey>> getListItems() {
            return this.listItems;
        }

        /* renamed from: getListFooter-2ABpdfo, reason: not valid java name and from getter */
        public final String getListFooter() {
            return this.listFooter;
        }

        /* renamed from: getFooter-2ABpdfo, reason: not valid java name and from getter */
        public final String getFooter() {
            return this.footer;
        }

        /* renamed from: getCtaReviewProfile-2ABpdfo, reason: not valid java name and from getter */
        public final String getCtaReviewProfile() {
            return this.ctaReviewProfile;
        }

        private RouteToSuitability(String toolbarTitle, String title, String str, Long l, String str2, List<Pair<Boolean, MfSSmithersKey>> listItems, String str3, String str4, String str5) {
            Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            this.toolbarTitle = toolbarTitle;
            this.title = title;
            this.introduction = str;
            this.introductionYears = l;
            this.listHeader = str2;
            this.listItems = listItems;
            this.listFooter = str3;
            this.footer = str4;
            this.ctaReviewProfile = str5;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToLifeInsurancePortfolioApplication;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "applicationId", "", "<init>", "(Ljava/lang/String;)V", "getApplicationId", "()Ljava/lang/String;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToLifeInsurancePortfolioApplication extends RouteTo {
        public static final int $stable = 0;
        private final String applicationId;

        public RouteToLifeInsurancePortfolioApplication(String applicationId) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            this.applicationId = applicationId;
        }

        public final String getApplicationId() {
            return this.applicationId;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return FeatureProviders.INSTANCE.isEnabled(new Feature.LifeInsuranceEnabled());
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPerformanceBottomSheet;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToPerformanceBottomSheet extends RouteTo {
        public static final int $stable = 0;
        private final PlatformEntity platform;

        public RouteToPerformanceBottomSheet(PlatformEntity platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.platform = platform;
        }

        public final PlatformEntity getPlatform() {
            return this.platform;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToProductIntroPage;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "productIntroType", "Lcom/moneyfarm/sections/productintro/ProductIntroType;", "<init>", "(Lcom/moneyfarm/sections/productintro/ProductIntroType;)V", "getProductIntroType", "()Lcom/moneyfarm/sections/productintro/ProductIntroType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToProductIntroPage extends RouteTo {
        public static final int $stable = 0;
        private final ProductIntroType productIntroType;

        public RouteToProductIntroPage(ProductIntroType productIntroType) {
            this.productIntroType = productIntroType;
        }

        public final ProductIntroType getProductIntroType() {
            return this.productIntroType;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0014\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0012J>\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\b\u0010\u0012¨\u0006$"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToNewProductIntroPage;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", ProductIntroRoute.LAUNCH_MODE, "Lcom/moneyfarm/router/AppRoute$RouteToNewProductIntroPage$LaunchMode;", "instrumentId", "", "isRecurring", "", "<init>", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Lcom/moneyfarm/router/AppRoute$RouteToNewProductIntroPage$LaunchMode;Ljava/lang/String;Ljava/lang/Boolean;)V", "getProductIntroType", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "getLaunchMode", "()Lcom/moneyfarm/router/AppRoute$RouteToNewProductIntroPage$LaunchMode;", "getInstrumentId", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "canNavigate", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "component2", "component3", "component4", "copy", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Lcom/moneyfarm/router/AppRoute$RouteToNewProductIntroPage$LaunchMode;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/moneyfarm/router/AppRoute$RouteToNewProductIntroPage;", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "LaunchMode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToNewProductIntroPage extends RouteTo {
        public static final int $stable = 0;
        private final String instrumentId;
        private final Boolean isRecurring;
        private final LaunchMode launchMode;
        private final com.moneyfarm.sections.newproductintro.ProductIntroType productIntroType;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.moneyfarm.sections.newproductintro.ProductIntroType.values().length];
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.GIA_ADVICE_AND_EXECUTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static /* synthetic */ RouteToNewProductIntroPage copy$default(RouteToNewProductIntroPage routeToNewProductIntroPage, com.moneyfarm.sections.newproductintro.ProductIntroType productIntroType, LaunchMode launchMode, String str, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                productIntroType = routeToNewProductIntroPage.productIntroType;
            }
            if ((i & 2) != 0) {
                launchMode = routeToNewProductIntroPage.launchMode;
            }
            if ((i & 4) != 0) {
                str = routeToNewProductIntroPage.instrumentId;
            }
            if ((i & 8) != 0) {
                bool = routeToNewProductIntroPage.isRecurring;
            }
            return routeToNewProductIntroPage.copy(productIntroType, launchMode, str, bool);
        }

        /* renamed from: component1, reason: from getter */
        public final com.moneyfarm.sections.newproductintro.ProductIntroType getProductIntroType() {
            return this.productIntroType;
        }

        /* renamed from: component2, reason: from getter */
        public final LaunchMode getLaunchMode() {
            return this.launchMode;
        }

        /* renamed from: component3, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component4, reason: from getter */
        public final Boolean getIsRecurring() {
            return this.isRecurring;
        }

        public final RouteToNewProductIntroPage copy(com.moneyfarm.sections.newproductintro.ProductIntroType productIntroType, LaunchMode launchMode, String instrumentId, Boolean isRecurring) {
            return new RouteToNewProductIntroPage(productIntroType, launchMode, instrumentId, isRecurring);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToNewProductIntroPage)) {
                return false;
            }
            RouteToNewProductIntroPage routeToNewProductIntroPage = (RouteToNewProductIntroPage) other;
            return this.productIntroType == routeToNewProductIntroPage.productIntroType && this.launchMode == routeToNewProductIntroPage.launchMode && Intrinsics.areEqual(this.instrumentId, routeToNewProductIntroPage.instrumentId) && Intrinsics.areEqual(this.isRecurring, routeToNewProductIntroPage.isRecurring);
        }

        public int hashCode() {
            com.moneyfarm.sections.newproductintro.ProductIntroType productIntroType = this.productIntroType;
            int hashCode = (productIntroType == null ? 0 : productIntroType.hashCode()) * 31;
            LaunchMode launchMode = this.launchMode;
            int hashCode2 = (hashCode + (launchMode == null ? 0 : launchMode.hashCode())) * 31;
            String str = this.instrumentId;
            int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            Boolean bool = this.isRecurring;
            return hashCode3 + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            return "RouteToNewProductIntroPage(productIntroType=" + this.productIntroType + ", launchMode=" + this.launchMode + ", instrumentId=" + this.instrumentId + ", isRecurring=" + this.isRecurring + ")";
        }

        public /* synthetic */ RouteToNewProductIntroPage(com.moneyfarm.sections.newproductintro.ProductIntroType productIntroType, LaunchMode launchMode, String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(productIntroType, (i & 2) != 0 ? null : launchMode, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : bool);
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final LaunchMode getLaunchMode() {
            return this.launchMode;
        }

        public final com.moneyfarm.sections.newproductintro.ProductIntroType getProductIntroType() {
            return this.productIntroType;
        }

        public final Boolean isRecurring() {
            return this.isRecurring;
        }

        public RouteToNewProductIntroPage(com.moneyfarm.sections.newproductintro.ProductIntroType productIntroType, LaunchMode launchMode, String str, Boolean bool) {
            this.productIntroType = productIntroType;
            this.launchMode = launchMode;
            this.instrumentId = str;
            this.isRecurring = bool;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToNewProductIntroPage$LaunchMode;", "", "<init>", "(Ljava/lang/String;I)V", "ForceApplicationCreation", "SkipToName", "SkipToNameIsTransfer", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class LaunchMode {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ LaunchMode[] $VALUES;
            public static final LaunchMode ForceApplicationCreation = new LaunchMode("ForceApplicationCreation", 0);
            public static final LaunchMode SkipToName = new LaunchMode("SkipToName", 1);
            public static final LaunchMode SkipToNameIsTransfer = new LaunchMode("SkipToNameIsTransfer", 2);

            private static final /* synthetic */ LaunchMode[] $values() {
                return new LaunchMode[]{ForceApplicationCreation, SkipToName, SkipToNameIsTransfer};
            }

            public static EnumEntries<LaunchMode> getEntries() {
                return $ENTRIES;
            }

            public static LaunchMode valueOf(String str) {
                return (LaunchMode) Enum.valueOf(LaunchMode.class, str);
            }

            public static LaunchMode[] values() {
                return (LaunchMode[]) $VALUES.clone();
            }

            static {
                LaunchMode[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private LaunchMode(String str, int i) {
            }
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            com.moneyfarm.sections.newproductintro.ProductIntroType productIntroType = this.productIntroType;
            if ((productIntroType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[productIntroType.ordinal()]) == 1) {
                return (user != null ? user.getPlatform() : null) == PlatformEntity.IT;
            }
            return true;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToProductList;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "variant", "Lcom/moneyfarm/router/AppRoute$RouteToProductList$Variant;", "<init>", "(Lcom/moneyfarm/router/AppRoute$RouteToProductList$Variant;)V", "getVariant", "()Lcom/moneyfarm/router/AppRoute$RouteToProductList$Variant;", "Variant", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToProductList extends RouteTo {
        public static final int $stable = 0;
        private final Variant variant;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToProductList() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToProductList$Variant;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "ManagedPortfolios", "ShareInvesting", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Variant implements KeyEnum {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Variant[] $VALUES;
            public static final Variant ManagedPortfolios = new Variant("ManagedPortfolios", 0, ModalRouteContactUs.CALL_REASON_DISCRETIONARY);
            public static final Variant ShareInvesting = new Variant("ShareInvesting", 1, ModalRouteContactUs.CALL_REASON_XO);
            private final String key;

            private static final /* synthetic */ Variant[] $values() {
                return new Variant[]{ManagedPortfolios, ShareInvesting};
            }

            public static EnumEntries<Variant> getEntries() {
                return $ENTRIES;
            }

            public static Variant valueOf(String str) {
                return (Variant) Enum.valueOf(Variant.class, str);
            }

            public static Variant[] values() {
                return (Variant[]) $VALUES.clone();
            }

            private Variant(String str, int i, String str2) {
                this.key = str2;
            }

            @Override // com.moneyfarm.domain.KeyEnum
            public String getKey() {
                return this.key;
            }

            static {
                Variant[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        public RouteToProductList(Variant variant) {
            this.variant = variant;
        }

        public /* synthetic */ RouteToProductList(Variant variant, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : variant);
        }

        public final Variant getVariant() {
            return this.variant;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPension;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "variant", "Lcom/moneyfarm/router/AppRoute$RouteToPension$Variant;", "<init>", "(Lcom/moneyfarm/router/AppRoute$RouteToPension$Variant;)V", "getVariant", "()Lcom/moneyfarm/router/AppRoute$RouteToPension$Variant;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "Variant", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToPension extends RouteTo {
        public static final int $stable = 0;
        private final Variant variant;

        public RouteToPension(Variant variant) {
            Intrinsics.checkNotNullParameter(variant, "variant");
            this.variant = variant;
        }

        public final Variant getVariant() {
            return this.variant;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPension$Variant;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "FindCheckAndTransfer", "TransferOnly", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Variant implements KeyEnum {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Variant[] $VALUES;
            public static final Variant FindCheckAndTransfer = new Variant("FindCheckAndTransfer", 0, "find-check-and-transfer");
            public static final Variant TransferOnly = new Variant("TransferOnly", 1, "transfer-only");
            private final String key;

            private static final /* synthetic */ Variant[] $values() {
                return new Variant[]{FindCheckAndTransfer, TransferOnly};
            }

            public static EnumEntries<Variant> getEntries() {
                return $ENTRIES;
            }

            public static Variant valueOf(String str) {
                return (Variant) Enum.valueOf(Variant.class, str);
            }

            public static Variant[] values() {
                return (Variant[]) $VALUES.clone();
            }

            private Variant(String str, int i, String str2) {
                this.key = str2;
            }

            @Override // com.moneyfarm.domain.KeyEnum
            public String getKey() {
                return this.key;
            }

            static {
                Variant[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPensionInbox;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToPensionInbox extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToCreatePensionLandingPage;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToCreatePensionLandingPage extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney$Step;", "<init>", "(Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney$Step;)V", "getStep", "()Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney$Step;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "Step", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToFindCheckAndTransferJourney extends RouteTo {
        public static final int $stable = 0;
        private final Step step;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToFindCheckAndTransferJourney() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public RouteToFindCheckAndTransferJourney(Step step) {
            Intrinsics.checkNotNullParameter(step, "step");
            this.step = step;
        }

        public /* synthetic */ RouteToFindCheckAndTransferJourney(Step step, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Step.Default : step);
        }

        public final Step getStep() {
            return this.step;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney$Step;", "Lcom/moneyfarm/domain/KeyEnum;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", Profile.DEFAULT_PROFILE_NAME, "CurrentlyContributing", "ManualProvider", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Step implements KeyEnum {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Step[] $VALUES;
            private final String key;
            public static final Step Default = new Step(Profile.DEFAULT_PROFILE_NAME, 0, "default");
            public static final Step CurrentlyContributing = new Step("CurrentlyContributing", 1, "currently-contributing");
            public static final Step ManualProvider = new Step("ManualProvider", 2, "manual-provider");

            private static final /* synthetic */ Step[] $values() {
                return new Step[]{Default, CurrentlyContributing, ManualProvider};
            }

            public static EnumEntries<Step> getEntries() {
                return $ENTRIES;
            }

            public static Step valueOf(String str) {
                return (Step) Enum.valueOf(Step.class, str);
            }

            public static Step[] values() {
                return (Step[]) $VALUES.clone();
            }

            private Step(String str, int i, String str2) {
                this.key = str2;
            }

            @Override // com.moneyfarm.domain.KeyEnum
            public String getKey() {
                return this.key;
            }

            static {
                Step[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourneyWithResult;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney$Step;", "resultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "<init>", "(Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney$Step;Landroidx/activity/result/ActivityResultLauncher;)V", "getStep", "()Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney$Step;", "getResultLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToFindCheckAndTransferJourneyWithResult extends RouteTo {
        public static final int $stable = 8;
        private final ActivityResultLauncher<RouteToFindCheckAndTransferJourney.Step> resultLauncher;
        private final RouteToFindCheckAndTransferJourney.Step step;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToFindCheckAndTransferJourneyWithResult() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ RouteToFindCheckAndTransferJourneyWithResult(RouteToFindCheckAndTransferJourney.Step step, ActivityResultLauncher activityResultLauncher, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? RouteToFindCheckAndTransferJourney.Step.Default : step, (i & 2) != 0 ? null : activityResultLauncher);
        }

        public final RouteToFindCheckAndTransferJourney.Step getStep() {
            return this.step;
        }

        public final ActivityResultLauncher<RouteToFindCheckAndTransferJourney.Step> getResultLauncher() {
            return this.resultLauncher;
        }

        public RouteToFindCheckAndTransferJourneyWithResult(RouteToFindCheckAndTransferJourney.Step step, ActivityResultLauncher<RouteToFindCheckAndTransferJourney.Step> activityResultLauncher) {
            Intrinsics.checkNotNullParameter(step, "step");
            this.step = step;
            this.resultLauncher = activityResultLauncher;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R%\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n0\t¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToCreateSipp;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "queryString", "", "<init>", "(Ljava/lang/String;)V", "getQueryString", "()Ljava/lang/String;", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "getParams", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToCreateSipp extends RouteTo {
        public static final int $stable = 8;
        private final Pair<String, String>[] params;
        private final String queryString;

        public RouteToCreateSipp(String str) {
            this.queryString = str;
            this.params = RouteUtils.INSTANCE.paramsFromQueryString(str);
        }

        public final String getQueryString() {
            return this.queryString;
        }

        public final Pair<String, String>[] getParams() {
            return this.params;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToTransferOnly;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToTransferOnly extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToTransferOnlyCart;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToTransferOnlyCart extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToMiniOnboarding;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToMiniOnboarding extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToBookAppointment;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "context", "", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getContext", "()Ljava/lang/String;", "getReason", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToBookAppointment extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToBookAppointment> CREATOR = new Creator();
        private final String context;
        private final String reason;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToBookAppointment> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToBookAppointment createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToBookAppointment(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToBookAppointment[] newArray(int i) {
                return new RouteToBookAppointment[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.context);
            dest.writeString(this.reason);
        }

        public final String getContext() {
            return this.context;
        }

        public final String getReason() {
            return this.reason;
        }

        public RouteToBookAppointment(String str, String str2) {
            this.context = str;
            this.reason = str2;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToDiscoverXoPortfolioDeeplink;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToDiscoverXoPortfolioDeeplink extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToDiscoverXoPortfolioDeeplink> CREATOR = new Creator();
        private final String portfolioId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToDiscoverXoPortfolioDeeplink> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDiscoverXoPortfolioDeeplink createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToDiscoverXoPortfolioDeeplink(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToDiscoverXoPortfolioDeeplink[] newArray(int i) {
                return new RouteToDiscoverXoPortfolioDeeplink[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public RouteToDiscoverXoPortfolioDeeplink(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToTransferOutMoney;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToTransferOutMoney extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToTransferOutMoney> CREATOR = new Creator();
        private final String portfolioId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToTransferOutMoney> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToTransferOutMoney createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToTransferOutMoney(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToTransferOutMoney[] newArray(int i) {
                return new RouteToTransferOutMoney[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public RouteToTransferOutMoney(String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            this.portfolioId = portfolioId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToTransferSipp;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToTransferSipp extends RouteTo {
        public static final int $stable = 0;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R%\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n0\t¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPensionMiniJourney;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "queryString", "", "<init>", "(Ljava/lang/String;)V", "getQueryString", "()Ljava/lang/String;", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "getParams", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToPensionMiniJourney extends RouteTo {
        public static final int $stable = 8;
        private final Pair<String, String>[] params;
        private final String queryString;

        public RouteToPensionMiniJourney(String queryString) {
            Intrinsics.checkNotNullParameter(queryString, "queryString");
            this.queryString = queryString;
            this.params = RouteUtils.INSTANCE.paramsFromQueryString(queryString);
        }

        public final String getQueryString() {
            return this.queryString;
        }

        public final Pair<String, String>[] getParams() {
            return this.params;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToContinuePortfolioApplication;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "applicationId", "", "<init>", "(Ljava/lang/String;)V", "getApplicationId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToContinuePortfolioApplication extends RouteTo {
        public static final int $stable = 0;
        private final String applicationId;

        public RouteToContinuePortfolioApplication(String applicationId) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            this.applicationId = applicationId;
        }

        public final String getApplicationId() {
            return this.applicationId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R%\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToWizardShareInvesting;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "queryString", "", "<init>", "(Ljava/lang/String;)V", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "getParams", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToWizardShareInvesting extends RouteTo {
        public static final int $stable = 8;
        private final Pair<String, String>[] params;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToWizardShareInvesting() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public RouteToWizardShareInvesting(String str) {
            this.params = RouteUtils.INSTANCE.paramsFromQueryString(str);
        }

        public /* synthetic */ RouteToWizardShareInvesting(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final Pair<String, String>[] getParams() {
            return this.params;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToIntro;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "newTask", "", "<init>", "(Z)V", "getNewTask", "()Z", "waitLogin", "isLogged", "navigateForced", "getNavigateForced", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToIntro extends RouteTo {
        public static final int $stable = 0;
        private final boolean navigateForced;
        private final boolean newTask;

        public RouteToIntro() {
            this(false, 1, null);
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean waitLogin(boolean isLogged) {
            return false;
        }

        public RouteToIntro(boolean z) {
            this.newTask = z;
            this.navigateForced = true;
        }

        public /* synthetic */ RouteToIntro(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getNewTask() {
            return this.newTask;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean getNavigateForced() {
            return this.navigateForced;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToGsInstrumentDetails;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "instrumentId", "", "<init>", "(Ljava/lang/String;)V", "getInstrumentId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToGsInstrumentDetails extends RouteTo {
        public static final int $stable = 0;
        private final String instrumentId;

        public static /* synthetic */ RouteToGsInstrumentDetails copy$default(RouteToGsInstrumentDetails routeToGsInstrumentDetails, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToGsInstrumentDetails.instrumentId;
            }
            return routeToGsInstrumentDetails.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final RouteToGsInstrumentDetails copy(String instrumentId) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            return new RouteToGsInstrumentDetails(instrumentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToGsInstrumentDetails) && Intrinsics.areEqual(this.instrumentId, ((RouteToGsInstrumentDetails) other).instrumentId);
        }

        public int hashCode() {
            return this.instrumentId.hashCode();
        }

        public String toString() {
            return "RouteToGsInstrumentDetails(instrumentId=" + this.instrumentId + ")";
        }

        public RouteToGsInstrumentDetails(String instrumentId) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            this.instrumentId = instrumentId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToGsSell;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "portfolioId", "", "instrumentDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentDetail", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToGsSell extends RouteTo {
        public static final int $stable = 8;
        private final DetailedInstrumentEntity instrumentDetail;
        private final String portfolioId;

        public RouteToGsSell(String portfolioId, DetailedInstrumentEntity instrumentDetail) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentDetail, "instrumentDetail");
            this.portfolioId = portfolioId;
            this.instrumentDetail = instrumentDetail;
        }

        public final DetailedInstrumentEntity getInstrumentDetail() {
            return this.instrumentDetail;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToGsPurchase;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "portfolioId", "", "instrumentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToGsPurchase extends RouteTo {
        public static final int $stable = 0;
        private final String instrumentId;
        private final String portfolioId;

        public RouteToGsPurchase(String portfolioId, String instrumentId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            this.portfolioId = portfolioId;
            this.instrumentId = instrumentId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToSignUp;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "newTask", "", "intent", "", "journey", "fromDeepLink", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Z)V", "getNewTask", "()Z", "getIntent", "()Ljava/lang/String;", "getJourney", "getFromDeepLink", "waitLogin", "isLogged", "navigateForced", "getNavigateForced", "canNavigate", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToSignUp extends RouteTo {
        public static final int $stable = 0;
        private final boolean fromDeepLink;
        private final String intent;
        private final String journey;
        private final boolean navigateForced;
        private final boolean newTask;

        public RouteToSignUp() {
            this(false, null, null, false, 15, null);
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean waitLogin(boolean isLogged) {
            return false;
        }

        public RouteToSignUp(boolean z, String str, String str2, boolean z2) {
            this.newTask = z;
            this.intent = str;
            this.journey = str2;
            this.fromDeepLink = z2;
            this.navigateForced = true;
        }

        public /* synthetic */ RouteToSignUp(boolean z, String str, String str2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z2);
        }

        public final boolean getFromDeepLink() {
            return this.fromDeepLink;
        }

        public final String getIntent() {
            return this.intent;
        }

        public final String getJourney() {
            return this.journey;
        }

        public final boolean getNewTask() {
            return this.newTask;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean getNavigateForced() {
            return this.navigateForced;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            String loggedInEmail = Datamanager.INSTANCE.getLoggedInEmail();
            return loggedInEmail == null || loggedInEmail.length() == 0;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToThematicFlow;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "resultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "portfolioId", "", "<init>", "(Landroidx/activity/result/ActivityResultLauncher;Ljava/lang/String;)V", "getResultLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "getPortfolioId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToThematicFlow extends RouteTo {
        public static final int $stable = 8;
        private final String portfolioId;
        private final ActivityResultLauncher<Intent> resultLauncher;

        /* JADX WARN: Multi-variable type inference failed */
        public RouteToThematicFlow() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public RouteToThematicFlow(ActivityResultLauncher<Intent> activityResultLauncher, String str) {
            this.resultLauncher = activityResultLauncher;
            this.portfolioId = str;
        }

        public /* synthetic */ RouteToThematicFlow(ActivityResultLauncher activityResultLauncher, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : activityResultLauncher, (i & 2) != 0 ? null : str);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final ActivityResultLauncher<Intent> getResultLauncher() {
            return this.resultLauncher;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\n¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToLifeInsuranceTopUp;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "<init>", "()V", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToLifeInsuranceTopUp extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToLifeInsuranceTopUp> CREATOR = new Creator();

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToLifeInsuranceTopUp> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToLifeInsuranceTopUp createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new RouteToLifeInsuranceTopUp();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToLifeInsuranceTopUp[] newArray(int i) {
                return new RouteToLifeInsuranceTopUp[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return FeatureProviders.INSTANCE.isEnabled(new Feature.LifeInsuranceAddFunds());
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToExternalUri;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "uri", "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "waitLogin", "", "isLogged", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToExternalUri extends RouteTo {
        public static final int $stable = 8;
        private final Uri uri;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean waitLogin(boolean isLogged) {
            return false;
        }

        public RouteToExternalUri(Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.uri = uri;
        }

        public final Uri getUri() {
            return this.uri;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToExternalUrl;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "waitLogin", "", "isLogged", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToExternalUrl extends RouteTo {
        public static final int $stable = 0;
        private final String url;

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean waitLogin(boolean isLogged) {
            return false;
        }

        public RouteToExternalUrl(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToGuidedJourney;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "journeyType", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;", "navigateForced", "", "<init>", "(Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;Z)V", "getJourneyType", "()Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;", "getNavigateForced", "()Z", "waitLogin", "isLogged", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RouteToGuidedJourney extends RouteTo {
        public static final int $stable = 0;
        private final GuidedJourneyType journeyType;
        private final boolean navigateForced;

        public RouteToGuidedJourney(GuidedJourneyType journeyType, boolean z) {
            Intrinsics.checkNotNullParameter(journeyType, "journeyType");
            this.journeyType = journeyType;
            this.navigateForced = z;
        }

        public /* synthetic */ RouteToGuidedJourney(GuidedJourneyType guidedJourneyType, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(guidedJourneyType, (i & 2) != 0 ? false : z);
        }

        public final GuidedJourneyType getJourneyType() {
            return this.journeyType;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean getNavigateForced() {
            return this.navigateForced;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean waitLogin(boolean isLogged) {
            return super.waitLogin(isLogged) && !(this.journeyType instanceof GuidedJourneyType.GetStarted);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToForeignTaxForm;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "source", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;", "<init>", "(Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;)V", "getSource", "()Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "component1", "copy", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToForeignTaxForm extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToForeignTaxForm> CREATOR = new Creator();
        private final ForeignTaxFormActivity.ForeignTaxSource source;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToForeignTaxForm> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToForeignTaxForm createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToForeignTaxForm(ForeignTaxFormActivity.ForeignTaxSource.valueOf(parcel.readString()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToForeignTaxForm[] newArray(int i) {
                return new RouteToForeignTaxForm[i];
            }
        }

        public static /* synthetic */ RouteToForeignTaxForm copy$default(RouteToForeignTaxForm routeToForeignTaxForm, ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, int i, Object obj) {
            if ((i & 1) != 0) {
                foreignTaxSource = routeToForeignTaxForm.source;
            }
            return routeToForeignTaxForm.copy(foreignTaxSource);
        }

        /* renamed from: component1, reason: from getter */
        public final ForeignTaxFormActivity.ForeignTaxSource getSource() {
            return this.source;
        }

        public final RouteToForeignTaxForm copy(ForeignTaxFormActivity.ForeignTaxSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new RouteToForeignTaxForm(source);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToForeignTaxForm) && this.source == ((RouteToForeignTaxForm) other).source;
        }

        public int hashCode() {
            return this.source.hashCode();
        }

        public String toString() {
            return "RouteToForeignTaxForm(source=" + this.source + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.source.name());
        }

        public final ForeignTaxFormActivity.ForeignTaxSource getSource() {
            return this.source;
        }

        public RouteToForeignTaxForm(ForeignTaxFormActivity.ForeignTaxSource source) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return FeatureProviders.INSTANCE.isEnabled(new Feature.W8BenForm());
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToRecurringOrderDetails;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "portfolioId", "", "instrumentId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "Result", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToRecurringOrderDetails extends RouteTo {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int REQUEST_CODE = 69;
        private static final String RESULT_KEY = "result";
        private final String instrumentId;
        private final String portfolioId;

        public static /* synthetic */ RouteToRecurringOrderDetails copy$default(RouteToRecurringOrderDetails routeToRecurringOrderDetails, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToRecurringOrderDetails.portfolioId;
            }
            if ((i & 2) != 0) {
                str2 = routeToRecurringOrderDetails.instrumentId;
            }
            return routeToRecurringOrderDetails.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final RouteToRecurringOrderDetails copy(String portfolioId, String instrumentId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            return new RouteToRecurringOrderDetails(portfolioId, instrumentId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToRecurringOrderDetails)) {
                return false;
            }
            RouteToRecurringOrderDetails routeToRecurringOrderDetails = (RouteToRecurringOrderDetails) other;
            return Intrinsics.areEqual(this.portfolioId, routeToRecurringOrderDetails.portfolioId) && Intrinsics.areEqual(this.instrumentId, routeToRecurringOrderDetails.instrumentId);
        }

        public int hashCode() {
            return (this.portfolioId.hashCode() * 31) + this.instrumentId.hashCode();
        }

        public String toString() {
            return "RouteToRecurringOrderDetails(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ")";
        }

        public RouteToRecurringOrderDetails(String portfolioId, String instrumentId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            this.portfolioId = portfolioId;
            this.instrumentId = instrumentId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToRecurringOrderDetails$Result;", "", "<init>", "(Ljava/lang/String;I)V", "OrderCancelled", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Result {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Result[] $VALUES;
            public static final Result OrderCancelled = new Result("OrderCancelled", 0);

            private static final /* synthetic */ Result[] $values() {
                return new Result[]{OrderCancelled};
            }

            public static EnumEntries<Result> getEntries() {
                return $ENTRIES;
            }

            public static Result valueOf(String str) {
                return (Result) Enum.valueOf(Result.class, str);
            }

            public static Result[] values() {
                return (Result[]) $VALUES.clone();
            }

            private Result(String str, int i) {
            }

            static {
                Result[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToRecurringOrderDetails$Companion;", "", "<init>", "()V", "RESULT_KEY", "", "getResult", "Lcom/moneyfarm/router/AppRoute$RouteToRecurringOrderDetails$Result;", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "setResult", "", "activity", "Landroid/app/Activity;", "result", "REQUEST_CODE", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Result getResult(int requestCode, int resultCode, Intent data) {
                Bundle extras;
                Object obj;
                if (requestCode != 69 || resultCode != -1 || data == null || (extras = data.getExtras()) == null) {
                    return null;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    obj = extras.getSerializable("result", Result.class);
                } else {
                    Object serializable = extras.getSerializable("result");
                    obj = (Serializable) ((Result) (serializable instanceof Result ? serializable : null));
                }
                return (Result) obj;
            }

            public final void setResult(Activity activity, Result result) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(result, "result");
                activity.setResult(-1, new Intent().putExtra("result", result));
            }
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToInstrumentCorporateActionsDetails;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "instrumentId", "", CorporateActionDetailsActivity.CORPORATE_ACTION_ID, "portfolioId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstrumentId", "()Ljava/lang/String;", "getCorporateActionId", "getPortfolioId", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToInstrumentCorporateActionsDetails extends RouteTo {
        public static final int $stable = 0;
        private final String corporateActionId;
        private final String instrumentId;
        private final String portfolioId;

        public static /* synthetic */ RouteToInstrumentCorporateActionsDetails copy$default(RouteToInstrumentCorporateActionsDetails routeToInstrumentCorporateActionsDetails, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToInstrumentCorporateActionsDetails.instrumentId;
            }
            if ((i & 2) != 0) {
                str2 = routeToInstrumentCorporateActionsDetails.corporateActionId;
            }
            if ((i & 4) != 0) {
                str3 = routeToInstrumentCorporateActionsDetails.portfolioId;
            }
            return routeToInstrumentCorporateActionsDetails.copy(str, str2, str3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCorporateActionId() {
            return this.corporateActionId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final RouteToInstrumentCorporateActionsDetails copy(String instrumentId, String corporateActionId, String portfolioId) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(corporateActionId, "corporateActionId");
            return new RouteToInstrumentCorporateActionsDetails(instrumentId, corporateActionId, portfolioId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToInstrumentCorporateActionsDetails)) {
                return false;
            }
            RouteToInstrumentCorporateActionsDetails routeToInstrumentCorporateActionsDetails = (RouteToInstrumentCorporateActionsDetails) other;
            return Intrinsics.areEqual(this.instrumentId, routeToInstrumentCorporateActionsDetails.instrumentId) && Intrinsics.areEqual(this.corporateActionId, routeToInstrumentCorporateActionsDetails.corporateActionId) && Intrinsics.areEqual(this.portfolioId, routeToInstrumentCorporateActionsDetails.portfolioId);
        }

        public int hashCode() {
            int hashCode = ((this.instrumentId.hashCode() * 31) + this.corporateActionId.hashCode()) * 31;
            String str = this.portfolioId;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "RouteToInstrumentCorporateActionsDetails(instrumentId=" + this.instrumentId + ", corporateActionId=" + this.corporateActionId + ", portfolioId=" + this.portfolioId + ")";
        }

        public RouteToInstrumentCorporateActionsDetails(String instrumentId, String corporateActionId, String str) {
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(corporateActionId, "corporateActionId");
            this.instrumentId = instrumentId;
            this.corporateActionId = corporateActionId;
            this.portfolioId = str;
        }

        public /* synthetic */ RouteToInstrumentCorporateActionsDetails(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : str3);
        }

        public final String getCorporateActionId() {
            return this.corporateActionId;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002./B;\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003JG\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0006\u0010\"\u001a\u00020\tJ\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\tHÖ\u0001J\t\u0010(\u001a\u00020\u0004HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "portfolioName", "newAmount", "Ljava/math/BigDecimal;", "dayOfMonth", "", "orderConfig", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig;", "updateAmount", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$UpdateAmount;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;ILcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig;Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$UpdateAmount;)V", "getPortfolioId", "()Ljava/lang/String;", "getPortfolioName", "getNewAmount", "()Ljava/math/BigDecimal;", "getDayOfMonth", "()I", "getOrderConfig", "()Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig;", "getUpdateAmount", "()Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$UpdateAmount;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "UpdateAmount", "OrderConfig", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToUpdateRecurringPaymentOrder extends RouteTo implements Parcelable {
        public static final int $stable = 8;
        public static final Parcelable.Creator<RouteToUpdateRecurringPaymentOrder> CREATOR = new Creator();
        private final int dayOfMonth;
        private final BigDecimal newAmount;
        private final OrderConfig orderConfig;
        private final String portfolioId;
        private final String portfolioName;
        private final UpdateAmount updateAmount;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToUpdateRecurringPaymentOrder> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToUpdateRecurringPaymentOrder createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToUpdateRecurringPaymentOrder(parcel.readString(), parcel.readString(), (BigDecimal) parcel.readSerializable(), parcel.readInt(), (OrderConfig) parcel.readParcelable(RouteToUpdateRecurringPaymentOrder.class.getClassLoader()), parcel.readInt() == 0 ? null : UpdateAmount.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToUpdateRecurringPaymentOrder[] newArray(int i) {
                return new RouteToUpdateRecurringPaymentOrder[i];
            }
        }

        public static /* synthetic */ RouteToUpdateRecurringPaymentOrder copy$default(RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder, String str, String str2, BigDecimal bigDecimal, int i, OrderConfig orderConfig, UpdateAmount updateAmount, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = routeToUpdateRecurringPaymentOrder.portfolioId;
            }
            if ((i2 & 2) != 0) {
                str2 = routeToUpdateRecurringPaymentOrder.portfolioName;
            }
            if ((i2 & 4) != 0) {
                bigDecimal = routeToUpdateRecurringPaymentOrder.newAmount;
            }
            if ((i2 & 8) != 0) {
                i = routeToUpdateRecurringPaymentOrder.dayOfMonth;
            }
            if ((i2 & 16) != 0) {
                orderConfig = routeToUpdateRecurringPaymentOrder.orderConfig;
            }
            if ((i2 & 32) != 0) {
                updateAmount = routeToUpdateRecurringPaymentOrder.updateAmount;
            }
            OrderConfig orderConfig2 = orderConfig;
            UpdateAmount updateAmount2 = updateAmount;
            return routeToUpdateRecurringPaymentOrder.copy(str, str2, bigDecimal, i, orderConfig2, updateAmount2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getNewAmount() {
            return this.newAmount;
        }

        /* renamed from: component4, reason: from getter */
        public final int getDayOfMonth() {
            return this.dayOfMonth;
        }

        /* renamed from: component5, reason: from getter */
        public final OrderConfig getOrderConfig() {
            return this.orderConfig;
        }

        /* renamed from: component6, reason: from getter */
        public final UpdateAmount getUpdateAmount() {
            return this.updateAmount;
        }

        public final RouteToUpdateRecurringPaymentOrder copy(String portfolioId, String portfolioName, BigDecimal newAmount, int dayOfMonth, OrderConfig orderConfig, UpdateAmount updateAmount) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(newAmount, "newAmount");
            Intrinsics.checkNotNullParameter(orderConfig, "orderConfig");
            return new RouteToUpdateRecurringPaymentOrder(portfolioId, portfolioName, newAmount, dayOfMonth, orderConfig, updateAmount);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToUpdateRecurringPaymentOrder)) {
                return false;
            }
            RouteToUpdateRecurringPaymentOrder routeToUpdateRecurringPaymentOrder = (RouteToUpdateRecurringPaymentOrder) other;
            return Intrinsics.areEqual(this.portfolioId, routeToUpdateRecurringPaymentOrder.portfolioId) && Intrinsics.areEqual(this.portfolioName, routeToUpdateRecurringPaymentOrder.portfolioName) && Intrinsics.areEqual(this.newAmount, routeToUpdateRecurringPaymentOrder.newAmount) && this.dayOfMonth == routeToUpdateRecurringPaymentOrder.dayOfMonth && Intrinsics.areEqual(this.orderConfig, routeToUpdateRecurringPaymentOrder.orderConfig) && Intrinsics.areEqual(this.updateAmount, routeToUpdateRecurringPaymentOrder.updateAmount);
        }

        public int hashCode() {
            int hashCode = ((((((((this.portfolioId.hashCode() * 31) + this.portfolioName.hashCode()) * 31) + this.newAmount.hashCode()) * 31) + Integer.hashCode(this.dayOfMonth)) * 31) + this.orderConfig.hashCode()) * 31;
            UpdateAmount updateAmount = this.updateAmount;
            return hashCode + (updateAmount == null ? 0 : updateAmount.hashCode());
        }

        public String toString() {
            return "RouteToUpdateRecurringPaymentOrder(portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", newAmount=" + this.newAmount + ", dayOfMonth=" + this.dayOfMonth + ", orderConfig=" + this.orderConfig + ", updateAmount=" + this.updateAmount + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
            dest.writeString(this.portfolioName);
            dest.writeSerializable(this.newAmount);
            dest.writeInt(this.dayOfMonth);
            dest.writeParcelable(this.orderConfig, flags);
            UpdateAmount updateAmount = this.updateAmount;
            if (updateAmount == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                updateAmount.writeToParcel(dest, flags);
            }
        }

        public /* synthetic */ RouteToUpdateRecurringPaymentOrder(String str, String str2, BigDecimal bigDecimal, int i, OrderConfig orderConfig, UpdateAmount updateAmount, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, bigDecimal, i, orderConfig, (i2 & 32) != 0 ? null : updateAmount);
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public final BigDecimal getNewAmount() {
            return this.newAmount;
        }

        public final int getDayOfMonth() {
            return this.dayOfMonth;
        }

        public final OrderConfig getOrderConfig() {
            return this.orderConfig;
        }

        public final UpdateAmount getUpdateAmount() {
            return this.updateAmount;
        }

        public RouteToUpdateRecurringPaymentOrder(String portfolioId, String portfolioName, BigDecimal newAmount, int i, OrderConfig orderConfig, UpdateAmount updateAmount) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(newAmount, "newAmount");
            Intrinsics.checkNotNullParameter(orderConfig, "orderConfig");
            this.portfolioId = portfolioId;
            this.portfolioName = portfolioName;
            this.newAmount = newAmount;
            this.dayOfMonth = i;
            this.orderConfig = orderConfig;
            this.updateAmount = updateAmount;
        }

        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$UpdateAmount;", "Landroid/os/Parcelable;", "recurringPlanAmount", "Ljava/math/BigDecimal;", "paymentAmount", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "getRecurringPlanAmount", "()Ljava/math/BigDecimal;", "getPaymentAmount", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class UpdateAmount implements Parcelable {
            public static final int $stable = 8;
            public static final Parcelable.Creator<UpdateAmount> CREATOR = new Creator();
            private final BigDecimal paymentAmount;
            private final BigDecimal recurringPlanAmount;

            /* compiled from: AppRoute.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final class Creator implements Parcelable.Creator<UpdateAmount> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final UpdateAmount createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new UpdateAmount((BigDecimal) parcel.readSerializable(), (BigDecimal) parcel.readSerializable());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final UpdateAmount[] newArray(int i) {
                    return new UpdateAmount[i];
                }
            }

            public static /* synthetic */ UpdateAmount copy$default(UpdateAmount updateAmount, BigDecimal bigDecimal, BigDecimal bigDecimal2, int i, Object obj) {
                if ((i & 1) != 0) {
                    bigDecimal = updateAmount.recurringPlanAmount;
                }
                if ((i & 2) != 0) {
                    bigDecimal2 = updateAmount.paymentAmount;
                }
                return updateAmount.copy(bigDecimal, bigDecimal2);
            }

            /* renamed from: component1, reason: from getter */
            public final BigDecimal getRecurringPlanAmount() {
                return this.recurringPlanAmount;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getPaymentAmount() {
                return this.paymentAmount;
            }

            public final UpdateAmount copy(BigDecimal recurringPlanAmount, BigDecimal paymentAmount) {
                Intrinsics.checkNotNullParameter(recurringPlanAmount, "recurringPlanAmount");
                Intrinsics.checkNotNullParameter(paymentAmount, "paymentAmount");
                return new UpdateAmount(recurringPlanAmount, paymentAmount);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpdateAmount)) {
                    return false;
                }
                UpdateAmount updateAmount = (UpdateAmount) other;
                return Intrinsics.areEqual(this.recurringPlanAmount, updateAmount.recurringPlanAmount) && Intrinsics.areEqual(this.paymentAmount, updateAmount.paymentAmount);
            }

            public int hashCode() {
                return (this.recurringPlanAmount.hashCode() * 31) + this.paymentAmount.hashCode();
            }

            public String toString() {
                return "UpdateAmount(recurringPlanAmount=" + this.recurringPlanAmount + ", paymentAmount=" + this.paymentAmount + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeSerializable(this.recurringPlanAmount);
                dest.writeSerializable(this.paymentAmount);
            }

            public UpdateAmount(BigDecimal recurringPlanAmount, BigDecimal paymentAmount) {
                Intrinsics.checkNotNullParameter(recurringPlanAmount, "recurringPlanAmount");
                Intrinsics.checkNotNullParameter(paymentAmount, "paymentAmount");
                this.recurringPlanAmount = recurringPlanAmount;
                this.paymentAmount = paymentAmount;
            }

            public final BigDecimal getPaymentAmount() {
                return this.paymentAmount;
            }

            public final BigDecimal getRecurringPlanAmount() {
                return this.recurringPlanAmount;
            }
        }

        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig;", "Landroid/os/Parcelable;", "Investment", "DirectDebit", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig$DirectDebit;", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig$Investment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public interface OrderConfig extends Parcelable {

            /* compiled from: AppRoute.kt */
            @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0005J\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig$Investment;", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig;", "investmentOrderId", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getInvestmentOrderId", "()Ljava/lang/String;", "describeContents", "", "describeContents-impl", "(Ljava/lang/String;)I", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "toString-impl", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "writeToParcel-impl", "(Ljava/lang/String;Landroid/os/Parcel;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @JvmInline
            /* loaded from: classes9.dex */
            public static final class Investment implements OrderConfig {
                public static final Parcelable.Creator<Investment> CREATOR = new Creator();
                private final String investmentOrderId;

                /* compiled from: AppRoute.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes9.dex */
                public static final class Creator implements Parcelable.Creator<Investment> {
                    @Override // android.os.Parcelable.Creator
                    public /* bridge */ /* synthetic */ Investment createFromParcel(Parcel parcel) {
                        return Investment.m17980boximpl(m17989createFromParceldHIOnCY(parcel));
                    }

                    /* renamed from: createFromParcel-dHIOnCY, reason: not valid java name */
                    public final String m17989createFromParceldHIOnCY(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return Investment.m17981constructorimpl(parcel.readString());
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final Investment[] newArray(int i) {
                        return new Investment[i];
                    }
                }

                /* renamed from: box-impl, reason: not valid java name */
                public static final /* synthetic */ Investment m17980boximpl(String str) {
                    return new Investment(str);
                }

                /* renamed from: constructor-impl, reason: not valid java name */
                public static String m17981constructorimpl(String investmentOrderId) {
                    Intrinsics.checkNotNullParameter(investmentOrderId, "investmentOrderId");
                    return investmentOrderId;
                }

                /* renamed from: describeContents-impl, reason: not valid java name */
                public static final int m17982describeContentsimpl(String str) {
                    return 0;
                }

                /* renamed from: equals-impl, reason: not valid java name */
                public static boolean m17983equalsimpl(String str, Object obj) {
                    return (obj instanceof Investment) && Intrinsics.areEqual(str, ((Investment) obj).m17988unboximpl());
                }

                /* renamed from: equals-impl0, reason: not valid java name */
                public static final boolean m17984equalsimpl0(String str, String str2) {
                    return Intrinsics.areEqual(str, str2);
                }

                /* renamed from: hashCode-impl, reason: not valid java name */
                public static int m17985hashCodeimpl(String str) {
                    return str.hashCode();
                }

                /* renamed from: toString-impl, reason: not valid java name */
                public static String m17986toStringimpl(String str) {
                    return "Investment(investmentOrderId=" + str + ")";
                }

                /* renamed from: writeToParcel-impl, reason: not valid java name */
                public static final void m17987writeToParcelimpl(String str, Parcel dest, int i) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(str);
                }

                public boolean equals(Object obj) {
                    return m17983equalsimpl(this.investmentOrderId, obj);
                }

                public int hashCode() {
                    return m17985hashCodeimpl(this.investmentOrderId);
                }

                public String toString() {
                    return m17986toStringimpl(this.investmentOrderId);
                }

                /* renamed from: unbox-impl, reason: not valid java name */
                public final /* synthetic */ String m17988unboximpl() {
                    return this.investmentOrderId;
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return m17982describeContentsimpl(this.investmentOrderId);
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int i) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    m17987writeToParcelimpl(this.investmentOrderId, dest, i);
                }

                private /* synthetic */ Investment(String str) {
                    this.investmentOrderId = str;
                }

                public final String getInvestmentOrderId() {
                    return this.investmentOrderId;
                }
            }

            /* compiled from: AppRoute.kt */
            @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig$DirectDebit;", "Lcom/moneyfarm/router/AppRoute$RouteToUpdateRecurringPaymentOrder$OrderConfig;", "paymentOrderId", "", "directDebitMandateId", "bankAccount", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;)V", "getPaymentOrderId", "()Ljava/lang/String;", "getDirectDebitMandateId", "getBankAccount", "()Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class DirectDebit implements OrderConfig {
                public static final int $stable = 8;
                public static final Parcelable.Creator<DirectDebit> CREATOR = new Creator();
                private final BankAccountEntity bankAccount;
                private final String directDebitMandateId;
                private final String paymentOrderId;

                /* compiled from: AppRoute.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes9.dex */
                public static final class Creator implements Parcelable.Creator<DirectDebit> {
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final DirectDebit createFromParcel(Parcel parcel) {
                        Intrinsics.checkNotNullParameter(parcel, "parcel");
                        return new DirectDebit(parcel.readString(), parcel.readString(), (BankAccountEntity) parcel.readParcelable(DirectDebit.class.getClassLoader()));
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // android.os.Parcelable.Creator
                    public final DirectDebit[] newArray(int i) {
                        return new DirectDebit[i];
                    }
                }

                public static /* synthetic */ DirectDebit copy$default(DirectDebit directDebit, String str, String str2, BankAccountEntity bankAccountEntity, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = directDebit.paymentOrderId;
                    }
                    if ((i & 2) != 0) {
                        str2 = directDebit.directDebitMandateId;
                    }
                    if ((i & 4) != 0) {
                        bankAccountEntity = directDebit.bankAccount;
                    }
                    return directDebit.copy(str, str2, bankAccountEntity);
                }

                /* renamed from: component1, reason: from getter */
                public final String getPaymentOrderId() {
                    return this.paymentOrderId;
                }

                /* renamed from: component2, reason: from getter */
                public final String getDirectDebitMandateId() {
                    return this.directDebitMandateId;
                }

                /* renamed from: component3, reason: from getter */
                public final BankAccountEntity getBankAccount() {
                    return this.bankAccount;
                }

                public final DirectDebit copy(String paymentOrderId, String directDebitMandateId, BankAccountEntity bankAccount) {
                    Intrinsics.checkNotNullParameter(paymentOrderId, "paymentOrderId");
                    Intrinsics.checkNotNullParameter(directDebitMandateId, "directDebitMandateId");
                    Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
                    return new DirectDebit(paymentOrderId, directDebitMandateId, bankAccount);
                }

                @Override // android.os.Parcelable
                public final int describeContents() {
                    return 0;
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof DirectDebit)) {
                        return false;
                    }
                    DirectDebit directDebit = (DirectDebit) other;
                    return Intrinsics.areEqual(this.paymentOrderId, directDebit.paymentOrderId) && Intrinsics.areEqual(this.directDebitMandateId, directDebit.directDebitMandateId) && Intrinsics.areEqual(this.bankAccount, directDebit.bankAccount);
                }

                public int hashCode() {
                    return (((this.paymentOrderId.hashCode() * 31) + this.directDebitMandateId.hashCode()) * 31) + this.bankAccount.hashCode();
                }

                public String toString() {
                    return "DirectDebit(paymentOrderId=" + this.paymentOrderId + ", directDebitMandateId=" + this.directDebitMandateId + ", bankAccount=" + this.bankAccount + ")";
                }

                @Override // android.os.Parcelable
                public final void writeToParcel(Parcel dest, int flags) {
                    Intrinsics.checkNotNullParameter(dest, "dest");
                    dest.writeString(this.paymentOrderId);
                    dest.writeString(this.directDebitMandateId);
                    dest.writeParcelable(this.bankAccount, flags);
                }

                public DirectDebit(String paymentOrderId, String directDebitMandateId, BankAccountEntity bankAccount) {
                    Intrinsics.checkNotNullParameter(paymentOrderId, "paymentOrderId");
                    Intrinsics.checkNotNullParameter(directDebitMandateId, "directDebitMandateId");
                    Intrinsics.checkNotNullParameter(bankAccount, "bankAccount");
                    this.paymentOrderId = paymentOrderId;
                    this.directDebitMandateId = directDebitMandateId;
                    this.bankAccount = bankAccount;
                }

                public final BankAccountEntity getBankAccount() {
                    return this.bankAccount;
                }

                public final String getDirectDebitMandateId() {
                    return this.directDebitMandateId;
                }

                public final String getPaymentOrderId() {
                    return this.paymentOrderId;
                }
            }
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0006J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006!"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToSetupRecurringPayment;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "recurringPlanDay", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;ILjava/math/BigDecimal;)V", "getPortfolioId", "()Ljava/lang/String;", "getRecurringPlanDay", "()I", "getAmount", "()Ljava/math/BigDecimal;", "component1", "component2", "component3", "copy", "describeContents", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToSetupRecurringPayment extends RouteTo implements Parcelable {
        public static final int $stable = 8;
        public static final Parcelable.Creator<RouteToSetupRecurringPayment> CREATOR = new Creator();
        private final BigDecimal amount;
        private final String portfolioId;
        private final int recurringPlanDay;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToSetupRecurringPayment> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToSetupRecurringPayment createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToSetupRecurringPayment(parcel.readString(), parcel.readInt(), (BigDecimal) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToSetupRecurringPayment[] newArray(int i) {
                return new RouteToSetupRecurringPayment[i];
            }
        }

        public static /* synthetic */ RouteToSetupRecurringPayment copy$default(RouteToSetupRecurringPayment routeToSetupRecurringPayment, String str, int i, BigDecimal bigDecimal, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = routeToSetupRecurringPayment.portfolioId;
            }
            if ((i2 & 2) != 0) {
                i = routeToSetupRecurringPayment.recurringPlanDay;
            }
            if ((i2 & 4) != 0) {
                bigDecimal = routeToSetupRecurringPayment.amount;
            }
            return routeToSetupRecurringPayment.copy(str, i, bigDecimal);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final int getRecurringPlanDay() {
            return this.recurringPlanDay;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final RouteToSetupRecurringPayment copy(String portfolioId, int recurringPlanDay, BigDecimal amount) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(amount, "amount");
            return new RouteToSetupRecurringPayment(portfolioId, recurringPlanDay, amount);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToSetupRecurringPayment)) {
                return false;
            }
            RouteToSetupRecurringPayment routeToSetupRecurringPayment = (RouteToSetupRecurringPayment) other;
            return Intrinsics.areEqual(this.portfolioId, routeToSetupRecurringPayment.portfolioId) && this.recurringPlanDay == routeToSetupRecurringPayment.recurringPlanDay && Intrinsics.areEqual(this.amount, routeToSetupRecurringPayment.amount);
        }

        public int hashCode() {
            return (((this.portfolioId.hashCode() * 31) + Integer.hashCode(this.recurringPlanDay)) * 31) + this.amount.hashCode();
        }

        public String toString() {
            return "RouteToSetupRecurringPayment(portfolioId=" + this.portfolioId + ", recurringPlanDay=" + this.recurringPlanDay + ", amount=" + this.amount + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
            dest.writeInt(this.recurringPlanDay);
            dest.writeSerializable(this.amount);
        }

        public final BigDecimal getAmount() {
            return this.amount;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final int getRecurringPlanDay() {
            return this.recurringPlanDay;
        }

        public RouteToSetupRecurringPayment(String portfolioId, int i, BigDecimal amount) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(amount, "amount");
            this.portfolioId = portfolioId;
            this.recurringPlanDay = i;
            this.amount = amount;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToRecurringPlan;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "productId", "", "<init>", "(Ljava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToRecurringPlan extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToRecurringPlan> CREATOR = new Creator();
        private final String productId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToRecurringPlan> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToRecurringPlan createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToRecurringPlan(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToRecurringPlan[] newArray(int i) {
                return new RouteToRecurringPlan[i];
            }
        }

        public static /* synthetic */ RouteToRecurringPlan copy$default(RouteToRecurringPlan routeToRecurringPlan, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToRecurringPlan.productId;
            }
            return routeToRecurringPlan.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        public final RouteToRecurringPlan copy(String productId) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            return new RouteToRecurringPlan(productId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RouteToRecurringPlan) && Intrinsics.areEqual(this.productId, ((RouteToRecurringPlan) other).productId);
        }

        public int hashCode() {
            return this.productId.hashCode();
        }

        public String toString() {
            return "RouteToRecurringPlan(productId=" + this.productId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.productId);
        }

        public final String getProductId() {
            return this.productId;
        }

        public RouteToRecurringPlan(String productId) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            this.productId = productId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToOrderDetail;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "portfolioId", "", "orderId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "getOrderId", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToOrderDetail extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToOrderDetail> CREATOR = new Creator();
        private final String orderId;
        private final String portfolioId;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToOrderDetail> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToOrderDetail createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToOrderDetail(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToOrderDetail[] newArray(int i) {
                return new RouteToOrderDetail[i];
            }
        }

        public static /* synthetic */ RouteToOrderDetail copy$default(RouteToOrderDetail routeToOrderDetail, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToOrderDetail.portfolioId;
            }
            if ((i & 2) != 0) {
                str2 = routeToOrderDetail.orderId;
            }
            return routeToOrderDetail.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        public final RouteToOrderDetail copy(String portfolioId, String orderId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            return new RouteToOrderDetail(portfolioId, orderId);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToOrderDetail)) {
                return false;
            }
            RouteToOrderDetail routeToOrderDetail = (RouteToOrderDetail) other;
            return Intrinsics.areEqual(this.portfolioId, routeToOrderDetail.portfolioId) && Intrinsics.areEqual(this.orderId, routeToOrderDetail.orderId);
        }

        public int hashCode() {
            return (this.portfolioId.hashCode() * 31) + this.orderId.hashCode();
        }

        public String toString() {
            return "RouteToOrderDetail(portfolioId=" + this.portfolioId + ", orderId=" + this.orderId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.portfolioId);
            dest.writeString(this.orderId);
        }

        public final String getOrderId() {
            return this.orderId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public RouteToOrderDetail(String portfolioId, String orderId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            this.portfolioId = portfolioId;
            this.orderId = orderId;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/moneyfarm/router/AppRoute$RouteToPortfolioApplicationDetail;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "Landroid/os/Parcelable;", "applicationId", "", "lifeInsuranceStatus", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "applicationName", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/ProductEntity;)V", "getApplicationId", "()Ljava/lang/String;", "getLifeInsuranceStatus", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity$Status;", "getApplicationName", "getProduct", "()Lcom/moneyfarm/domain/entities/product/ProductEntity;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class RouteToPortfolioApplicationDetail extends RouteTo implements Parcelable {
        public static final int $stable = 0;
        public static final Parcelable.Creator<RouteToPortfolioApplicationDetail> CREATOR = new Creator();
        private final String applicationId;
        private final String applicationName;
        private final LifeInsuranceEntity.Status lifeInsuranceStatus;
        private final ProductEntity product;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Creator implements Parcelable.Creator<RouteToPortfolioApplicationDetail> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToPortfolioApplicationDetail createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new RouteToPortfolioApplicationDetail(parcel.readString(), parcel.readInt() == 0 ? null : LifeInsuranceEntity.Status.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() != 0 ? ProductEntity.valueOf(parcel.readString()) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RouteToPortfolioApplicationDetail[] newArray(int i) {
                return new RouteToPortfolioApplicationDetail[i];
            }
        }

        public static /* synthetic */ RouteToPortfolioApplicationDetail copy$default(RouteToPortfolioApplicationDetail routeToPortfolioApplicationDetail, String str, LifeInsuranceEntity.Status status, String str2, ProductEntity productEntity, int i, Object obj) {
            if ((i & 1) != 0) {
                str = routeToPortfolioApplicationDetail.applicationId;
            }
            if ((i & 2) != 0) {
                status = routeToPortfolioApplicationDetail.lifeInsuranceStatus;
            }
            if ((i & 4) != 0) {
                str2 = routeToPortfolioApplicationDetail.applicationName;
            }
            if ((i & 8) != 0) {
                productEntity = routeToPortfolioApplicationDetail.product;
            }
            return routeToPortfolioApplicationDetail.copy(str, status, str2, productEntity);
        }

        /* renamed from: component1, reason: from getter */
        public final String getApplicationId() {
            return this.applicationId;
        }

        /* renamed from: component2, reason: from getter */
        public final LifeInsuranceEntity.Status getLifeInsuranceStatus() {
            return this.lifeInsuranceStatus;
        }

        /* renamed from: component3, reason: from getter */
        public final String getApplicationName() {
            return this.applicationName;
        }

        /* renamed from: component4, reason: from getter */
        public final ProductEntity getProduct() {
            return this.product;
        }

        public final RouteToPortfolioApplicationDetail copy(String applicationId, LifeInsuranceEntity.Status lifeInsuranceStatus, String applicationName, ProductEntity product) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(applicationName, "applicationName");
            return new RouteToPortfolioApplicationDetail(applicationId, lifeInsuranceStatus, applicationName, product);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteToPortfolioApplicationDetail)) {
                return false;
            }
            RouteToPortfolioApplicationDetail routeToPortfolioApplicationDetail = (RouteToPortfolioApplicationDetail) other;
            return Intrinsics.areEqual(this.applicationId, routeToPortfolioApplicationDetail.applicationId) && this.lifeInsuranceStatus == routeToPortfolioApplicationDetail.lifeInsuranceStatus && Intrinsics.areEqual(this.applicationName, routeToPortfolioApplicationDetail.applicationName) && this.product == routeToPortfolioApplicationDetail.product;
        }

        public int hashCode() {
            int hashCode = this.applicationId.hashCode() * 31;
            LifeInsuranceEntity.Status status = this.lifeInsuranceStatus;
            int hashCode2 = (((hashCode + (status == null ? 0 : status.hashCode())) * 31) + this.applicationName.hashCode()) * 31;
            ProductEntity productEntity = this.product;
            return hashCode2 + (productEntity != null ? productEntity.hashCode() : 0);
        }

        public String toString() {
            return "RouteToPortfolioApplicationDetail(applicationId=" + this.applicationId + ", lifeInsuranceStatus=" + this.lifeInsuranceStatus + ", applicationName=" + this.applicationName + ", product=" + this.product + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.applicationId);
            LifeInsuranceEntity.Status status = this.lifeInsuranceStatus;
            if (status == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(status.name());
            }
            dest.writeString(this.applicationName);
            ProductEntity productEntity = this.product;
            if (productEntity == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeString(productEntity.name());
            }
        }

        public final String getApplicationId() {
            return this.applicationId;
        }

        public final String getApplicationName() {
            return this.applicationName;
        }

        public final LifeInsuranceEntity.Status getLifeInsuranceStatus() {
            return this.lifeInsuranceStatus;
        }

        public final ProductEntity getProduct() {
            return this.product;
        }

        public RouteToPortfolioApplicationDetail(String applicationId, LifeInsuranceEntity.Status status, String applicationName, ProductEntity productEntity) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(applicationName, "applicationName");
            this.applicationId = applicationId;
            this.lifeInsuranceStatus = status;
            this.applicationName = applicationName;
            this.product = productEntity;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteEsgStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "navigateForced", "", "<init>", "(Z)V", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteEsgStories extends ModalRoute {
        public static final int $stable = 0;

        public ModalRouteEsgStories() {
            this(false, 1, null);
        }

        public ModalRouteEsgStories(boolean z) {
            super(z);
        }

        public /* synthetic */ ModalRouteEsgStories(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StoriesBottomSheetFragment storiesBottomSheetFragment = new StoriesBottomSheetFragment();
            FragmentManager supportFragmentManager = context.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            storiesBottomSheetFragment.show(supportFragmentManager, StoriesContentType.Esg.INSTANCE);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteJisaStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "navigateForced", "", "<init>", "(Z)V", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "canNavigate", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteJisaStories extends ModalRoute {
        public static final int $stable = 0;

        public ModalRouteJisaStories() {
            this(false, 1, null);
        }

        public ModalRouteJisaStories(boolean z) {
            super(z);
        }

        public /* synthetic */ ModalRouteJisaStories(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StoriesBottomSheetFragment storiesBottomSheetFragment = new StoriesBottomSheetFragment();
            FragmentManager supportFragmentManager = context.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            storiesBottomSheetFragment.show(supportFragmentManager, StoriesContentType.Jisa.INSTANCE);
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.GB;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0013\u0010\u0002\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteLiquidityPlusStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "portfolioId", "", "navigateForced", "", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/lang/String;Z)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getPortfolioId", "()Ljava/lang/String;", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteLiquidityPlusStories extends ModalRoute {
        public static final int $stable = 0;
        private final PlatformEntity platform;
        private final String portfolioId;

        public /* synthetic */ ModalRouteLiquidityPlusStories(PlatformEntity platformEntity, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(platformEntity, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z);
        }

        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModalRouteLiquidityPlusStories(PlatformEntity platform, String str, boolean z) {
            super(z);
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.platform = platform;
            this.portfolioId = str;
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StoriesBottomSheetFragment storiesBottomSheetFragment = new StoriesBottomSheetFragment();
            FragmentManager supportFragmentManager = context.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            storiesBottomSheetFragment.show(supportFragmentManager, new StoriesContentType.LiquidityPlus(this.platform, this.portfolioId));
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteRecurringInvestmentStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "navigateForced", "", "<init>", "(Z)V", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteRecurringInvestmentStories extends ModalRoute {
        public static final int $stable = 0;

        public ModalRouteRecurringInvestmentStories() {
            this(false, 1, null);
        }

        public ModalRouteRecurringInvestmentStories(boolean z) {
            super(z);
        }

        public /* synthetic */ ModalRouteRecurringInvestmentStories(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StoriesBottomSheetFragment storiesBottomSheetFragment = new StoriesBottomSheetFragment();
            FragmentManager supportFragmentManager = context.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            storiesBottomSheetFragment.show(supportFragmentManager, StoriesContentType.RecurringInvestment.INSTANCE);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0013\u0010\u0002\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u00078G¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteContactUs;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "holder", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;", "bottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "bookACallReason", "", "navigateForced", "", "<init>", "(Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;Ljava/lang/String;Z)V", "getHolder", "()Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet$Holder;", "getBookACallReason", "()Ljava/lang/String;", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteContactUs extends ModalRoute {
        public static final String CALL_REASON_CLAIM_PROMO_FAILURE = "claim-promo-failure";
        public static final String CALL_REASON_DISCRETIONARY = "managed-portfolios";
        public static final String CALL_REASON_REVIEW_PROFILE = "review-profile";
        public static final String CALL_REASON_XO = "share-investing";
        private final String bookACallReason;
        private final ContactUsBottomSheet bottomSheet;
        private final ContactUsBottomSheet.Holder holder;
        public static final int $stable = 8;

        public ModalRouteContactUs() {
            this(null, null, null, false, 15, null);
        }

        public final ContactUsBottomSheet.Holder getHolder() {
            return this.holder;
        }

        public /* synthetic */ ModalRouteContactUs(ContactUsBottomSheet.Holder holder, ContactUsBottomSheet contactUsBottomSheet, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ContactUsBottomSheet.Holder.Generic : holder, (i & 2) != 0 ? null : contactUsBottomSheet, (i & 4) != 0 ? null : str, (i & 8) != 0 ? false : z);
        }

        public final String getBookACallReason() {
            return this.bookACallReason;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModalRouteContactUs(ContactUsBottomSheet.Holder holder, ContactUsBottomSheet contactUsBottomSheet, String str, boolean z) {
            super(z);
            Intrinsics.checkNotNullParameter(holder, "holder");
            this.holder = holder;
            this.bottomSheet = contactUsBottomSheet;
            this.bookACallReason = str;
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ContactUsBottomSheet contactUsBottomSheet = this.bottomSheet;
            if (contactUsBottomSheet == null) {
                contactUsBottomSheet = new ContactUsBottomSheet(this.holder);
            }
            FragmentActivity fragmentActivity = context;
            FragmentManager supportFragmentManager = context.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            contactUsBottomSheet.show(fragmentActivity, supportFragmentManager, ContactUsBottomSheet.Variant.Default, this.bookACallReason);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0013\u0010\u0002\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u00058G¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteThematicStory;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "investmentThreshold", "Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "ctaToThematicJourney", "", "navigateForced", "<init>", "(Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;ZZ)V", "getInvestmentThreshold", "()Lcom/moneyfarm/domain/entities/PortfolioConstraintAmountRange;", "getCtaToThematicJourney", "()Z", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteThematicStory extends ModalRoute {
        public static final int $stable = 8;
        private final boolean ctaToThematicJourney;
        private final PortfolioConstraintAmountRange investmentThreshold;

        public /* synthetic */ ModalRouteThematicStory(PortfolioConstraintAmountRange portfolioConstraintAmountRange, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(portfolioConstraintAmountRange, z, (i & 4) != 0 ? false : z2);
        }

        public final PortfolioConstraintAmountRange getInvestmentThreshold() {
            return this.investmentThreshold;
        }

        public final boolean getCtaToThematicJourney() {
            return this.ctaToThematicJourney;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModalRouteThematicStory(PortfolioConstraintAmountRange investmentThreshold, boolean z, boolean z2) {
            super(z2);
            Intrinsics.checkNotNullParameter(investmentThreshold, "investmentThreshold");
            this.investmentThreshold = investmentThreshold;
            this.ctaToThematicJourney = z;
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StoriesBottomSheetFragment storiesBottomSheetFragment = new StoriesBottomSheetFragment();
            FragmentManager supportFragmentManager = context.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            storiesBottomSheetFragment.show(supportFragmentManager, new StoriesContentType.Thematics(this.ctaToThematicJourney, this.investmentThreshold.getMin()));
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0013\u0010\u0004\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteLifeInsuranceStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "navigateForced", "", "showCta", "<init>", "(ZZ)V", "getShowCta", "()Z", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "canNavigate", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteLifeInsuranceStories extends ModalRoute {
        public static final int $stable = 0;
        private final boolean showCta;

        public ModalRouteLifeInsuranceStories(boolean z, boolean z2) {
            super(z);
            this.showCta = z2;
        }

        public /* synthetic */ ModalRouteLifeInsuranceStories(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, z2);
        }

        public final boolean getShowCta() {
            return this.showCta;
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StoriesBottomSheetFragment storiesBottomSheetFragment = new StoriesBottomSheetFragment();
            FragmentManager supportFragmentManager = context.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            storiesBottomSheetFragment.show(supportFragmentManager, new StoriesContentType.LifeInsurance(this.showCta));
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return (user != null ? user.getPlatform() : null) == PlatformEntity.IT;
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteMfProductAdvantagesStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "portfolioType", "Lcom/moneyfarm/data/enum/PortfolioType;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Lcom/moneyfarm/data/enum/PortfolioType;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getPortfolioType", "()Lcom/moneyfarm/data/enum/PortfolioType;", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteMfProductAdvantagesStories extends ModalRoute {
        public static final int $stable = 0;
        private final PlatformEntity platform;
        private final PortfolioType portfolioType;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[PortfolioType.values().length];
                try {
                    iArr[PortfolioType.GIA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PortfolioType.PIP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PortfolioType.LIFE_INSURANCE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PortfolioType.ISA.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[PortfolioType.JISA.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[PortfolioType.SIPP.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[PortfolioType.SIPPv2.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[PlatformEntity.values().length];
                try {
                    iArr2[PlatformEntity.IT.ordinal()] = 1;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[PlatformEntity.GB.ordinal()] = 2;
                } catch (NoSuchFieldError unused9) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModalRouteMfProductAdvantagesStories(PlatformEntity platform, PortfolioType portfolioType) {
            super(false, 1, null);
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(portfolioType, "portfolioType");
            this.platform = platform;
            this.portfolioType = portfolioType;
        }

        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        public final PortfolioType getPortfolioType() {
            return this.portfolioType;
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            List<StoryCardsSlider.StoryCardItem> second;
            Intrinsics.checkNotNullParameter(context, "context");
            Pair<String, List<StoryCardsSlider.StoryCardItem>> productStories = ProductAdvantagesMFM.INSTANCE.getProductStories(this.portfolioType, this.platform);
            if (productStories == null || (second = productStories.getSecond()) == null) {
                return;
            }
            new StoryCarouselBottomSheet(context, null, null, second, null, 0, new Function1() { // from class: com.moneyfarm.router.AppRoute$ModalRouteMfProductAdvantagesStories$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onHandleRoute$lambda$1$lambda$0;
                    onHandleRoute$lambda$1$lambda$0 = AppRoute.ModalRouteMfProductAdvantagesStories.onHandleRoute$lambda$1$lambda$0(((Integer) obj).intValue());
                    return onHandleRoute$lambda$1$lambda$0;
                }
            }, 36, null).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onHandleRoute$lambda$1$lambda$0(int i) {
            return Unit.INSTANCE;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            if (!FeatureProviders.INSTANCE.isEnabled(new Feature.PortfolioPreviewStories()) || user == null) {
                return false;
            }
            int i = WhenMappings.$EnumSwitchMapping$1[user.getPlatform().ordinal()];
            if (i == 1) {
                switch (WhenMappings.$EnumSwitchMapping$0[this.portfolioType.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        return true;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return false;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            switch (WhenMappings.$EnumSwitchMapping$0[this.portfolioType.ordinal()]) {
                case 1:
                case 4:
                case 5:
                case 6:
                case 7:
                    return true;
                case 2:
                case 3:
                    return false;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0013\u0010\u0002\u001a\u00020\u00038G¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteMfAdvantagesStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteMfAdvantagesStories extends ModalRoute {
        public static final int $stable = 0;
        private final PlatformEntity platform;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModalRouteMfAdvantagesStories(PlatformEntity platform) {
            super(false, 1, null);
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.platform = platform;
        }

        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            new StoryCarouselBottomSheet(context, null, null, AdvantagesMFM.INSTANCE.getStory(this.platform), null, 0, new Function1() { // from class: com.moneyfarm.router.AppRoute$ModalRouteMfAdvantagesStories$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onHandleRoute$lambda$0;
                    onHandleRoute$lambda$0 = AppRoute.ModalRouteMfAdvantagesStories.onHandleRoute$lambda$0(((Integer) obj).intValue());
                    return onHandleRoute$lambda$0;
                }
            }, 36, null).show();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onHandleRoute$lambda$0(int i) {
            return Unit.INSTANCE;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            return FeatureProviders.INSTANCE.isEnabled(new Feature.PortfolioPreviewStories());
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteProductIntroStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "type", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "<init>", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Lcom/moneyfarm/domain/entities/PlatformEntity;)V", "getType", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "canNavigate", "", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteProductIntroStories extends ModalRoute {
        public static final int $stable = 0;
        private final PlatformEntity platform;
        private final com.moneyfarm.sections.newproductintro.ProductIntroType type;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[com.moneyfarm.sections.newproductintro.ProductIntroType.values().length];
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.GIA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.GIA_ADVICE_AND_EXECUTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.PIP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.ISA.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.ISA_CASH.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.ISA_XO.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.JISA.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.SIPPv2.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.SIPP.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.GIA_XO.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[com.moneyfarm.sections.newproductintro.ProductIntroType.LIFE_INSURANCE.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[PlatformEntity.values().length];
                try {
                    iArr2[PlatformEntity.IT.ordinal()] = 1;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr2[PlatformEntity.GB.ordinal()] = 2;
                } catch (NoSuchFieldError unused13) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModalRouteProductIntroStories(com.moneyfarm.sections.newproductintro.ProductIntroType type, PlatformEntity platform) {
            super(false, 1, null);
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(platform, "platform");
            this.type = type;
            this.platform = platform;
        }

        public final PlatformEntity getPlatform() {
            return this.platform;
        }

        public final com.moneyfarm.sections.newproductintro.ProductIntroType getType() {
            return this.type;
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            List<StoryCardsSlider.StoryCardItem> fromIntroType = ProductIntroStories.INSTANCE.fromIntroType(this.type, this.platform);
            if (fromIntroType != null) {
                new StoryCarouselBottomSheet(context, null, null, fromIntroType, null, 0, new Function1() { // from class: com.moneyfarm.router.AppRoute$ModalRouteProductIntroStories$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onHandleRoute$lambda$1$lambda$0;
                        onHandleRoute$lambda$1$lambda$0 = AppRoute.ModalRouteProductIntroStories.onHandleRoute$lambda$1$lambda$0(((Integer) obj).intValue());
                        return onHandleRoute$lambda$1$lambda$0;
                    }
                }, 36, null).show();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onHandleRoute$lambda$1$lambda$0(int i) {
            return Unit.INSTANCE;
        }

        @Override // com.moneyfarm.router.AppRoute.RouteTo
        public boolean canNavigate(UserEntity user) {
            PlatformEntity platform = user != null ? user.getPlatform() : null;
            int i = platform == null ? -1 : WhenMappings.$EnumSwitchMapping$1[platform.ordinal()];
            if (i == -1) {
                return false;
            }
            if (i == 1) {
                switch (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        return true;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        return false;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            switch (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()]) {
                case 1:
                case 4:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    return true;
                case 2:
                case 3:
                case 5:
                case 11:
                    return false;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteShareInvestingStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "navigateForced", "", UrlHandler.ACTION, "Lcom/moneyfarm/router/AppRoute$ModalRouteShareInvestingStories$Action;", "<init>", "(ZLcom/moneyfarm/router/AppRoute$ModalRouteShareInvestingStories$Action;)V", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "Action", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteShareInvestingStories extends ModalRoute {
        public static final int $stable = 0;
        private final Action action;

        /* compiled from: AppRoute.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Action.values().length];
                try {
                    iArr[Action.GiaIntro.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Action.IsaIntro.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Action.ShareInvestingIntroUk.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Action.ShareInvestingIntroIt.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModalRouteShareInvestingStories(boolean z, Action action) {
            super(z);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public /* synthetic */ ModalRouteShareInvestingStories(boolean z, Action action, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, action);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteShareInvestingStories$Action;", "", "<init>", "(Ljava/lang/String;I)V", "GiaIntro", "IsaIntro", "ShareInvestingIntroIt", "ShareInvestingIntroUk", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Action {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Action[] $VALUES;
            public static final Action GiaIntro = new Action("GiaIntro", 0);
            public static final Action IsaIntro = new Action("IsaIntro", 1);
            public static final Action ShareInvestingIntroIt = new Action("ShareInvestingIntroIt", 2);
            public static final Action ShareInvestingIntroUk = new Action("ShareInvestingIntroUk", 3);

            private static final /* synthetic */ Action[] $values() {
                return new Action[]{GiaIntro, IsaIntro, ShareInvestingIntroIt, ShareInvestingIntroUk};
            }

            public static EnumEntries<Action> getEntries() {
                return $ENTRIES;
            }

            public static Action valueOf(String str) {
                return (Action) Enum.valueOf(Action.class, str);
            }

            public static Action[] values() {
                return (Action[]) $VALUES.clone();
            }

            private Action(String str, int i) {
            }

            static {
                Action[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            StoriesContentType.ShareInvesting.Target target;
            Intrinsics.checkNotNullParameter(context, "context");
            StoriesBottomSheetFragment storiesBottomSheetFragment = new StoriesBottomSheetFragment();
            FragmentManager supportFragmentManager = context.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            int i = WhenMappings.$EnumSwitchMapping$0[this.action.ordinal()];
            if (i == 1) {
                target = StoriesContentType.ShareInvesting.Target.GiaIntro;
            } else if (i == 2) {
                target = StoriesContentType.ShareInvesting.Target.IsaIntro;
            } else if (i == 3) {
                target = StoriesContentType.ShareInvesting.Target.ShareInvestingIntroUk;
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                target = StoriesContentType.ShareInvesting.Target.ShareInvestingIntroIt;
            }
            storiesBottomSheetFragment.show(supportFragmentManager, new StoriesContentType.ShareInvesting(target));
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalRouteNewStories;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "navigateForced", "", "type", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "<init>", "(ZLcom/moneyfarm/sections/stories/StoriesContentType;)V", "getType", "()Lcom/moneyfarm/sections/stories/StoriesContentType;", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalRouteNewStories extends ModalRoute {
        public static final int $stable = 8;
        private final StoriesContentType type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModalRouteNewStories(boolean z, StoriesContentType type) {
            super(z);
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        public /* synthetic */ ModalRouteNewStories(boolean z, StoriesContentType storiesContentType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, storiesContentType);
        }

        public final StoriesContentType getType() {
            return this.type;
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StoriesBottomSheetFragment storiesBottomSheetFragment = new StoriesBottomSheetFragment();
            FragmentManager supportFragmentManager = context.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            storiesBottomSheetFragment.show(supportFragmentManager, this.type);
        }
    }

    /* compiled from: AppRoute.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalCashBreakdown;", "Lcom/moneyfarm/router/AppRoute$ModalRoute;", "navigateForced", "", "uiModel", "Lcom/moneyfarm/sections/cashbreakdown/CashBreakdownUIModel;", "<init>", "(ZLcom/moneyfarm/sections/cashbreakdown/CashBreakdownUIModel;)V", "getUiModel", "()Lcom/moneyfarm/sections/cashbreakdown/CashBreakdownUIModel;", "onHandleRoute", "", "context", "Landroidx/fragment/app/FragmentActivity;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class ModalCashBreakdown extends ModalRoute {

        @Deprecated
        public static final String TAG = "cash_breakdown";
        private final CashBreakdownUIModel uiModel;
        private static final Companion Companion = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ModalCashBreakdown(boolean z, CashBreakdownUIModel uiModel) {
            super(z);
            Intrinsics.checkNotNullParameter(uiModel, "uiModel");
            this.uiModel = uiModel;
        }

        public /* synthetic */ ModalCashBreakdown(boolean z, CashBreakdownUIModel cashBreakdownUIModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, cashBreakdownUIModel);
        }

        public final CashBreakdownUIModel getUiModel() {
            return this.uiModel;
        }

        @Override // com.moneyfarm.router.AppRoute.ModalRoute
        public void onHandleRoute(FragmentActivity context) {
            Intrinsics.checkNotNullParameter(context, "context");
            CashBreakdownFragment.Companion.newInstance(this.uiModel).show(context.getSupportFragmentManager(), TAG);
        }

        /* compiled from: AppRoute.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/router/AppRoute$ModalCashBreakdown$Companion;", "", "<init>", "()V", "TAG", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }
}
