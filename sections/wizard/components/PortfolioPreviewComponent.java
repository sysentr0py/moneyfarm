package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.databinding.ScreenPortfolioPreviewBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewComponentsBreakdownBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCompositionBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewCostsAndChargesBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewDetailsBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewPackagesBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewPerformanceBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewStoryBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewSupportBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewSwitcherBinding;
import com.moneyfarm.databinding.UiComponentScreenFormPageActivityBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewComponentsBreakdown;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewComposition;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewCostsAndCharges;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewDetails;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewNotifications;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPackages;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewPerformance;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewStories;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSupport;
import com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSwitcher;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.ScreenFormPage;
import com.moneyfarm.ui.common.CellFormItemType;
import com.rudderstack.android.sdk.core.MessageType;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: PortfolioPreviewComponent.kt */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001JB)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020\u00132\u0006\u00109\u001a\u00020<H\u0007J\u001a\u0010=\u001a\u00020\u00132\u0006\u00109\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@H\u0002J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0007J\u0010\u0010E\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0007J\u0010\u0010F\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0007J\u0010\u0010G\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0007J\u0010\u0010H\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0007J\u0010\u0010I\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eRM\u0010\u000f\u001a5\u0012+\u0012)\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00100\u0011¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00130\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PortfolioPreviewComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "Lcom/moneyfarm/sections/wizard/components/ActionInvoker;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/ScreenPortfolioPreviewBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Lcom/moneyfarm/ds/delegators/AppRouter;)V", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mInvokeAction", "Lkotlin/Function1;", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "", "Lkotlin/ParameterName;", "name", UrlHandler.ACTION, "getMInvokeAction", "()Lkotlin/jvm/functions/Function1;", "setMInvokeAction", "(Lkotlin/jvm/functions/Function1;)V", "mLiveDataObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$ResultData;", "mSwitcher", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewSwitcher;", "mNotifications", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewNotifications;", "mComposition", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewComposition;", "mComponentsBreakdown", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewComponentsBreakdown;", "mNotificationPortfolioIsDraft", "Lcom/moneyfarm/ds/components/NotificationView;", "mNotificationMigrationSipp", "mPerformance", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewPerformance;", "mPortfolioPreviewDetails", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewDetails;", "mPortfolioPreviewCostsAndCharges", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewCostsAndCharges;", "mPortfolioPreviewPackages", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewPackages;", "mPortfolioPreviewStories", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewStories;", "mSupport", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewSupport;", "getPageFragment", "Landroidx/fragment/app/Fragment;", "setupComponent", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "continueSetup", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioRecommendationPreview;", "select", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "getValueMean", "", "year", "", "getValueInvested", "getValuePerc0025", "getValuePerc0275", "getValuePerc0725", "getValuePerc0975", "PickerActivity", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewComponent extends AbsComponent implements ActionInvoker {
    public static final int $stable = 8;
    private final AppRouter appRouter;
    private final ScreenPortfolioPreviewBinding binding;
    private final PortfolioPreviewComponentsBreakdown mComponentsBreakdown;
    private final PortfolioPreviewComposition mComposition;
    private Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> mInvokeAction;
    private final Observer<LiveDataResult<VMPortfolioPreview.ResultData>> mLiveDataObserver;
    private final NotificationView mNotificationMigrationSipp;
    private final NotificationView mNotificationPortfolioIsDraft;
    private final PortfolioPreviewNotifications mNotifications;
    private final PortfolioPreviewPerformance mPerformance;
    private final PortfolioPreviewCostsAndCharges mPortfolioPreviewCostsAndCharges;
    private final PortfolioPreviewDetails mPortfolioPreviewDetails;
    private final PortfolioPreviewPackages mPortfolioPreviewPackages;
    private final PortfolioPreviewStories mPortfolioPreviewStories;
    private final PortfolioPreviewSupport mSupport;
    private final PortfolioPreviewSwitcher mSwitcher;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PortfolioPreviewComponent(ViewGroup viewGroup, ScreenPortfolioPreviewBinding screenPortfolioPreviewBinding, MultiComponentPageDelegate multiComponentPageDelegate, AppRouter appRouter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, screenPortfolioPreviewBinding, multiComponentPageDelegate, appRouter);
        if ((i & 2) != 0) {
            screenPortfolioPreviewBinding = ScreenPortfolioPreviewBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(screenPortfolioPreviewBinding, "inflate(...)");
        }
    }

    public final AppRouter getAppRouter() {
        return this.appRouter;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PortfolioPreviewComponent(ViewGroup viewGroup, ScreenPortfolioPreviewBinding binding, MultiComponentPageDelegate multiPageComponent, AppRouter appRouter) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.appRouter = appRouter;
        this.mInvokeAction = new Function1() { // from class: com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit mInvokeAction$lambda$0;
                mInvokeAction$lambda$0 = PortfolioPreviewComponent.mInvokeAction$lambda$0((Pair) obj);
                return mInvokeAction$lambda$0;
            }
        };
        this.mLiveDataObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PortfolioPreviewComponent.mLiveDataObserver$lambda$2(PortfolioPreviewComponent.this, (LiveDataResult) obj);
            }
        };
        this.mSwitcher = new PortfolioPreviewSwitcher();
        this.mNotifications = new PortfolioPreviewNotifications();
        this.mComposition = new PortfolioPreviewComposition();
        this.mComponentsBreakdown = new PortfolioPreviewComponentsBreakdown();
        NotificationView notificationPortfolioIsDraft = binding.notificationPortfolioIsDraft;
        Intrinsics.checkNotNullExpressionValue(notificationPortfolioIsDraft, "notificationPortfolioIsDraft");
        this.mNotificationPortfolioIsDraft = notificationPortfolioIsDraft;
        NotificationView notificationMigrationSipp = binding.notificationMigrationSipp;
        Intrinsics.checkNotNullExpressionValue(notificationMigrationSipp, "notificationMigrationSipp");
        this.mNotificationMigrationSipp = notificationMigrationSipp;
        this.mPerformance = new PortfolioPreviewPerformance();
        this.mPortfolioPreviewDetails = new PortfolioPreviewDetails();
        this.mPortfolioPreviewCostsAndCharges = new PortfolioPreviewCostsAndCharges();
        this.mPortfolioPreviewPackages = new PortfolioPreviewPackages();
        this.mPortfolioPreviewStories = new PortfolioPreviewStories();
        this.mSupport = new PortfolioPreviewSupport();
        this.itemView.setId(R.id.wizard_portfolio_preview_component);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mInvokeAction$lambda$0(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.components.ActionInvoker
    public Function1<Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> getMInvokeAction() {
        return this.mInvokeAction;
    }

    @Override // com.moneyfarm.sections.wizard.components.ActionInvoker
    public void setMInvokeAction(Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.mInvokeAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mLiveDataObserver$lambda$2(PortfolioPreviewComponent portfolioPreviewComponent, LiveDataResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof LiveDataResult.Success) {
            VMPortfolioPreview.ResultData resultData = (VMPortfolioPreview.ResultData) ((LiveDataResult.Success) it).getData();
            if ((resultData instanceof VMPortfolioPreview.ResultData.LoadingData) || (resultData instanceof VMPortfolioPreview.ResultData.UnsuitableData)) {
                return;
            }
            if (!(resultData instanceof VMPortfolioPreview.ResultData.PreviewStateData)) {
                throw new NoWhenBranchMatchedException();
            }
            VMComponent mComponent = portfolioPreviewComponent.getMComponent();
            VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview = mComponent instanceof VMPortfolioRecommendationPreview ? (VMPortfolioRecommendationPreview) mComponent : null;
            if (vMPortfolioRecommendationPreview != null) {
                portfolioPreviewComponent.continueSetup(vMPortfolioRecommendationPreview);
                return;
            }
            return;
        }
        if (!(it instanceof LiveDataResult.ErrorException) && !(it instanceof LiveDataResult.Failure) && !(it instanceof LiveDataResult.Loading)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Fragment getPageFragment() {
        return getParent().getPageFragment();
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMPortfolioPreview) {
            VMPortfolioPreview vMPortfolioPreview = (VMPortfolioPreview) component;
            vMPortfolioPreview.getLiveData().removeObserver(this.mLiveDataObserver);
            vMPortfolioPreview.getLiveData().observe(getParent().getPageFragment(), this.mLiveDataObserver);
            PortfolioPreviewSwitcher portfolioPreviewSwitcher = this.mSwitcher;
            ScreenPortfolioPreviewSwitcherBinding portfolioPreviewSwitcher2 = this.binding.portfolioPreviewSwitcher;
            Intrinsics.checkNotNullExpressionValue(portfolioPreviewSwitcher2, "portfolioPreviewSwitcher");
            FrameLayout innerStickyTabHolder = this.binding.innerStickyTabHolder;
            Intrinsics.checkNotNullExpressionValue(innerStickyTabHolder, "innerStickyTabHolder");
            portfolioPreviewSwitcher.init(portfolioPreviewSwitcher2, innerStickyTabHolder);
            vMPortfolioPreview.setup();
        }
    }

    public final void continueSetup(final VMPortfolioRecommendationPreview component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Fragment pageFragment = getPageFragment();
        LifecycleOwner viewLifecycleOwner = pageFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new PortfolioPreviewComponent$continueSetup$1$1(pageFragment, component, this, null), 3, null);
        NotificationView notificationView = this.mNotificationMigrationSipp;
        notificationView.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17055getSippMigrationNotificationTitleJxLJQgU(), new MfSParam[0]));
        notificationView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17054getSippMigrationNotificationMessageJxLJQgU(), new MfSParam[0]));
        NotificationView.setStyle$default(notificationView, NotificationType.Tip.INSTANCE, false, false, 6, null);
        notificationView.setCustomIcon(NotificationType.Icon.Static.m11320constructorimpl(HugeIcons.INSTANCE.getIcon("information-circle")));
        notificationView.setCTABottom(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17052getSippMigrationNotificationLinkCtaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioPreviewComponent.continueSetup$lambda$5$lambda$4(view);
            }
        });
        notificationView.setVisibility(FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2MigrationMessage()) && component.getProduct() == Product.SIPPDiscretionary ? 0 : 8);
        PortfolioPreviewNotifications portfolioPreviewNotifications = this.mNotifications;
        VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview = component;
        LinearLayout portfolioPreviewNotificationArea = this.binding.portfolioPreviewNotificationArea;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewNotificationArea, "portfolioPreviewNotificationArea");
        portfolioPreviewNotifications.init(vMPortfolioRecommendationPreview, portfolioPreviewNotificationArea);
        PortfolioPreviewComposition portfolioPreviewComposition = this.mComposition;
        ScreenPortfolioPreviewCompositionBinding portfolioPreviewComposition2 = this.binding.portfolioPreviewComposition;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewComposition2, "portfolioPreviewComposition");
        portfolioPreviewComposition.init(portfolioPreviewComposition2);
        NotificationView notificationView2 = this.mNotificationPortfolioIsDraft;
        notificationView2.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17780getWizardComponentPortfolioPreviewAlertDraftTitleJxLJQgU(), new MfSParam[0]));
        notificationView2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17779getWizardComponentPortfolioPreviewAlertDraftDescriptionJxLJQgU(), new MfSParam[0]));
        NotificationView.setStyle$default(notificationView2, NotificationType.Info.INSTANCE, false, false, 6, null);
        notificationView2.setVisibility(component.getPortfolioIsDraft() ? 0 : 8);
        PortfolioPreviewPerformance portfolioPreviewPerformance = this.mPerformance;
        ScreenPortfolioPreviewPerformanceBinding portfolioPreviewPerformance2 = this.binding.portfolioPreviewPerformance;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewPerformance2, "portfolioPreviewPerformance");
        portfolioPreviewPerformance.init(portfolioPreviewPerformance2);
        PortfolioPreviewDetails portfolioPreviewDetails = this.mPortfolioPreviewDetails;
        ScreenPortfolioPreviewDetailsBinding portfolioPreviewDetails2 = this.binding.portfolioPreviewDetails;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewDetails2, "portfolioPreviewDetails");
        portfolioPreviewDetails.init(portfolioPreviewDetails2, vMPortfolioRecommendationPreview, new Function1() { // from class: com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit continueSetup$lambda$10;
                continueSetup$lambda$10 = PortfolioPreviewComponent.continueSetup$lambda$10(PortfolioPreviewComponent.this, component, (Product) obj);
                return continueSetup$lambda$10;
            }
        });
        PortfolioPreviewCostsAndCharges portfolioPreviewCostsAndCharges = this.mPortfolioPreviewCostsAndCharges;
        ScreenPortfolioPreviewCostsAndChargesBinding portfolioPreviewCostsAndCharges2 = this.binding.portfolioPreviewCostsAndCharges;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewCostsAndCharges2, "portfolioPreviewCostsAndCharges");
        portfolioPreviewCostsAndCharges.init(component, portfolioPreviewCostsAndCharges2, getPageFragment());
        PortfolioPreviewPackages portfolioPreviewPackages = this.mPortfolioPreviewPackages;
        ScreenPortfolioPreviewPackagesBinding portfolioPreviewPackages2 = this.binding.portfolioPreviewPackages;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewPackages2, "portfolioPreviewPackages");
        portfolioPreviewPackages.init(component, portfolioPreviewPackages2, getPageFragment());
        PortfolioPreviewStories portfolioPreviewStories = this.mPortfolioPreviewStories;
        ScreenPortfolioPreviewStoryBinding portfolioPreviewStoryAdvantagesMfm = this.binding.portfolioPreviewStoryAdvantagesMfm;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewStoryAdvantagesMfm, "portfolioPreviewStoryAdvantagesMfm");
        ScreenPortfolioPreviewStoryBinding portfolioPreviewStoryAdvantagesByProductType = this.binding.portfolioPreviewStoryAdvantagesByProductType;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewStoryAdvantagesByProductType, "portfolioPreviewStoryAdvantagesByProductType");
        portfolioPreviewStories.init(vMPortfolioRecommendationPreview, portfolioPreviewStoryAdvantagesMfm, portfolioPreviewStoryAdvantagesByProductType, new Function0() { // from class: com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                FragmentActivity continueSetup$lambda$11;
                continueSetup$lambda$11 = PortfolioPreviewComponent.continueSetup$lambda$11(PortfolioPreviewComponent.this);
                return continueSetup$lambda$11;
            }
        });
        PortfolioPreviewSupport portfolioPreviewSupport = this.mSupport;
        ScreenPortfolioPreviewSupportBinding portfolioPreviewSupport2 = this.binding.portfolioPreviewSupport;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewSupport2, "portfolioPreviewSupport");
        portfolioPreviewSupport.init(portfolioPreviewSupport2, component, getPageFragment());
        PortfolioPreviewPerformance portfolioPreviewPerformance3 = this.mPerformance;
        ScreenPortfolioPreviewPerformanceBinding portfolioPreviewPerformance4 = this.binding.portfolioPreviewPerformance;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewPerformance4, "portfolioPreviewPerformance");
        portfolioPreviewPerformance3.setup(portfolioPreviewPerformance4, vMPortfolioRecommendationPreview);
        PortfolioPreviewSwitcher portfolioPreviewSwitcher = this.mSwitcher;
        ScreenPortfolioPreviewSwitcherBinding portfolioPreviewSwitcher2 = this.binding.portfolioPreviewSwitcher;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewSwitcher2, "portfolioPreviewSwitcher");
        portfolioPreviewSwitcher.setup(portfolioPreviewSwitcher2, vMPortfolioRecommendationPreview, component.getPreselectedState(), new PortfolioPreviewComponent$continueSetup$6(this));
        getParent().checkContinue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void continueSetup$lambda$5$lambda$4(View view) {
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommonUtils.Companion.startUrlCustomTab$default(companion, context, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17053getSippMigrationNotificationLinkUrlJxLJQgU(), new MfSParam[0]), false, false, false, 0L, 60, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit continueSetup$lambda$10(final PortfolioPreviewComponent portfolioPreviewComponent, final VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Product product) {
        Intrinsics.checkNotNullParameter(product, "product");
        PickerActivity.Companion companion = PickerActivity.INSTANCE;
        Context context = portfolioPreviewComponent.binding.getRoot().getContext();
        String title = portfolioPreviewComponent.getParent().getTitle();
        if (title == null) {
            title = "";
        }
        companion.launchForProduct(context, title, product, vMPortfolioRecommendationPreview.getAlternativeProducts(), new PortfolioPreviewComponent$continueSetup$4$1(vMPortfolioRecommendationPreview), new Function1() { // from class: com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit continueSetup$lambda$10$lambda$9;
                continueSetup$lambda$10$lambda$9 = PortfolioPreviewComponent.continueSetup$lambda$10$lambda$9(VMPortfolioRecommendationPreview.this, portfolioPreviewComponent, (Product) obj);
                return continueSetup$lambda$10$lambda$9;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit continueSetup$lambda$10$lambda$9(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, PortfolioPreviewComponent portfolioPreviewComponent, Product type) {
        Object obj;
        Intrinsics.checkNotNullParameter(type, "type");
        vMPortfolioRecommendationPreview.setProductId(type.getKey());
        Iterator<T> it = vMPortfolioRecommendationPreview.getManager().getActions().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((WizardAction) ((Pair) obj).getFirst()).getId(), vMPortfolioRecommendationPreview.getChangeProductActionId())) {
                break;
            }
        }
        Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> pair = (Pair) obj;
        if (pair != null) {
            portfolioPreviewComponent.getMInvokeAction().invoke(pair);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentActivity continueSetup$lambda$11(PortfolioPreviewComponent portfolioPreviewComponent) {
        FragmentActivity requireActivity = portfolioPreviewComponent.getPageFragment().requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        return requireActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void select(VMPortfolioPreview component, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        component.selectState(portfolioPreviewState);
        if (portfolioPreviewState == null) {
            return;
        }
        this.mNotifications.select(component, portfolioPreviewState);
        PortfolioPreviewComposition portfolioPreviewComposition = this.mComposition;
        ScreenPortfolioPreviewCompositionBinding portfolioPreviewComposition2 = this.binding.portfolioPreviewComposition;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewComposition2, "portfolioPreviewComposition");
        portfolioPreviewComposition.select(portfolioPreviewComposition2, portfolioPreviewState, new PortfolioPreviewComponent$select$1(this));
        PortfolioPreviewComponentsBreakdown portfolioPreviewComponentsBreakdown = this.mComponentsBreakdown;
        ScreenPortfolioPreviewComponentsBreakdownBinding portfolioComponentsBreakdown = this.binding.portfolioComponentsBreakdown;
        Intrinsics.checkNotNullExpressionValue(portfolioComponentsBreakdown, "portfolioComponentsBreakdown");
        portfolioPreviewComponentsBreakdown.select(portfolioComponentsBreakdown, portfolioPreviewState);
        PortfolioPreviewPerformance portfolioPreviewPerformance = this.mPerformance;
        ScreenPortfolioPreviewPerformanceBinding portfolioPreviewPerformance2 = this.binding.portfolioPreviewPerformance;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewPerformance2, "portfolioPreviewPerformance");
        portfolioPreviewPerformance.select(portfolioPreviewPerformance2, component, portfolioPreviewState, new PortfolioPreviewComponent$select$2(this));
        PortfolioPreviewDetails portfolioPreviewDetails = this.mPortfolioPreviewDetails;
        ScreenPortfolioPreviewDetailsBinding portfolioPreviewDetails2 = this.binding.portfolioPreviewDetails;
        Intrinsics.checkNotNullExpressionValue(portfolioPreviewDetails2, "portfolioPreviewDetails");
        portfolioPreviewDetails.select(portfolioPreviewDetails2, portfolioPreviewState, new PortfolioPreviewComponent$select$3(this));
        PortfolioPreviewCostsAndCharges portfolioPreviewCostsAndCharges = this.mPortfolioPreviewCostsAndCharges;
        Intrinsics.checkNotNull(component, "null cannot be cast to non-null type com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview");
        portfolioPreviewCostsAndCharges.select((VMPortfolioRecommendationPreview) component);
    }

    /* compiled from: PortfolioPreviewComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \t2\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PortfolioPreviewComponent$PickerActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "Companion", "PickerFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PickerActivity extends MfAbsPinActivity {
        private static final String PARAM_TITLE = "PARAM_TITLE";
        private static Product sCurrentProduct;
        private static Function1<? super Product, Pair<String, String>> sGetProductLabels;
        private static Function1<? super Product, Unit> sOnProductSelected;
        private static List<? extends Product> sProducts;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: PortfolioPreviewComponent.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u001e\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e0\u00072\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082.¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e0\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PortfolioPreviewComponent$PickerActivity$Companion;", "", "<init>", "()V", "PARAM_TITLE", "", "sOnProductSelected", "Lkotlin/Function1;", "Lcom/moneyfarm/data/publicApi/Product;", "", "sCurrentProduct", "sProducts", "", "sGetProductLabels", "Lkotlin/Pair;", "launchForProduct", "context", "Landroid/content/Context;", "title", "currentItem", "items", "getLabels", "onItemSelected", "Mode", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* compiled from: PortfolioPreviewComponent.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PortfolioPreviewComponent$PickerActivity$Companion$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "Product", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Mode {
                private static final /* synthetic */ EnumEntries $ENTRIES;
                private static final /* synthetic */ Mode[] $VALUES;
                public static final Mode Product = new Mode("Product", 0);

                private static final /* synthetic */ Mode[] $values() {
                    return new Mode[]{Product};
                }

                public static EnumEntries<Mode> getEntries() {
                    return $ENTRIES;
                }

                public static Mode valueOf(String str) {
                    return (Mode) Enum.valueOf(Mode.class, str);
                }

                public static Mode[] values() {
                    return (Mode[]) $VALUES.clone();
                }

                static {
                    Mode[] $values = $values();
                    $VALUES = $values;
                    $ENTRIES = EnumEntriesKt.enumEntries($values);
                }

                private Mode(String str, int i) {
                }
            }

            public final void launchForProduct(Context context, String title, Product currentItem, List<? extends Product> items, Function1<? super Product, Pair<String, String>> getLabels, Function1<? super Product, Unit> onItemSelected) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(currentItem, "currentItem");
                Intrinsics.checkNotNullParameter(items, "items");
                Intrinsics.checkNotNullParameter(getLabels, "getLabels");
                Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
                PickerActivity.sCurrentProduct = currentItem;
                PickerActivity.sProducts = items;
                PickerActivity.sOnProductSelected = onItemSelected;
                PickerActivity.sGetProductLabels = getLabels;
                if (context != null) {
                    context.startActivity(new Intent(context, (Class<?>) PickerActivity.class).putExtra("PARAM_TITLE", title));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            int i = R.id.mainContent;
            PickerFragment.Companion companion = PickerFragment.INSTANCE;
            String stringExtra = getIntent().getStringExtra("PARAM_TITLE");
            if (stringExtra == null) {
                stringExtra = "";
            }
            beginTransaction.replace(i, companion.newInstance(stringExtra)).commitAllowingStateLoss();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
        public void onPause() {
            super.onPause();
            finish();
        }

        /* compiled from: PortfolioPreviewComponent.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PortfolioPreviewComponent$PickerActivity$PickerFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setupItems", "", MessageType.PAGE, "Lcom/moneyfarm/ui/ScreenFormPage;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class PickerFragment extends MfAbsFragment {

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            public static final int $stable = 8;

            /* compiled from: PortfolioPreviewComponent.kt */
            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PortfolioPreviewComponent$PickerActivity$PickerFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/wizard/components/PortfolioPreviewComponent$PickerActivity$PickerFragment;", "title", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final PickerFragment newInstance(String title) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Bundle bundle = new Bundle();
                    bundle.putString("PARAM_TITLE", title);
                    PickerFragment pickerFragment = new PickerFragment();
                    pickerFragment.setArguments(bundle);
                    return pickerFragment;
                }
            }

            @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
            public TrackableScreen getTrackableScreen() {
                return TrackableScreen.UnknownScreen;
            }

            @Override // androidx.fragment.app.Fragment
            public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                UiComponentScreenFormPageActivityBinding inflate = UiComponentScreenFormPageActivityBinding.inflate(inflater, container, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                LinearLayout root = inflate.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                onInflateView(root);
                PickerFragment pickerFragment = this;
                Bundle arguments = getArguments();
                MfAbsFragment.setupToolbar$default(pickerFragment, arguments != null ? arguments.getString("PARAM_TITLE") : null, false, 2, null);
                inflate.page.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17854getWizardComponentPortfolioPreviewGIASelectTypeJxLJQgU(), new MfSParam[0]));
                ButtonSimple.setText$default(inflate.btnConfirm, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17626getWizardCommonConfirmJxLJQgU(), new MfSParam[0]), false, 2, null);
                inflate.btnConfirm.setVisibility(0);
                inflate.btnConfirm.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent$PickerActivity$PickerFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PortfolioPreviewComponent.PickerActivity.PickerFragment.onCreateView$lambda$0(PortfolioPreviewComponent.PickerActivity.PickerFragment.this, view);
                    }
                });
                ScreenFormPage page = inflate.page;
                Intrinsics.checkNotNullExpressionValue(page, "page");
                setupItems(page);
                LinearLayout root2 = inflate.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                return root2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void onCreateView$lambda$0(PickerFragment pickerFragment, View view) {
                Function1 function1 = PickerActivity.sOnProductSelected;
                Product product = null;
                if (function1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sOnProductSelected");
                    function1 = null;
                }
                Product product2 = PickerActivity.sCurrentProduct;
                if (product2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sCurrentProduct");
                } else {
                    product = product2;
                }
                function1.invoke(product);
                FragmentActivity activity = pickerFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }

            private static final void setupItems$refresh(List<? extends Pair<? extends Product, CellFormItemSelectionDetailed>> list) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    CellFormItemSelectionDetailed cellFormItemSelectionDetailed = (CellFormItemSelectionDetailed) pair.getSecond();
                    Product product = PickerActivity.sCurrentProduct;
                    if (product == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sCurrentProduct");
                        product = null;
                    }
                    cellFormItemSelectionDetailed.showRadioButton(product == pair.getFirst());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [com.moneyfarm.ui.CellFormItem, T] */
            private final void setupItems(ScreenFormPage page) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                page.removeAllCells();
                final ArrayList arrayList = new ArrayList();
                List list = PickerActivity.sProducts;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sProducts");
                    list = null;
                }
                Iterator it = list.iterator();
                while (true) {
                    boolean z = true;
                    if (it.hasNext()) {
                        final Product product = (Product) it.next();
                        CellFormItem addCell$default = ScreenFormPage.addCell$default(page, this, CellFormItemType.Selection, null, null, null, 0, null, 124, null);
                        Intrinsics.checkNotNull(addCell$default, "null cannot be cast to non-null type com.moneyfarm.ui.CellFormItemSelectionDetailed");
                        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = (CellFormItemSelectionDetailed) addCell$default;
                        Function1 function1 = PickerActivity.sGetProductLabels;
                        if (function1 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sGetProductLabels");
                            function1 = null;
                        }
                        cellFormItemSelectionDetailed.setText((CharSequence) ((Pair) function1.invoke(product)).getFirst());
                        cellFormItemSelectionDetailed.collapseTopIfEmpty(true);
                        CellFormItemSelectionDetailed cellFormItemSelectionDetailed2 = cellFormItemSelectionDetailed;
                        CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed2, true, false, false, 6, null);
                        CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed2, true, true, false, 4, null);
                        Product product2 = PickerActivity.sCurrentProduct;
                        if (product2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sCurrentProduct");
                            product2 = null;
                        }
                        if (product2 != product) {
                            z = false;
                        }
                        cellFormItemSelectionDetailed.showRadioButton(z);
                        cellFormItemSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PortfolioPreviewComponent$PickerActivity$PickerFragment$$ExternalSyntheticLambda1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                PortfolioPreviewComponent.PickerActivity.PickerFragment.setupItems$lambda$3$lambda$2(Product.this, arrayList, objectRef, view);
                            }
                        });
                        arrayList.add(TuplesKt.to(product, cellFormItemSelectionDetailed));
                    } else {
                        objectRef.element = ScreenFormPage.addCell$default(page, this, CellFormItemType.Empty, null, null, null, 0, null, 124, null);
                        ((CellFormItem) objectRef.element).collapseTopIfEmpty(true);
                        setupItems$setCaption((CellFormItem) objectRef.element);
                        return;
                    }
                }
            }

            private static final void setupItems$setCaption(CellFormItem cellFormItem) {
                if (cellFormItem != null) {
                    Function1 function1 = PickerActivity.sGetProductLabels;
                    Product product = null;
                    if (function1 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sGetProductLabels");
                        function1 = null;
                    }
                    Product product2 = PickerActivity.sCurrentProduct;
                    if (product2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sCurrentProduct");
                    } else {
                        product = product2;
                    }
                    cellFormItem.setAssistiveText((CharSequence) ((Pair) function1.invoke(product)).getSecond());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public static final void setupItems$lambda$3$lambda$2(Product product, List list, Ref.ObjectRef objectRef, View view) {
                Companion companion = PickerActivity.INSTANCE;
                PickerActivity.sCurrentProduct = product;
                setupItems$refresh(list);
                setupItems$setCaption((CellFormItem) objectRef.element);
            }
        }
    }

    public final double getValueMean(long year) {
        return this.mPerformance.getValueMean(year);
    }

    public final double getValueInvested(long year) {
        return this.mPerformance.getValueInvested(year);
    }

    public final double getValuePerc0025(long year) {
        return this.mPerformance.getValuePerc0025(year);
    }

    public final double getValuePerc0275(long year) {
        return this.mPerformance.getValuePerc0275(year);
    }

    public final double getValuePerc0725(long year) {
        return this.mPerformance.getValuePerc0725(year);
    }

    public final double getValuePerc0975(long year) {
        return this.mPerformance.getValuePerc0975(year);
    }
}
