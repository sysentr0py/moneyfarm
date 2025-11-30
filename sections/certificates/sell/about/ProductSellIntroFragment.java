package com.moneyfarm.sections.certificates.sell.about;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductSellIntroFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/about/ProductSellIntroFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "productReportViewModel", "Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel;", "getProductReportViewModel", "()Lcom/moneyfarm/sections/certificates/sell/about/ProductSellAboutViewModel;", "productReportViewModel$delegate", "Lkotlin/Lazy;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/certificates/sell/about/models/AboutState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSellIntroFragment extends AbsGsProductFragment {
    public static final int $stable = 8;

    /* renamed from: productReportViewModel$delegate, reason: from kotlin metadata */
    private final Lazy productReportViewModel;
    private final boolean showContactUsIcon;

    public ProductSellIntroFragment() {
        final ProductSellIntroFragment productSellIntroFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellIntroFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder productReportViewModel_delegate$lambda$0;
                productReportViewModel_delegate$lambda$0 = ProductSellIntroFragment.productReportViewModel_delegate$lambda$0(ProductSellIntroFragment.this);
                return productReportViewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellIntroFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.productReportViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductSellAboutViewModel>() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellIntroFragment$special$$inlined$viewModel$default$2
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
    public static final ParametersHolder productReportViewModel_delegate$lambda$0(ProductSellIntroFragment productSellIntroFragment) {
        Intrinsics.checkNotNull(productSellIntroFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.certificates.GsRoute>");
        return ParametersHolderKt.parametersOf(productSellIntroFragment, productSellIntroFragment.getArguments());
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
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(63139151, true, new Function2() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellIntroFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$6;
                onViewCreated$lambda$6 = ProductSellIntroFragment.onViewCreated$lambda$6(ProductSellIntroFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$6;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6(final ProductSellIntroFragment productSellIntroFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C41@1873L1107,41@1858L1122:ProductSellIntroFragment.kt#pcvi94");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(63139151, i, -1, "com.moneyfarm.sections.certificates.sell.about.ProductSellIntroFragment.onViewCreated.<anonymous> (ProductSellIntroFragment.kt:41)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-745889965, true, new Function2() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellIntroFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$6$lambda$5;
                    onViewCreated$lambda$6$lambda$5 = ProductSellIntroFragment.onViewCreated$lambda$6$lambda$5(ProductSellIntroFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5(final ProductSellIntroFragment productSellIntroFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C42@1942L16,43@2002L7,45@2078L632,45@2027L683,61@2745L221:ProductSellIntroFragment.kt#pcvi94");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745889965, i, -1, "com.moneyfarm.sections.certificates.sell.about.ProductSellIntroFragment.onViewCreated.<anonymous>.<anonymous> (ProductSellIntroFragment.kt:42)");
            }
            State collectAsState = SnapshotStateKt.collectAsState(productSellIntroFragment.getProductReportViewModel().getIntroStateFlow(), null, composer, 0, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Context context = (Context) consume;
            Flow<ProductSellAboutViewModel.SideEffect> sideEffectFlow = productSellIntroFragment.getProductReportViewModel().getSideEffectFlow();
            ComposerKt.sourceInformationMarkerStart(composer, 459289259, "CC(remember):ProductSellIntroFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(productSellIntroFragment) | composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.certificates.sell.about.ProductSellIntroFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$6$lambda$5$lambda$4$lambda$3;
                        onViewCreated$lambda$6$lambda$5$lambda$4$lambda$3 = ProductSellIntroFragment.onViewCreated$lambda$6$lambda$5$lambda$4$lambda$3(ProductSellIntroFragment.this, context, (ProductSellAboutViewModel.SideEffect) obj);
                        return onViewCreated$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DSExtensionsKt.SingleEvent(sideEffectFlow, null, (Function1) rememberedValue, composer, 0, 2);
            SharedComposable.INSTANCE.AboutPage(onViewCreated$lambda$6$lambda$5$lambda$2(collectAsState).getTitle(), onViewCreated$lambda$6$lambda$5$lambda$2(collectAsState).getMarkdown(), onViewCreated$lambda$6$lambda$5$lambda$2(collectAsState).getPrimaryCta(), onViewCreated$lambda$6$lambda$5$lambda$2(collectAsState).getSecondaryCta(), null, null, composer, 1572864, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5$lambda$4$lambda$3(ProductSellIntroFragment productSellIntroFragment, Context context, ProductSellAboutViewModel.SideEffect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (effect instanceof ProductSellAboutViewModel.SideEffect.BookACall) {
            AppRouter.navigateTo$default(productSellIntroFragment.getAppRouter(), context, new AppRoute.ModalRouteContactUs(null, null, null, false, 13, null), false, 4, null);
        } else if (effect instanceof ProductSellAboutViewModel.SideEffect.Finish) {
            productSellIntroFragment.finishActivity();
        } else if (!Intrinsics.areEqual(effect, ProductSellAboutViewModel.SideEffect.None.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    private static final AboutState onViewCreated$lambda$6$lambda$5$lambda$2(State<AboutState> state) {
        return state.getValue();
    }
}
