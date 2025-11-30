package com.moneyfarm.sections.certificates.sell.about;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.AbsGsProductFragment;
import com.moneyfarm.sections.certificates.sell.SharedComposable;
import com.moneyfarm.sections.certificates.sell.about.ProductSellAboutViewModel;
import com.moneyfarm.sections.certificates.sell.about.models.AboutState;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductSellConfirmationFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/about/ProductSellConfirmationFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "productReportViewModel", "Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel;", "getProductReportViewModel", "()Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel;", "productReportViewModel$delegate", "Lkotlin/Lazy;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/certificates/sell/about/models/AboutState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSellConfirmationFragment extends AbsGsProductFragment {
    public static final int $stable = 8;

    /* renamed from: productReportViewModel$delegate, reason: from kotlin metadata */
    private final Lazy productReportViewModel;
    private final boolean showContactUsIcon;

    public ProductSellConfirmationFragment() {
        final ProductSellConfirmationFragment productSellConfirmationFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder productReportViewModel_delegate$lambda$0;
                productReportViewModel_delegate$lambda$0 = ProductSellConfirmationFragment.productReportViewModel_delegate$lambda$0(ProductSellConfirmationFragment.this);
                return productReportViewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.productReportViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductSellAboutViewModel>() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.certificates.sell.about.ProductSellAboutViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductSellAboutViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductSellAboutViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    private final ProductSellAboutViewModel getProductReportViewModel() {
        return (ProductSellAboutViewModel) this.productReportViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder productReportViewModel_delegate$lambda$0(ProductSellConfirmationFragment productSellConfirmationFragment) {
        Intrinsics.checkNotNull(productSellConfirmationFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.certificates.GsRoute>");
        return ParametersHolderKt.parametersOf(productSellConfirmationFragment, productSellConfirmationFragment.getArguments());
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment
    public boolean getShowContactUsIcon() {
        return this.showContactUsIcon;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13229getCertificateSellPageTitleJxLJQgU(), new MfSParam[0]));
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(2147052439, true, new Function2() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$10;
                onViewCreated$lambda$10 = ProductSellConfirmationFragment.onViewCreated$lambda$10(ProductSellConfirmationFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$10;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10(final ProductSellConfirmationFragment productSellConfirmationFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C43@1994L1400,43@1979L1415:ProductSellConfirmationFragment.kt#pcvi94");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2147052439, i, -1, "com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment.onViewCreated.<anonymous> (ProductSellConfirmationFragment.kt:43)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-374421861, true, new Function2() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$10$lambda$9;
                    onViewCreated$lambda$10$lambda$9 = ProductSellConfirmationFragment.onViewCreated$lambda$10$lambda$9(ProductSellConfirmationFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9(final ProductSellConfirmationFragment productSellConfirmationFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@2028L1352,44@2012L1368:ProductSellConfirmationFragment.kt#pcvi94");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-374421861, i, -1, "com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment.onViewCreated.<anonymous>.<anonymous> (ProductSellConfirmationFragment.kt:44)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(240487355, true, new Function2() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$10$lambda$9$lambda$8;
                    onViewCreated$lambda$10$lambda$9$lambda$8 = ProductSellConfirmationFragment.onViewCreated$lambda$10$lambda$9$lambda$8(ProductSellConfirmationFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$10$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8(final ProductSellConfirmationFragment productSellConfirmationFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C45@2104L16,46@2164L7,48@2244L415,48@2193L466,63@2940L422,58@2698L664:ProductSellConfirmationFragment.kt#pcvi94");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(240487355, i, -1, "com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (ProductSellConfirmationFragment.kt:45)");
            }
            final State collectAsState = SnapshotStateKt.collectAsState(productSellConfirmationFragment.getProductReportViewModel().getConfirmationState(), null, composer, 0, 1);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            Flow<ProductSellAboutViewModel.SideEffect> sideEffectFlow = productSellConfirmationFragment.getProductReportViewModel().getSideEffectFlow();
            ComposerKt.sourceInformationMarkerStart(composer, -819878502, "CC(remember):ProductSellConfirmationFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(productSellConfirmationFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3;
                        onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3 = ProductSellConfirmationFragment.onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3(ProductSellConfirmationFragment.this, (ProductSellAboutViewModel.SideEffect) obj);
                        return onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DSExtensionsKt.SingleEvent(sideEffectFlow, null, (Function1) rememberedValue, composer, 0, 2);
            SharedComposable.INSTANCE.AboutPage(onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2(collectAsState).getTitle(), onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2(collectAsState).getMarkdown(), onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2(collectAsState).getPrimaryCta(), onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2(collectAsState).getSecondaryCta(), null, ComposableLambdaKt.rememberComposableLambda(372349919, true, new Function3() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7;
                    onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7 = ProductSellConfirmationFragment.onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7(SmithersContext.this, productSellConfirmationFragment, collectAsState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 1769472, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3(ProductSellConfirmationFragment productSellConfirmationFragment, ProductSellAboutViewModel.SideEffect state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof ProductSellAboutViewModel.SideEffect.Finish) {
            productSellConfirmationFragment.finishActivity();
        } else if (!(state instanceof ProductSellAboutViewModel.SideEffect.BookACall) && !Intrinsics.areEqual(state, ProductSellAboutViewModel.SideEffect.None.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7(SmithersContext smithersContext, final ProductSellConfirmationFragment productSellConfirmationFragment, final State state, ColumnScope AboutPage, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AboutPage, "$this$AboutPage");
        ComposerKt.sourceInformation(composer, "C67@3233L81,64@2966L374:ProductSellConfirmationFragment.kt#pcvi94");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(372349919, i, -1, "com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductSellConfirmationFragment.kt:64)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13216getCertificateSellPagePreSellCheckboxJxLJQgU(), new MfSParam[0]);
            CheckboxState checkboxState = onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2(state).isCheckboxChecked() ? CheckboxState.Filled : CheckboxState.Empty;
            ComposerKt.sourceInformationMarkerStart(composer, 1345996048, "CC(remember):ProductSellConfirmationFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(productSellConfirmationFragment) | composer.changed(state);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellConfirmationFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = ProductSellConfirmationFragment.onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(ProductSellConfirmationFragment.this, state);
                        return onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.Checkbox(mo10998smithersCeaDx_A, (Function0) rememberedValue, null, false, null, checkboxState, composer, 0, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(ProductSellConfirmationFragment productSellConfirmationFragment, State state) {
        productSellConfirmationFragment.getProductReportViewModel().onChangeConfirmationCheckbox(!onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2(state).isCheckboxChecked());
        return Unit.INSTANCE;
    }

    private static final AboutState onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2(State<AboutState> state) {
        return state.getValue();
    }
}
