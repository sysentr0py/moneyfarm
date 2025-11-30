package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.ContentWithBottomBarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOSafeguard;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: TOSafeguardScreen.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\u001ao\u0010\u0000\u001a\u00020\u00012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00032!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"TOSafeguardScreen", "", "viewModel", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$State;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSafeguard$UserIntent;", "navigateTo", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "route", "goToFct", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute$TO2FCTransfer;", "to2Fct", "(Lcom/moneyfarm/MviViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TOSafeguardScreen_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "uiState", "working", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOSafeguardScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen$lambda$24(MviViewModel mviViewModel, Function1 function1, Function1 function12, int i, int i2, Composer composer, int i3) {
        TOSafeguardScreen(mviViewModel, function1, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen_Preview$lambda$25(int i, Composer composer, int i2) {
        TOSafeguardScreen_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if ((r24 & 1) != 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TOSafeguardScreen(MviViewModel<TOSafeguard.State, TransferOnlyRoute, TOSafeguard.UserIntent> mviViewModel, final Function1<? super TransferOnlyRoute, Unit> navigateTo, final Function1<? super TransferOnlyRoute.TO2FCTransfer, Unit> goToFct, Composer composer, final int i, final int i2) {
        final MviViewModel<TOSafeguard.State, TransferOnlyRoute, TOSafeguard.UserIntent> mviViewModel2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        Intrinsics.checkNotNullParameter(goToFct, "goToFct");
        Composer startRestartGroup = composer.startRestartGroup(-657208307);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOSafeguardScreen)N(viewModel,navigateTo,goToFct)43@1975L16,44@2019L7,46@2064L35,46@2047L52,49@2179L100,49@2137L142,56@2325L4027,137@6374L1246,55@2285L5341:TOSafeguardScreen.kt#mooe5n");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                mviViewModel2 = mviViewModel;
                if (startRestartGroup.changedInstance(mviViewModel2)) {
                    i4 = 4;
                    i3 = i | i4;
                }
            } else {
                mviViewModel2 = mviViewModel;
            }
            i4 = 2;
            i3 = i | i4;
        } else {
            mviViewModel2 = mviViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateTo) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "39@1782L37");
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
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(TOSafeguardViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    mviViewModel2 = (MviViewModel) resolveViewModel;
                    i3 &= -15;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-657208307, i3, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreen (TOSafeguardScreen.kt:42)");
                }
                final State collectAsState = SnapshotStateKt.collectAsState(mviViewModel2.getState(), null, startRestartGroup, 0, 1);
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -216977392, "CC(remember):TOSafeguardScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(collectAsState);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState TOSafeguardScreen$lambda$2$lambda$1;
                            TOSafeguardScreen$lambda$2$lambda$1 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$2$lambda$1(State.this);
                            return TOSafeguardScreen$lambda$2$lambda$1;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                MutableState mutableState = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 0);
                Flow<TransferOnlyRoute> navigationEvent = mviViewModel2.getNavigationEvent();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -216973647, "CC(remember):TOSafeguardScreen.kt#9igjgp");
                boolean changedInstance = ((i3 & b.p) == 32) | startRestartGroup.changedInstance(mviViewModel2);
                TOSafeguardScreenKt$TOSafeguardScreen$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new TOSafeguardScreenKt$TOSafeguardScreen$1$1(mviViewModel2, navigateTo, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(navigationEvent, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                ContentWithBottomBarKt.ContentWithBottomBar(ComposableLambdaKt.rememberComposableLambda(185416419, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TOSafeguardScreen$lambda$15;
                        TOSafeguardScreen$lambda$15 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$15(SmithersContext.this, mviViewModel2, collectAsState, (Composer) obj, ((Integer) obj2).intValue());
                        return TOSafeguardScreen$lambda$15;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1917037084, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TOSafeguardScreen$lambda$21;
                        TOSafeguardScreen$lambda$21 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$21(SmithersContext.this, navigateTo, collectAsState, mviViewModel2, (Composer) obj, ((Integer) obj2).intValue());
                        return TOSafeguardScreen$lambda$21;
                    }
                }, startRestartGroup, 54), startRestartGroup, 54);
                if (!TOSafeguardScreen$lambda$3(mutableState)) {
                    startRestartGroup.startReplaceGroup(1861585877);
                } else {
                    startRestartGroup.startReplaceGroup(1869180226);
                    ComposerKt.sourceInformation(startRestartGroup, "170@7759L3,167@7655L291");
                    Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Unit unit = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -216795184, "CC(remember):TOSafeguardScreen.kt#9igjgp");
                    TOSafeguardScreenKt$TOSafeguardScreen$4$1 rememberedValue3 = startRestartGroup.rememberedValue();
                    if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new PointerInputEventHandler() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$TOSafeguardScreen$4$1
                            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                return Unit.INSTANCE;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(fillMaxSize$default, unit, (PointerInputEventHandler) rememberedValue3);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, pointerInput);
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
                    Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 829567409, "C173@7836L100:TOSafeguardScreen.kt#mooe5n");
                    ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 0L, 0.0f, 0L, 0, startRestartGroup, 0, 30);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                }
                startRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOSafeguardScreen$lambda$24;
                    TOSafeguardScreen$lambda$24 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$24(MviViewModel.this, navigateTo, goToFct, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return TOSafeguardScreen$lambda$24;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TOSafeguardScreen$lambda$2$lambda$1(State state) {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(TOSafeguardScreen$lambda$0(state).getWorking()), null, 2, null);
        return mutableStateOf$default;
    }

    private static final boolean TOSafeguardScreen$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen$lambda$15(SmithersContext smithersContext, final MviViewModel mviViewModel, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C57@2339L4003:TOSafeguardScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(185416419, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreen.<anonymous> (TOSafeguardScreen.kt:57)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 773554790, "C64@2721L10,65@2779L6,61@2484L338,70@3082L10,71@3143L6,67@2839L351,73@3207L10,77@3473L10,78@3531L6,74@3234L340,83@3836L10,84@3897L6,80@3591L353,90@4206L113,86@3961L376,98@4599L114,94@4354L377,103@4749L10,109@5057L10,110@5115L6,106@4816L342,115@5422L10,116@5483L6,112@5175L355,118@5547L10,123@5814L110,119@5574L368,131@6199L111,127@5959L369:TOSafeguardScreen.kt#mooe5n");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14832getPensionTransferTransferOnlyPageSafeguardHeaderTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14831x16bed586(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            SpacersKt.Spacer16(composer, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14829getPensionTransferTransferOnlyPageSafeguardBenefitsTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14828x2ec96cb7(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13926getGenericYesJxLJQgU(), new MfSParam[0]);
            boolean areEqual = Intrinsics.areEqual((Object) TOSafeguardScreen$lambda$0(state).getHasBenefitsCheck(), (Object) true);
            ComposerKt.sourceInformationMarkerStart(composer, 856288746, "CC(remember):TOSafeguardScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(mviViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOSafeguardScreen$lambda$15$lambda$14$lambda$7$lambda$6;
                        TOSafeguardScreen$lambda$15$lambda$14$lambda$7$lambda$6 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$15$lambda$14$lambda$7$lambda$6(MviViewModel.this);
                        return TOSafeguardScreen$lambda$15$lambda$14$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.Radiobox(mo10998smithersCeaDx_A, (Function0) rememberedValue, m1225paddingqDBjuR0$default, null, areEqual, composer, 0, 8);
            Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13916getGenericNoJxLJQgU(), new MfSParam[0]);
            boolean areEqual2 = Intrinsics.areEqual((Object) TOSafeguardScreen$lambda$0(state).getHasBenefitsCheck(), (Object) false);
            ComposerKt.sourceInformationMarkerStart(composer, 856301323, "CC(remember):TOSafeguardScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(mviViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOSafeguardScreen$lambda$15$lambda$14$lambda$9$lambda$8;
                        TOSafeguardScreen$lambda$15$lambda$14$lambda$9$lambda$8 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$15$lambda$14$lambda$9$lambda$8(MviViewModel.this);
                        return TOSafeguardScreen$lambda$15$lambda$14$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.Radiobox(mo10998smithersCeaDx_A2, (Function0) rememberedValue2, m1225paddingqDBjuR0$default2, null, areEqual2, composer, 0, 8);
            SpacersKt.Spacer32(composer, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14827x189d8cf6(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14826xc40a109a(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            SpacersKt.Spacer16(composer, 0);
            Modifier m1225paddingqDBjuR0$default3 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13926getGenericYesJxLJQgU(), new MfSParam[0]);
            boolean areEqual3 = Intrinsics.areEqual((Object) TOSafeguardScreen$lambda$0(state).getIAmBankrupt(), (Object) true);
            ComposerKt.sourceInformationMarkerStart(composer, 856340199, "CC(remember):TOSafeguardScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(mviViewModel);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOSafeguardScreen$lambda$15$lambda$14$lambda$11$lambda$10;
                        TOSafeguardScreen$lambda$15$lambda$14$lambda$11$lambda$10 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$15$lambda$14$lambda$11$lambda$10(MviViewModel.this);
                        return TOSafeguardScreen$lambda$15$lambda$14$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.Radiobox(mo10998smithersCeaDx_A3, (Function0) rememberedValue3, m1225paddingqDBjuR0$default3, null, areEqual3, composer, 0, 8);
            Modifier m1225paddingqDBjuR0$default4 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13916getGenericNoJxLJQgU(), new MfSParam[0]);
            boolean areEqual4 = Intrinsics.areEqual((Object) TOSafeguardScreen$lambda$0(state).getIAmBankrupt(), (Object) false);
            ComposerKt.sourceInformationMarkerStart(composer, 856352520, "CC(remember):TOSafeguardScreen.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(mviViewModel);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOSafeguardScreen$lambda$15$lambda$14$lambda$13$lambda$12;
                        TOSafeguardScreen$lambda$15$lambda$14$lambda$13$lambda$12 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$15$lambda$14$lambda$13$lambda$12(MviViewModel.this);
                        return TOSafeguardScreen$lambda$15$lambda$14$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.Radiobox(mo10998smithersCeaDx_A4, (Function0) rememberedValue4, m1225paddingqDBjuR0$default4, null, areEqual4, composer, 0, 8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen$lambda$15$lambda$14$lambda$7$lambda$6(MviViewModel mviViewModel) {
        mviViewModel.onIntent(new TOSafeguard.UserIntent.SetBenefitsCheck(true));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen$lambda$15$lambda$14$lambda$9$lambda$8(MviViewModel mviViewModel) {
        mviViewModel.onIntent(new TOSafeguard.UserIntent.SetBenefitsCheck(false));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen$lambda$15$lambda$14$lambda$11$lambda$10(MviViewModel mviViewModel) {
        mviViewModel.onIntent(new TOSafeguard.UserIntent.SetBankruptcy(true));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen$lambda$15$lambda$14$lambda$13$lambda$12(MviViewModel mviViewModel) {
        mviViewModel.onIntent(new TOSafeguard.UserIntent.SetBankruptcy(false));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen$lambda$21(SmithersContext smithersContext, final Function1 function1, final State state, final MviViewModel mviViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C138@6388L1222:TOSafeguardScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1917037084, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreen.<anonymous> (TOSafeguardScreen.kt:138)");
            }
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1222paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(composer, 89195618, "C145@6819L390,141@6533L676,159@7507L89,154@7226L370:TOSafeguardScreen.kt#mooe5n");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14833getPensionTransferTransferOnlyPageSafeguardUnsureCtaJxLJQgU(), new MfSParam[0]);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -966945568, "CC(remember):TOSafeguardScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(state);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOSafeguardScreen$lambda$21$lambda$20$lambda$17$lambda$16;
                        TOSafeguardScreen$lambda$21$lambda$20$lambda$17$lambda$16 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$21$lambda$20$lambda$17$lambda$16(Function1.this, state);
                        return TOSafeguardScreen$lambda$21$lambda$20$lambda$17$lambda$16;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1225paddingqDBjuR0$default, secondary, null, null, null, false, false, (Function0) rememberedValue, composer, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean isContinueButtonEnabled = TOSafeguardScreen$lambda$0(state).isContinueButtonEnabled();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -966923853, "CC(remember):TOSafeguardScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(mviViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOSafeguardScreen$lambda$21$lambda$20$lambda$19$lambda$18;
                        TOSafeguardScreen$lambda$21$lambda$20$lambda$19$lambda$18 = TOSafeguardScreenKt.TOSafeguardScreen$lambda$21$lambda$20$lambda$19$lambda$18(MviViewModel.this);
                        return TOSafeguardScreen$lambda$21$lambda$20$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A2, fillMaxWidth$default, primary, null, null, null, isContinueButtonEnabled, false, (Function0) rememberedValue2, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen$lambda$21$lambda$20$lambda$17$lambda$16(Function1 function1, State state) {
        function1.invoke(new TransferOnlyRoute.SafeguardUnsure(TOSafeguardScreen$lambda$0(state).getTo2FCTransfer().getProviderName(), TOSafeguardScreen$lambda$0(state).getTo2FCTransfer().getPolicyNumber(), TOSafeguardScreen$lambda$0(state).getTo2FCTransfer().getTotalValue()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOSafeguardScreen$lambda$21$lambda$20$lambda$19$lambda$18(MviViewModel mviViewModel) {
        mviViewModel.onIntent(TOSafeguard.UserIntent.Submit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static final void TOSafeguardScreen_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1368957772);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOSafeguardScreen_Preview)184@8065L392:TOSafeguardScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1368957772, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreen_Preview (TOSafeguardScreen.kt:183)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOSafeguardScreenKt.INSTANCE.m20159getLambda$1396665129$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TOSafeguardScreen_Preview$lambda$25;
                    TOSafeguardScreen_Preview$lambda$25 = TOSafeguardScreenKt.TOSafeguardScreen_Preview$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TOSafeguardScreen_Preview$lambda$25;
                }
            });
        }
    }

    private static final TOSafeguard.State TOSafeguardScreen$lambda$0(State<TOSafeguard.State> state) {
        return state.getValue();
    }
}
