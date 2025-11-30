package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.composable.LifeInsuranceCommon;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: LifeInsuranceContractConfirmFragment.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\b\u0007\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001b\u0010\u0005\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001d²\u0006\u0010\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001fX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConfirmFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConfirmViewModel;", "<init>", "()V", "viewModel", "getViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConfirmViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "Companion", "app_playStoreRelease", "uiState", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "checked", ""}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceContractConfirmFragment extends AbsLifeInsuranceStepFragment<LifeInsuranceContractConfirmViewModel> {

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public LifeInsuranceContractConfirmFragment() {
        final LifeInsuranceContractConfirmFragment lifeInsuranceContractConfirmFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder viewModel_delegate$lambda$0;
                viewModel_delegate$lambda$0 = LifeInsuranceContractConfirmFragment.viewModel_delegate$lambda$0(LifeInsuranceContractConfirmFragment.this);
                return viewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LifeInsuranceContractConfirmViewModel>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LifeInsuranceContractConfirmViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function02;
                Function0 function05 = function03;
                Function0 function06 = function0;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsuranceContractConfirmViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    public LifeInsuranceContractConfirmViewModel getViewModel() {
        return (LifeInsuranceContractConfirmViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder viewModel_delegate$lambda$0(LifeInsuranceContractConfirmFragment lifeInsuranceContractConfirmFragment) {
        return ParametersHolderKt.parametersOf(lifeInsuranceContractConfirmFragment.getArguments());
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14151getLifeInsuranceBreadcrumbsContractTitleJxLJQgU(), new MfSParam[0]);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1063664278, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$14;
                onViewCreated$lambda$14 = LifeInsuranceContractConfirmFragment.onViewCreated$lambda$14(LifeInsuranceContractConfirmFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$14;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14(final LifeInsuranceContractConfirmFragment lifeInsuranceContractConfirmFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@2232L1704,48@2217L1719:LifeInsuranceContractConfirmFragment.kt#ieftdf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1063664278, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment.onViewCreated.<anonymous> (LifeInsuranceContractConfirmFragment.kt:48)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(308347246, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$14$lambda$13;
                    onViewCreated$lambda$14$lambda$13 = LifeInsuranceContractConfirmFragment.onViewCreated$lambda$14$lambda$13(LifeInsuranceContractConfirmFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$14$lambda$13;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13(final LifeInsuranceContractConfirmFragment lifeInsuranceContractConfirmFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C49@2266L1656,49@2250L1672:LifeInsuranceContractConfirmFragment.kt#ieftdf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(308347246, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment.onViewCreated.<anonymous>.<anonymous> (LifeInsuranceContractConfirmFragment.kt:49)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-809890162, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$14$lambda$13$lambda$12;
                    onViewCreated$lambda$14$lambda$13$lambda$12 = LifeInsuranceContractConfirmFragment.onViewCreated$lambda$14$lambda$13$lambda$12(LifeInsuranceContractConfirmFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$14$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12(final LifeInsuranceContractConfirmFragment lifeInsuranceContractConfirmFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C50@2325L29,51@2412L29,53@2487L332,53@2463L356,64@3048L25,65@3120L330,71@3490L327,79@3856L26,61@2841L1063:LifeInsuranceContractConfirmFragment.kt#ieftdf");
        boolean z = true;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-809890162, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceContractConfirmFragment.kt:50)");
            }
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(lifeInsuranceContractConfirmFragment.getViewModel().getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(lifeInsuranceContractConfirmFragment.getViewModel().getCheckedFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            LiveDataResult<Unit> onViewCreated$lambda$14$lambda$13$lambda$12$lambda$2 = onViewCreated$lambda$14$lambda$13$lambda$12$lambda$2(collectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composer, -915357702, "CC(remember):LifeInsuranceContractConfirmFragment.kt#9igjgp");
            boolean changed = composer.changed(collectAsStateWithLifecycle) | composer.changedInstance(lifeInsuranceContractConfirmFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = (Function2) new LifeInsuranceContractConfirmFragment$onViewCreated$1$1$1$1$1(lifeInsuranceContractConfirmFragment, collectAsStateWithLifecycle, null);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(onViewCreated$lambda$14$lambda$13$lambda$12$lambda$2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 0);
            Companion companion = INSTANCE;
            if (!(onViewCreated$lambda$14$lambda$13$lambda$12$lambda$2(collectAsStateWithLifecycle) instanceof LiveDataResult.ErrorException) && !(onViewCreated$lambda$14$lambda$13$lambda$12$lambda$2(collectAsStateWithLifecycle) instanceof LiveDataResult.Failure)) {
                z = false;
            }
            boolean onViewCreated$lambda$14$lambda$13$lambda$12$lambda$3 = onViewCreated$lambda$14$lambda$13$lambda$12$lambda$3(collectAsStateWithLifecycle2);
            Object viewModel = lifeInsuranceContractConfirmFragment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -915340057, "CC(remember):LifeInsuranceContractConfirmFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(viewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = (KFunction) new LifeInsuranceContractConfirmFragment$onViewCreated$1$1$1$2$1(viewModel);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0<Unit> function0 = (Function0) ((KFunction) rememberedValue2);
            ComposerKt.sourceInformationMarkerStart(composer, -915337448, "CC(remember):LifeInsuranceContractConfirmFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(lifeInsuranceContractConfirmFragment) | composer.changedInstance(view);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7;
                        onViewCreated$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7 = LifeInsuranceContractConfirmFragment.onViewCreated$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(LifeInsuranceContractConfirmFragment.this, view);
                        return onViewCreated$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function0<Unit> function02 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -915325611, "CC(remember):LifeInsuranceContractConfirmFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(lifeInsuranceContractConfirmFragment) | composer.changedInstance(view);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$10$lambda$9;
                        onViewCreated$lambda$14$lambda$13$lambda$12$lambda$10$lambda$9 = LifeInsuranceContractConfirmFragment.onViewCreated$lambda$14$lambda$13$lambda$12$lambda$10$lambda$9(LifeInsuranceContractConfirmFragment.this, view);
                        return onViewCreated$lambda$14$lambda$13$lambda$12$lambda$10$lambda$9;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0<Unit> function03 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Object viewModel2 = lifeInsuranceContractConfirmFragment.getViewModel();
            ComposerKt.sourceInformationMarkerStart(composer, -915314200, "CC(remember):LifeInsuranceContractConfirmFragment.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(viewModel2);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = (KFunction) new LifeInsuranceContractConfirmFragment$onViewCreated$1$1$1$5$1(viewModel2);
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.PageContent(z, onViewCreated$lambda$14$lambda$13$lambda$12$lambda$3, function0, function02, function03, (Function0) ((KFunction) rememberedValue5), composer, 1572864);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(LifeInsuranceContractConfirmFragment lifeInsuranceContractConfirmFragment, View view) {
        LifeInsuranceEntity.Application application;
        String signatureUrl;
        LifeInsuranceEntity currentLifeInsuranceEntity = lifeInsuranceContractConfirmFragment.getParentViewModel().getCurrentLifeInsuranceEntity();
        if (currentLifeInsuranceEntity != null && (application = currentLifeInsuranceEntity.getApplication()) != null && (signatureUrl = application.getSignatureUrl()) != null) {
            lifeInsuranceContractConfirmFragment.trackEvent(new TrackableEvent.InsuranceSignatureSelected());
            CommonUtils.Companion companion = CommonUtils.INSTANCE;
            Context context = ((ComposeView) view).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CommonUtils.Companion.startUrlCustomTab$default(companion, context, signatureUrl, false, false, false, 0L, 60, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$10$lambda$9(LifeInsuranceContractConfirmFragment lifeInsuranceContractConfirmFragment, View view) {
        AppRouter.navigateTo$default(lifeInsuranceContractConfirmFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.LifeInsurance, null, null, false, 14, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* compiled from: LifeInsuranceContractConfirmFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\nH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConfirmFragment$Companion;", "", "<init>", "()V", "PageContent", "", "error", "", "checked", "onToggleCheck", "Lkotlin/Function0;", "onOpenContractSign", "onContactUs", "onContinue", "(ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$0(Companion companion, boolean z, boolean z2, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i, Composer composer, int i2) {
            companion.PageContent(z, z2, function0, function02, function03, function04, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        private Companion() {
        }

        public final void PageContent(final boolean z, final boolean z2, final Function0<Unit> onToggleCheck, final Function0<Unit> onOpenContractSign, final Function0<Unit> onContactUs, final Function0<Unit> onContinue, Composer composer, final int i) {
            boolean z3;
            int i2;
            boolean z4;
            Intrinsics.checkNotNullParameter(onToggleCheck, "onToggleCheck");
            Intrinsics.checkNotNullParameter(onOpenContractSign, "onOpenContractSign");
            Intrinsics.checkNotNullParameter(onContactUs, "onContactUs");
            Intrinsics.checkNotNullParameter(onContinue, "onContinue");
            Composer startRestartGroup = composer.startRestartGroup(432952399);
            ComposerKt.sourceInformation(startRestartGroup, "C(PageContent)N(error,checked,onToggleCheck,onOpenContractSign,onContactUs,onContinue)91@4224L7,93@4265L838:LifeInsuranceContractConfirmFragment.kt#ieftdf");
            if ((i & 6) == 0) {
                z3 = z;
                i2 = (startRestartGroup.changed(z3) ? 4 : 2) | i;
            } else {
                z3 = z;
                i2 = i;
            }
            if ((i & 48) == 0) {
                z4 = z2;
                i2 |= startRestartGroup.changed(z4) ? 32 : 16;
            } else {
                z4 = z2;
            }
            if ((i & 384) == 0) {
                i2 |= startRestartGroup.changedInstance(onToggleCheck) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i2 |= startRestartGroup.changedInstance(onOpenContractSign) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i2 |= startRestartGroup.changedInstance(onContactUs) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i2 |= startRestartGroup.changedInstance(onContinue) ? 131072 : 65536;
            }
            if (!startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(432952399, i2, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment.Companion.PageContent (LifeInsuranceContractConfirmFragment.kt:90)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                SmithersContext smithersContext = (SmithersContext) consume;
                int i3 = i2 << 15;
                LifeInsuranceCommon.INSTANCE.ExternalFormConfirmScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14174getLifeInsuranceOnboardingPageContractConfirmTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14171getLifeInsuranceOnboardingPageContractConfirmMarkdownJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14173x1809045c(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14172getLifeInsuranceOnboardingPageContractConfirmResumeCtaJxLJQgU(), new MfSParam[0]), z3, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14170x494968d2(), new MfSParam[0]), z4, onToggleCheck, onOpenContractSign, onContactUs, onContinue, null, startRestartGroup, ((i2 << 12) & 57344) | (i3 & 3670016) | (i3 & 29360128) | (i3 & 234881024) | (i3 & 1879048192), ((i2 >> 15) & 14) | 384, 2048);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConfirmFragment$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$0;
                        PageContent$lambda$0 = LifeInsuranceContractConfirmFragment.Companion.PageContent$lambda$0(LifeInsuranceContractConfirmFragment.Companion.this, z, z2, onToggleCheck, onOpenContractSign, onContactUs, onContinue, i, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$0;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveDataResult<Unit> onViewCreated$lambda$14$lambda$13$lambda$12$lambda$2(State<? extends LiveDataResult<Unit>> state) {
        return state.getValue();
    }

    private static final boolean onViewCreated$lambda$14$lambda$13$lambda$12$lambda$3(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
