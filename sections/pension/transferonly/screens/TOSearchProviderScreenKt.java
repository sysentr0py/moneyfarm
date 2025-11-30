package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.DividerKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.StickyButtonKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.transferonly.screens.TOSearchProvider;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: TOSearchProviderScreen.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aE\u0010\u0000\u001a\u00020\u00012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"TransferOnlyProviderSearch", "", "viewModel", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSearchProvider$State;", "", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOSearchProvider$UserIntent;", "goToFct", "Lkotlin/Function0;", "onDismiss", "(Lcom/moneyfarm/MviViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TransferOnlyProviderSearch_Preview", "(Landroidx/compose/runtime/Composer;I)V", "TransferOnlyProviderSearch_Loading_Preview", "TransferOnlyProviderSearch_Error_Preview", "app_playStoreRelease", "uiState", "query"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOSearchProviderScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyProviderSearch$lambda$22(MviViewModel mviViewModel, Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        TransferOnlyProviderSearch(mviViewModel, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyProviderSearch_Error_Preview$lambda$25(int i, Composer composer, int i2) {
        TransferOnlyProviderSearch_Error_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyProviderSearch_Loading_Preview$lambda$24(int i, Composer composer, int i2) {
        TransferOnlyProviderSearch_Loading_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyProviderSearch_Preview$lambda$23(int i, Composer composer, int i2) {
        TransferOnlyProviderSearch_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0085, code lost:
    
        if ((r44 & 1) != 0) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferOnlyProviderSearch(MviViewModel<TOSearchProvider.State, String, TOSearchProvider.UserIntent> mviViewModel, Function0<Unit> function0, final Function0<Unit> onDismiss, Composer composer, final int i, final int i2) {
        final MviViewModel<TOSearchProvider.State, String, TOSearchProvider.UserIntent> mviViewModel2;
        int i3;
        Composer composer2;
        int i4;
        int i5;
        String str;
        Composer composer3;
        int i6;
        final Function0<Unit> goToFct = function0;
        Intrinsics.checkNotNullParameter(goToFct, "goToFct");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(-221268397);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnlyProviderSearch)N(viewModel,goToFct,onDismiss)54@2290L7,55@2333L16,56@2367L31,59@2471L104,59@2429L146,65@2603L243,65@2581L265,73@2852L4260:TOSearchProviderScreen.kt#mooe5n");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                mviViewModel2 = mviViewModel;
                if (startRestartGroup.changedInstance(mviViewModel2)) {
                    i6 = 4;
                    i3 = i6 | i;
                }
            } else {
                mviViewModel2 = mviViewModel;
            }
            i6 = 2;
            i3 = i6 | i;
        } else {
            mviViewModel2 = mviViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(goToFct) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "50@2164L42");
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
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(TOSearchProviderViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    mviViewModel2 = (MviViewModel) resolveViewModel;
                    i3 &= -15;
                }
                int i7 = i3;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-221268397, i7, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyProviderSearch (TOSearchProviderScreen.kt:53)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                final State collectAsState = SnapshotStateKt.collectAsState(mviViewModel2.getState(), null, startRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2109446130, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Flow<String> navigationEvent = mviViewModel2.getNavigationEvent();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2109449531, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
                boolean changedInstance = ((i7 & 896) == 256) | startRestartGroup.changedInstance(mviViewModel2);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = (Function2) new TOSearchProviderScreenKt$TransferOnlyProviderSearch$1$1(mviViewModel2, onDismiss, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(navigationEvent, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                String TransferOnlyProviderSearch$lambda$2 = TransferOnlyProviderSearch$lambda$2(mutableState);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2109453894, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(mviViewModel2);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = (Function2) new TOSearchProviderScreenKt$TransferOnlyProviderSearch$2$1(mutableState, mviViewModel2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(TransferOnlyProviderSearch$lambda$2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 0);
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1913195106, "C159@7026L56,155@6815L291:TOSearchProviderScreen.kt#mooe5n");
                if (TransferOnlyProviderSearch$lambda$0(collectAsState).getError()) {
                    startRestartGroup.startReplaceGroup(1913106693);
                    ComposerKt.sourceInformation(startRestartGroup, "75@2923L732");
                    Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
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
                    Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1907709964, "C86@3522L101,79@3060L581:TOSearchProviderScreen.kt#mooe5n");
                    Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                    String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                    String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                    String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2001187377, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
                    boolean changedInstance3 = startRestartGroup.changedInstance(mviViewModel2);
                    Object rememberedValue4 = startRestartGroup.rememberedValue();
                    if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit TransferOnlyProviderSearch$lambda$21$lambda$8$lambda$7$lambda$6;
                                TransferOnlyProviderSearch$lambda$21$lambda$8$lambda$7$lambda$6 = TOSearchProviderScreenKt.TransferOnlyProviderSearch$lambda$21$lambda$8$lambda$7$lambda$6(MviViewModel.this);
                                return TransferOnlyProviderSearch$lambda$21$lambda$8$lambda$7$lambda$6;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, (Function0) rememberedValue4, 1, null), m1221padding3ABfNKs, 0, startRestartGroup, EmptyStateData.Error.$stable, 4);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endReplaceGroup();
                    str = "CC(remember):TOSearchProviderScreen.kt#9igjgp";
                    i5 = 0;
                    i4 = 1;
                    composer3 = startRestartGroup;
                } else {
                    startRestartGroup.startReplaceGroup(1913936346);
                    ComposerKt.sourceInformation(startRestartGroup, "94@3765L50,97@3851L305,92@3685L485");
                    String TransferOnlyProviderSearch$lambda$22 = TransferOnlyProviderSearch$lambda$2(mutableState);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2139949787, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
                    Object rememberedValue5 = startRestartGroup.rememberedValue();
                    if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit TransferOnlyProviderSearch$lambda$21$lambda$10$lambda$9;
                                TransferOnlyProviderSearch$lambda$21$lambda$10$lambda$9 = TOSearchProviderScreenKt.TransferOnlyProviderSearch$lambda$21$lambda$10$lambda$9(MutableState.this, (String) obj);
                                return TransferOnlyProviderSearch$lambda$21$lambda$10$lambda$9;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    TextFieldKt.SearchTextField(TransferOnlyProviderSearch$lambda$22, (Function1) rememberedValue5, null, false, null, ComposableLambdaKt.rememberComposableLambda(-686233630, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit TransferOnlyProviderSearch$lambda$21$lambda$11;
                            TransferOnlyProviderSearch$lambda$21$lambda$11 = TOSearchProviderScreenKt.TransferOnlyProviderSearch$lambda$21$lambda$11(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                            return TransferOnlyProviderSearch$lambda$21$lambda$11;
                        }
                    }, startRestartGroup, 54), startRestartGroup, 196656, 28);
                    if (TransferOnlyProviderSearch$lambda$0(collectAsState).isLoading()) {
                        startRestartGroup.startReplaceGroup(1914377476);
                        ComposerKt.sourceInformation(startRestartGroup, "106@4224L213");
                        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                        Alignment center2 = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        i5 = 0;
                        MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        startRestartGroup.startReusableNode();
                        if (startRestartGroup.getInserting()) {
                            startRestartGroup.createNode(constructor3);
                        } else {
                            startRestartGroup.useNode();
                        }
                        Composer m5397constructorimpl3 = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                            m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                            m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                        }
                        Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1654448954, "C110@4392L27:TOSearchProviderScreen.kt#mooe5n");
                        i4 = 1;
                        ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, startRestartGroup, 0, 31);
                        composer3 = startRestartGroup;
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                        str = "CC(remember):TOSearchProviderScreen.kt#9igjgp";
                    } else {
                        i4 = 1;
                        i5 = 0;
                        startRestartGroup.startReplaceGroup(1914691382);
                        ComposerKt.sourceInformation(startRestartGroup, "113@4551L2231,113@4475L2307");
                        Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2139977120, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
                        boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(mviViewModel2) | startRestartGroup.changedInstance(smithersContext);
                        Object rememberedValue6 = startRestartGroup.rememberedValue();
                        if (changed || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17;
                                    TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17 = TOSearchProviderScreenKt.TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17(State.this, mviViewModel2, smithersContext, mutableState, (LazyListScope) obj);
                                    return TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        str = "CC(remember):TOSearchProviderScreen.kt#9igjgp";
                        LazyDslKt.LazyColumn(m1225paddingqDBjuR0$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue6, startRestartGroup, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
                        composer3 = startRestartGroup;
                        composer3.endReplaceGroup();
                    }
                    composer3.endReplaceGroup();
                }
                ButtonSimpleModel[] buttonSimpleModelArr = new ButtonSimpleModel[i4];
                String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17519getTransferSippProviderListManualCtaJxLJQgU(), new MfSParam[i5]);
                ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 2140054145, str);
                int i8 = (i7 & b.p) == 32 ? i4 : i5;
                Object rememberedValue7 = composer3.rememberedValue();
                if (i8 != 0 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    goToFct = function0;
                    rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TransferOnlyProviderSearch$lambda$21$lambda$20$lambda$19;
                            TransferOnlyProviderSearch$lambda$21$lambda$20$lambda$19 = TOSearchProviderScreenKt.TransferOnlyProviderSearch$lambda$21$lambda$20$lambda$19(Function0.this);
                            return TransferOnlyProviderSearch$lambda$21$lambda$20$lambda$19;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue7);
                } else {
                    goToFct = function0;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                buttonSimpleModelArr[i5] = new ButtonSimpleModel(mo10998smithersCeaDx_A4, false, false, null, null, secondary, (Function0) rememberedValue7, 30, null);
                Composer composer4 = composer3;
                StickyButtonKt.StickyButton(buttonSimpleModelArr, null, null, null, composer4, 0, 14);
                Composer composer5 = composer4;
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer2 = composer5;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    composer2 = composer5;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnlyProviderSearch$lambda$222;
                    TransferOnlyProviderSearch$lambda$222 = TOSearchProviderScreenKt.TransferOnlyProviderSearch$lambda$22(MviViewModel.this, goToFct, onDismiss, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnlyProviderSearch$lambda$222;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TransferOnlyProviderSearch$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyProviderSearch$lambda$21$lambda$8$lambda$7$lambda$6(MviViewModel mviViewModel) {
        mviViewModel.onIntent(TOSearchProvider.UserIntent.Retry.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyProviderSearch$lambda$21$lambda$10$lambda$9(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyProviderSearch$lambda$21$lambda$11(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C100@4028L10,101@4093L6,98@3873L265:TOSearchProviderScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-686233630, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyProviderSearch.<anonymous>.<anonymous> (TOSearchProviderScreen.kt:98)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17521getTransferSippProviderListSearchPlaceholderJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17(final State state, final MviViewModel mviViewModel, final SmithersContext smithersContext, final MutableState mutableState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<ProviderEntity> items = TransferOnlyProviderSearch$lambda$0(state).getItems();
        LazyColumn.items(items.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                items.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                TOSearchProvider.State TransferOnlyProviderSearch$lambda$0;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final ProviderEntity providerEntity = (ProviderEntity) items.get(i);
                composer.startReplaceGroup(-685213023);
                ComposerKt.sourceInformation(composer, "CN(index,provider)*117@4753L6,118@4835L10,121@4992L76,115@4646L518:TOSearchProviderScreen.kt#mooe5n");
                String name = providerEntity.getName();
                long m12679getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU();
                TextStyle body1 = MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1();
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, -22093216, "CC(remember):TOSearchProviderScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(mviViewModel) | composer.changedInstance(providerEntity);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final MviViewModel mviViewModel2 = mviViewModel;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$TransferOnlyProviderSearch$3$5$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mviViewModel2.onIntent(new TOSearchProvider.UserIntent.SelectProvider(providerEntity));
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TextKt.m2626Text4IGK_g(name, PaddingKt.m1223paddingVpY3zN4$default(ClickableKt.m687clickableoSLSa3U$default(fillMaxWidth$default, false, null, null, null, (Function0) rememberedValue, 15, null), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null), m12679getRegular0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, body1, composer, 0, 0, 65528);
                TransferOnlyProviderSearch$lambda$0 = TOSearchProviderScreenKt.TransferOnlyProviderSearch$lambda$0(state);
                if (i >= CollectionsKt.getLastIndex(TransferOnlyProviderSearch$lambda$0.getItems())) {
                    composer.startReplaceGroup(-689845106);
                } else {
                    composer.startReplaceGroup(-684655644);
                    ComposerKt.sourceInformation(composer, "125@5287L6,125@5256L82");
                    DividerKt.m2371DivideroMI9zvI(null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), Dp.m8848constructorimpl(1), 0.0f, composer, 384, 9);
                }
                composer.endReplaceGroup();
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        if (TransferOnlyProviderSearch$lambda$0(state).getItems().isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1524045119, true, new Function3() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17$lambda$16;
                    TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17$lambda$16 = TOSearchProviderScreenKt.TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17$lambda$16(SmithersContext.this, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17$lambda$16;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyProviderSearch$lambda$21$lambda$18$lambda$17$lambda$16(SmithersContext smithersContext, MutableState mutableState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C130@5497L1219:TOSearchProviderScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1524045119, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyProviderSearch.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TOSearchProviderScreen.kt:130)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1628824117, "C139@6023L6,136@5831L467,146@6548L10,147@6625L6,144@6331L355:TOSearchProviderScreen.kt#mooe5n");
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("search-01"), null, SizeKt.m1273size3ABfNKs(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), Dimens.IconSize.INSTANCE.m12333getUniconBgSizeD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12358getLight0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 48);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17520getTransferSippProviderListSearchEmptyMessageJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, TransferOnlyProviderSearch$lambda$2(mutableState))), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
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
    public static final Unit TransferOnlyProviderSearch$lambda$21$lambda$20$lambda$19(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TransferOnlyProviderSearch_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1432483634);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnlyProviderSearch_Preview)171@7243L219:TOSearchProviderScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1432483634, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyProviderSearch_Preview (TOSearchProviderScreen.kt:170)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOSearchProviderScreenKt.INSTANCE.getLambda$1635043249$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnlyProviderSearch_Preview$lambda$23;
                    TransferOnlyProviderSearch_Preview$lambda$23 = TOSearchProviderScreenKt.TransferOnlyProviderSearch_Preview$lambda$23(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnlyProviderSearch_Preview$lambda$23;
                }
            });
        }
    }

    public static final void TransferOnlyProviderSearch_Loading_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-652065519);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnlyProviderSearch_Loading_Preview)186@7601L235:TOSearchProviderScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-652065519, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyProviderSearch_Loading_Preview (TOSearchProviderScreen.kt:185)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOSearchProviderScreenKt.INSTANCE.m20169getLambda$1660325644$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnlyProviderSearch_Loading_Preview$lambda$24;
                    TransferOnlyProviderSearch_Loading_Preview$lambda$24 = TOSearchProviderScreenKt.TransferOnlyProviderSearch_Loading_Preview$lambda$24(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnlyProviderSearch_Loading_Preview$lambda$24;
                }
            });
        }
    }

    public static final void TransferOnlyProviderSearch_Error_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1133096965);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnlyProviderSearch_Error_Preview)201@7973L231:TOSearchProviderScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1133096965, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyProviderSearch_Error_Preview (TOSearchProviderScreen.kt:200)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOSearchProviderScreenKt.INSTANCE.m20170getLambda$905938776$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOSearchProviderScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnlyProviderSearch_Error_Preview$lambda$25;
                    TransferOnlyProviderSearch_Error_Preview$lambda$25 = TOSearchProviderScreenKt.TransferOnlyProviderSearch_Error_Preview$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnlyProviderSearch_Error_Preview$lambda$25;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TOSearchProvider.State TransferOnlyProviderSearch$lambda$0(State<TOSearchProvider.State> state) {
        return state.getValue();
    }
}
