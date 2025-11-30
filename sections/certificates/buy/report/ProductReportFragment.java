package com.moneyfarm.sections.certificates.buy.report;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.AbsGsProductFragment;
import com.moneyfarm.sections.certificates.buy.report.models.ProductReportState;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: ProductReportFragment.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/report/ProductReportFragment;", "Lcom/moneyfarm/sections/certificates/AbsGsProductFragment;", "<init>", "()V", "productReportViewModel", "Lcom/moneyfarm/sections/certificates/buy/report/ProductReportViewModel;", "getProductReportViewModel", "()Lcom/moneyfarm/sections/certificates/buy/report/ProductReportViewModel;", "productReportViewModel$delegate", "Lkotlin/Lazy;", "showContactUsIcon", "", "getShowContactUsIcon", "()Z", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductReportFragment extends AbsGsProductFragment {

    @Deprecated
    public static final String PREVIEW_PDF_TEMP_FILENAME = "document-reader.pdf";

    /* renamed from: productReportViewModel$delegate, reason: from kotlin metadata */
    private final Lazy productReportViewModel;
    private final boolean showContactUsIcon;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ProductReportFragment() {
        final ProductReportFragment productReportFragment = this;
        final Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder productReportViewModel_delegate$lambda$0;
                productReportViewModel_delegate$lambda$0 = ProductReportFragment.productReportViewModel_delegate$lambda$0(ProductReportFragment.this);
                return productReportViewModel_delegate$lambda$0;
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function03 = null;
        this.productReportViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ProductReportViewModel>() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.certificates.buy.report.ProductReportViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ProductReportViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ProductReportViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
    }

    /* compiled from: ProductReportFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/report/ProductReportFragment$Companion;", "", "<init>", "()V", "PREVIEW_PDF_TEMP_FILENAME", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductReportViewModel getProductReportViewModel() {
        return (ProductReportViewModel) this.productReportViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder productReportViewModel_delegate$lambda$0(ProductReportFragment productReportFragment) {
        Intrinsics.checkNotNull(productReportFragment, "null cannot be cast to non-null type com.moneyfarm.navigation.routing.NavigationFlow<com.moneyfarm.sections.certificates.GsRoute>");
        return ParametersHolderKt.parametersOf(productReportFragment, productReportFragment.getArguments());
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
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return composeView;
    }

    @Override // com.moneyfarm.sections.certificates.AbsGsProductFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setToolbarTitle(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13166getCertificateBuyPageExAnteHeaderTitleJxLJQgU(), new MfSParam[0]));
        final File file = new File(view.getContext().getCacheDir(), PREVIEW_PDF_TEMP_FILENAME);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-22963224, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$13;
                onViewCreated$lambda$13 = ProductReportFragment.onViewCreated$lambda$13(ProductReportFragment.this, file, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$13;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13(final ProductReportFragment productReportFragment, final File file, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C74@3326L3193,74@3311L3208:ProductReportFragment.kt#mok9n7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-22963224, i, -1, "com.moneyfarm.sections.certificates.buy.report.ProductReportFragment.onViewCreated.<anonymous> (ProductReportFragment.kt:74)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(942121196, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$13$lambda$12;
                    onViewCreated$lambda$13$lambda$12 = ProductReportFragment.onViewCreated$lambda$13$lambda$12(ProductReportFragment.this, file, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12(final ProductReportFragment productReportFragment, final File file, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@3360L3145,75@3344L3161:ProductReportFragment.kt#mok9n7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(942121196, i, -1, "com.moneyfarm.sections.certificates.buy.report.ProductReportFragment.onViewCreated.<anonymous>.<anonymous> (ProductReportFragment.kt:75)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(2093757964, true, new Function2() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$13$lambda$12$lambda$11;
                    onViewCreated$lambda$13$lambda$12$lambda$11 = ProductReportFragment.onViewCreated$lambda$13$lambda$12$lambda$11(ProductReportFragment.this, file, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$13$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11(final ProductReportFragment productReportFragment, File file, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@3441L16,79@3550L196,79@3529L217,87@3937L69,87@3911L95:ProductReportFragment.kt#mok9n7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2093757964, i, -1, "com.moneyfarm.sections.certificates.buy.report.ProductReportFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (ProductReportFragment.kt:76)");
            }
            final State collectAsState = SnapshotStateKt.collectAsState(productReportFragment.getProductReportViewModel().getProductReportStateFlow(), null, composer, 0, 1);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2056715152, "CC(remember):ProductReportFragment.kt#9igjgp");
            boolean changed = composer.changed(collectAsState) | composer.changedInstance(productReportFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = (Function2) new ProductReportFragment$onViewCreated$1$1$1$1$1(productReportFragment, collectAsState, null);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 6);
            boolean z = onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(collectAsState).getPdfState() instanceof ProductReportState.PdfState.Loading;
            Boolean valueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(composer, 2056727409, "CC(remember):ProductReportFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(productReportFragment) | composer.changed(z);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = (Function2) new ProductReportFragment$onViewCreated$1$1$1$2$1(productReportFragment, z, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, composer, 0);
            ProductReportState.PdfState pdfState = onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(collectAsState).getPdfState();
            if (pdfState instanceof ProductReportState.PdfState.Failed) {
                composer.startReplaceGroup(-665706458);
                ComposerKt.sourceInformation(composer, "94@4222L7,96@4259L700");
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                SmithersContext smithersContext = (SmithersContext) consume;
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]), ((ProductReportState.PdfState.Failed) pdfState).getRetryCallback(), 1, null), PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0, composer, EmptyStateData.Error.$stable, 4);
                composer.endReplaceGroup();
            } else {
                if (!Intrinsics.areEqual(pdfState, ProductReportState.PdfState.Loading.INSTANCE) && !Intrinsics.areEqual(pdfState, ProductReportState.PdfState.None.INSTANCE) && !(pdfState instanceof ProductReportState.PdfState.Ready)) {
                    composer.startReplaceGroup(2056733858);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-664698617);
                ComposerKt.sourceInformation(composer, "115@5390L630,126@6073L68,127@6192L43,112@5200L1239");
                String productName = onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(collectAsState).getProductName();
                boolean isChecked = onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(collectAsState).isChecked();
                File file2 = onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(collectAsState).getPdfState() instanceof ProductReportState.PdfState.Ready ? onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(collectAsState).getFile() : null;
                ComposerKt.sourceInformationMarkerStart(composer, 2056774466, "CC(remember):ProductReportFragment.kt#9igjgp");
                boolean changed2 = composer.changed(collectAsState) | composer.changedInstance(view);
                Object rememberedValue3 = composer.rememberedValue();
                if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$6$lambda$5;
                            onViewCreated$lambda$13$lambda$12$lambda$11$lambda$6$lambda$5 = ProductReportFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$6$lambda$5(view, collectAsState);
                            return onViewCreated$lambda$13$lambda$12$lambda$11$lambda$6$lambda$5;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                Function0 function0 = (Function0) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 2056795760, "CC(remember):ProductReportFragment.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(productReportFragment);
                Object rememberedValue4 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7;
                            onViewCreated$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7 = ProductReportFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7(ProductReportFragment.this, ((Boolean) obj).booleanValue());
                            return onViewCreated$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                Function1 function1 = (Function1) rememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 2056799543, "CC(remember):ProductReportFragment.kt#9igjgp");
                boolean changedInstance3 = composer.changedInstance(productReportFragment);
                Object rememberedValue5 = composer.rememberedValue();
                if (changedInstance3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.certificates.buy.report.ProductReportFragment$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9;
                            onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9 = ProductReportFragment.onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(ProductReportFragment.this);
                            return onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ProductReportFragmentKt.ReportScreen(productName, isChecked, file2, file, function0, function1, (Function0) rememberedValue5, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$6$lambda$5(View view, State state) {
        File file;
        if ((onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(state).getPdfState() instanceof ProductReportState.PdfState.Ready) && (file = onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(state).getFile()) != null && file.exists()) {
            CommonUtils.Companion companion = CommonUtils.INSTANCE;
            ComposeView composeView = (ComposeView) view;
            Context context = composeView.getContext();
            Context context2 = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            companion.startActivityPDF(context, isNotAttached.getFileProviderUri(context2, file));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7(ProductReportFragment productReportFragment, boolean z) {
        productReportFragment.getProductReportViewModel().onChangeCheckboxState(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(ProductReportFragment productReportFragment) {
        productReportFragment.getProductReportViewModel().onClickConfirm();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductReportState onViewCreated$lambda$13$lambda$12$lambda$11$lambda$2(State<ProductReportState> state) {
        return state.getValue();
    }
}
