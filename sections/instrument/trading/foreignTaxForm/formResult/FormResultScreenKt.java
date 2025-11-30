package com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.ResultScreenContentKt;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.ForeignTaxFormActivity;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: FormResultScreen.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aC\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u000b\u001aQ\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0001¢\u0006\u0002\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00012\b\b\u0001\u0010\r\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010\u0016¨\u0006\u0017²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"FormResultScreen", "", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formResult/FormResultViewModel;", OnfidoLauncher.KEY_RESULT, "", "source", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;", "navigateBack", "Lkotlin/Function0;", "onClose", "(Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formResult/FormResultViewModel;ZLcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FormResultLayout", "state", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formResult/FormResultState;", "modifier", "Landroidx/compose/ui/Modifier;", "onRetry", "onContinue", "onDoItLater", "(Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formResult/FormResultState;Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/ForeignTaxFormActivity$ForeignTaxSource;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewResultLayout", "(Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formResult/FormResultState;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FormResultScreenKt {

    /* compiled from: FormResultScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ForeignTaxFormActivity.ForeignTaxSource.values().length];
            try {
                iArr[ForeignTaxFormActivity.ForeignTaxSource.FROM_REQUIRED_ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ForeignTaxFormActivity.ForeignTaxSource.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ForeignTaxFormActivity.ForeignTaxSource.FROM_GS_INSTRUMENT_PAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ForeignTaxFormActivity.ForeignTaxSource.FROM_INSTRUMENT_PAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormResultLayout$lambda$13(FormResultState formResultState, ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, Modifier modifier, Function0 function0, Function0 function02, Function0 function03, int i, int i2, Composer composer, int i3) {
        FormResultLayout(formResultState, foreignTaxSource, modifier, function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormResultScreen$lambda$5(FormResultViewModel formResultViewModel, boolean z, ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        FormResultScreen(formResultViewModel, z, foreignTaxSource, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewResultLayout$lambda$22(FormResultState formResultState, int i, Composer composer, int i2) {
        PreviewResultLayout(formResultState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b3, code lost:
    
        if ((r30 & 1) != 0) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FormResultScreen(FormResultViewModel formResultViewModel, final boolean z, final ForeignTaxFormActivity.ForeignTaxSource source, final Function0<Unit> navigateBack, final Function0<Unit> onClose, Composer composer, final int i, final int i2) {
        FormResultViewModel formResultViewModel2;
        int i3;
        final FormResultViewModel formResultViewModel3;
        int i4;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(navigateBack, "navigateBack");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer startRestartGroup = composer.startRestartGroup(134322740);
        ComposerKt.sourceInformation(startRestartGroup, "C(FormResultScreen)N(viewModel,result,source,navigateBack,onClose)35@1843L29,37@1897L2,37@1878L21,39@1953L42,39@1905L90,43@2001L163:FormResultScreen.kt#80d4jp");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                formResultViewModel2 = formResultViewModel;
                if (startRestartGroup.changedInstance(formResultViewModel2)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            } else {
                formResultViewModel2 = formResultViewModel;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            formResultViewModel2 = formResultViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(source.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateBack) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onClose) ? 16384 : 8192;
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "34@1678L15");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    startRestartGroup.startReplaceableGroup(-1614864554);
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(-924953623);
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(FormResultViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    formResultViewModel2 = (FormResultViewModel) resolveViewModel;
                    i3 &= -15;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(134322740, i3, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreen (FormResultScreen.kt:34)");
                }
                final FormResultViewModel formResultViewModel4 = formResultViewModel2;
                int i5 = i3;
                State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(formResultViewModel4.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
                startRestartGroup = startRestartGroup;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 235143382, "CC(remember):FormResultScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                BackHandlerKt.BackHandler(false, (Function0) rememberedValue, startRestartGroup, 54, 0);
                Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 235145214, "CC(remember):FormResultScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(formResultViewModel4) | ((i5 & b.p) == 32);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FormResultScreen$lambda$4$lambda$3;
                            FormResultScreen$lambda$4$lambda$3 = FormResultScreenKt.FormResultScreen$lambda$4$lambda$3(FormResultViewModel.this, z);
                            return FormResultScreen$lambda$4$lambda$3;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) rememberedValue2, startRestartGroup, 6, 2);
                FormResultLayout(FormResultScreen$lambda$0(collectAsStateWithLifecycle), source, null, navigateBack, onClose, onClose, startRestartGroup, ((i5 >> 3) & b.p) | (i5 & 7168) | (57344 & i5) | ((i5 << 3) & 458752), 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                formResultViewModel3 = formResultViewModel4;
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            formResultViewModel3 = formResultViewModel2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FormResultScreen$lambda$5;
                    FormResultScreen$lambda$5 = FormResultScreenKt.FormResultScreen$lambda$5(FormResultViewModel.this, z, source, navigateBack, onClose, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return FormResultScreen$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormResultScreen$lambda$4$lambda$3(FormResultViewModel formResultViewModel, boolean z) {
        formResultViewModel.loadData(z);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FormResultLayout(final FormResultState state, final ForeignTaxFormActivity.ForeignTaxSource source, Modifier modifier, final Function0<Unit> onRetry, final Function0<Unit> onContinue, final Function0<Unit> onDoItLater, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Intrinsics.checkNotNullParameter(onDoItLater, "onDoItLater");
        Composer startRestartGroup = composer.startRestartGroup(-558254662);
        ComposerKt.sourceInformation(startRestartGroup, "C(FormResultLayout)N(state,source,modifier,onRetry,onContinue,onDoItLater)61@2439L7,62@2451L3230:FormResultScreen.kt#80d4jp");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(state) : startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(source.ordinal()) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onRetry) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(onContinue) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(onDoItLater) ? 131072 : 65536;
            }
            if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-558254662, i3, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultLayout (FormResultScreen.kt:60)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, startRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int i5 = i3;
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2086449065, "C:FormResultScreen.kt#80d4jp");
                if (Intrinsics.areEqual(state, FormResultState.Loading.INSTANCE)) {
                    startRestartGroup.startReplaceGroup(625430559);
                    ComposerKt.sourceInformation(startRestartGroup, "68@2681L27");
                    ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, startRestartGroup, 0, 31);
                    startRestartGroup = startRestartGroup;
                    startRestartGroup.endReplaceGroup();
                    modifier4 = companion;
                } else {
                    Modifier modifier5 = companion;
                    if (Intrinsics.areEqual(state, FormResultState.Success.INSTANCE)) {
                        startRestartGroup.startReplaceGroup(625434067);
                        ComposerKt.sourceInformation(startRestartGroup, "71@2844L164,72@3037L354,80@3419L669,69@2748L1391");
                        modifier4 = modifier5;
                        ResultScreenContentKt.ResultScreenContent(ComposableSingletons$FormResultScreenKt.INSTANCE.m19564getLambda$1003654722$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(940317183, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit FormResultLayout$lambda$12$lambda$6;
                                FormResultLayout$lambda$12$lambda$6 = FormResultScreenKt.FormResultLayout$lambda$12$lambda$6(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                                return FormResultLayout$lambda$12$lambda$6;
                            }
                        }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1410678208, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit FormResultLayout$lambda$12$lambda$7;
                                FormResultLayout$lambda$12$lambda$7 = FormResultScreenKt.FormResultLayout$lambda$12$lambda$7(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                                return FormResultLayout$lambda$12$lambda$7;
                            }
                        }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2124665327, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit FormResultLayout$lambda$12$lambda$8;
                                FormResultLayout$lambda$12$lambda$8 = FormResultScreenKt.FormResultLayout$lambda$12$lambda$8(ForeignTaxFormActivity.ForeignTaxSource.this, smithersContext, onContinue, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return FormResultLayout$lambda$12$lambda$8;
                            }
                        }, startRestartGroup, 54), modifier4, startRestartGroup, (57344 & (i5 << 6)) | 3510, 0);
                        startRestartGroup.endReplaceGroup();
                    } else {
                        modifier4 = modifier5;
                        if (!Intrinsics.areEqual(state, FormResultState.Failed.INSTANCE)) {
                            startRestartGroup.startReplaceGroup(625431852);
                            startRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        startRestartGroup.startReplaceGroup(625479954);
                        ComposerKt.sourceInformation(startRestartGroup, "94@4268L156,95@4453L353,103@4834L780,92@4179L1486");
                        ResultScreenContentKt.ResultScreenContent(ComposableSingletons$FormResultScreenKt.INSTANCE.m19565getLambda$925533633$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(1018438272, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit FormResultLayout$lambda$12$lambda$9;
                                FormResultLayout$lambda$12$lambda$9 = FormResultScreenKt.FormResultLayout$lambda$12$lambda$9(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                                return FormResultLayout$lambda$12$lambda$9;
                            }
                        }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1332557119, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit FormResultLayout$lambda$12$lambda$10;
                                FormResultLayout$lambda$12$lambda$10 = FormResultScreenKt.FormResultLayout$lambda$12$lambda$10(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                                return FormResultLayout$lambda$12$lambda$10;
                            }
                        }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-2046544238, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit FormResultLayout$lambda$12$lambda$11;
                                FormResultLayout$lambda$12$lambda$11 = FormResultScreenKt.FormResultLayout$lambda$12$lambda$11(SmithersContext.this, onRetry, onDoItLater, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return FormResultLayout$lambda$12$lambda$11;
                            }
                        }, startRestartGroup, 54), modifier4, startRestartGroup, ((i5 << 6) & 57344) | 3510, 0);
                        startRestartGroup.endReplaceGroup();
                    }
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FormResultLayout$lambda$13;
                        FormResultLayout$lambda$13 = FormResultScreenKt.FormResultLayout$lambda$13(FormResultState.this, source, modifier3, onRetry, onContinue, onDoItLater, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return FormResultLayout$lambda$13;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormResultLayout$lambda$12$lambda$6(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@2942L10,71@2980L6,71@2846L160:FormResultScreen.kt#80d4jp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(940317183, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultLayout.<anonymous>.<anonymous> (FormResultScreen.kt:71)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13630getDocumentW8benFlowCompletedTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormResultLayout$lambda$12$lambda$7(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@3203L10,76@3268L6,73@3059L314:FormResultScreen.kt#80d4jp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1410678208, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultLayout.<anonymous>.<anonymous> (FormResultScreen.kt:73)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13629getDocumentW8benFlowCompletedDescriptionJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormResultLayout$lambda$12$lambda$8(ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource, SmithersContext smithersContext, Function0 function0, ColumnScope ResultScreenContent, Composer composer, int i) {
        String mo10998smithersCeaDx_A;
        Intrinsics.checkNotNullParameter(ResultScreenContent, "$this$ResultScreenContent");
        ComposerKt.sourceInformation(composer, "C87@3950L120:FormResultScreen.kt#80d4jp");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2124665327, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultLayout.<anonymous>.<anonymous> (FormResultScreen.kt:81)");
            }
            int i2 = WhenMappings.$EnumSwitchMapping$0[foreignTaxSource.ordinal()];
            if (i2 == 1) {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13905getGenericCtaGoToDashboardJxLJQgU(), new MfSParam[0]);
            } else {
                if (i2 != 2 && i2 != 3 && i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, false, false, function0, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormResultLayout$lambda$12$lambda$9(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@4358L10,94@4396L6,94@4270L152:FormResultScreen.kt#80d4jp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1018438272, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultLayout.<anonymous>.<anonymous> (FormResultScreen.kt:94)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13642getDocumentW8benFlowRejectedTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormResultLayout$lambda$12$lambda$10(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@4618L10,99@4683L6,96@4475L313:FormResultScreen.kt#80d4jp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1332557119, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultLayout.<anonymous>.<anonymous> (FormResultScreen.kt:96)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13640getDocumentW8benFlowRejectedDescriptionJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65018);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormResultLayout$lambda$12$lambda$11(SmithersContext smithersContext, Function0 function0, Function0 function02, ColumnScope ResultScreenContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ResultScreenContent, "$this$ResultScreenContent");
        ComposerKt.sourceInformation(composer, "C104@4856L156,105@5033L169,110@5486L10,111@5551L6,106@5223L373:FormResultScreen.kt#80d4jp");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2046544238, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultLayout.<anonymous>.<anonymous> (FormResultScreen.kt:104)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13914getGenericCtaTryAgainJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, false, false, function0, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13636getDocumentW8benFlowCtaLaterJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function02, composer, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13641getDocumentW8benFlowRejectedDisclaimerJxLJQgU(), new MfSParam[0]), fillMaxWidth$default, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 48, 0, 65016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void PreviewResultLayout(@PreviewParameter(provider = FormResultStateProvider.class) final FormResultState formResultState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(32765209);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewResultLayout)N(state)124@5947L301,124@5932L316:FormResultScreen.kt#80d4jp");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(formResultState) : startRestartGroup.changedInstance(formResultState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(32765209, i2, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.PreviewResultLayout (FormResultScreen.kt:123)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2098306787, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewResultLayout$lambda$21;
                    PreviewResultLayout$lambda$21 = FormResultScreenKt.PreviewResultLayout$lambda$21(FormResultState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewResultLayout$lambda$21;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewResultLayout$lambda$22;
                    PreviewResultLayout$lambda$22 = FormResultScreenKt.PreviewResultLayout$lambda$22(FormResultState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewResultLayout$lambda$22;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewResultLayout$lambda$21(final FormResultState formResultState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C125@5973L269,125@5957L285:FormResultScreen.kt#80d4jp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2098306787, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.PreviewResultLayout.<anonymous> (FormResultScreen.kt:125)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1984106947, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewResultLayout$lambda$21$lambda$20;
                    PreviewResultLayout$lambda$21$lambda$20 = FormResultScreenKt.PreviewResultLayout$lambda$21$lambda$20(FormResultState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewResultLayout$lambda$21$lambda$20;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewResultLayout$lambda$21$lambda$20(FormResultState formResultState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C129@6149L2,130@6182L2,131@6216L2,126@5987L245:FormResultScreen.kt#80d4jp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1984106947, i, -1, "com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.PreviewResultLayout.<anonymous>.<anonymous> (FormResultScreen.kt:126)");
            }
            ForeignTaxFormActivity.ForeignTaxSource foreignTaxSource = ForeignTaxFormActivity.ForeignTaxSource.FROM_INSTRUMENT_PAGE;
            ComposerKt.sourceInformationMarkerStart(composer, 238708991, "CC(remember):FormResultScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 238710047, "CC(remember):FormResultScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 238711135, "CC(remember):FormResultScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.foreignTaxForm.formResult.FormResultScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormResultLayout(formResultState, foreignTaxSource, null, function0, function02, (Function0) rememberedValue3, composer, 224304, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final FormResultState FormResultScreen$lambda$0(State<? extends FormResultState> state) {
        return state.getValue();
    }
}
