package com.moneyfarm.router;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.activity.result.ActivityResultLauncher;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.MfAbsUnsignedActivity;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.pension.GetOrCreateSippResult;
import com.moneyfarm.core.interactors.pension.PensionsUseCase;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.core.scopes.MainCoroutineScope;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.delegators.Route;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.advicecentre.AdviceCentreActivity;
import com.moneyfarm.sections.account.documents.DocumentsActivity;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsActivity;
import com.moneyfarm.sections.account.invite.InviteActivity;
import com.moneyfarm.sections.account.pension.PensionInboxActivity;
import com.moneyfarm.sections.account.security.SecurityActivity;
import com.moneyfarm.sections.activities.ActivitiesActivity;
import com.moneyfarm.sections.addfunds.SetupRecurringPaymentActivity;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderActivity;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanActivity;
import com.moneyfarm.sections.applypromo.ApplyPromoActivity;
import com.moneyfarm.sections.certificates.GsProductActivity;
import com.moneyfarm.sections.contacts.ContactUsUtilsKt;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.sections.discoverisa.DiscoverIsaActivity;
import com.moneyfarm.sections.disinvestment.DisinvestmentActivity;
import com.moneyfarm.sections.funding.FundingActivity;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyActivity;
import com.moneyfarm.sections.html.HtmlActivity;
import com.moneyfarm.sections.inbox.InboxActivity;
import com.moneyfarm.sections.instrument.InstrumentDetailActivity;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsActivity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryParentActivity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.instrument.order.InstrumentOrderActivity;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import com.moneyfarm.sections.intro.IntroActivity;
import com.moneyfarm.sections.investiblecash.InvestibleCashActivity;
import com.moneyfarm.sections.jisaThirdPartyContributions.JisaThirdPartyContributionsActivity;
import com.moneyfarm.sections.newproductintro.ProductIntroActivity;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.packages.PackagesActivity;
import com.moneyfarm.sections.paymentorder.PaymentOrderDetailActivity;
import com.moneyfarm.sections.pension.PensionActivity;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.moneyfarm.sections.pension.landing.CreatePensionLandingActivity;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyActivity;
import com.moneyfarm.sections.portfolio.LifeInsuranceInsurancePortfolioTopUpActivity;
import com.moneyfarm.sections.portfolio.PortfolioApplicationDetailActivity;
import com.moneyfarm.sections.portfolio.PortfolioDetailActivity;
import com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivity;
import com.moneyfarm.sections.portfolioUnlock.PortfolioUnlockActivity;
import com.moneyfarm.sections.portfolioactions.RenamePortfolioActivity;
import com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsActivity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationActivity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.recommendationReview.RecommendationReviewActivity;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsActivity;
import com.moneyfarm.sections.requiredactions.RequiredActionsActivity;
import com.moneyfarm.sections.signup.SignupActivity;
import com.moneyfarm.sections.suitability.SuitabilityActivity;
import com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentActivity;
import com.moneyfarm.sections.thematics.ThematicsFlowActivity;
import com.moneyfarm.sections.transferin.TransferPortfolioActivity;
import com.moneyfarm.sections.transferin.sipp.SippTransferStepsActivity;
import com.moneyfarm.sections.transferisa.TransferIsaActivity;
import com.moneyfarm.sections.transferout.TranferOutMoneyActivity;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import defpackage.isNotAttached;
import defpackage.read;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppRouterImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.router.AppRouterImpl$navigateTo$1", f = "AppRouterImpl.kt", i = {1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12, 12, 13, 13, 13, 14, 14, 14, 14, 14, 15, 15, 16, 16, 17, 17}, l = {197, 204, 239, 255, 268, 268, 296, 391, TypedValues.CycleType.TYPE_EASING, 429, 459, 467, 470, 471, TypedValues.PositionType.TYPE_PERCENT_HEIGHT, 519, 520, ProgressIndicatorKt.SecondLineHeadDelay}, m = "invokeSuspend", n = {"isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u249", "isLogged", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-AppRouterImpl$navigateTo$1$11", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", "userHasFCTPending", SentryBaseEvent.JsonKeys.USER, "isLogged", "userHasFCTPending", SentryBaseEvent.JsonKeys.USER, "paramContext", OnfidoLauncher.KEY_RESULT, "category", "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged", SentryBaseEvent.JsonKeys.USER, "isLogged"}, s = {"Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "L$3", "L$4", "Z$0", "I$0", "I$1", "I$2", "I$3", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "Z$1", "L$0", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0"})
/* loaded from: classes9.dex */
public final class AppRouterImpl$navigateTo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $fromExternalIntent;
    final /* synthetic */ Route $routeTo;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ AppRouterImpl this$0;

    /* compiled from: AppRouterImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.IsaCash.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductEntity.IsaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductEntity.IsaExecutionOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductEntity.JisaDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductEntity.GiaAdviceAndExecution.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Feature.DisinvestmentFlow.Value.values().length];
            try {
                iArr2[Feature.DisinvestmentFlow.Value.Client.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[Feature.DisinvestmentFlow.Value.Wizard.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppRouterImpl$navigateTo$1(AppRouterImpl appRouterImpl, Route route, Context context, boolean z, Continuation<? super AppRouterImpl$navigateTo$1> continuation) {
        super(2, continuation);
        this.this$0 = appRouterImpl;
        this.$routeTo = route;
        this.$context = context;
        this.$fromExternalIntent = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppRouterImpl$navigateTo$1(this.this$0, this.$routeTo, this.$context, this.$fromExternalIntent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppRouterImpl$navigateTo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:192:0x0345, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x031f, code lost:
    
        if (r3 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x03ac, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0424, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x050f, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0ded, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0975, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x09fd, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0b2e, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x0dbe, code lost:
    
        if (r3 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x1324, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:644:0x0159, code lost:
    
        if (r11 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x0124, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0c15, code lost:
    
        if (r2 == r0) goto L642;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:274:0x02f9. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0013. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0a61  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0a7b  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0d75  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0bb6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0beb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0bbb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        Object isUserLoggedIn;
        boolean booleanValue;
        UserEntity userEntity;
        UserDataSource userDataSource2;
        Object user;
        UserDataSource userDataSource3;
        Object activePortfolioApplications;
        UserDataSource userDataSource4;
        Object hasPortfolio;
        Feature.BookACall.Context.Generic generic;
        String bookAppointmentCategory;
        UserDataSource userDataSource5;
        Object userConsultant;
        String str;
        PensionRepository pensionRepository;
        Object findCheckAndTransferRequests;
        UserEntity userEntity2;
        UserDataSource userDataSource6;
        Object hasNoPortfolio;
        UserDataSource userDataSource7;
        Object availableProducts;
        UserDataSource userDataSource8;
        Object availableProducts2;
        AppRouterImpl appRouterImpl;
        Context context;
        DefaultRaise defaultRaise;
        UserDataSource userDataSource9;
        Object portfolioDetail;
        Raise raise;
        ProductEntity productEntity;
        XOProductEntity fromProductEntity;
        UserDataSource userDataSource10;
        Object availableProducts3;
        MainCoroutineScope mainCoroutineScope;
        UserDataSource userDataSource11;
        Object hasNoPortfolio2;
        UserDataSource userDataSource12;
        Object hasNoPortfolio3;
        UserDataSource userDataSource13;
        Object hasPortfolio2;
        String frequency;
        UserDataSource userDataSource14;
        Object hasPortfolio3;
        List<ProductsEntity.Product> products;
        DefaultRaise defaultRaise2;
        Throwable th;
        RaiseCancellationException e;
        List<ProductsEntity.Product> products2;
        Set<PortfolioTypeEntity> emptySet;
        ProductIntroType productIntroType;
        List<ProductsEntity.Product> products3;
        Set<PortfolioTypeEntity> emptySet2;
        UserDataSource userDataSource15;
        Object hasNoPortfolio4;
        boolean z;
        boolean z2;
        PensionsUseCase pensionsUseCase;
        Object orCreateSippApplicationId;
        ConsultantEntity consultantEntity;
        String bookingUrl;
        Uri parse;
        UserDataSource userDataSource16;
        Object hasNoPortfolio5;
        PortfolioApplicationEntity portfolioApplicationEntity;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r8 = null;
        r8 = null;
        r8 = null;
        Uri uri = null;
        ProductIntroType productIntroType2 = null;
        boolean z3 = true;
        int i = 0;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                userDataSource = this.this$0.userDataSource;
                this.label = 1;
                isUserLoggedIn = userDataSource.isUserLoggedIn(this);
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                isUserLoggedIn = obj;
                booleanValue = ((Boolean) isUserLoggedIn).booleanValue();
                if (((AppRoute.RouteTo) this.$routeTo).waitLogin(booleanValue)) {
                    AppRouterImpl.INSTANCE.handlePendingRoute(this.$context, (AppRoute.RouteTo) this.$routeTo);
                    return Unit.INSTANCE;
                }
                if (booleanValue) {
                    userDataSource2 = this.this$0.userDataSource;
                    this.Z$0 = booleanValue;
                    this.label = 2;
                    user = userDataSource2.getUser(this);
                    break;
                } else {
                    userEntity = null;
                    if (((AppRoute.RouteTo) this.$routeTo).canNavigate(userEntity)) {
                        return Unit.INSTANCE;
                    }
                    if (this.$fromExternalIntent) {
                        AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                        return Unit.INSTANCE;
                    }
                    if (!((AppRoute.RouteTo) this.$routeTo).getNavigateForced() && (this.$context instanceof MfAbsUnsignedActivity)) {
                        AppRouterImpl.INSTANCE.handlePendingRoute(this.$context, (AppRoute.RouteTo) this.$routeTo);
                        return Unit.INSTANCE;
                    }
                    Route route = this.$routeTo;
                    AppRoute.RouteTo routeTo = (AppRoute.RouteTo) route;
                    if (routeTo instanceof AppRoute.RouteToActivities) {
                        ActivitiesActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToActivities) this.$routeTo).getPortfolioId());
                    } else if (routeTo instanceof AppRoute.RouteToAddBankAccount) {
                        WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.AddBankAccount, new Pair[0]);
                    } else if (routeTo instanceof AppRoute.RouteToAddBankAccountCallback) {
                        WizardFlowActivity.Companion companion = WizardFlowActivity.INSTANCE;
                        Context context2 = this.$context;
                        Wizard.Type type = Wizard.Type.AddBankAccount;
                        Pair<String, String>[] params = ((AppRoute.RouteToAddBankAccountCallback) this.$routeTo).getParams();
                        companion.launch(context2, type, (Pair[]) Arrays.copyOf(params, params.length));
                    } else if (routeTo instanceof AppRoute.RouteToAddMoney) {
                        FundingActivity.INSTANCE.launch(this.$context);
                    } else if (routeTo instanceof AppRoute.RouteToAddMoneyTopUp) {
                        ArrayList arrayList = new ArrayList();
                        String destinationId = ((AppRoute.RouteToAddMoneyTopUp) this.$routeTo).getDestinationId();
                        if (destinationId != null) {
                            Boxing.boxBoolean(arrayList.add(TuplesKt.to(FirebaseAnalytics.Param.DESTINATION, destinationId)));
                        }
                        AppRoute.RouteToAddMoneyTopUp.FundingFrequency fundingFrequency = ((AppRoute.RouteToAddMoneyTopUp) this.$routeTo).getFundingFrequency();
                        if (fundingFrequency != null && (frequency = fundingFrequency.getFrequency()) != null) {
                            Boxing.boxBoolean(arrayList.add(TuplesKt.to("frequency", frequency)));
                        }
                        Number amount = ((AppRoute.RouteToAddMoneyTopUp) this.$routeTo).getAmount();
                        if (amount != null) {
                            Boxing.boxBoolean(arrayList.add(TuplesKt.to(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, amount.toString())));
                        }
                        Integer day = ((AppRoute.RouteToAddMoneyTopUp) this.$routeTo).getDay();
                        if (day != null) {
                            Boxing.boxBoolean(arrayList.add(TuplesKt.to("day", String.valueOf(day.intValue()))));
                        }
                        AppRoute.RouteToAddMoneyTopUp.Method method = ((AppRoute.RouteToAddMoneyTopUp) this.$routeTo).getMethod();
                        if (method != null) {
                            Boxing.boxBoolean(arrayList.add(TuplesKt.to("method", method.getKey())));
                        }
                        String source = ((AppRoute.RouteToAddMoneyTopUp) this.$routeTo).getSource();
                        if (source != null) {
                            Boxing.boxBoolean(arrayList.add(TuplesKt.to("source", source)));
                        }
                        WizardFlowActivity.Companion companion2 = WizardFlowActivity.INSTANCE;
                        Context context3 = this.$context;
                        Wizard.Type type2 = Wizard.Type.AddFunds;
                        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                        companion2.launch(context3, type2, (Pair[]) Arrays.copyOf(pairArr, pairArr.length));
                    } else if (routeTo instanceof AppRoute.RouteToAddMoneyCallback) {
                        WizardFlowActivity.Companion companion3 = WizardFlowActivity.INSTANCE;
                        Context context4 = this.$context;
                        Wizard.Type type3 = Wizard.Type.AddFunds;
                        Pair<String, String>[] params2 = ((AppRoute.RouteToAddMoneyCallback) this.$routeTo).getParams();
                        companion3.launch(context4, type3, (Pair[]) Arrays.copyOf(params2, params2.length));
                    } else if (routeTo instanceof AppRoute.RouteToAddMoneyTransfer) {
                        ProductEntity product = ((AppRoute.RouteToAddMoneyTransfer) route).getProduct();
                        switch (product == null ? -1 : WhenMappings.$EnumSwitchMapping$0[product.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                                userDataSource11 = this.this$0.userDataSource;
                                ProductEntity[] productEntityArr = {((AppRoute.RouteToAddMoneyTransfer) this.$routeTo).getProduct()};
                                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                this.Z$0 = booleanValue;
                                this.label = 3;
                                hasNoPortfolio2 = DomainmodelExtensionsKt.hasNoPortfolio(userDataSource11, productEntityArr, this);
                                break;
                            case 4:
                                userDataSource12 = this.this$0.userDataSource;
                                ProductEntity[] productEntityArr2 = {((AppRoute.RouteToAddMoneyTransfer) this.$routeTo).getProduct()};
                                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                this.Z$0 = booleanValue;
                                this.label = 4;
                                hasNoPortfolio3 = DomainmodelExtensionsKt.hasNoPortfolio(userDataSource12, productEntityArr2, this);
                                break;
                            case 5:
                            case 6:
                                userDataSource13 = this.this$0.userDataSource;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                this.Z$0 = booleanValue;
                                this.label = 5;
                                hasPortfolio2 = DomainmodelExtensionsKt.hasPortfolio(userDataSource13, ProductEntity.SIPPDiscretionary, this);
                                break;
                            default:
                                TransferPortfolioActivity.INSTANCE.launch(this.$context);
                                break;
                        }
                    } else if (routeTo instanceof AppRoute.RouteToAdvisoryCart) {
                        AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                    } else if (routeTo instanceof AppRoute.RouteToApplyPromo) {
                        ApplyPromoActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToApplyPromo) this.$routeTo).getPromoCode());
                    } else if ((routeTo instanceof AppRoute.RouteToBlog) || (routeTo instanceof AppRoute.RouteToAccount)) {
                        AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                    } else if (routeTo instanceof AppRoute.RouteToChat) {
                        mainCoroutineScope = this.this$0.mainCoroutineScope;
                        BuildersKt__Builders_commonKt.launch$default(mainCoroutineScope.scope(), null, null, new AnonymousClass8(this.this$0, this.$context, null), 3, null);
                    } else if (routeTo instanceof AppRoute.RouteToConsultant) {
                        AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                    } else if (routeTo instanceof AppRoute.RouteToCreatePipSkipIntro) {
                        if (((AppRoute.RouteToCreatePipSkipIntro) route).getForced()) {
                            if (userEntity != null) {
                                userDataSource10 = this.this$0.userDataSource;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                this.Z$0 = booleanValue;
                                this.label = 7;
                                availableProducts3 = userDataSource10.getAvailableProducts(DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts(), this);
                                break;
                            }
                        } else {
                            AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                        }
                    } else if (routeTo instanceof AppRoute.RouteToPortfolioDetail) {
                        PortfolioDetailActivity.INSTANCE.launch(this.$context, (AppRoute.RouteToPortfolioDetail) this.$routeTo);
                    } else if (routeTo instanceof AppRoute.RouteToPortfolioDetailAsync) {
                        AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                    } else if (routeTo instanceof AppRoute.RouteToRenamePortfolio) {
                        RenamePortfolioActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToRenamePortfolio) this.$routeTo).getPortfolioId(), ((AppRoute.RouteToRenamePortfolio) this.$routeTo).getPortfolioName());
                    } else if (routeTo instanceof AppRoute.RouteToDisinvestment) {
                        Feature.DisinvestmentFlow.Value value = (Feature.DisinvestmentFlow.Value) FeatureProviders.INSTANCE.getBehaviourValueOrNull(new Feature.DisinvestmentFlow(), Reflection.getOrCreateKotlinClass(Feature.DisinvestmentFlow.Value.class));
                        int i2 = value == null ? -1 : WhenMappings.$EnumSwitchMapping$1[value.ordinal()];
                        if (i2 != -1) {
                            if (i2 == 1) {
                                DisinvestmentActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToDisinvestment) this.$routeTo).getPortfolioId(), ((AppRoute.RouteToDisinvestment) this.$routeTo).getInvestmentStyle());
                            } else if (i2 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.Disinvestment, TuplesKt.to("portfolioId", ((AppRoute.RouteToDisinvestment) this.$routeTo).getPortfolioId()));
                    } else if (routeTo instanceof AppRoute.RouteToDisinvestmentPartial) {
                        WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.Disinvestment, TuplesKt.to("portfolioId", ((AppRoute.RouteToDisinvestmentPartial) this.$routeTo).getPortfolioId()), TuplesKt.to("reason", ((AppRoute.RouteToDisinvestmentPartial) this.$routeTo).getReason().getKey()), TuplesKt.to(WizardFlowActivity.PARAM_START_FROM_STEP, ((AppRoute.RouteToDisinvestmentPartial) this.$routeTo).getStartFromStep()));
                    } else if (routeTo instanceof AppRoute.RouteToTransferPortfolio) {
                        TransferPortfolioActivity.INSTANCE.launch(this.$context);
                    } else if (routeTo instanceof AppRoute.RouteToDashboard) {
                        AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                    } else if (routeTo instanceof AppRoute.RouteToDocuments) {
                        DocumentsActivity.INSTANCE.launch(this.$context);
                    } else if (routeTo instanceof AppRoute.RouteToExplore) {
                        AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                    } else if (routeTo instanceof AppRoute.RouteToExploreCustomHeader) {
                        AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                    } else if (routeTo instanceof AppRoute.RouteToFundingDetails) {
                        FundingDetailsActivity.Companion.launch$default(FundingDetailsActivity.INSTANCE, this.$context, null, 2, null);
                    } else if (routeTo instanceof AppRoute.RouteToFundingDetailsSection) {
                        FundingDetailsActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToFundingDetailsSection) this.$routeTo).getSection());
                    } else if (routeTo instanceof AppRoute.RouteToInstrumentDetails) {
                        InstrumentDetailActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToInstrumentDetails) this.$routeTo).getArgs());
                    } else if (routeTo instanceof AppRoute.RouteToDiscoverISA) {
                        DiscoverIsaActivity.INSTANCE.launch(this.$context);
                    } else if (routeTo instanceof AppRoute.RouteToDiscoverXOProduct) {
                        XODiscoveryParentActivity.INSTANCE.launch(this.$context, null, ((AppRoute.RouteToDiscoverXOProduct) this.$routeTo).getProduct(), ((AppRoute.RouteToDiscoverXOProduct) this.$routeTo).getAssetType(), ((AppRoute.RouteToDiscoverXOProduct) this.$routeTo).getLaunchMode());
                    } else if (routeTo instanceof AppRoute.RouteToDiscoverGSProduct) {
                        GsProductActivity.INSTANCE.launchNewFlow(this.$context, null, ((AppRoute.RouteToDiscoverGSProduct) this.$routeTo).getSelectedTab());
                    } else if (routeTo instanceof AppRoute.RouteToShareInvestingSearch) {
                        XODiscoveryParentActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToShareInvestingSearch) this.$routeTo).getPortfolioId(), ((AppRoute.RouteToShareInvestingSearch) this.$routeTo).getProduct(), null, XODiscoveryRootArgs.LaunchMode.OpenSearch.INSTANCE);
                    } else if (routeTo instanceof AppRoute.RouteToShareInvestingCollection) {
                        XODiscoveryParentActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToShareInvestingCollection) this.$routeTo).getPortfolioId(), ((AppRoute.RouteToShareInvestingCollection) this.$routeTo).getProduct(), null, new XODiscoveryRootArgs.LaunchMode.OpenCollection(((AppRoute.RouteToShareInvestingCollection) this.$routeTo).getCollectionId(), ((AppRoute.RouteToShareInvestingCollection) this.$routeTo).getCollectionTitle()));
                    } else {
                        if (!(routeTo instanceof AppRoute.RouteToDiscoverXOPortfolio)) {
                            if (routeTo instanceof AppRoute.RouteToDiscoverXoPortfolioDeeplink) {
                                appRouterImpl = this.this$0;
                                context = this.$context;
                                defaultRaise = new DefaultRaise(false);
                                try {
                                    DefaultRaise defaultRaise3 = defaultRaise;
                                    userDataSource9 = appRouterImpl.userDataSource;
                                    String portfolioId = ((AppRoute.RouteToDiscoverXoPortfolioDeeplink) route).getPortfolioId();
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                    this.L$1 = appRouterImpl;
                                    this.L$2 = context;
                                    this.L$3 = defaultRaise;
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                                    this.L$5 = defaultRaise3;
                                    this.Z$0 = booleanValue;
                                    this.I$0 = 0;
                                    this.I$1 = 0;
                                    this.I$2 = 0;
                                    this.I$3 = 0;
                                    this.label = 8;
                                    portfolioDetail = userDataSource9.getPortfolioDetail(portfolioId, this);
                                    if (portfolioDetail != coroutine_suspended) {
                                        raise = defaultRaise3;
                                        Context context5 = context;
                                        PortfolioDefinition portfolioDefinition = (PortfolioDefinition) raise.bind((Either) portfolioDetail);
                                        AppRouter.navigateTo$default(appRouterImpl, context5, new AppRoute.RouteToDiscoverXOPortfolio(portfolioDefinition.getAccount().getProduct().getId(), portfolioDefinition.getId(), null, 4, null), false, 4, null);
                                        Unit unit = Unit.INSTANCE;
                                        defaultRaise.complete();
                                        new Either.Right(unit);
                                    }
                                } catch (RaiseCancellationException e2) {
                                    e = e2;
                                    defaultRaise2 = defaultRaise;
                                    defaultRaise2.complete();
                                    new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                                    return Unit.INSTANCE;
                                } catch (Throwable th2) {
                                    th = th2;
                                    defaultRaise2 = defaultRaise;
                                    defaultRaise2.complete();
                                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                }
                            } else if (routeTo instanceof AppRoute.RouteToPortfolioInsight) {
                                PortfolioAnalyticsActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToPortfolioInsight) this.$routeTo).getPortfolioIds());
                            } else if (routeTo instanceof AppRoute.RouteToInitialFunding) {
                                WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.InitialFunding, TuplesKt.to("portfolioId", ((AppRoute.RouteToInitialFunding) this.$routeTo).getPortfolioId()));
                            } else if (routeTo instanceof AppRoute.RouteToInternalUrl) {
                                HtmlActivity.Companion.launch$default(HtmlActivity.INSTANCE, this.$context, null, ((AppRoute.RouteToInternalUrl) this.$routeTo).getUrl(), null, null, false, 58, null);
                            } else if (routeTo instanceof AppRoute.RouteToInvestibleCash) {
                                InvestibleCashActivity.INSTANCE.launch(this.$context);
                            } else if (routeTo instanceof AppRoute.RouteToLifeInsurancePortfolioApplication) {
                                LifeInsurancePortfolioApplicationActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToLifeInsurancePortfolioApplication) this.$routeTo).getApplicationId());
                            } else if (routeTo instanceof AppRoute.RouteToPackages) {
                                PackagesActivity.INSTANCE.launch(this.$context);
                            } else if (routeTo instanceof AppRoute.RouteToPerformanceBottomSheet) {
                                ProductUtils.INSTANCE.showPerformanceCardDiscretionaryBottomSheet(this.$context, ProductUtils.INSTANCE.getPerformanceDiscretionaryBottomSheetContent(((AppRoute.RouteToPerformanceBottomSheet) this.$routeTo).getPlatform()));
                            } else if (routeTo instanceof AppRoute.RouteToAssetTransfer) {
                                AssetTransferActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToAssetTransfer) this.$routeTo).getUserId(), ((AppRoute.RouteToAssetTransfer) this.$routeTo).getUserSign());
                            } else if (routeTo instanceof AppRoute.RouteToProductIntroPage) {
                                if (userEntity != null) {
                                    userDataSource8 = this.this$0.userDataSource;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                    this.Z$0 = booleanValue;
                                    this.label = 9;
                                    availableProducts2 = userDataSource8.getAvailableProducts(DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts(), this);
                                    break;
                                }
                            } else if (routeTo instanceof AppRoute.RouteToNewProductIntroPage) {
                                if (userEntity != null) {
                                    userDataSource7 = this.this$0.userDataSource;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                    this.Z$0 = booleanValue;
                                    this.label = 10;
                                    availableProducts = userDataSource7.getAvailableProducts(DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts(), this);
                                    break;
                                }
                                z3 = false;
                                if (!FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2()) && ((AppRoute.RouteToNewProductIntroPage) this.$routeTo).getProductIntroType() == ProductIntroType.SIPP) {
                                    productIntroType = ProductIntroType.SIPPv2;
                                } else {
                                    productIntroType = ((AppRoute.RouteToNewProductIntroPage) this.$routeTo).getProductIntroType();
                                }
                                ProductIntroType productIntroType3 = productIntroType;
                                if (z3) {
                                    if (productIntroType3 != ProductIntroType.SIPPv2 || ((AppRoute.RouteToNewProductIntroPage) this.$routeTo).getLaunchMode() == AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation) {
                                        ProductIntroActivity.INSTANCE.launch(this.$context, productIntroType3, ((AppRoute.RouteToNewProductIntroPage) this.$routeTo).getLaunchMode(), ((AppRoute.RouteToNewProductIntroPage) this.$routeTo).getInstrumentId(), ((AppRoute.RouteToNewProductIntroPage) this.$routeTo).isRecurring());
                                    } else {
                                        com.moneyfarm.sections.productintrov3.ProductIntroActivity.INSTANCE.launch(this.$context, productIntroType3);
                                    }
                                }
                            } else if (routeTo instanceof AppRoute.RouteToProductList) {
                                AppRouterImpl.INSTANCE.handleDashboardRoutes(this.$context, (AppRoute.RouteTo) this.$routeTo);
                            } else if (routeTo instanceof AppRoute.RouteToPension) {
                                PensionActivity.INSTANCE.launch(this.$context, (AppRoute.RouteToPension) this.$routeTo);
                            } else if (routeTo instanceof AppRoute.RouteToPensionInbox) {
                                PensionInboxActivity.INSTANCE.launch(this.$context);
                            } else if (routeTo instanceof AppRoute.RouteToCreateSipp) {
                                WizardFlowActivity.Companion companion4 = WizardFlowActivity.INSTANCE;
                                Context context6 = this.$context;
                                Wizard.Type type4 = Wizard.Type.CreateSipp;
                                Pair<String, String>[] params3 = ((AppRoute.RouteToCreateSipp) this.$routeTo).getParams();
                                companion4.launch(context6, type4, (Pair[]) Arrays.copyOf(params3, params3.length));
                            } else if (routeTo instanceof AppRoute.RouteToTransferOnlyCart) {
                                userDataSource6 = this.this$0.userDataSource;
                                ProductEntity[] productEntityArr3 = {ProductEntity.SIPPDiscretionary, ProductEntity.SIPPDiscretionaryV2, ProductEntity.SIPPDiscretionaryV2FAD};
                                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                this.Z$0 = booleanValue;
                                this.label = 11;
                                hasNoPortfolio = DomainmodelExtensionsKt.hasNoPortfolio(userDataSource6, productEntityArr3, this);
                                break;
                            } else if (routeTo instanceof AppRoute.RouteToMiniOnboarding) {
                                pensionRepository = this.this$0.pensionRepository;
                                String key = FindCheckTransferEntity.Status.CONFIRMED.getKey();
                                String key2 = FindCheckTransferEntity.Status.PROCESSING.getKey();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                this.Z$0 = booleanValue;
                                this.label = 12;
                                findCheckAndTransferRequests = pensionRepository.getFindCheckAndTransferRequests(key + "," + key2, this);
                                if (findCheckAndTransferRequests != coroutine_suspended) {
                                    userEntity2 = userEntity;
                                    PaginateEntity paginateEntity = (PaginateEntity) ((Either) findCheckAndTransferRequests).getOrNull();
                                    boolean isNotNullOrEmpty = read.isNotNullOrEmpty(paginateEntity == null ? paginateEntity.getItems() : null);
                                    userDataSource15 = this.this$0.userDataSource;
                                    ProductEntity[] productEntityArr4 = {ProductEntity.SIPPDiscretionary, ProductEntity.SIPPDiscretionaryV2};
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity2);
                                    this.Z$0 = booleanValue;
                                    this.Z$1 = isNotNullOrEmpty;
                                    this.label = 13;
                                    hasNoPortfolio4 = DomainmodelExtensionsKt.hasNoPortfolio(userDataSource15, productEntityArr4, this);
                                    if (hasNoPortfolio4 != coroutine_suspended) {
                                        z = booleanValue;
                                        z2 = isNotNullOrEmpty;
                                        if (!((Boolean) hasNoPortfolio4).booleanValue() && z2) {
                                            pensionsUseCase = this.this$0.pensionsUseCase;
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity2);
                                            this.Z$0 = z;
                                            this.Z$1 = z2;
                                            this.label = 14;
                                            orCreateSippApplicationId = pensionsUseCase.getOrCreateSippApplicationId(this);
                                            break;
                                        } else {
                                            AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
                                        }
                                    }
                                }
                            } else if (routeTo instanceof AppRoute.RouteToBookAppointment) {
                                String context7 = ((AppRoute.RouteToBookAppointment) route).getContext();
                                if (context7 != null) {
                                    generic = new Feature.BookACall.Context.Custom(context7);
                                } else {
                                    generic = Feature.BookACall.Context.Generic.INSTANCE;
                                }
                                Feature.BookACall.Result result = Feature.BookACall.INSTANCE.getResult((String) FeatureProviders.INSTANCE.getBehaviourValueOrNull(new Feature.BookACall(generic, userEntity != null ? isNotAttached.isActiveCustomer(userEntity) : false, ((AppRoute.RouteToBookAppointment) this.$routeTo).getReason()), Reflection.getOrCreateKotlinClass(String.class)));
                                Feature.BookACall.Result.On on = result instanceof Feature.BookACall.Result.On ? (Feature.BookACall.Result.On) result : null;
                                if (on == null || (bookAppointmentCategory = on.getCategory()) == null) {
                                    if (userEntity == null) {
                                        return Unit.INSTANCE;
                                    }
                                    bookAppointmentCategory = isNotAttached.getBookAppointmentCategory(userEntity);
                                }
                                userDataSource5 = this.this$0.userDataSource;
                                this.L$0 = userEntity;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(generic);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(result);
                                this.L$3 = bookAppointmentCategory;
                                this.Z$0 = booleanValue;
                                this.label = 15;
                                userConsultant = userDataSource5.getUserConsultant(this);
                                if (userConsultant != coroutine_suspended) {
                                    str = bookAppointmentCategory;
                                    consultantEntity = (ConsultantEntity) ((Either) userConsultant).getOrNull();
                                    AppRouterImpl appRouterImpl2 = this.this$0;
                                    Context context8 = this.$context;
                                    String reason = ((AppRoute.RouteToBookAppointment) this.$routeTo).getReason();
                                    if (consultantEntity != null && (bookingUrl = consultantEntity.getBookingUrl()) != null) {
                                        if (!FeatureProviders.INSTANCE.isEnabled(new Feature.DedicatedConsultantCalendar(null, 1, null))) {
                                            bookingUrl = null;
                                        }
                                        if (bookingUrl != null && (parse = Uri.parse(bookingUrl)) != null) {
                                            uri = ContactUsUtilsKt.enrichConsultantAppointmentUri(parse, userEntity, str, ((AppRoute.RouteToBookAppointment) this.$routeTo).getReason());
                                        }
                                    }
                                    AppRouter.navigateTo$default(appRouterImpl2, context8, new AppRoute.RouteToPhoneAppointment(str, reason, uri), false, 4, null);
                                }
                            } else if (routeTo instanceof AppRoute.RouteToTransferOnly) {
                                userDataSource4 = this.this$0.userDataSource;
                                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                this.Z$0 = booleanValue;
                                this.label = 16;
                                hasPortfolio = DomainmodelExtensionsKt.hasPortfolio(userDataSource4, ProductEntity.SIPPDiscretionaryV2, this);
                                break;
                            } else if (routeTo instanceof AppRoute.RouteToCreatePensionLandingPage) {
                                CreatePensionLandingActivity.INSTANCE.launch(this.$context);
                            } else if (routeTo instanceof AppRoute.RouteToFindCheckAndTransferJourney) {
                                AddPensionActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToFindCheckAndTransferJourney) this.$routeTo).getStep());
                            } else if (routeTo instanceof AppRoute.RouteToFindCheckAndTransferJourneyWithResult) {
                                ActivityResultLauncher<AppRoute.RouteToFindCheckAndTransferJourney.Step> resultLauncher = ((AppRoute.RouteToFindCheckAndTransferJourneyWithResult) route).getResultLauncher();
                                if (resultLauncher != null) {
                                    resultLauncher.launch(((AppRoute.RouteToFindCheckAndTransferJourneyWithResult) this.$routeTo).getStep());
                                    Unit unit2 = Unit.INSTANCE;
                                } else {
                                    AddPensionActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToFindCheckAndTransferJourneyWithResult) this.$routeTo).getStep());
                                }
                            } else if (routeTo instanceof AppRoute.RouteToRequiredActions) {
                                RequiredActionsActivity.INSTANCE.launch(this.$context);
                            } else if (routeTo instanceof AppRoute.RouteToGsInstrumentDetails) {
                                GsProductActivity.INSTANCE.launchNavigateToInstrumentDetails(this.$context, ((AppRoute.RouteToGsInstrumentDetails) this.$routeTo).getInstrumentId());
                            } else if (routeTo instanceof AppRoute.RouteToGsPurchase) {
                                GsProductActivity.INSTANCE.launchNavigateToPurchase(this.$context, ((AppRoute.RouteToGsPurchase) this.$routeTo).getPortfolioId(), ((AppRoute.RouteToGsPurchase) this.$routeTo).getInstrumentId());
                            } else if (routeTo instanceof AppRoute.RouteToGsSell) {
                                GsProductActivity.INSTANCE.launchNavigateToSell(this.$context, ((AppRoute.RouteToGsSell) this.$routeTo).getPortfolioId(), ((AppRoute.RouteToGsSell) this.$routeTo).getInstrumentDetail());
                            } else if (!(routeTo instanceof AppRoute.RouteToIntro)) {
                                if (routeTo instanceof AppRoute.RouteToInbox) {
                                    InboxActivity.INSTANCE.launch(this.$context);
                                } else if (routeTo instanceof AppRoute.RouteToInvite) {
                                    InviteActivity.INSTANCE.launch(this.$context);
                                } else if (routeTo instanceof AppRoute.RouteToJisaBeneficiaryUpdate) {
                                    WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.JisaBeneficiaryUpdate, TuplesKt.to("portfolioId", ((AppRoute.RouteToJisaBeneficiaryUpdate) this.$routeTo).getExternalPortfolioId()));
                                } else if (routeTo instanceof AppRoute.RouteToJisaThirdPartyContributions) {
                                    JisaThirdPartyContributionsActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToJisaThirdPartyContributions) this.$routeTo).getExternalPortfolioId(), ((AppRoute.RouteToJisaThirdPartyContributions) this.$routeTo).getPortfolioName());
                                } else if (routeTo instanceof AppRoute.RouteToOnBoarding) {
                                    WizardFlowActivity.Companion companion5 = WizardFlowActivity.INSTANCE;
                                    Context context9 = this.$context;
                                    Wizard.Type type5 = Wizard.Type.OnBoarding;
                                    Pair<String, String>[] params4 = ((AppRoute.RouteToOnBoarding) this.$routeTo).getParams();
                                    companion5.launch(context9, type5, (Pair[]) Arrays.copyOf(params4, params4.length));
                                } else if (routeTo instanceof AppRoute.RouteToOnBoardingCallback) {
                                    WizardFlowActivity.Companion companion6 = WizardFlowActivity.INSTANCE;
                                    Context context10 = this.$context;
                                    Wizard.Type type6 = Wizard.Type.OnBoarding;
                                    Pair<String, String>[] params5 = ((AppRoute.RouteToOnBoardingCallback) this.$routeTo).getParams();
                                    companion6.launch(context10, type6, (Pair[]) Arrays.copyOf(params5, params5.length));
                                } else if (routeTo instanceof AppRoute.RouteToPaymentOrder) {
                                    PaymentOrderDetailActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToPaymentOrder) this.$routeTo).getPaymentOrderId());
                                } else if (routeTo instanceof AppRoute.RouteToPhoneAppointment) {
                                    ContactUsUtilsKt.onEntryClick(this.$context, new ContactUsViewModel.Entry.BookCall(null, null, null, ((AppRoute.RouteToPhoneAppointment) this.$routeTo).getAppointmentCategory(), ((AppRoute.RouteToPhoneAppointment) this.$routeTo).getAppointmentReason(), ((AppRoute.RouteToPhoneAppointment) this.$routeTo).getConsultantUri(), new Function1() { // from class: com.moneyfarm.router.AppRouterImpl$navigateTo$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) {
                                            Unit invokeSuspend$lambda$14;
                                            invokeSuspend$lambda$14 = AppRouterImpl$navigateTo$1.invokeSuspend$lambda$14((ContactUsViewModel.Entry) obj3);
                                            return invokeSuspend$lambda$14;
                                        }
                                    }, 7, null), new Function0() { // from class: com.moneyfarm.router.AppRouterImpl$navigateTo$1$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit unit3;
                                            unit3 = Unit.INSTANCE;
                                            return unit3;
                                        }
                                    });
                                } else if (routeTo instanceof AppRoute.RouteToPersonalDetailsUpdate) {
                                    WizardFlowActivity.Companion companion7 = WizardFlowActivity.INSTANCE;
                                    Context context11 = this.$context;
                                    Wizard.Type type7 = Wizard.Type.PersonalDetailsUpdate;
                                    String onCompleteDeeplink = ((AppRoute.RouteToPersonalDetailsUpdate) this.$routeTo).getOnCompleteDeeplink();
                                    Pair[] pairArr2 = onCompleteDeeplink != null ? new Pair[]{TuplesKt.to("onCompleteRedirect", onCompleteDeeplink)} : new Pair[0];
                                    companion7.launch(context11, type7, (Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
                                } else if (routeTo instanceof AppRoute.RouteToIdentificationDocumentUpdate) {
                                    WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.IdentificationDocumentUpdate, new Pair[0]);
                                } else if (routeTo instanceof AppRoute.RouteToAdviceCentre) {
                                    AdviceCentreActivity.INSTANCE.launch(this.$context);
                                } else if (routeTo instanceof AppRoute.RouteToRecommendationReview) {
                                    RecommendationReviewActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToRecommendationReview) this.$routeTo).getPortfolioId());
                                } else if (routeTo instanceof AppRoute.RouteToSecurityPage) {
                                    SecurityActivity.INSTANCE.launch(this.$context);
                                } else if (routeTo instanceof AppRoute.RouteToSignUp) {
                                    if (((AppRoute.RouteToSignUp) route).getNewTask()) {
                                        SignupActivity.INSTANCE.launchInNewTask(this.$context, ((AppRoute.RouteToSignUp) this.$routeTo).getIntent(), ((AppRoute.RouteToSignUp) this.$routeTo).getJourney(), ((AppRoute.RouteToSignUp) this.$routeTo).getFromDeepLink());
                                    } else {
                                        SignupActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToSignUp) this.$routeTo).getIntent(), ((AppRoute.RouteToSignUp) this.$routeTo).getJourney(), ((AppRoute.RouteToSignUp) this.$routeTo).getFromDeepLink());
                                    }
                                } else if (routeTo instanceof AppRoute.RouteToSuitability) {
                                    SuitabilityActivity.INSTANCE.m20916launchxhM0F3s(this.$context, ((AppRoute.RouteToSuitability) this.$routeTo).getToolbarTitle(), ((AppRoute.RouteToSuitability) this.$routeTo).getTitle(), ((AppRoute.RouteToSuitability) this.$routeTo).getIntroduction(), ((AppRoute.RouteToSuitability) this.$routeTo).getIntroductionYears(), ((AppRoute.RouteToSuitability) this.$routeTo).getListHeader(), ((AppRoute.RouteToSuitability) this.$routeTo).getListItems(), ((AppRoute.RouteToSuitability) this.$routeTo).getListFooter(), ((AppRoute.RouteToSuitability) this.$routeTo).getFooter(), ((AppRoute.RouteToSuitability) this.$routeTo).getCtaReviewProfile());
                                } else if (routeTo instanceof AppRoute.RouteToSuitabilityAssessment) {
                                    SuitabilityAssessmentActivity.INSTANCE.launch(this.$context);
                                } else if (routeTo instanceof AppRoute.RouteToThematicFlow) {
                                    ThematicsFlowActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToThematicFlow) this.$routeTo).getResultLauncher(), ((AppRoute.RouteToThematicFlow) this.$routeTo).getPortfolioId());
                                } else if (routeTo instanceof AppRoute.RouteToTransferOutMoney) {
                                    TranferOutMoneyActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToTransferOutMoney) this.$routeTo).getPortfolioId());
                                } else if (routeTo instanceof AppRoute.RouteToTransferSipp) {
                                    WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.TransferSipp, new Pair[0]);
                                } else if (routeTo instanceof AppRoute.RouteToPensionMiniJourney) {
                                    WizardFlowActivity.Companion companion8 = WizardFlowActivity.INSTANCE;
                                    Context context12 = this.$context;
                                    Wizard.Type type8 = Wizard.Type.PensionMiniJourney;
                                    Pair<String, String>[] params6 = ((AppRoute.RouteToPensionMiniJourney) this.$routeTo).getParams();
                                    companion8.launch(context12, type8, (Pair[]) Arrays.copyOf(params6, params6.length));
                                } else if (routeTo instanceof AppRoute.RouteToUnlockPortfolio) {
                                    PortfolioUnlockActivity.Companion companion9 = PortfolioUnlockActivity.INSTANCE;
                                    Context context13 = this.$context;
                                    companion9.launch(context13 instanceof Activity ? (Activity) context13 : null, ((AppRoute.RouteToUnlockPortfolio) this.$routeTo).getPortfolioId(), ((AppRoute.RouteToUnlockPortfolio) this.$routeTo).getPortfolioMaxValue(), ((AppRoute.RouteToUnlockPortfolio) this.$routeTo).getPortfolioRiskLevel(), ((AppRoute.RouteToUnlockPortfolio) this.$routeTo).getPortfolioInvestmentAllocation(), ((AppRoute.RouteToUnlockPortfolio) this.$routeTo).getPortfolioIsSuitable(), ((AppRoute.RouteToUnlockPortfolio) this.$routeTo).getTimeHorizon(), ((AppRoute.RouteToUnlockPortfolio) this.$routeTo).getCtaAction(), ((AppRoute.RouteToUnlockPortfolio) this.$routeTo).getThreshold());
                                } else if (routeTo instanceof AppRoute.RouteToWithdrawalRequest) {
                                    WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.Withdrawal, new Pair[0]);
                                } else if (routeTo instanceof AppRoute.RouteToWizardShareInvesting) {
                                    WizardFlowActivity.Companion companion10 = WizardFlowActivity.INSTANCE;
                                    Context context14 = this.$context;
                                    Wizard.Type type9 = Wizard.Type.ShareInvesting;
                                    Pair<String, String>[] params7 = ((AppRoute.RouteToWizardShareInvesting) this.$routeTo).getParams();
                                    companion10.launch(context14, type9, (Pair[]) Arrays.copyOf(params7, params7.length));
                                } else if (routeTo instanceof AppRoute.RouteToLifeInsuranceTopUp) {
                                    LifeInsuranceInsurancePortfolioTopUpActivity.INSTANCE.launch(this.$context);
                                } else if (routeTo instanceof AppRoute.RouteToExternalUri) {
                                    CommonUtils.INSTANCE.startActivityUri(this.$context, ((AppRoute.RouteToExternalUri) this.$routeTo).getUri(), true);
                                } else if (routeTo instanceof AppRoute.RouteToExternalUrl) {
                                    CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, this.$context, ((AppRoute.RouteToExternalUrl) this.$routeTo).getUrl(), false, false, false, 0L, 60, null);
                                } else if (routeTo instanceof AppRoute.RouteToGuidedJourney) {
                                    GuidedJourneyActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToGuidedJourney) this.$routeTo).getJourneyType());
                                } else if (routeTo instanceof AppRoute.RouteToRecurringOrderDetails) {
                                    RecurringOrderDetailsActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToRecurringOrderDetails) this.$routeTo).getPortfolioId(), ((AppRoute.RouteToRecurringOrderDetails) this.$routeTo).getInstrumentId());
                                } else if (routeTo instanceof AppRoute.RouteToInstrumentCorporateActionsDetails) {
                                    CorporateActionDetailsActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToInstrumentCorporateActionsDetails) this.$routeTo).getInstrumentId(), ((AppRoute.RouteToInstrumentCorporateActionsDetails) this.$routeTo).getCorporateActionId(), ((AppRoute.RouteToInstrumentCorporateActionsDetails) this.$routeTo).getPortfolioId());
                                } else if (routeTo instanceof AppRoute.RouteToUpdateRecurringPaymentOrder) {
                                    UpdateRecurringPaymentOrderActivity.INSTANCE.launch(this.$context, (AppRoute.RouteToUpdateRecurringPaymentOrder) this.$routeTo);
                                } else if (routeTo instanceof AppRoute.RouteToSetupRecurringPayment) {
                                    SetupRecurringPaymentActivity.INSTANCE.launch(this.$context, (AppRoute.RouteToSetupRecurringPayment) this.$routeTo);
                                } else if (routeTo instanceof AppRoute.RouteToRecurringPlan) {
                                    RecurringPlanActivity.INSTANCE.launch(this.$context, (AppRoute.RouteToRecurringPlan) this.$routeTo);
                                } else if (routeTo instanceof AppRoute.ModalRoute) {
                                    AppRouterImpl.INSTANCE.handleModalRoute(isNotAttached.getParentFragmentActivity(this.$context), (AppRoute.ModalRoute) this.$routeTo);
                                } else if (routeTo instanceof AppRoute.RouteToOrderDetail) {
                                    InstrumentOrderActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToOrderDetail) this.$routeTo).getOrderId());
                                } else if (routeTo instanceof AppRoute.RouteToForeignTaxForm) {
                                    ForeignTaxFormActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToForeignTaxForm) this.$routeTo).getSource());
                                } else if (routeTo instanceof AppRoute.RouteToPortfolioApplicationDetail) {
                                    PortfolioApplicationDetailActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToPortfolioApplicationDetail) this.$routeTo).getApplicationId(), ((AppRoute.RouteToPortfolioApplicationDetail) this.$routeTo).getLifeInsuranceStatus(), ((AppRoute.RouteToPortfolioApplicationDetail) this.$routeTo).getApplicationName(), ((AppRoute.RouteToPortfolioApplicationDetail) this.$routeTo).getProduct());
                                } else if (routeTo instanceof AppRoute.RouteToContinuePortfolioApplication) {
                                    userDataSource3 = this.this$0.userDataSource;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                                    this.Z$0 = booleanValue;
                                    this.label = 18;
                                    activePortfolioApplications = userDataSource3.getActivePortfolioApplications(DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts(), this);
                                    break;
                                }
                            } else if (((AppRoute.RouteToIntro) route).getNewTask()) {
                                IntroActivity.INSTANCE.launchInNewTask(this.$context);
                            } else {
                                IntroActivity.INSTANCE.launch(this.$context);
                            }
                            return coroutine_suspended;
                        }
                        String productId = ((AppRoute.RouteToDiscoverXOPortfolio) route).getProductId();
                        ProductEntity[] values = ProductEntity.values();
                        int length = values.length;
                        while (true) {
                            if (i < length) {
                                productEntity = values[i];
                                ProductEntity productEntity2 = productEntity;
                                if (productId == null || !StringsKt.equals(productId, productEntity2.getKey(), true)) {
                                    i++;
                                }
                            } else {
                                productEntity = null;
                            }
                        }
                        ProductEntity productEntity3 = productEntity;
                        if ((productEntity3 != null ? WhenMappings.$EnumSwitchMapping$0[productEntity3.ordinal()] : -1) == 7) {
                            GsProductActivity.INSTANCE.launchNewFlow(this.$context, ((AppRoute.RouteToDiscoverXOPortfolio) this.$routeTo).getPortfolioId(), null);
                            Unit unit3 = Unit.INSTANCE;
                        } else if (productEntity3 != null && (fromProductEntity = XOProductEntity.INSTANCE.fromProductEntity(productEntity3)) != null) {
                            Context context15 = this.$context;
                            AppRoute.RouteToDiscoverXOPortfolio routeToDiscoverXOPortfolio = (AppRoute.RouteToDiscoverXOPortfolio) this.$routeTo;
                            XODiscoveryParentActivity.INSTANCE.launch(context15, routeToDiscoverXOPortfolio.getPortfolioId(), fromProductEntity, null, routeToDiscoverXOPortfolio.getLaunchMode());
                            Unit unit4 = Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                }
                break;
            case 2:
                booleanValue = this.Z$0;
                ResultKt.throwOnFailure(obj);
                user = obj;
                userEntity = (UserEntity) ((Either) user).getOrNull();
                if (((AppRoute.RouteTo) this.$routeTo).canNavigate(userEntity)) {
                }
                break;
            case 3:
                ResultKt.throwOnFailure(obj);
                hasNoPortfolio2 = obj;
                if (((Boolean) hasNoPortfolio2).booleanValue()) {
                    AppRouterImpl appRouterImpl3 = this.this$0;
                    Context context16 = this.$context;
                    ProductEntity product2 = ((AppRoute.RouteToAddMoneyTransfer) this.$routeTo).getProduct();
                    int i3 = product2 != null ? WhenMappings.$EnumSwitchMapping$0[product2.ordinal()] : -1;
                    if (i3 == 1) {
                        productIntroType2 = ProductIntroType.ISA_CASH;
                    } else if (i3 == 2) {
                        productIntroType2 = ProductIntroType.ISA;
                    } else if (i3 == 3) {
                        productIntroType2 = ProductIntroType.ISA_XO;
                    }
                    AppRouter.navigateTo$default(appRouterImpl3, context16, new AppRoute.RouteToNewProductIntroPage(productIntroType2, null, null, null, 14, null), false, 4, null);
                } else {
                    TransferIsaActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToAddMoneyTransfer) this.$routeTo).getDestinationPortfolioId());
                }
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure(obj);
                hasNoPortfolio3 = obj;
                if (((Boolean) hasNoPortfolio3).booleanValue()) {
                    AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToNewProductIntroPage(ProductIntroType.JISA, null, null, null, 14, null), false, 4, null);
                } else {
                    String destinationPortfolioId = ((AppRoute.RouteToAddMoneyTransfer) this.$routeTo).getDestinationPortfolioId();
                    if (destinationPortfolioId != null) {
                        WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.TransferJISA, TuplesKt.to("portfolioId", destinationPortfolioId));
                        Unit unit5 = Unit.INSTANCE;
                    } else {
                        WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.TransferJISA, new Pair[0]);
                    }
                }
                return Unit.INSTANCE;
            case 5:
                booleanValue = this.Z$0;
                UserEntity userEntity3 = (UserEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                userEntity = userEntity3;
                hasPortfolio2 = obj;
                if (!((Boolean) hasPortfolio2).booleanValue()) {
                    userDataSource14 = this.this$0.userDataSource;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                    this.Z$0 = booleanValue;
                    this.label = 6;
                    hasPortfolio3 = DomainmodelExtensionsKt.hasPortfolio(userDataSource14, ProductEntity.SIPPDiscretionaryV2, this);
                    break;
                }
                AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.TransferOnly), false, 4, null);
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                hasPortfolio3 = obj;
                if (!((Boolean) hasPortfolio3).booleanValue()) {
                    AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPP, null, null, null, 14, null), false, 4, null);
                    return Unit.INSTANCE;
                }
                AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.TransferOnly), false, 4, null);
                return Unit.INSTANCE;
            case 7:
                ResultKt.throwOnFailure(obj);
                availableProducts3 = obj;
                ProductsEntity productsEntity = (ProductsEntity) ((Either) availableProducts3).getOrNull();
                if (productsEntity != null && (products = productsEntity.getProducts()) != null) {
                    List<ProductsEntity.Product> list = products;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (ProductIntroType.PIP.getSetOfEnabledPortfolioType().contains(((ProductsEntity.Product) it.next()).getInvestmentType())) {
                                    WizardFlowActivity.INSTANCE.launch(this.$context, Wizard.Type.PIP, new Pair[0]);
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 8:
                raise = (Raise) this.L$5;
                defaultRaise2 = (DefaultRaise) this.L$3;
                context = (Context) this.L$2;
                appRouterImpl = (AppRouterImpl) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    defaultRaise = defaultRaise2;
                    portfolioDetail = obj;
                    Context context52 = context;
                    PortfolioDefinition portfolioDefinition2 = (PortfolioDefinition) raise.bind((Either) portfolioDetail);
                    AppRouter.navigateTo$default(appRouterImpl, context52, new AppRoute.RouteToDiscoverXOPortfolio(portfolioDefinition2.getAccount().getProduct().getId(), portfolioDefinition2.getId(), null, 4, null), false, 4, null);
                    Unit unit6 = Unit.INSTANCE;
                    defaultRaise.complete();
                    new Either.Right(unit6);
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    defaultRaise2.complete();
                    new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise2.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
                return Unit.INSTANCE;
            case 9:
                ResultKt.throwOnFailure(obj);
                availableProducts2 = obj;
                ProductsEntity productsEntity2 = (ProductsEntity) ((Either) availableProducts2).getOrNull();
                if (productsEntity2 != null && (products2 = productsEntity2.getProducts()) != null) {
                    List<ProductsEntity.Product> list2 = products2;
                    Route route2 = this.$routeTo;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                ProductsEntity.Product product3 = (ProductsEntity.Product) it2.next();
                                com.moneyfarm.sections.productintro.ProductIntroType productIntroType4 = ((AppRoute.RouteToProductIntroPage) route2).getProductIntroType();
                                if (productIntroType4 == null || (emptySet = productIntroType4.getSetOfEnabledPortfolioType()) == null) {
                                    emptySet = SetsKt.emptySet();
                                }
                                if (emptySet.contains(product3.getInvestmentType())) {
                                    com.moneyfarm.sections.productintro.ProductIntroActivity.INSTANCE.launch(this.$context, ((AppRoute.RouteToProductIntroPage) this.$routeTo).getProductIntroType());
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 10:
                ResultKt.throwOnFailure(obj);
                availableProducts = obj;
                ProductsEntity productsEntity3 = (ProductsEntity) ((Either) availableProducts).getOrNull();
                if (productsEntity3 != null && (products3 = productsEntity3.getProducts()) != null) {
                    List<ProductsEntity.Product> list3 = products3;
                    Route route3 = this.$routeTo;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        for (ProductsEntity.Product product4 : list3) {
                            ProductIntroType productIntroType5 = ((AppRoute.RouteToNewProductIntroPage) route3).getProductIntroType();
                            if (productIntroType5 == null || (emptySet2 = productIntroType5.getSetOfEnabledPortfolioType()) == null) {
                                emptySet2 = SetsKt.emptySet();
                            }
                            if (emptySet2.contains(product4.getInvestmentType())) {
                                if (!FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                                    break;
                                }
                                productIntroType = ((AppRoute.RouteToNewProductIntroPage) this.$routeTo).getProductIntroType();
                                ProductIntroType productIntroType32 = productIntroType;
                                if (z3) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                }
                z3 = false;
                if (!FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                }
                productIntroType = ((AppRoute.RouteToNewProductIntroPage) this.$routeTo).getProductIntroType();
                ProductIntroType productIntroType322 = productIntroType;
                if (z3) {
                }
                return Unit.INSTANCE;
            case 11:
                ResultKt.throwOnFailure(obj);
                hasNoPortfolio = obj;
                if (!((Boolean) hasNoPortfolio).booleanValue()) {
                    AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToTransferOnly(), false, 4, null);
                } else {
                    AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.TransferOnly), false, 4, null);
                }
                return Unit.INSTANCE;
            case 12:
                booleanValue = this.Z$0;
                UserEntity userEntity4 = (UserEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                userEntity2 = userEntity4;
                findCheckAndTransferRequests = obj;
                PaginateEntity paginateEntity2 = (PaginateEntity) ((Either) findCheckAndTransferRequests).getOrNull();
                boolean isNotNullOrEmpty2 = read.isNotNullOrEmpty(paginateEntity2 == null ? paginateEntity2.getItems() : null);
                userDataSource15 = this.this$0.userDataSource;
                ProductEntity[] productEntityArr42 = {ProductEntity.SIPPDiscretionary, ProductEntity.SIPPDiscretionaryV2};
                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity2);
                this.Z$0 = booleanValue;
                this.Z$1 = isNotNullOrEmpty2;
                this.label = 13;
                hasNoPortfolio4 = DomainmodelExtensionsKt.hasNoPortfolio(userDataSource15, productEntityArr42, this);
                if (hasNoPortfolio4 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 13:
                z2 = this.Z$1;
                z = this.Z$0;
                userEntity2 = (UserEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                hasNoPortfolio4 = obj;
                if (!((Boolean) hasNoPortfolio4).booleanValue()) {
                }
                AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
                return Unit.INSTANCE;
            case 14:
                ResultKt.throwOnFailure(obj);
                orCreateSippApplicationId = obj;
                GetOrCreateSippResult getOrCreateSippResult = (GetOrCreateSippResult) orCreateSippApplicationId;
                if (Intrinsics.areEqual(getOrCreateSippResult, GetOrCreateSippResult.CreateApplicationFailed.INSTANCE) || Intrinsics.areEqual(getOrCreateSippResult, GetOrCreateSippResult.GetOrUpdateApplicationFailed.INSTANCE)) {
                    AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
                } else {
                    if (!(getOrCreateSippResult instanceof GetOrCreateSippResult.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                        AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToCreateSipp("?applicationId=" + ((GetOrCreateSippResult.Success) getOrCreateSippResult).getApplicationId()), false, 4, null);
                    } else {
                        AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToPensionMiniJourney("?applicationId=" + ((GetOrCreateSippResult.Success) getOrCreateSippResult).getApplicationId()), false, 4, null);
                    }
                }
                return Unit.INSTANCE;
            case 15:
                str = (String) this.L$3;
                UserEntity userEntity5 = (UserEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                userEntity = userEntity5;
                userConsultant = obj;
                consultantEntity = (ConsultantEntity) ((Either) userConsultant).getOrNull();
                AppRouterImpl appRouterImpl22 = this.this$0;
                Context context82 = this.$context;
                String reason2 = ((AppRoute.RouteToBookAppointment) this.$routeTo).getReason();
                if (consultantEntity != null) {
                    if (!FeatureProviders.INSTANCE.isEnabled(new Feature.DedicatedConsultantCalendar(null, 1, null))) {
                    }
                    if (bookingUrl != null) {
                        uri = ContactUsUtilsKt.enrichConsultantAppointmentUri(parse, userEntity, str, ((AppRoute.RouteToBookAppointment) this.$routeTo).getReason());
                        break;
                    }
                    break;
                }
                AppRouter.navigateTo$default(appRouterImpl22, context82, new AppRoute.RouteToPhoneAppointment(str, reason2, uri), false, 4, null);
                return Unit.INSTANCE;
            case 16:
                booleanValue = this.Z$0;
                UserEntity userEntity6 = (UserEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                userEntity = userEntity6;
                hasPortfolio = obj;
                if (!((Boolean) hasPortfolio).booleanValue()) {
                    userDataSource16 = this.this$0.userDataSource;
                    ProductEntity[] productEntityArr5 = {ProductEntity.SIPPDiscretionary, ProductEntity.SIPPDiscretionaryV2};
                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                    this.Z$0 = booleanValue;
                    this.label = 17;
                    hasNoPortfolio5 = DomainmodelExtensionsKt.hasNoPortfolio(userDataSource16, productEntityArr5, this);
                    break;
                }
                TransferOnlyActivity.INSTANCE.launch(this.$context);
                Unit unit7 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 17:
                ResultKt.throwOnFailure(obj);
                hasNoPortfolio5 = obj;
                if (!((Boolean) hasNoPortfolio5).booleanValue() || !FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2())) {
                    SippTransferStepsActivity.INSTANCE.launch(this.$context);
                    return Unit.INSTANCE;
                }
                TransferOnlyActivity.INSTANCE.launch(this.$context);
                Unit unit72 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 18:
                ResultKt.throwOnFailure(obj);
                activePortfolioApplications = obj;
                List list4 = (List) ((Either) activePortfolioApplications).getOrNull();
                if (list4 != null) {
                    Route route4 = this.$routeTo;
                    Iterator it3 = list4.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            obj2 = it3.next();
                            if (Intrinsics.areEqual(((PortfolioApplicationEntity) obj2).getApplicationId(), ((AppRoute.RouteToContinuePortfolioApplication) route4).getApplicationId())) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    portfolioApplicationEntity = (PortfolioApplicationEntity) obj2;
                } else {
                    portfolioApplicationEntity = null;
                }
                if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new PortfolioApplicationEntity.Status[]{PortfolioApplicationEntity.Status.Draft, PortfolioApplicationEntity.Status.Confirmed}), portfolioApplicationEntity != null ? portfolioApplicationEntity.getStatus() : null)) {
                    AppRouter.navigateTo$default(this.this$0, this.$context, new AppRoute.RouteToOnBoarding("?applicationId=" + ((AppRoute.RouteToContinuePortfolioApplication) this.$routeTo).getApplicationId()), false, 4, null);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppRouterImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.router.AppRouterImpl$navigateTo$1$8", f = "AppRouterImpl.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.router.AppRouterImpl$navigateTo$1$8, reason: invalid class name */
    /* loaded from: classes9.dex */
    public static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;
        final /* synthetic */ AppRouterImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(AppRouterImpl appRouterImpl, Context context, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.this$0 = appRouterImpl;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.this$0, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SalesForceMessagingManager salesForceMessagingManager;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                salesForceMessagingManager = this.this$0.sfMessagingManager;
                Flow<Result<Unit>> openChat = salesForceMessagingManager.openChat(this.$context);
                final Context context = this.$context;
                this.label = 1;
                if (openChat.collect(new FlowCollector() { // from class: com.moneyfarm.router.AppRouterImpl.navigateTo.1.8.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                        if (Result.m22930isFailureimpl(((Result) obj2).getValue())) {
                            MfAlertUtils.INSTANCE.showError(context, MfErrorEntity.EmptyError.INSTANCE);
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$14(ContactUsViewModel.Entry entry) {
        return Unit.INSTANCE;
    }
}
