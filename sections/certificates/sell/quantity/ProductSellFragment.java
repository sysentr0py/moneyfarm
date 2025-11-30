package com.moneyfarm.sections.certificates.sell.quantity;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.certificates.AbsGsProductFragment;
import com.moneyfarm.sections.certificates.sell.SharedComposable;
import com.moneyfarm.sections.certificates.sell.quantity.models.ProductSellState;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.InputNumericField;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.math.BigDecimal;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductSellFragment.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J9\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u001f2\u0014\u0010 \u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\u0004\u0012\u00020\u00190!H\u0003¢\u0006\u0002\u0010#J\u0015\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u0010'J\u0017\u0010(\u001a\u00020\u00192\b\u0010)\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0002\u0010'R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006*²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/quantity/ProductSellFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "productSellViewModel", "Lcom/moneyfarm/sections/certificates/sell/quantity/ProductSellViewModel;", "getProductSellViewModel", "()Lcom/moneyfarm/sections/certificates/sell/quantity/ProductSellViewModel;", "productSellViewModel$delegate", "Lkotlin/Lazy;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "SellScreen", "state", "Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState;", "onClickConfirm", "Lkotlin/Function0;", "onValueChange", "Lkotlin/Function1;", "Ljava/math/BigDecimal;", "(Lcom/moneyfarm/sections/certificates/sell/quantity/models/ProductSellState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "AlertMessage", "message", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "InfoText", "text", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSellFragment extends AbsGsProductFragment {
    public static final int $stable = 8;

    /* renamed from: productSellViewModel$delegate, reason: from kotlin metadata */
    private final Lazy productSellViewModel;
    private final boolean showContactUsIcon;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AlertMessage$lambda$22(ProductSellFragment productSellFragment, String str, int i, Composer composer, int i2) {
        productSellFragment.AlertMessage(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoText$lambda$23(ProductSellFragment productSellFragment, String str, int i, Composer composer, int i2) {
        productSellFragment.InfoText(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SellScreen$lambda$21(ProductSellFragment productSellFragment, ProductSellState productSellState, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        productSellFragment.SellScreen(productSellState, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public ProductSellFragment() {
        final ProductSellFragment productSellFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder productSellViewModel_delegate$lambda$0;
                productSellViewModel_delegate$lambda$0 = ProductSellFragment.productSellViewModel_delegate$lambda$0(ProductSellFragment.this);
                return productSellViewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.productSellViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductSellViewModel>() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.certificates.sell.quantity.ProductSellViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductSellViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductSellViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    private final ProductSellViewModel getProductSellViewModel() {
        return (ProductSellViewModel) this.productSellViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder productSellViewModel_delegate$lambda$0(ProductSellFragment productSellFragment) {
        Intrinsics.checkNotNull(productSellFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.certificates.GsRoute>");
        return ParametersHolderKt.parametersOf(productSellFragment, productSellFragment.getArguments());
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
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(181435623, true, new Function2() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$10;
                onViewCreated$lambda$10 = ProductSellFragment.onViewCreated$lambda$10(ProductSellFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$10;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10(final ProductSellFragment productSellFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@3219L456,69@3204L471:ProductSellFragment.kt#w52968");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(181435623, i, -1, "com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment.onViewCreated.<anonymous> (ProductSellFragment.kt:69)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(766756707, true, new Function2() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$10$lambda$9;
                    onViewCreated$lambda$10$lambda$9 = ProductSellFragment.onViewCreated$lambda$10$lambda$9(ProductSellFragment.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onViewCreated$lambda$10$lambda$9(final ProductSellFragment productSellFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@3253L408,70@3237L424:ProductSellFragment.kt#w52968");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(766756707, i, -1, "com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment.onViewCreated.<anonymous>.<anonymous> (ProductSellFragment.kt:70)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-443019709, true, new Function2() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$10$lambda$9$lambda$8;
                    onViewCreated$lambda$10$lambda$9$lambda$8 = ProductSellFragment.onViewCreated$lambda$10$lambda$9$lambda$8(ProductSellFragment.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8(final ProductSellFragment productSellFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3319L16:ProductSellFragment.kt#w52968");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-443019709, i, -1, "com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (ProductSellFragment.kt:71)");
            }
            ProductSellState onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2 = onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2(SnapshotStateKt.collectAsState(productSellFragment.getProductSellViewModel().getStateFlow(), null, composer, 0, 1));
            if (onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2 == null) {
                composer.startReplaceGroup(434468551);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(434468552);
                ComposerKt.sourceInformation(composer, "*76@3495L39,77@3561L60,74@3399L222");
                ComposerKt.sourceInformationMarkerStart(composer, -1547624085, "CC(remember):ProductSellFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(productSellFragment);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                            onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3 = ProductSellFragment.onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(ProductSellFragment.this);
                            return onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                Function0<Unit> function0 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, -1547621952, "CC(remember):ProductSellFragment.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(productSellFragment);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                            onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = ProductSellFragment.onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(ProductSellFragment.this, (BigDecimal) obj);
                            return onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                productSellFragment.SellScreen(onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2, function0, (Function1) rememberedValue2, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(ProductSellFragment productSellFragment) {
        productSellFragment.getProductSellViewModel().confirmOrder();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(ProductSellFragment productSellFragment, BigDecimal bigDecimal) {
        productSellFragment.getProductSellViewModel().onValueChange(bigDecimal);
        return Unit.INSTANCE;
    }

    private final void SellScreen(final ProductSellState productSellState, final Function0<Unit> function0, final Function1<? super BigDecimal, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-278838435);
        ComposerKt.sourceInformation(startRestartGroup, "C(SellScreen)N(state,onClickConfirm,onValueChange)86@3860L7,90@3960L6,92@4050L21,88@3877L2605:ProductSellFragment.kt#w52968");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(productSellState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(this) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-278838435, i2, -1, "com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment.SellScreen (ProductSellFragment.kt:85)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            Modifier scrollable$default = ScrollableKt.scrollable$default(SizeKt.fillMaxWidth$default(BackgroundKt.m646backgroundbw27NRU$default(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getPrimary().m12618getRegular0d7_KjU(), null, 2, null), 0.0f, 1, null), ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), Orientation.Vertical, false, false, null, null, 60, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, scrollable$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1371113899, "C99@4309L381,94@4119L571,109@4812L485,118@5324L231,107@4703L866,124@5582L890:ProductSellFragment.kt#w52968");
            CardSimpleKt.CardSimple(PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(383937781, true, new Function2() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SellScreen$lambda$20$lambda$11;
                    SellScreen$lambda$20$lambda$11 = ProductSellFragment.SellScreen$lambda$20$lambda$11(ProductSellState.this, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                    return SellScreen$lambda$20$lambda$11;
                }
            }, startRestartGroup, 54), startRestartGroup, 3120, 4);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -509939540, "CC(remember):ProductSellFragment.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(smithersContext);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        CellFormItemInputAmount SellScreen$lambda$20$lambda$14$lambda$13;
                        SellScreen$lambda$20$lambda$14$lambda$13 = ProductSellFragment.SellScreen$lambda$20$lambda$14$lambda$13(SmithersContext.this, (Context) obj);
                        return SellScreen$lambda$20$lambda$14$lambda$13;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function12 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -509923410, "CC(remember):ProductSellFragment.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(productSellState) | ((i2 & 896) == 256);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit SellScreen$lambda$20$lambda$17$lambda$16;
                        SellScreen$lambda$20$lambda$17$lambda$16 = ProductSellFragment.SellScreen$lambda$20$lambda$17$lambda$16(ProductSellState.this, function1, (CellFormItemInputAmount) obj);
                        return SellScreen$lambda$20$lambda$17$lambda$16;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            AndroidView_androidKt.AndroidView(function12, m1225paddingqDBjuR0$default, (Function1) rememberedValue2, startRestartGroup, 0, 0);
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1716223602, "C125@5654L35,126@5706L41,127@5764L151,128@5932L10,130@5977L12,131@6032L38,132@6087L371:ProductSellFragment.kt#w52968");
            String lotSize = productSellState.getInfo().getLotSize();
            int i3 = (i2 >> 6) & b.p;
            InfoText(lotSize, startRestartGroup, i3);
            InfoText(productSellState.getInfo().getMaximumToSell(), startRestartGroup, i3);
            InfoText(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13200getCertificateSellPageAmountInfoTotalJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, productSellState.getAmount(), false, null, 6, null))), startRestartGroup, i3);
            SpacersKt.Spacer16(startRestartGroup, 0);
            String errorMessage = productSellState.getInputState().getErrorMessage(startRestartGroup, 0);
            if (errorMessage == null) {
                startRestartGroup.startReplaceGroup(-1715913480);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-1715913479);
                ComposerKt.sourceInformation(startRestartGroup, "*130@5997L16");
                AlertMessage(errorMessage, startRestartGroup, i3);
                Unit unit = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13194getCertificateSellPageAmountCtaConfirmJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, Intrinsics.areEqual(productSellState.getInputState(), ProductSellState.InputState.Valid.INSTANCE), false, function0, startRestartGroup, (ButtonSimpleStyle.Primary.$stable << 6) | 48 | ((i2 << 21) & 234881024), 184);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SellScreen$lambda$21;
                    SellScreen$lambda$21 = ProductSellFragment.SellScreen$lambda$21(ProductSellFragment.this, productSellState, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SellScreen$lambda$21;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SellScreen$lambda$20$lambda$11(ProductSellState productSellState, SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C100@4344L332:ProductSellFragment.kt#w52968");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(383937781, i, -1, "com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment.SellScreen.<anonymous>.<anonymous> (ProductSellFragment.kt:100)");
            }
            SharedComposable.INSTANCE.TradingHeader(productSellState.getHeader().getLogoUrl(), productSellState.getHeader().getAssetType(), productSellState.getHeader().getName(), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13197getCertificateSellPageAmountHeaderPriceJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, productSellState.getHeader().getPrice())), null, composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CellFormItemInputAmount SellScreen$lambda$20$lambda$14$lambda$13(SmithersContext smithersContext, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CellFormItemInputAmount cellFormItemInputAmount = new CellFormItemInputAmount(context, null, 0, 6, null);
        cellFormItemInputAmount.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        cellFormItemInputAmount.setInput(InputNumericField.InputFieldSpec.Numeric.INSTANCE);
        cellFormItemInputAmount.setEditorActionNext(null);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputAmount, true, false, false, 6, null);
        cellFormItemInputAmount.setLabelText(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13201getCertificateSellPageAmountInputLabelJxLJQgU(), new MfSParam[0]));
        return cellFormItemInputAmount;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SellScreen$lambda$20$lambda$17$lambda$16(ProductSellState productSellState, final Function1 function1, final CellFormItemInputAmount view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.onTextChanged(null);
        BigDecimal valueOf = BigDecimal.valueOf(productSellState.getQuantity());
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        view.setValue(valueOf);
        view.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit SellScreen$lambda$20$lambda$17$lambda$16$lambda$15;
                SellScreen$lambda$20$lambda$17$lambda$16$lambda$15 = ProductSellFragment.SellScreen$lambda$20$lambda$17$lambda$16$lambda$15(Function1.this, view, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return SellScreen$lambda$20$lambda$17$lambda$16$lambda$15;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SellScreen$lambda$20$lambda$17$lambda$16$lambda$15(Function1 function1, CellFormItemInputAmount cellFormItemInputAmount, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "<unused var>");
        function1.invoke(cellFormItemInputAmount.getValueOrNull());
        return Unit.INSTANCE;
    }

    private final void AlertMessage(String str, Composer composer, final int i) {
        int i2;
        final String str2;
        Composer startRestartGroup = composer.startRestartGroup(-37486654);
        ComposerKt.sourceInformation(startRestartGroup, "C(AlertMessage)N(message)145@6562L158:ProductSellFragment.kt#w52968");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            str2 = str;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-37486654, i2, -1, "com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment.AlertMessage (ProductSellFragment.kt:144)");
            }
            str2 = str;
            AlertKt.Alert(null, str2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), AlertStyle.Error.INSTANCE, null, false, startRestartGroup, ((i2 << 3) & b.p) | 390 | (AlertStyle.Error.$stable << 9), 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AlertMessage$lambda$22;
                    AlertMessage$lambda$22 = ProductSellFragment.AlertMessage$lambda$22(ProductSellFragment.this, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AlertMessage$lambda$22;
                }
            });
        }
    }

    private final void InfoText(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1744568654);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoText)N(text):ProductSellFragment.kt#w52968");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1744568654, i2, -1, "com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment.InfoText (ProductSellFragment.kt:154)");
            }
            if (str != null) {
                startRestartGroup.startReplaceGroup(954562896);
                ComposerKt.sourceInformation(startRestartGroup, "158@6900L10,159@6957L6,156@6826L168");
                TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, i2 & 14, 0, 65530);
                composer2 = startRestartGroup;
            } else {
                composer2 = startRestartGroup;
                composer2.startReplaceGroup(947798448);
            }
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.certificates.sell.quantity.ProductSellFragment$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoText$lambda$23;
                    InfoText$lambda$23 = ProductSellFragment.InfoText$lambda$23(ProductSellFragment.this, str, i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoText$lambda$23;
                }
            });
        }
    }

    private static final ProductSellState onViewCreated$lambda$10$lambda$9$lambda$8$lambda$2(State<ProductSellState> state) {
        return state.getValue();
    }
}
