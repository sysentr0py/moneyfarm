package com.moneyfarm.sections.instrument.trading.etnForm;

import android.content.Context;
import android.os.Message;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.etnForm.EtnFormState;
import kotlin.Metadata;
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

/* compiled from: EtnFormScreen.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\u001a/\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a-\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00012\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0003¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"EtnFormScreen", "", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/moneyfarm/sections/instrument/trading/etnForm/EtnFormViewModel;", "onClose", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/trading/etnForm/EtnFormViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "EtnFormLayout", "state", "Lcom/moneyfarm/sections/instrument/trading/etnForm/EtnFormState;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/trading/etnForm/EtnFormState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewEtnFormLayout", "(Lcom/moneyfarm/sections/instrument/trading/etnForm/EtnFormState;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "isLoading", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EtnFormScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EtnFormLayout$lambda$15(Modifier modifier, EtnFormState etnFormState, Function0 function0, int i, int i2, Composer composer, int i3) {
        EtnFormLayout(modifier, etnFormState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EtnFormScreen$lambda$1(Modifier modifier, EtnFormViewModel etnFormViewModel, Function0 function0, int i, int i2, Composer composer, int i3) {
        EtnFormScreen(modifier, etnFormViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewEtnFormLayout$lambda$19(EtnFormState etnFormState, int i, Composer composer, int i2) {
        PreviewEtnFormLayout(etnFormState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void EtnFormScreen(Modifier modifier, EtnFormViewModel etnFormViewModel, final Function0<Unit> onClose, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        EtnFormViewModel etnFormViewModel2;
        final Modifier modifier3;
        final EtnFormViewModel etnFormViewModel3;
        Modifier modifier4;
        EtnFormViewModel etnFormViewModel4;
        int i4;
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer startRestartGroup = composer.startRestartGroup(-2137566058);
        ComposerKt.sourceInformation(startRestartGroup, "C(EtnFormScreen)N(modifier,viewModel,onClose)44@1986L29,45@2020L63:EtnFormScreen.kt#etqdh2");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                etnFormViewModel2 = etnFormViewModel;
                if (startRestartGroup.changedInstance(etnFormViewModel2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                etnFormViewModel2 = etnFormViewModel;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            etnFormViewModel2 = etnFormViewModel;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onClose) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "43@1913L15");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                modifier4 = modifier2;
            } else {
                Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i2 & 2) != 0) {
                    startRestartGroup.startReplaceableGroup(-1614864554);
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(-924953623);
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(EtnFormViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    i3 &= -113;
                    modifier4 = companion;
                    etnFormViewModel4 = (EtnFormViewModel) resolveViewModel;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2137566058, i3, -1, "com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreen (EtnFormScreen.kt:43)");
                    }
                    EtnFormLayout(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), EtnFormScreen$lambda$0(FlowExtKt.collectAsStateWithLifecycle(etnFormViewModel4.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7)), onClose, startRestartGroup, i3 & 896, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    etnFormViewModel3 = etnFormViewModel4;
                } else {
                    modifier4 = companion;
                }
            }
            etnFormViewModel4 = etnFormViewModel2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            EtnFormLayout(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), EtnFormScreen$lambda$0(FlowExtKt.collectAsStateWithLifecycle(etnFormViewModel4.getState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7)), onClose, startRestartGroup, i3 & 896, 0);
            if (ComposerKt.isTraceInProgress()) {
            }
            modifier3 = modifier4;
            etnFormViewModel3 = etnFormViewModel4;
        } else {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            etnFormViewModel3 = etnFormViewModel2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EtnFormScreen$lambda$1;
                    EtnFormScreen$lambda$1 = EtnFormScreenKt.EtnFormScreen$lambda$1(Modifier.this, etnFormViewModel3, onClose, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return EtnFormScreen$lambda$1;
                }
            });
        }
    }

    private static final void EtnFormLayout(Modifier modifier, final EtnFormState etnFormState, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(-715207957);
        ComposerKt.sourceInformation(startRestartGroup, "C(EtnFormLayout)N(modifier,state,onClose)65@2689L4692,51@2242L5139:EtnFormScreen.kt#etqdh2");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(etnFormState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            final Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-715207957, i3, -1, "com.moneyfarm.sections.instrument.trading.etnForm.EtnFormLayout (EtnFormScreen.kt:50)");
            }
            Modifier modifier4 = companion;
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableSingletons$EtnFormScreenKt.INSTANCE.m19534getLambda$38860980$app_playStoreRelease(), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-362666317, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit EtnFormLayout$lambda$14;
                    EtnFormLayout$lambda$14 = EtnFormScreenKt.EtnFormLayout$lambda$14(Modifier.this, etnFormState, function0, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return EtnFormLayout$lambda$14;
                }
            }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EtnFormLayout$lambda$15;
                    EtnFormLayout$lambda$15 = EtnFormScreenKt.EtnFormLayout$lambda$15(Modifier.this, etnFormState, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return EtnFormLayout$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EtnFormLayout$lambda$14(Modifier modifier, final EtnFormState etnFormState, final Function0 function0, PaddingValues it, Composer composer, int i) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)66@2699L4676:EtnFormScreen.kt#etqdh2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-362666317, i, -1, "com.moneyfarm.sections.instrument.trading.etnForm.EtnFormLayout.<anonymous> (EtnFormScreen.kt:66)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 468052515, "C:EtnFormScreen.kt#etqdh2");
            if (etnFormState instanceof EtnFormState.Error) {
                composer.startReplaceGroup(467962025);
                ComposerKt.sourceInformation(composer, "71@3025L7,72@3138L7,73@3258L7,68@2837L572");
                Modifier then = modifier.then(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()));
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = composer.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = composer.consume(localSmithers2);
                ComposerKt.sourceInformationMarkerEnd(composer);
                String mo10998smithersCeaDx_A2 = ((SmithersContext) consume2).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                ProvidableCompositionLocal<SmithersContext> localSmithers3 = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume3 = composer.consume(localSmithers3);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, ((SmithersContext) consume3).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]), function0, 1, null), then, 0, composer2, EmptyStateData.Error.$stable, 4);
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(468670437);
                ComposerKt.sourceInformation(composer, "78@3464L65,79@3546L3805");
                ComposerKt.sourceInformationMarkerStart(composer, -123431682, "CC(remember):EtnFormScreen.kt#9igjgp");
                boolean changed = composer.changed(etnFormState);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(etnFormState instanceof EtnFormState.Loading), null, 2, null);
                    composer.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 496340055, "C80@3653L327,87@3982L3208,80@3596L3594:EtnFormScreen.kt#etqdh2");
                Modifier fillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, -1508011270, "CC(remember):EtnFormScreen.kt#9igjgp");
                Object rememberedValue2 = composer.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            WebView EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$7$lambda$6;
                            EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$7$lambda$6 = EtnFormScreenKt.EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$7$lambda$6((Context) obj);
                            return EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$7$lambda$6;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                Function1 function1 = (Function1) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, -1507997861, "CC(remember):EtnFormScreen.kt#9igjgp");
                boolean changed2 = composer.changed(mutableState) | composer.changed(function0) | composer.changed(etnFormState);
                Object rememberedValue3 = composer.rememberedValue();
                if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10;
                            EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10 = EtnFormScreenKt.EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(EtnFormState.this, mutableState, function0, (WebView) obj);
                            return EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                AndroidView_androidKt.AndroidView(function1, fillMaxSize$default3, (Function1) rememberedValue3, composer2, 54, 0);
                if (EtnFormLayout$lambda$14$lambda$13$lambda$3(mutableState)) {
                    composer2.startReplaceGroup(499828484);
                    ComposerKt.sourceInformation(composer2, "144@7252L59");
                    ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 0L, 0.0f, 0L, 0, composer, 0, 30);
                    composer2 = composer;
                } else {
                    composer2.startReplaceGroup(492655983);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final boolean EtnFormLayout$lambda$14$lambda$13$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EtnFormLayout$lambda$14$lambda$13$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebView EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$7$lambda$6(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WebView webView = new WebView(it);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return webView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EtnFormLayout$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(EtnFormState etnFormState, MutableState mutableState, final Function0 function0, final WebView wView) {
        String formUrl;
        Intrinsics.checkNotNullParameter(wView, "wView");
        WebSettings settings = wView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setAllowContentAccess(true);
        settings.setDomStorageEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setAllowFileAccess(true);
        settings.setBlockNetworkImage(false);
        settings.setBlockNetworkLoads(false);
        settings.setCacheMode(2);
        settings.setSupportMultipleWindows(true);
        settings.setMixedContentMode(2);
        settings.setLoadWithOverviewMode(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(wView, true);
        wView.setWebViewClient(new EtnFormScreenKt$EtnFormLayout$1$1$1$2$1$2(mutableState, wView, function0));
        wView.setWebChromeClient(new WebChromeClient() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$EtnFormLayout$1$1$1$2$1$3
            @Override // android.webkit.WebChromeClient
            public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
                Context context;
                if (view == null || (context = view.getContext()) == null) {
                    return false;
                }
                WebView webView = new WebView(context);
                webView.setWebViewClient(new EtnFormScreenKt$EtnFormLayout$1$1$1$2$1$3$onCreateWindow$newWebView$1$1(wView, function0));
                Object obj = resultMsg != null ? resultMsg.obj : null;
                WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
                if (webViewTransport != null) {
                    webViewTransport.setWebView(webView);
                }
                if (resultMsg == null) {
                    return true;
                }
                resultMsg.sendToTarget();
                return true;
            }
        });
        EtnFormState.OnLoad onLoad = etnFormState instanceof EtnFormState.OnLoad ? (EtnFormState.OnLoad) etnFormState : null;
        if (onLoad != null && (formUrl = onLoad.getFormUrl()) != null) {
            wView.loadUrl(formUrl);
        }
        return Unit.INSTANCE;
    }

    private static final void PreviewEtnFormLayout(@PreviewParameter(provider = PreviewEtnFormState.class) final EtnFormState etnFormState, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-2053761362);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewEtnFormLayout)N(state)154@7532L50,154@7517L65:EtnFormScreen.kt#etqdh2");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(etnFormState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2053761362, i2, -1, "com.moneyfarm.sections.instrument.trading.etnForm.PreviewEtnFormLayout (EtnFormScreen.kt:154)");
            }
            ComposePreviewKt.ComposePreview(ComposableLambdaKt.rememberComposableLambda(1382277867, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewEtnFormLayout$lambda$18;
                    PreviewEtnFormLayout$lambda$18 = EtnFormScreenKt.PreviewEtnFormLayout$lambda$18(EtnFormState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewEtnFormLayout$lambda$18;
                }
            }, startRestartGroup, 54), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewEtnFormLayout$lambda$19;
                    PreviewEtnFormLayout$lambda$19 = EtnFormScreenKt.PreviewEtnFormLayout$lambda$19(EtnFormState.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewEtnFormLayout$lambda$19;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewEtnFormLayout$lambda$18(EtnFormState etnFormState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C155@7577L2,155@7538L42:EtnFormScreen.kt#etqdh2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1382277867, i, -1, "com.moneyfarm.sections.instrument.trading.etnForm.PreviewEtnFormLayout.<anonymous> (EtnFormScreen.kt:155)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1224137165, "CC(remember):EtnFormScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EtnFormLayout(null, etnFormState, (Function0) rememberedValue, composer, 384, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final EtnFormState EtnFormScreen$lambda$0(State<? extends EtnFormState> state) {
        return state.getValue();
    }
}
