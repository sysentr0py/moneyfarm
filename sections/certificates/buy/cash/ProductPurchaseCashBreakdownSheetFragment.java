package com.moneyfarm.sections.certificates.buy.cash;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavArgsLazy;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.trading.model.TradingRulesUIModel;
import com.moneyfarm.sections.instrument.trading.tradingRulesInfo.TradingRulesInfoSheetContentKt;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductPurchaseCashBreakdownSheetFragment.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010!\u001a\u00020\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/cash/ProductPurchaseCashBreakdownSheetFragment;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "args", "Lcom/moneyfarm/sections/certificates/buy/cash/ProductPurchaseCashBreakdownSheetFragmentArgs;", "getArgs", "()Lcom/moneyfarm/sections/certificates/buy/cash/ProductPurchaseCashBreakdownSheetFragmentArgs;", "args$delegate", "Landroidx/navigation/NavArgsLazy;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/moneyfarm/sections/certificates/buy/cash/ProductPurchaseCashBreakdownSheetViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/certificates/buy/cash/ProductPurchaseCashBreakdownSheetViewModel;", "viewModel$delegate", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "onCreateDialog", "Landroid/app/Dialog;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductPurchaseCashBreakdownSheetFragment extends MfBottomSheetFragment {
    public static final int $stable = 8;

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    private final NavArgsLazy args;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductPurchaseCashBreakdownSheetFragment() {
        final ProductPurchaseCashBreakdownSheetFragment productPurchaseCashBreakdownSheetFragment = this;
        this.args = new NavArgsLazy(Reflection.getOrCreateKotlinClass(ProductPurchaseCashBreakdownSheetFragmentArgs.class), new Function0<Bundle>() { // from class: com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment$special$$inlined$navArgs$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Bundle invoke() {
                Bundle arguments = Fragment.this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + Fragment.this + " has null arguments");
            }
        });
        final ProductPurchaseCashBreakdownSheetFragment productPurchaseCashBreakdownSheetFragment2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = productPurchaseCashBreakdownSheetFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.NONE;
        final Qualifier qualifier2 = null;
        final Function0 function02 = null;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<ProductPurchaseCashBreakdownSheetViewModel>() { // from class: com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductPurchaseCashBreakdownSheetViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier3 = qualifier2;
                Function0 function03 = function0;
                Function0 function04 = objArr2;
                Function0 function05 = function02;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function03.invoke()).getViewModelStore();
                if (function04 == null || (defaultViewModelCreationExtras = (CreationExtras) function04.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductPurchaseCashBreakdownSheetViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier3, AndroidKoinScopeExtKt.getKoinScope(fragment), function05, 4, null);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ProductPurchaseCashBreakdownSheetFragmentArgs getArgs() {
        return (ProductPurchaseCashBreakdownSheetFragmentArgs) this.args.getValue();
    }

    private final AppRouter getAppRouter() {
        return (AppRouter) this.appRouter.getValue();
    }

    private final ProductPurchaseCashBreakdownSheetViewModel getViewModel() {
        return (ProductPurchaseCashBreakdownSheetViewModel) this.viewModel.getValue();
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

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1817143509, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$6;
                onViewCreated$lambda$6 = ProductPurchaseCashBreakdownSheetFragment.onViewCreated$lambda$6(ProductPurchaseCashBreakdownSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$6;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6(final ProductPurchaseCashBreakdownSheetFragment productPurchaseCashBreakdownSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C33@1587L575,33@1572L590:ProductPurchaseCashBreakdownSheetFragment.kt#j3391u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1817143509, i, -1, "com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment.onViewCreated.<anonymous> (ProductPurchaseCashBreakdownSheetFragment.kt:33)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1584482001, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$6$lambda$5;
                    onViewCreated$lambda$6$lambda$5 = ProductPurchaseCashBreakdownSheetFragment.onViewCreated$lambda$6$lambda$5(ProductPurchaseCashBreakdownSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onViewCreated$lambda$6$lambda$5(final ProductPurchaseCashBreakdownSheetFragment productPurchaseCashBreakdownSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C34@1621L527,34@1605L543:ProductPurchaseCashBreakdownSheetFragment.kt#j3391u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1584482001, i, -1, "com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment.onViewCreated.<anonymous>.<anonymous> (ProductPurchaseCashBreakdownSheetFragment.kt:34)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-80054705, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$6$lambda$5$lambda$4;
                    onViewCreated$lambda$6$lambda$5$lambda$4 = ProductPurchaseCashBreakdownSheetFragment.onViewCreated$lambda$6$lambda$5$lambda$4(ProductPurchaseCashBreakdownSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5$lambda$4(final ProductPurchaseCashBreakdownSheetFragment productPurchaseCashBreakdownSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1840L233,45@2099L9,35@1643L487:ProductPurchaseCashBreakdownSheetFragment.kt#j3391u");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-80054705, i, -1, "com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (ProductPurchaseCashBreakdownSheetFragment.kt:35)");
            }
            TradingRulesUIModel.Detailed tradingRulesModel = productPurchaseCashBreakdownSheetFragment.getArgs().getTradingRulesModel();
            Intrinsics.checkNotNullExpressionValue(tradingRulesModel, "getTradingRulesModel(...)");
            String instrumentName = productPurchaseCashBreakdownSheetFragment.getArgs().getInstrumentName();
            Intrinsics.checkNotNullExpressionValue(instrumentName, "getInstrumentName(...)");
            PlatformEntity userPlatform = productPurchaseCashBreakdownSheetFragment.getViewModel().userPlatform();
            ComposerKt.sourceInformationMarkerStart(composer, 376847064, "CC(remember):ProductPurchaseCashBreakdownSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(productPurchaseCashBreakdownSheetFragment) | composer.changedInstance(view);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.certificates.buy.cash.ProductPurchaseCashBreakdownSheetFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1;
                        onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1 = ProductPurchaseCashBreakdownSheetFragment.onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1(ProductPurchaseCashBreakdownSheetFragment.this, view);
                        return onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 376855128, "CC(remember):ProductPurchaseCashBreakdownSheetFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(productPurchaseCashBreakdownSheetFragment);
            ProductPurchaseCashBreakdownSheetFragment$onViewCreated$1$1$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new ProductPurchaseCashBreakdownSheetFragment$onViewCreated$1$1$1$2$1(productPurchaseCashBreakdownSheetFragment);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TradingRulesInfoSheetContentKt.TradingRulesInfoSheetContent(tradingRulesModel, instrumentName, userPlatform, function0, (Function0) ((KFunction) rememberedValue2), null, composer, 0, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$6$lambda$5$lambda$4$lambda$2$lambda$1(ProductPurchaseCashBreakdownSheetFragment productPurchaseCashBreakdownSheetFragment, View view) {
        AppRouter.navigateTo$default(productPurchaseCashBreakdownSheetFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.RouteToAddMoneyTopUp(productPurchaseCashBreakdownSheetFragment.getArgs().getPortfolioId(), null, null, null, null, null, 62, null), false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.ds.components.MfBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        BottomSheetDialog bottomSheetDialog = onCreateDialog instanceof BottomSheetDialog ? (BottomSheetDialog) onCreateDialog : null;
        if (bottomSheetDialog != null) {
            isNotAttached.disableCollapsedState(bottomSheetDialog);
        }
        return onCreateDialog;
    }
}
