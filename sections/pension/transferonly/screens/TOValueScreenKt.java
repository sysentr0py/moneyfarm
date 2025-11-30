package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.runtime.internal.ComposableLambda;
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
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.core.utils.MonetaryValue;
import com.moneyfarm.core.utils.MonetaryVisualTransformation;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.ContentWithBottomBarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmShapes;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOValue;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: TOValueScreen.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\u001aL\u0010\u0000\u001a\u00020\u00012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00032!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"TOValueScreen", "", "viewModel", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$State;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOValue$UserIntent;", "navigateTo", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "route", "(Lcom/moneyfarm/MviViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TransferOnlyValue_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "uiState", "working", "", TransferOnlyRoute.ARG_TOTAL_VALUE, "Landroidx/compose/ui/text/input/TextFieldValue;", TransferOnlyRoute.ARG_PART_VALUE, "valuationDateField", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOValueScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$46(MviViewModel mviViewModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        TOValueScreen(mviViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyValue_Preview$lambda$47(int i, Composer composer, int i2) {
        TransferOnlyValue_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if ((r33 & 1) != 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02b7, code lost:
    
        if (r7 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L99;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TOValueScreen(MviViewModel<TOValue.State, TransferOnlyRoute, TOValue.UserIntent> mviViewModel, final Function1<? super TransferOnlyRoute, Unit> navigateTo, Composer composer, final int i, final int i2) {
        MviViewModel<TOValue.State, TransferOnlyRoute, TOValue.UserIntent> mviViewModel2;
        int i3;
        final MviViewModel<TOValue.State, TransferOnlyRoute, TOValue.UserIntent> mviViewModel3;
        int i4;
        MutableState mutableState;
        MutableState mutableStateOf$default;
        int i5;
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        Composer startRestartGroup = composer.startRestartGroup(730728154);
        ComposerKt.sourceInformation(startRestartGroup, "C(TOValueScreen)N(viewModel,navigateTo)57@2690L16,58@2734L7,60@2779L35,60@2762L52,62@2845L157,68@3032L156,74@3212L391,83@3626L386,92@4044L62,97@4195L427,97@4160L462,108@4662L420,108@4628L454,119@5126L131,119@5088L169,126@5337L100,126@5295L142,133@5483L9059,299@14564L549,132@5443L9676:TOValueScreen.kt#mooe5n");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                mviViewModel2 = mviViewModel;
                if (startRestartGroup.changedInstance(mviViewModel2)) {
                    i5 = 4;
                    i3 = i5 | i;
                }
            } else {
                mviViewModel2 = mviViewModel;
            }
            i5 = 2;
            i3 = i5 | i;
        } else {
            mviViewModel2 = mviViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateTo) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "56@2570L33");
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
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(TOValueViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    mviViewModel2 = (MviViewModel) resolveViewModel;
                    i3 &= -15;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(730728154, i3, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOValueScreen (TOValueScreen.kt:56)");
                }
                final State collectAsState = SnapshotStateKt.collectAsState(mviViewModel2.getState(), null, startRestartGroup, 0, 1);
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144870307, "CC(remember):TOValueScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(collectAsState);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState TOValueScreen$lambda$2$lambda$1;
                            TOValueScreen$lambda$2$lambda$1 = TOValueScreenKt.TOValueScreen$lambda$2$lambda$1(State.this);
                            return TOValueScreen$lambda$2$lambda$1;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue, startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144868073, "CC(remember):TOValueScreen.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                Object obj = rememberedValue2;
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    MonetaryValue monetaryValue = new MonetaryValue(smithersContext.currentPlatform(), 2);
                    BigDecimal totalValue = TOValueScreen$lambda$0(collectAsState).getTotalValue();
                    if (totalValue == null) {
                        totalValue = BigDecimal.ZERO;
                    }
                    Intrinsics.checkNotNull(totalValue);
                    monetaryValue.setValue(totalValue);
                    startRestartGroup.updateRememberedValue(monetaryValue);
                    obj = monetaryValue;
                }
                final MonetaryValue monetaryValue2 = (MonetaryValue) obj;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144862090, "CC(remember):TOValueScreen.kt#9igjgp");
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                Object obj2 = rememberedValue3;
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    MonetaryValue monetaryValue3 = new MonetaryValue(smithersContext.currentPlatform(), 2);
                    BigDecimal partValue = TOValueScreen$lambda$0(collectAsState).getPartValue();
                    if (partValue == null) {
                        partValue = BigDecimal.ZERO;
                    }
                    Intrinsics.checkNotNull(partValue);
                    monetaryValue3.setValue(partValue);
                    startRestartGroup.updateRememberedValue(monetaryValue3);
                    obj2 = monetaryValue3;
                }
                final MonetaryValue monetaryValue4 = (MonetaryValue) obj2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144856095, "CC(remember):TOValueScreen.kt#9igjgp");
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                String str = "";
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue((TOValueScreen$lambda$0(collectAsState).getTotalValue() == null || Intrinsics.areEqual(TOValueScreen$lambda$0(collectAsState).getTotalValue(), BigDecimal.ZERO)) ? "" : monetaryValue2.get_formattedValueWithoutCurrency(), TextRangeKt.TextRange(Intrinsics.areEqual(TOValueScreen$lambda$0(collectAsState).getTotalValue(), BigDecimal.ZERO) ? 0 : monetaryValue2.get_formattedValueWithoutCurrency().length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                final MutableState mutableState3 = (MutableState) rememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144842852, "CC(remember):TOValueScreen.kt#9igjgp");
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    if (TOValueScreen$lambda$0(collectAsState).getPartValue() != null && !Intrinsics.areEqual(TOValueScreen$lambda$0(collectAsState).getPartValue(), BigDecimal.ZERO)) {
                        str = monetaryValue4.get_formattedValueWithoutCurrency();
                    }
                    mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, TextRangeKt.TextRange(Intrinsics.areEqual(TOValueScreen$lambda$0(collectAsState).getPartValue(), BigDecimal.ZERO) ? 0 : monetaryValue4.get_formattedValueWithoutCurrency().length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    startRestartGroup.updateRememberedValue(mutableStateOf$default);
                    rememberedValue5 = mutableStateOf$default;
                }
                final MutableState mutableState4 = (MutableState) rememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144829800, "CC(remember):TOValueScreen.kt#9igjgp");
                Object rememberedValue6 = startRestartGroup.rememberedValue();
                if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    i4 = i3;
                    rememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TOValueScreen$lambda$0(collectAsState).getValuationDate(), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue6);
                } else {
                    i4 = i3;
                }
                final MutableState mutableState5 = (MutableState) rememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                BigDecimal totalValue2 = TOValueScreen$lambda$0(collectAsState).getTotalValue();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144824603, "CC(remember):TOValueScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(monetaryValue2) | startRestartGroup.changed(collectAsState);
                TOValueScreenKt$TOValueScreen$1$1 rememberedValue7 = startRestartGroup.rememberedValue();
                if (changedInstance) {
                    mutableState = mutableState2;
                } else {
                    mutableState = mutableState2;
                }
                rememberedValue7 = new TOValueScreenKt$TOValueScreen$1$1(monetaryValue2, collectAsState, mutableState3, null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(totalValue2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, startRestartGroup, 0);
                BigDecimal partValue2 = TOValueScreen$lambda$0(collectAsState).getPartValue();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144809666, "CC(remember):TOValueScreen.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(monetaryValue4) | startRestartGroup.changed(collectAsState);
                TOValueScreenKt$TOValueScreen$2$1 rememberedValue8 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue8 = new TOValueScreenKt$TOValueScreen$2$1(monetaryValue4, collectAsState, mutableState4, null);
                    startRestartGroup.updateRememberedValue(rememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(partValue2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue8, startRestartGroup, 0);
                String valuationDate = TOValueScreen$lambda$0(collectAsState).getValuationDate();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144795107, "CC(remember):TOValueScreen.kt#9igjgp");
                boolean changed2 = startRestartGroup.changed(collectAsState);
                TOValueScreenKt$TOValueScreen$3$1 rememberedValue9 = startRestartGroup.rememberedValue();
                if (changed2 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue9 = new TOValueScreenKt$TOValueScreen$3$1(mutableState5, collectAsState, null);
                    startRestartGroup.updateRememberedValue(rememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(valuationDate, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue9, startRestartGroup, 0);
                Flow<TransferOnlyRoute> navigationEvent = mviViewModel2.getNavigationEvent();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144788386, "CC(remember):TOValueScreen.kt#9igjgp");
                boolean changedInstance3 = ((i4 & b.p) == 32) | startRestartGroup.changedInstance(mviViewModel2);
                TOValueScreenKt$TOValueScreen$4$1 rememberedValue10 = startRestartGroup.rememberedValue();
                if (changedInstance3 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue10 = new TOValueScreenKt$TOValueScreen$4$1(mviViewModel2, navigateTo, null);
                    startRestartGroup.updateRememberedValue(rememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(navigationEvent, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue10, startRestartGroup, 0);
                final MviViewModel<TOValue.State, TransferOnlyRoute, TOValue.UserIntent> mviViewModel4 = mviViewModel2;
                mviViewModel3 = mviViewModel4;
                ContentWithBottomBarKt.ContentWithBottomBar(ComposableLambdaKt.rememberComposableLambda(-721379536, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit TOValueScreen$lambda$39;
                        TOValueScreen$lambda$39 = TOValueScreenKt.TOValueScreen$lambda$39(SmithersContext.this, monetaryValue2, mviViewModel4, monetaryValue4, mutableState3, collectAsState, mutableState5, mutableState4, (Composer) obj3, ((Integer) obj4).intValue());
                        return TOValueScreen$lambda$39;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1910897, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit TOValueScreen$lambda$43;
                        TOValueScreen$lambda$43 = TOValueScreenKt.TOValueScreen$lambda$43(SmithersContext.this, mviViewModel3, collectAsState, (Composer) obj3, ((Integer) obj4).intValue());
                        return TOValueScreen$lambda$43;
                    }
                }, startRestartGroup, 54), startRestartGroup, 54);
                if (!TOValueScreen$lambda$3(mutableState)) {
                    startRestartGroup.startReplaceGroup(-2069228920);
                } else {
                    startRestartGroup.startReplaceGroup(-2054201515);
                    ComposerKt.sourceInformation(startRestartGroup, "319@15252L3,316@15148L291");
                    Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Unit unit = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2144471203, "CC(remember):TOValueScreen.kt#9igjgp");
                    TOValueScreenKt$TOValueScreen$7$1 rememberedValue11 = startRestartGroup.rememberedValue();
                    if (rememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue11 = new PointerInputEventHandler() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$TOValueScreen$7$1
                            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                return Unit.INSTANCE;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue11);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(fillMaxSize$default, unit, (PointerInputEventHandler) rememberedValue11);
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -338830972, "C322@15329L100:TOValueScreen.kt#mooe5n");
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
            mviViewModel3 = mviViewModel2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    Unit TOValueScreen$lambda$46;
                    TOValueScreen$lambda$46 = TOValueScreenKt.TOValueScreen$lambda$46(MviViewModel.this, navigateTo, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                    return TOValueScreen$lambda$46;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TOValueScreen$lambda$2$lambda$1(State state) {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(TOValueScreen$lambda$0(state).getWorking()), null, 2, null);
        return mutableStateOf$default;
    }

    private static final boolean TOValueScreen$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue TOValueScreen$lambda$10(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue TOValueScreen$lambda$13(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TOValueScreen$lambda$16(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$39(SmithersContext smithersContext, final MonetaryValue monetaryValue, final MviViewModel mviViewModel, final MonetaryValue monetaryValue2, final MutableState mutableState, State state, MutableState mutableState2, final MutableState mutableState3, Composer composer, int i) {
        ComposableLambda composableLambda;
        Composer composer2;
        ComposableLambda composableLambda2;
        ComposerKt.sourceInformation(composer, "C134@5497L9035:TOValueScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-721379536, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOValueScreen.<anonymous> (TOValueScreen.kt:134)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1188314470, "C140@5841L10,141@5899L6,137@5599L343,146@6204L10,147@6265L6,143@5959L353,149@6329L10,153@6607L10,154@6668L6,150@6356L355,159@6818L1095,157@6729L1702,188@8448L10,192@8729L10,193@8790L6,189@8475L358,198@8986L6,199@9082L6,200@9187L63,195@8850L1945,231@10812L10,235@11087L10,236@11148L6,232@10839L352,242@11447L327,238@11208L584,253@12048L119,249@11809L376:TOValueScreen.kt#mooe5n");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14801x478fb894(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65528);
            boolean z = false;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14800x302ae23f(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            SpacersKt.Spacer16(composer, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14794x13175a54(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            TextFieldValue TOValueScreen$lambda$10 = TOValueScreen$lambda$10(mutableState);
            MonetaryVisualTransformation monetaryVisualTransformation = new MonetaryVisualTransformation(monetaryValue, z, 2, null);
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            String formatAmount = monetaryValue.formatAmount(ZERO, 2);
            boolean z2 = TOValueScreen$lambda$0(state).getTotalValueError() != null;
            final String totalValueError = TOValueScreen$lambda$0(state).getTotalValueError();
            if (totalValueError == null) {
                composer.startReplaceGroup(1190664795);
                composer.endReplaceGroup();
                composableLambda = null;
            } else {
                composer.startReplaceGroup(1190664796);
                ComposerKt.sourceInformation(composer, "*183@8275L12");
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1869026916, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TOValueScreen$lambda$39$lambda$38$lambda$23$lambda$22;
                        TOValueScreen$lambda$39$lambda$38$lambda$23$lambda$22 = TOValueScreenKt.TOValueScreen$lambda$39$lambda$38$lambda$23$lambda$22(totalValueError, (Composer) obj, ((Integer) obj2).intValue());
                        return TOValueScreen$lambda$39$lambda$38$lambda$23$lambda$22;
                    }
                }, composer, 54);
                composer.endReplaceGroup();
                composableLambda = rememberComposableLambda;
            }
            int m8521getNumberPjHm6EE = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
            int m8467getNexteUduSuo = ImeAction.INSTANCE.m8467getNexteUduSuo();
            ComposerKt.sourceInformationMarkerStart(composer, 315458573, "CC(remember):TOValueScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(monetaryValue) | composer.changedInstance(mviViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit TOValueScreen$lambda$39$lambda$38$lambda$25$lambda$24;
                        TOValueScreen$lambda$39$lambda$38$lambda$25$lambda$24 = TOValueScreenKt.TOValueScreen$lambda$39$lambda$38$lambda$25$lambda$24(MonetaryValue.this, mviViewModel, mutableState, (TextFieldValue) obj);
                        return TOValueScreen$lambda$39$lambda$38$lambda$25$lambda$24;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i2 = 2;
            TextFieldKt.m12201MfTextFielduWq5Gpg(TOValueScreen$lambda$10, (Function1) rememberedValue, null, 1, m8521getNumberPjHm6EE, m8467getNexteUduSuo, monetaryVisualTransformation, formatAmount, z2, composableLambda, null, null, null, composer, 224256, 0, 7172);
            SpacersKt.Spacer16(composer, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14792x8003b308(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            Modifier border = BorderKt.border(BackgroundKt.m646backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), null, 2, null), BorderStrokeKt.m676BorderStrokecXLIe8U(Dp.m8848constructorimpl(1), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12587getRegular0d7_KjU()), new MoneyfarmShapes(null, null, null, null, 15, null).getSmall());
            ComposerKt.sourceInformationMarkerStart(composer, 315533349, "CC(remember):TOValueScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(mviViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOValueScreen$lambda$39$lambda$38$lambda$27$lambda$26;
                        TOValueScreen$lambda$39$lambda$38$lambda$27$lambda$26 = TOValueScreenKt.TOValueScreen$lambda$39$lambda$38$lambda$27$lambda$26(MviViewModel.this);
                        return TOValueScreen$lambda$39$lambda$38$lambda$27$lambda$26;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(border, false, null, null, null, (Function0) rememberedValue2, 15, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m687clickableoSLSa3U$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 22429449, "C202@9291L1486:TOValueScreen.kt#mooe5n");
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m1222paddingVpY3zN4);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1776220242, "C227@10696L6,223@10441L314:TOValueScreen.kt#mooe5n");
            if (TOValueScreen$lambda$16(mutableState2).length() > 0) {
                composer.startReplaceGroup(1776232610);
                ComposerKt.sourceInformation(composer, "211@9789L10,212@9862L6,209@9669L312");
                TextKt.m2626Text4IGK_g(TOValueScreen$lambda$16(mutableState2), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1776604703);
                ComposerKt.sourceInformation(composer, "218@10200L10,219@10273L6,216@10043L347");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13243getCommonFieldDateHintDDMMYYYYJxLJQgU(), new MfSParam[0]), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("calendar-01"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 48);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacersKt.Spacer16(composer, 0);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14799x2fcbf267(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            Composer composer3 = composer;
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13926getGenericYesJxLJQgU(), new MfSParam[0]);
            boolean transferEverything = TOValueScreen$lambda$0(state).getTransferEverything();
            ComposerKt.sourceInformationMarkerStart(composer3, 315605933, "CC(remember):TOValueScreen.kt#9igjgp");
            boolean changedInstance3 = composer3.changedInstance(monetaryValue2) | composer3.changedInstance(mviViewModel);
            Object rememberedValue3 = composer3.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOValueScreen$lambda$39$lambda$38$lambda$31$lambda$30;
                        TOValueScreen$lambda$39$lambda$38$lambda$31$lambda$30 = TOValueScreenKt.TOValueScreen$lambda$39$lambda$38$lambda$31$lambda$30(MonetaryValue.this, mviViewModel, mutableState3);
                        return TOValueScreen$lambda$39$lambda$38$lambda$31$lambda$30;
                    }
                };
                composer3.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            TickersKt.Radiobox(mo10998smithersCeaDx_A, (Function0) rememberedValue3, m1225paddingqDBjuR0$default, null, transferEverything, composer3, 0, 8);
            Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13916getGenericNoJxLJQgU(), new MfSParam[0]);
            boolean z3 = !TOValueScreen$lambda$0(state).getTransferEverything();
            ComposerKt.sourceInformationMarkerStart(composer3, 315624957, "CC(remember):TOValueScreen.kt#9igjgp");
            boolean changedInstance4 = composer3.changedInstance(mviViewModel);
            Object rememberedValue4 = composer3.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOValueScreen$lambda$39$lambda$38$lambda$33$lambda$32;
                        TOValueScreen$lambda$39$lambda$38$lambda$33$lambda$32 = TOValueScreenKt.TOValueScreen$lambda$39$lambda$38$lambda$33$lambda$32(MviViewModel.this);
                        return TOValueScreen$lambda$39$lambda$38$lambda$33$lambda$32;
                    }
                };
                composer3.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            TickersKt.Radiobox(mo10998smithersCeaDx_A2, (Function0) rememberedValue4, m1225paddingqDBjuR0$default2, null, z3, composer3, 0, 8);
            if (TOValueScreen$lambda$0(state).getTransferEverything()) {
                composer3.startReplaceGroup(1182482780);
            } else {
                composer3.startReplaceGroup(1194691665);
                ComposerKt.sourceInformation(composer3, "258@12257L10,262@12555L10,263@12620L6,259@12288L379,267@12784L1162,265@12688L1812");
                SpacersKt.Spacer16(composer3, 0);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14798x72730cfe(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
                TextFieldValue TOValueScreen$lambda$13 = TOValueScreen$lambda$13(mutableState3);
                MonetaryVisualTransformation monetaryVisualTransformation2 = new MonetaryVisualTransformation(monetaryValue2, z, i2, null);
                BigDecimal ZERO2 = BigDecimal.ZERO;
                Intrinsics.checkNotNullExpressionValue(ZERO2, "ZERO");
                String formatAmount2 = monetaryValue2.formatAmount(ZERO2, 2);
                if (TOValueScreen$lambda$0(state).getPartValueError() != null) {
                    z = true;
                }
                final String partValueError = TOValueScreen$lambda$0(state).getPartValueError();
                if (partValueError == null) {
                    composer.startReplaceGroup(1196665651);
                    composer.endReplaceGroup();
                    composableLambda2 = null;
                } else {
                    composer.startReplaceGroup(1196665652);
                    ComposerKt.sourceInformation(composer, "*291@14328L12");
                    ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(582614040, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit TOValueScreen$lambda$39$lambda$38$lambda$35$lambda$34;
                            TOValueScreen$lambda$39$lambda$38$lambda$35$lambda$34 = TOValueScreenKt.TOValueScreen$lambda$39$lambda$38$lambda$35$lambda$34(partValueError, (Composer) obj, ((Integer) obj2).intValue());
                            return TOValueScreen$lambda$39$lambda$38$lambda$35$lambda$34;
                        }
                    }, composer, 54);
                    composer.endReplaceGroup();
                    composableLambda2 = rememberComposableLambda2;
                }
                int m8521getNumberPjHm6EE2 = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
                int m8467getNexteUduSuo2 = ImeAction.INSTANCE.m8467getNexteUduSuo();
                ComposerKt.sourceInformationMarkerStart(composer, 315649552, "CC(remember):TOValueScreen.kt#9igjgp");
                boolean changedInstance5 = composer.changedInstance(monetaryValue2) | composer.changedInstance(mviViewModel);
                Object rememberedValue5 = composer.rememberedValue();
                if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit TOValueScreen$lambda$39$lambda$38$lambda$37$lambda$36;
                            TOValueScreen$lambda$39$lambda$38$lambda$37$lambda$36 = TOValueScreenKt.TOValueScreen$lambda$39$lambda$38$lambda$37$lambda$36(MonetaryValue.this, mviViewModel, mutableState3, (TextFieldValue) obj);
                            return TOValueScreen$lambda$39$lambda$38$lambda$37$lambda$36;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TextFieldKt.m12201MfTextFielduWq5Gpg(TOValueScreen$lambda$13, (Function1) rememberedValue5, null, 1, m8521getNumberPjHm6EE2, m8467getNexteUduSuo2, monetaryVisualTransformation2, formatAmount2, z, composableLambda2, null, null, null, composer, 224256, 0, 7172);
                composer3 = composer;
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$39$lambda$38$lambda$25$lambda$24(MonetaryValue monetaryValue, MviViewModel mviViewModel, MutableState mutableState, TextFieldValue newInput) {
        TextFieldValue m8529copy3r_uNRQ$default;
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        if (newInput.getText().length() != 0) {
            if (!StringsKt.isBlank(newInput.getText())) {
                monetaryValue.parseMonetaryValue(newInput.getText());
                String str = monetaryValue.get_formattedValueWithoutCurrency();
                if (!Intrinsics.areEqual(newInput.getText(), TOValueScreen$lambda$10(mutableState).getText())) {
                    m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(newInput, str, TextRangeKt.TextRange(str.length()), (TextRange) null, 4, (Object) null);
                } else {
                    m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(newInput, str, 0L, (TextRange) null, 6, (Object) null);
                }
                mutableState.setValue(m8529copy3r_uNRQ$default);
            }
        } else {
            mutableState.setValue(newInput);
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            monetaryValue.setValue(ZERO);
            mviViewModel.onIntent(new TOValue.UserIntent.TotalValueUpdated(null));
        }
        mviViewModel.onIntent(new TOValue.UserIntent.TotalValueUpdated(monetaryValue.get_value()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$39$lambda$38$lambda$23$lambda$22(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C183@8277L8:TOValueScreen.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1869026916, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOValueScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TOValueScreen.kt:183)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$39$lambda$38$lambda$27$lambda$26(MviViewModel mviViewModel) {
        mviViewModel.onIntent(TOValue.UserIntent.NavigateToDateDialog.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$39$lambda$38$lambda$31$lambda$30(MonetaryValue monetaryValue, MviViewModel mviViewModel, MutableState mutableState) {
        mutableState.setValue(new TextFieldValue("", 0L, (TextRange) null, 6, (DefaultConstructorMarker) null));
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        monetaryValue.setValue(ZERO);
        mviViewModel.onIntent(new TOValue.UserIntent.PartValueUpdated(null));
        mviViewModel.onIntent(new TOValue.UserIntent.TransferEverythingUpdated(true));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$39$lambda$38$lambda$33$lambda$32(MviViewModel mviViewModel) {
        mviViewModel.onIntent(new TOValue.UserIntent.TransferEverythingUpdated(false));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$39$lambda$38$lambda$37$lambda$36(MonetaryValue monetaryValue, MviViewModel mviViewModel, MutableState mutableState, TextFieldValue newInput) {
        TextFieldValue m8529copy3r_uNRQ$default;
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        if (newInput.getText().length() != 0) {
            if (!StringsKt.isBlank(newInput.getText())) {
                monetaryValue.parseMonetaryValue(newInput.getText());
                String str = monetaryValue.get_formattedValueWithoutCurrency();
                if (!Intrinsics.areEqual(newInput.getText(), TOValueScreen$lambda$13(mutableState).getText())) {
                    m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(newInput, str, TextRangeKt.TextRange(str.length()), (TextRange) null, 4, (Object) null);
                } else {
                    m8529copy3r_uNRQ$default = TextFieldValue.m8529copy3r_uNRQ$default(newInput, str, 0L, (TextRange) null, 6, (Object) null);
                }
                mutableState.setValue(m8529copy3r_uNRQ$default);
                mviViewModel.onIntent(new TOValue.UserIntent.PartValueUpdated(monetaryValue.get_value()));
            }
        } else {
            mutableState.setValue(newInput);
            BigDecimal ZERO = BigDecimal.ZERO;
            Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
            monetaryValue.setValue(ZERO);
            mviViewModel.onIntent(new TOValue.UserIntent.PartValueUpdated(null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$39$lambda$38$lambda$35$lambda$34(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C291@14330L8:TOValueScreen.kt#mooe5n");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(582614040, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOValueScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TOValueScreen.kt:291)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TOValueScreen$lambda$43(SmithersContext smithersContext, final MviViewModel mviViewModel, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C300@14578L525:TOValueScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1910897, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TOValueScreen.<anonymous> (TOValueScreen.kt:300)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 882414798, "C308@15004L85,303@14723L366:TOValueScreen.kt#mooe5n");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean isContinueButtonEnabled = TOValueScreen$lambda$0(state).isContinueButtonEnabled();
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -387168292, "CC(remember):TOValueScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(mviViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TOValueScreen$lambda$43$lambda$42$lambda$41$lambda$40;
                        TOValueScreen$lambda$43$lambda$42$lambda$41$lambda$40 = TOValueScreenKt.TOValueScreen$lambda$43$lambda$42$lambda$41$lambda$40(MviViewModel.this);
                        return TOValueScreen$lambda$43$lambda$42$lambda$41$lambda$40;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, primary, null, null, null, isContinueButtonEnabled, false, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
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
    public static final Unit TOValueScreen$lambda$43$lambda$42$lambda$41$lambda$40(MviViewModel mviViewModel) {
        mviViewModel.onIntent(TOValue.UserIntent.Submit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static final void TransferOnlyValue_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-124511444);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnlyValue_Preview)333@15558L517:TOValueScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-124511444, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyValue_Preview (TOValueScreen.kt:332)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOValueScreenKt.INSTANCE.getLambda$1648155855$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnlyValue_Preview$lambda$47;
                    TransferOnlyValue_Preview$lambda$47 = TOValueScreenKt.TransferOnlyValue_Preview$lambda$47(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnlyValue_Preview$lambda$47;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TOValue.State TOValueScreen$lambda$0(State<TOValue.State> state) {
        return state.getValue();
    }
}
