package com.moneyfarm.sections.investiblecash;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.sorters.ProductSorters;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.cashbreakdown.CashBreakdownUIModel;
import com.moneyfarm.sections.dashboard.shared.models.UiModelLinkSimpleCta;
import com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils;
import com.moneyfarm.sections.investiblecash.models.AbsInvestibleCashUiModel;
import com.moneyfarm.sections.investiblecash.models.CardUiModel;
import com.moneyfarm.sections.investiblecash.models.HeaderUiModel;
import com.moneyfarm.sections.investiblecash.models.NotificationUiModel;
import com.moneyfarm.sections.investiblecash.models.SectionTitleUiModel;
import com.moneyfarm.sections.investiblecash.models.SubsectionTitleUiModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: InvestibleCashViewModel.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\bF\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001~B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010Z\u001a\u00020[JR\u0010\\\u001a\u00020]*\b\u0012\u0004\u0012\u00020U0^2\u0006\u0010_\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020b2&\u0010c\u001a\"\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020[0e0d\u0018\u00010TH\u0002J*\u0010g\u001a\u00020]*\b\u0012\u0004\u0012\u00020U0^2\u0006\u0010h\u001a\u00020b2\u0006\u0010i\u001a\u00020b2\u0006\u0010j\u001a\u00020bH\u0002J\u0012\u0010k\u001a\u00020]*\b\u0012\u0004\u0012\u00020U0^H\u0002J6\u0010l\u001a\u00020]*\b\u0012\u0004\u0012\u00020U0^2\u0006\u0010_\u001a\u00020m2\u0006\u0010n\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020\u000b2\n\b\u0002\u0010p\u001a\u0004\u0018\u00010qH\u0002J\"\u0010r\u001a\u00020]*\b\u0012\u0004\u0012\u00020U0^2\u0006\u0010n\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020\u000bH\u0002J\u001a\u0010t\u001a\u00020[*\b\u0012\u0004\u0012\u00020U0^2\u0006\u0010a\u001a\u00020bH\u0002J6\u0010u\u001a\u00020[*\b\u0012\u0004\u0012\u00020U0^2\u0006\u0010a\u001a\u00020b2\u0006\u0010v\u001a\u00020w2\f\u0010x\u001a\b\u0012\u0004\u0012\u00020y0TH\u0082@¢\u0006\u0002\u0010zJ\u000e\u0010{\u001a\u00020[2\u0006\u0010|\u001a\u00020}R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\rR\u001a\u0010\u0015\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u0018\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0010\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\u001b\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u001e\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0010\u001a\u0004\b \u0010\rR\u001a\u0010!\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u0010\u001a\u0004\b#\u0010\rR\u001a\u0010$\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u0010\u001a\u0004\b&\u0010\rR\u001a\u0010'\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010\u0010\u001a\u0004\b)\u0010\rR\u001a\u0010*\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0010\u001a\u0004\b,\u0010\rR\u001a\u0010-\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b.\u0010\u0010\u001a\u0004\b/\u0010\rR\u001a\u00100\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b1\u0010\u0010\u001a\u0004\b2\u0010\rR\u001a\u00103\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b4\u0010\u0010\u001a\u0004\b5\u0010\rR\u001a\u00106\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b7\u0010\u0010\u001a\u0004\b8\u0010\rR\u001a\u00109\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b:\u0010\u0010\u001a\u0004\b;\u0010\rR\u001a\u0010<\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b=\u0010\u0010\u001a\u0004\b>\u0010\rR\u001a\u0010?\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b@\u0010\u0010\u001a\u0004\bA\u0010\rR\u001a\u0010B\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\bC\u0010\u0010\u001a\u0004\bD\u0010\rR\u001a\u0010E\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\bF\u0010\u0010\u001a\u0004\bG\u0010\rR\u001a\u0010H\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\bI\u0010\u0010\u001a\u0004\bJ\u0010\rR\u001a\u0010K\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\bL\u0010\u0010\u001a\u0004\bM\u0010\rR\u001a\u0010N\u001a\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\bO\u0010\u0010\u001a\u0004\bP\u0010\rR \u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0T0S0RX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010V\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0T0S0W¢\u0006\b\n\u0000\u001a\u0004\bX\u0010Y¨\u0006\u007f"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/InvestibleCashViewModel;", "Lcom/moneyfarm/MfViewModel;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "<init>", "(Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/utils/PreferencesManager;)V", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "sectionTitle", "getSectionTitle$annotations", "()V", "getSectionTitle", "sectionSubtitle", "getSectionSubtitle$annotations", "getSectionSubtitle", "headingTotalInvestibleCashLabel", "getHeadingTotalInvestibleCashLabel$annotations", "getHeadingTotalInvestibleCashLabel", "headingAvailableCashLabel", "getHeadingAvailableCashLabel$annotations", "getHeadingAvailableCashLabel", "headingShareInvestingCashLabel", "getHeadingShareInvestingCashLabel$annotations", "getHeadingShareInvestingCashLabel", "headingCtaAddFunds", "getHeadingCtaAddFunds$annotations", "getHeadingCtaAddFunds", "subsectionAvailableCashTitle", "getSubsectionAvailableCashTitle$annotations", "getSubsectionAvailableCashTitle", "subsectionAvailableCashSubtitle", "getSubsectionAvailableCashSubtitle$annotations", "getSubsectionAvailableCashSubtitle", "subsectionShareInvestingTitle", "getSubsectionShareInvestingTitle$annotations", "getSubsectionShareInvestingTitle", "subsectionShareInvestingSubtitle", "getSubsectionShareInvestingSubtitle$annotations", "getSubsectionShareInvestingSubtitle", "availableCashCardName", "getAvailableCashCardName$annotations", "getAvailableCashCardName", "availableCashCardType", "getAvailableCashCardType$annotations", "getAvailableCashCardType", "managedPortfoliosAlertTitle", "getManagedPortfoliosAlertTitle$annotations", "getManagedPortfoliosAlertTitle", "managedPortfoliosAlertText", "getManagedPortfoliosAlertText$annotations", "getManagedPortfoliosAlertText", "loadingErrorAlertTitle", "getLoadingErrorAlertTitle$annotations", "getLoadingErrorAlertTitle", "loadingErrorAlertText", "getLoadingErrorAlertText$annotations", "getLoadingErrorAlertText", "loadingErrorAlertCtaLabel", "getLoadingErrorAlertCtaLabel$annotations", "getLoadingErrorAlertCtaLabel", "ctaMoveToPortfolio", "getCtaMoveToPortfolio$annotations", "getCtaMoveToPortfolio", "ctaMoveToAvailableCash", "getCtaMoveToAvailableCash$annotations", "getCtaMoveToAvailableCash", "ctaWithdraw", "getCtaWithdraw$annotations", "getCtaWithdraw", "ctaCashBreakdown", "getCtaCashBreakdown$annotations", "getCtaCashBreakdown", "ctaInvest", "getCtaInvest$annotations", "getCtaInvest", "_contentsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/investiblecash/models/AbsInvestibleCashUiModel;", "contentsFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getContentsFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "fetchContents", "", "addCard", "", "", "type", "name", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Ljava/math/BigDecimal;", "menuEntries", "Lkotlin/Pair;", "Lkotlin/Function1;", "Landroid/view/View;", "addHeader", "investibleCash", "availableCash", "shareInvestingCash", "addSectionTitle", "addNotification", "Lcom/moneyfarm/ds/components/models/NotificationType;", "title", "text", "cta", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "addSubsectionTitle", "subtitle", "addSubsectionAvailableCash", "addSubsectionShareInvesting", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "accounts", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "(Ljava/util/List;Ljava/math/BigDecimal;Lcom/moneyfarm/domain/entities/user/UserEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "InvestibleCashAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InvestibleCashViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<LiveDataResult<List<AbsInvestibleCashUiModel>>> _contentsFlow;
    private final StateFlow<LiveDataResult<List<AbsInvestibleCashUiModel>>> contentsFlow;
    private final PreferencesManager preferencesManager;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    public static /* synthetic */ void getAvailableCashCardName$annotations() {
    }

    public static /* synthetic */ void getAvailableCashCardType$annotations() {
    }

    public static /* synthetic */ void getCtaCashBreakdown$annotations() {
    }

    public static /* synthetic */ void getCtaInvest$annotations() {
    }

    public static /* synthetic */ void getCtaMoveToAvailableCash$annotations() {
    }

    public static /* synthetic */ void getCtaMoveToPortfolio$annotations() {
    }

    public static /* synthetic */ void getCtaWithdraw$annotations() {
    }

    public static /* synthetic */ void getHeadingAvailableCashLabel$annotations() {
    }

    public static /* synthetic */ void getHeadingCtaAddFunds$annotations() {
    }

    public static /* synthetic */ void getHeadingShareInvestingCashLabel$annotations() {
    }

    public static /* synthetic */ void getHeadingTotalInvestibleCashLabel$annotations() {
    }

    public static /* synthetic */ void getLoadingErrorAlertCtaLabel$annotations() {
    }

    public static /* synthetic */ void getLoadingErrorAlertText$annotations() {
    }

    public static /* synthetic */ void getLoadingErrorAlertTitle$annotations() {
    }

    public static /* synthetic */ void getManagedPortfoliosAlertText$annotations() {
    }

    public static /* synthetic */ void getManagedPortfoliosAlertTitle$annotations() {
    }

    public static /* synthetic */ void getSectionSubtitle$annotations() {
    }

    public static /* synthetic */ void getSectionTitle$annotations() {
    }

    public static /* synthetic */ void getSubsectionAvailableCashSubtitle$annotations() {
    }

    public static /* synthetic */ void getSubsectionAvailableCashTitle$annotations() {
    }

    public static /* synthetic */ void getSubsectionShareInvestingSubtitle$annotations() {
    }

    public static /* synthetic */ void getSubsectionShareInvestingTitle$annotations() {
    }

    public InvestibleCashViewModel(Trackers trackers, UserDataSource userDataSource, PreferencesManager preferencesManager) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        this.trackers = trackers;
        this.userDataSource = userDataSource;
        this.preferencesManager = preferencesManager;
        MutableStateFlow<LiveDataResult<List<AbsInvestibleCashUiModel>>> MutableStateFlow = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
        this._contentsFlow = MutableStateFlow;
        this.contentsFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final String getToolbarTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14113getInvestibleCashTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getSectionTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14108getInvestibleCashSectionTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getSectionSubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14107getInvestibleCashSectionSubtitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getHeadingTotalInvestibleCashLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14106getInvestibleCashHeadingTotalInvestibleCashLabelJxLJQgU(), new MfSParam[0]);
    }

    public final String getHeadingAvailableCashLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14104getInvestibleCashHeadingAvailableCashLabelJxLJQgU(), new MfSParam[0]);
    }

    public final String getHeadingShareInvestingCashLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14105getInvestibleCashHeadingShareInvestingCashLabelJxLJQgU(), new MfSParam[0]);
    }

    public final String getHeadingCtaAddFunds() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14098getInvestibleCashCtaAddFundsJxLJQgU(), new MfSParam[0]);
    }

    public final String getSubsectionAvailableCashTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14110getInvestibleCashSubsectionAvailableCashTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getSubsectionAvailableCashSubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14109getInvestibleCashSubsectionAvailableCashSubtitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getSubsectionShareInvestingTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14112getInvestibleCashSubsectionShareInvestingTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getSubsectionShareInvestingSubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14111getInvestibleCashSubsectionShareInvestingSubtitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getAvailableCashCardName() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14096getInvestibleCashCardAvailableCashNameJxLJQgU(), new MfSParam[0]);
    }

    public final String getAvailableCashCardType() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14097getInvestibleCashCardAvailableCashTypeJxLJQgU(), new MfSParam[0]);
    }

    public final String getManagedPortfoliosAlertTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14095getInvestibleCashAlertManagedPortfoliosTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getManagedPortfoliosAlertText() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14094getInvestibleCashAlertManagedPortfoliosTextJxLJQgU(), new MfSParam[0]);
    }

    public final String getLoadingErrorAlertTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14093getInvestibleCashAlertLoadingErrorTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getLoadingErrorAlertText() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14092getInvestibleCashAlertLoadingErrorTextJxLJQgU(), new MfSParam[0]);
    }

    public final String getLoadingErrorAlertCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13911getGenericCtaRetryJxLJQgU(), new MfSParam[0]);
    }

    public final String getCtaMoveToPortfolio() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14102getInvestibleCashCtaMoveToPortfolioJxLJQgU(), new MfSParam[0]);
    }

    public final String getCtaMoveToAvailableCash() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14101getInvestibleCashCtaMoveToAvailableCashJxLJQgU(), new MfSParam[0]);
    }

    public final String getCtaWithdraw() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14103getInvestibleCashCtaWithdrawJxLJQgU(), new MfSParam[0]);
    }

    public final String getCtaCashBreakdown() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14099getInvestibleCashCtaCashBreakdownJxLJQgU(), new MfSParam[0]);
    }

    public final String getCtaInvest() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14100getInvestibleCashCtaInvestJxLJQgU(), new MfSParam[0]);
    }

    public final StateFlow<LiveDataResult<List<AbsInvestibleCashUiModel>>> getContentsFlow() {
        return this.contentsFlow;
    }

    public final void fetchContents() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InvestibleCashViewModel$fetchContents$1(this, null), 3, null);
    }

    private final boolean addCard(List<AbsInvestibleCashUiModel> list, String str, String str2, BigDecimal bigDecimal, List<? extends Pair<String, ? extends Function1<? super View, Unit>>> list2) {
        return list.add(new CardUiModel(str, str2, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal, false, null, 6, null), list2, this.preferencesManager.getPrivateModeEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean addHeader(List<AbsInvestibleCashUiModel> list, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
        return list.add(new HeaderUiModel(getHeadingTotalInvestibleCashLabel(), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal, false, null, 6, null), getHeadingAvailableCashLabel(), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal2, false, null, 6, null), getHeadingShareInvestingCashLabel(), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal3, false, null, 6, null), new UiModelCta(ButtonSimple.Style.PrimarySmall.INSTANCE, getHeadingCtaAddFunds(), InvestibleCashAction.NavigateToFunding.INSTANCE), this.preferencesManager.getPrivateModeEnabled()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean addSectionTitle(List<AbsInvestibleCashUiModel> list) {
        return list.add(new SectionTitleUiModel(getSectionTitle(), getSectionSubtitle()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean addNotification$default(InvestibleCashViewModel investibleCashViewModel, List list, NotificationType notificationType, String str, String str2, UiModelLinkSimpleCta uiModelLinkSimpleCta, int i, Object obj) {
        if ((i & 8) != 0) {
            uiModelLinkSimpleCta = null;
        }
        return investibleCashViewModel.addNotification(list, notificationType, str, str2, uiModelLinkSimpleCta);
    }

    private final boolean addNotification(List<AbsInvestibleCashUiModel> list, NotificationType notificationType, String str, String str2, UiModelLinkSimpleCta uiModelLinkSimpleCta) {
        return list.add(new NotificationUiModel(notificationType, str, str2, null, uiModelLinkSimpleCta, 8, null));
    }

    private final boolean addSubsectionTitle(List<AbsInvestibleCashUiModel> list, String str, String str2) {
        return list.add(new SubsectionTitleUiModel(str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addSubsectionAvailableCash(List<AbsInvestibleCashUiModel> list, BigDecimal bigDecimal) {
        addSubsectionTitle(list, getSubsectionAvailableCashTitle(), getSubsectionAvailableCashSubtitle());
        addCard(list, getAvailableCashCardType(), getAvailableCashCardName(), bigDecimal, bigDecimal.compareTo(BigDecimal.ZERO) > 0 ? CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(getCtaMoveToPortfolio(), new Function1() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit addSubsectionAvailableCash$lambda$0;
                addSubsectionAvailableCash$lambda$0 = InvestibleCashViewModel.addSubsectionAvailableCash$lambda$0(InvestibleCashViewModel.this, (View) obj);
                return addSubsectionAvailableCash$lambda$0;
            }
        }), TuplesKt.to(getCtaWithdraw(), new Function1() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashViewModel$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit addSubsectionAvailableCash$lambda$1;
                addSubsectionAvailableCash$lambda$1 = InvestibleCashViewModel.addSubsectionAvailableCash$lambda$1(InvestibleCashViewModel.this, (View) obj);
                return addSubsectionAvailableCash$lambda$1;
            }
        })}) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSubsectionAvailableCash$lambda$0(InvestibleCashViewModel investibleCashViewModel, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        investibleCashViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToAddMoneyCallback("?source=available-cash&frequency=one-off"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSubsectionAvailableCash$lambda$1(InvestibleCashViewModel investibleCashViewModel, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        investibleCashViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToWithdrawalRequest());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.math.BigDecimal, T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.math.BigDecimal, T] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x01c0 -> B:10:0x0092). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0129 -> B:16:0x015d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addSubsectionShareInvesting(List<AbsInvestibleCashUiModel> list, BigDecimal bigDecimal, UserEntity userEntity, List<AccountEntity> list2, Continuation<? super Unit> continuation) {
        InvestibleCashViewModel$addSubsectionShareInvesting$1 investibleCashViewModel$addSubsectionShareInvesting$1;
        int i;
        int i2;
        int i3;
        Collection<? extends AbsInvestibleCashUiModel> collection;
        Ref.ObjectRef objectRef;
        Object obj;
        Iterator it;
        int i4;
        UserEntity userEntity2;
        List<AccountEntity> list3;
        List<AbsInvestibleCashUiModel> list4;
        InvestibleCashViewModel$addSubsectionShareInvesting$1 investibleCashViewModel$addSubsectionShareInvesting$12;
        List<AbsInvestibleCashUiModel> list5;
        BigDecimal bigDecimal2;
        Iterator it2;
        Collection<? extends AbsInvestibleCashUiModel> collection2;
        Ref.ObjectRef objectRef2;
        int i5;
        List<AbsInvestibleCashUiModel> list6;
        final InvestibleCashViewModel investibleCashViewModel = this;
        if (continuation instanceof InvestibleCashViewModel$addSubsectionShareInvesting$1) {
            investibleCashViewModel$addSubsectionShareInvesting$1 = (InvestibleCashViewModel$addSubsectionShareInvesting$1) continuation;
            if ((investibleCashViewModel$addSubsectionShareInvesting$1.label & Integer.MIN_VALUE) != 0) {
                investibleCashViewModel$addSubsectionShareInvesting$1.label -= Integer.MIN_VALUE;
                Object obj2 = investibleCashViewModel$addSubsectionShareInvesting$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = investibleCashViewModel$addSubsectionShareInvesting$1.label;
                if (i == 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i6 = investibleCashViewModel$addSubsectionShareInvesting$1.I$3;
                    int i7 = investibleCashViewModel$addSubsectionShareInvesting$1.I$2;
                    int i8 = investibleCashViewModel$addSubsectionShareInvesting$1.I$1;
                    int i9 = investibleCashViewModel$addSubsectionShareInvesting$1.I$0;
                    Object obj3 = investibleCashViewModel$addSubsectionShareInvesting$1.L$13;
                    Iterator it3 = (Iterator) investibleCashViewModel$addSubsectionShareInvesting$1.L$12;
                    Object obj4 = (Iterable) investibleCashViewModel$addSubsectionShareInvesting$1.L$11;
                    final AccountEntity accountEntity = (AccountEntity) investibleCashViewModel$addSubsectionShareInvesting$1.L$10;
                    Object obj5 = investibleCashViewModel$addSubsectionShareInvesting$1.L$9;
                    Iterator it4 = (Iterator) investibleCashViewModel$addSubsectionShareInvesting$1.L$8;
                    Object obj6 = (Iterable) investibleCashViewModel$addSubsectionShareInvesting$1.L$7;
                    Ref.ObjectRef objectRef3 = (Ref.ObjectRef) investibleCashViewModel$addSubsectionShareInvesting$1.L$6;
                    List list7 = (List) investibleCashViewModel$addSubsectionShareInvesting$1.L$5;
                    List<AbsInvestibleCashUiModel> list8 = (List) investibleCashViewModel$addSubsectionShareInvesting$1.L$4;
                    List<AccountEntity> list9 = (List) investibleCashViewModel$addSubsectionShareInvesting$1.L$3;
                    UserEntity userEntity3 = (UserEntity) investibleCashViewModel$addSubsectionShareInvesting$1.L$2;
                    BigDecimal bigDecimal3 = (BigDecimal) investibleCashViewModel$addSubsectionShareInvesting$1.L$1;
                    List<AbsInvestibleCashUiModel> list10 = (List) investibleCashViewModel$addSubsectionShareInvesting$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    List<AbsInvestibleCashUiModel> list11 = list10;
                    Object portfolioDetail = obj2;
                    InvestibleCashViewModel$addSubsectionShareInvesting$1 investibleCashViewModel$addSubsectionShareInvesting$13 = investibleCashViewModel$addSubsectionShareInvesting$1;
                    Ref.ObjectRef objectRef4 = objectRef3;
                    int i10 = i9;
                    Collection<? extends AbsInvestibleCashUiModel> collection3 = list7;
                    Iterator it5 = it3;
                    Object obj7 = obj4;
                    Object obj8 = obj5;
                    Iterator it6 = it4;
                    final UserEntity userEntity4 = userEntity3;
                    BigDecimal bigDecimal4 = bigDecimal3;
                    int i11 = i7;
                    int i12 = i8;
                    List<AbsInvestibleCashUiModel> list12 = list8;
                    List<AccountEntity> list13 = list9;
                    Either either = (Either) portfolioDetail;
                    if (!(either instanceof Either.Right)) {
                        final PortfolioDefinition portfolioDefinition = (PortfolioDefinition) ((Either.Right) either).getValue();
                        final BigDecimal bigDecimal5 = isNotAttached.bigDecimal(portfolioDefinition.getTradableCash());
                        T element = objectRef4.element;
                        Intrinsics.checkNotNullExpressionValue(element, "element");
                        ?? add = ((BigDecimal) element).add(bigDecimal5);
                        Intrinsics.checkNotNullExpressionValue(add, "add(...)");
                        objectRef4.element = add;
                        List<AbsInvestibleCashUiModel> list14 = collection3;
                        i3 = 0;
                        i5 = 1;
                        objectRef2 = objectRef4;
                        investibleCashViewModel = this;
                        investibleCashViewModel.addCard(list14, PortfolioApplicationUtils.INSTANCE.getPortfolioDescription(DomainmodelExtensionsKt.toProductEntity(accountEntity.getProduct()), false, null, null, null), portfolioDefinition.getName(), bigDecimal5, CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(getCtaInvest(), new Function1() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashViewModel$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj9) {
                                Unit addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$6;
                                addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$6 = InvestibleCashViewModel.addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$6(InvestibleCashViewModel.this, accountEntity, portfolioDefinition, (View) obj9);
                                return addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$6;
                            }
                        }), TuplesKt.to(getCtaMoveToAvailableCash(), new Function1() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashViewModel$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj9) {
                                Unit addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$7;
                                addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$7 = InvestibleCashViewModel.addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$7(InvestibleCashViewModel.this, portfolioDefinition, (View) obj9);
                                return addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$7;
                            }
                        }), TuplesKt.to(getCtaCashBreakdown(), new Function1() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashViewModel$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj9) {
                                Unit addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$8;
                                addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$8 = InvestibleCashViewModel.addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$8(PortfolioDefinition.this, bigDecimal5, userEntity4, this, (View) obj9);
                                return addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$8;
                            }
                        })}));
                        collection2 = list14;
                    } else {
                        collection2 = collection3;
                        objectRef2 = objectRef4;
                        i3 = 0;
                        i5 = 1;
                        investibleCashViewModel = this;
                        if (either instanceof Either.Left) {
                            if (list12.isEmpty()) {
                                list6 = list12;
                                investibleCashViewModel.addNotification(list6, NotificationType.Warning.INSTANCE, investibleCashViewModel.getLoadingErrorAlertTitle(), investibleCashViewModel.getLoadingErrorAlertText(), new UiModelLinkSimpleCta(LinkStyle.Small, investibleCashViewModel.getLoadingErrorAlertCtaLabel(), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashViewModel$$ExternalSyntheticLambda3
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        InvestibleCashViewModel.this.fetchContents();
                                    }
                                }, 4, null));
                                List<AbsInvestibleCashUiModel> list15 = list11;
                                List<AbsInvestibleCashUiModel> list16 = list6;
                                list5 = list15;
                                list9 = list13;
                                bigDecimal2 = bigDecimal4;
                                userEntity2 = userEntity4;
                                int i13 = i11;
                                AccountEntity accountEntity2 = accountEntity;
                                int i14 = i12;
                                Object obj9 = obj6;
                                InvestibleCashViewModel$addSubsectionShareInvesting$1 investibleCashViewModel$addSubsectionShareInvesting$14 = investibleCashViewModel$addSubsectionShareInvesting$13;
                                i4 = i10;
                                Iterator it7 = it6;
                                Object obj10 = obj7;
                                it2 = it5;
                                Object obj11 = obj8;
                                Ref.ObjectRef objectRef5 = objectRef2;
                                i2 = i5;
                                Collection<? extends AbsInvestibleCashUiModel> collection4 = collection2;
                                if (it2.hasNext()) {
                                    Object next = it2.next();
                                    AccountEntity.PortfolioPreview portfolioPreview = (AccountEntity.PortfolioPreview) next;
                                    Object obj12 = obj10;
                                    UserDataSource userDataSource = investibleCashViewModel.userDataSource;
                                    String id = portfolioPreview.getId();
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$0 = list5;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$1 = bigDecimal2;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$2 = userEntity2;
                                    List<AbsInvestibleCashUiModel> list17 = list5;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$3 = SpillingKt.nullOutSpilledVariable(list9);
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$4 = list16;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$5 = collection4;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$6 = objectRef5;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$7 = SpillingKt.nullOutSpilledVariable(obj9);
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$8 = it7;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$9 = SpillingKt.nullOutSpilledVariable(obj11);
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$10 = accountEntity2;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$11 = SpillingKt.nullOutSpilledVariable(obj12);
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$12 = it2;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$13 = SpillingKt.nullOutSpilledVariable(next);
                                    investibleCashViewModel$addSubsectionShareInvesting$14.L$14 = SpillingKt.nullOutSpilledVariable(portfolioPreview);
                                    investibleCashViewModel$addSubsectionShareInvesting$14.I$0 = i4;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.I$1 = i14;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.I$2 = i13;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.I$3 = i3;
                                    investibleCashViewModel$addSubsectionShareInvesting$14.label = i2;
                                    portfolioDetail = userDataSource.getPortfolioDetail(id, investibleCashViewModel$addSubsectionShareInvesting$14);
                                    if (portfolioDetail == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    obj7 = obj12;
                                    i12 = i14;
                                    collection3 = collection4;
                                    i10 = i4;
                                    it6 = it7;
                                    it5 = it2;
                                    obj8 = obj11;
                                    obj6 = obj9;
                                    userEntity4 = userEntity2;
                                    accountEntity = accountEntity2;
                                    list12 = list16;
                                    investibleCashViewModel$addSubsectionShareInvesting$13 = investibleCashViewModel$addSubsectionShareInvesting$14;
                                    list11 = list17;
                                    bigDecimal4 = bigDecimal2;
                                    objectRef4 = objectRef5;
                                    i11 = i13;
                                    List<AccountEntity> list132 = list9;
                                    Either either2 = (Either) portfolioDetail;
                                    if (!(either2 instanceof Either.Right)) {
                                    }
                                } else {
                                    list3 = list9;
                                    list4 = list16;
                                    investibleCashViewModel$addSubsectionShareInvesting$12 = investibleCashViewModel$addSubsectionShareInvesting$14;
                                    collection = collection4;
                                    objectRef = objectRef5;
                                    it = it7;
                                    obj = obj9;
                                    if (it.hasNext()) {
                                        Collection<? extends AbsInvestibleCashUiModel> collection5 = list4;
                                        if (!collection5.isEmpty() && Intrinsics.areEqual(objectRef.element, bigDecimal2)) {
                                            list4.clear();
                                        }
                                        if (!collection5.isEmpty() || !collection.isEmpty()) {
                                            investibleCashViewModel.addSubsectionTitle(list5, investibleCashViewModel.getSubsectionShareInvestingTitle(), investibleCashViewModel.getSubsectionShareInvestingSubtitle());
                                            list5.addAll(collection5);
                                            list5.addAll(collection);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    Object next2 = it.next();
                                    AccountEntity accountEntity3 = (AccountEntity) next2;
                                    UserEntity userEntity5 = userEntity2;
                                    List sortedWith = CollectionsKt.sortedWith(accountEntity3.getPortfolioPreviews(), new Comparator() { // from class: com.moneyfarm.sections.investiblecash.InvestibleCashViewModel$addSubsectionShareInvesting$lambda$11$$inlined$sortedBy$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t, T t2) {
                                            return ComparisonsKt.compareValues(((AccountEntity.PortfolioPreview) t).getName(), ((AccountEntity.PortfolioPreview) t2).getName());
                                        }
                                    });
                                    it2 = sortedWith.iterator();
                                    obj9 = obj;
                                    obj11 = next2;
                                    collection4 = collection;
                                    it7 = it;
                                    list16 = list4;
                                    objectRef5 = objectRef;
                                    accountEntity2 = accountEntity3;
                                    obj10 = sortedWith;
                                    investibleCashViewModel$addSubsectionShareInvesting$14 = investibleCashViewModel$addSubsectionShareInvesting$12;
                                    i14 = i3;
                                    userEntity2 = userEntity5;
                                    list9 = list3;
                                    i13 = i14;
                                    if (it2.hasNext()) {
                                    }
                                }
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    list6 = list12;
                    List<AbsInvestibleCashUiModel> list152 = list11;
                    List<AbsInvestibleCashUiModel> list162 = list6;
                    list5 = list152;
                    list9 = list132;
                    bigDecimal2 = bigDecimal4;
                    userEntity2 = userEntity4;
                    int i132 = i11;
                    AccountEntity accountEntity22 = accountEntity;
                    int i142 = i12;
                    Object obj92 = obj6;
                    InvestibleCashViewModel$addSubsectionShareInvesting$1 investibleCashViewModel$addSubsectionShareInvesting$142 = investibleCashViewModel$addSubsectionShareInvesting$13;
                    i4 = i10;
                    Iterator it72 = it6;
                    Object obj102 = obj7;
                    it2 = it5;
                    Object obj112 = obj8;
                    Ref.ObjectRef objectRef52 = objectRef2;
                    i2 = i5;
                    Collection<? extends AbsInvestibleCashUiModel> collection42 = collection2;
                    if (it2.hasNext()) {
                    }
                } else {
                    i2 = 1;
                    i3 = 0;
                    ResultKt.throwOnFailure(obj2);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                    objectRef6.element = BigDecimal.valueOf(0.0d);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj13 : list2) {
                        if (CollectionsKt.listOf((Object[]) new InvestmentStrategyEntity[]{InvestmentStrategyEntity.XO, InvestmentStrategyEntity.AdviceAndExecution}).contains(((AccountEntity) obj13).getProduct().getInvestmentStrategy())) {
                            arrayList3.add(obj13);
                        }
                    }
                    List sortedWith2 = CollectionsKt.sortedWith(arrayList3, ProductSorters.INSTANCE.getSorterByAccount());
                    collection = arrayList2;
                    objectRef = objectRef6;
                    obj = sortedWith2;
                    it = sortedWith2.iterator();
                    i4 = 0;
                    userEntity2 = userEntity;
                    list3 = list2;
                    list4 = arrayList;
                    investibleCashViewModel$addSubsectionShareInvesting$12 = investibleCashViewModel$addSubsectionShareInvesting$1;
                    list5 = list;
                    bigDecimal2 = bigDecimal;
                    if (it.hasNext()) {
                    }
                }
            }
        }
        investibleCashViewModel$addSubsectionShareInvesting$1 = new InvestibleCashViewModel$addSubsectionShareInvesting$1(investibleCashViewModel, continuation);
        Object obj22 = investibleCashViewModel$addSubsectionShareInvesting$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = investibleCashViewModel$addSubsectionShareInvesting$1.label;
        if (i == 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$6(InvestibleCashViewModel investibleCashViewModel, AccountEntity accountEntity, PortfolioDefinition portfolioDefinition, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        investibleCashViewModel.trackers.trackEvent(new TrackableEvent.ShareInvestingSelectDiscoverInstruments());
        investibleCashViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToDiscoverXOPortfolio(accountEntity.getProduct().getId(), portfolioDefinition.getId(), null, 4, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$7(InvestibleCashViewModel investibleCashViewModel, PortfolioDefinition portfolioDefinition, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        investibleCashViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToTransferOutMoney(portfolioDefinition.getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addSubsectionShareInvesting$lambda$11$lambda$10$lambda$9$lambda$8(PortfolioDefinition portfolioDefinition, BigDecimal bigDecimal, UserEntity userEntity, InvestibleCashViewModel investibleCashViewModel, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        investibleCashViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalCashBreakdown(false, new CashBreakdownUIModel(portfolioDefinition.getId(), bigDecimal, portfolioDefinition.getWithdrawableCash(), portfolioDefinition.getUnsettledCash(), portfolioDefinition.getReservedCash(), userEntity.getPlatform()), 1, null));
        return Unit.INSTANCE;
    }

    public final void onAction(UiModelCta.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof InvestibleCashAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!(((InvestibleCashAction) action) instanceof InvestibleCashAction.NavigateToFunding)) {
            throw new NoWhenBranchMatchedException();
        }
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToAddMoneyTopUp(AppRoute.RouteToAddMoneyTopUp.AVAILABLE_CASH_SOURCE, AppRoute.RouteToAddMoneyTopUp.FundingFrequency.ONE_OFF, null, null, null, null, 60, null));
    }

    /* compiled from: InvestibleCashViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/InvestibleCashViewModel$InvestibleCashAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "NavigateToFunding", "Lcom/moneyfarm/sections/investiblecash/InvestibleCashViewModel$InvestibleCashAction$NavigateToFunding;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface InvestibleCashAction extends UiModelCta.Action {

        /* compiled from: InvestibleCashViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/InvestibleCashViewModel$InvestibleCashAction$NavigateToFunding;", "Lcom/moneyfarm/sections/investiblecash/InvestibleCashViewModel$InvestibleCashAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToFunding implements InvestibleCashAction {
            public static final int $stable = 0;
            public static final NavigateToFunding INSTANCE = new NavigateToFunding();
            public static final Parcelable.Creator<NavigateToFunding> CREATOR = new Creator();

            /* compiled from: InvestibleCashViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<NavigateToFunding> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToFunding createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return NavigateToFunding.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final NavigateToFunding[] newArray(int i) {
                    return new NavigateToFunding[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigateToFunding)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -546462448;
            }

            public String toString() {
                return "NavigateToFunding";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private NavigateToFunding() {
            }
        }
    }
}
