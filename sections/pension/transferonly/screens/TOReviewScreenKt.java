package com.moneyfarm.sections.pension.transferonly.screens;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.moneyfarm.MviViewModel;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.core.utils.MonetaryValue;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOReview;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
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
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: TOReviewScreen.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\u001aL\u0010\u0000\u001a\u00020\u00012\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00032!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\f\u001a\u001d\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"TransferOnlyReview", "", "viewModel", "Lcom/moneyfarm/MviViewModel;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$State;", "Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;", "Lcom/moneyfarm/sections/pension/transferonly/screens/TOReview$UserIntent;", "navigateTo", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "route", "(Lcom/moneyfarm/MviViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "FctDataRow", "title", "", "value", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "TransferOnlyReview_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "uiState", "working", "", "termsAccepted"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TOReviewScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FctDataRow$lambda$31(String str, String str2, int i, Composer composer, int i2) {
        FctDataRow(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReview$lambda$30(MviViewModel mviViewModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        TransferOnlyReview(mviViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReview_Preview$lambda$32(int i, Composer composer, int i2) {
        TransferOnlyReview_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if ((r28 & 1) != 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferOnlyReview(MviViewModel<TOReview.State, TransferOnlyRoute, TOReview.UserIntent> mviViewModel, final Function1<? super TransferOnlyRoute, Unit> navigateTo, Composer composer, final int i, final int i2) {
        final MviViewModel<TOReview.State, TransferOnlyRoute, TOReview.UserIntent> mviViewModel2;
        int i3;
        Composer composer2;
        int i4;
        MviViewModel<TOReview.State, TransferOnlyRoute, TOReview.UserIntent> mviViewModel3;
        MutableState mutableState;
        int i5;
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        Composer startRestartGroup = composer.startRestartGroup(256105290);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnlyReview)N(viewModel,navigateTo)63@3041L16,64@3085L7,67@3172L100,67@3130L142,73@3307L7,74@3373L35,74@3356L52,75@3451L25,75@3434L42,83@3687L7444,77@3482L7649:TOReviewScreen.kt#mooe5n");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                mviViewModel2 = mviViewModel;
                if (startRestartGroup.changedInstance(mviViewModel2)) {
                    i5 = 4;
                    i3 = i | i5;
                }
            } else {
                mviViewModel2 = mviViewModel;
            }
            i5 = 2;
            i3 = i | i5;
        } else {
            mviViewModel2 = mviViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(navigateTo) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "62@2920L34");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    startRestartGroup.startReplaceableGroup(-924953623);
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(TOReviewViewModel.class), current.getViewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, KoinApplicationKt.currentKoinScope(startRestartGroup, 0), null);
                    startRestartGroup.endReplaceableGroup();
                    mviViewModel2 = (MviViewModel) resolveViewModel;
                    i3 &= -15;
                }
                final MviViewModel<TOReview.State, TransferOnlyRoute, TOReview.UserIntent> mviViewModel4 = mviViewModel2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(256105290, i3, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyReview (TOReviewScreen.kt:62)");
                }
                final State collectAsState = SnapshotStateKt.collectAsState(mviViewModel4.getState(), null, startRestartGroup, 0, 1);
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                Flow<TransferOnlyRoute> navigationEvent = mviViewModel4.getNavigationEvent();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1304059726, "CC(remember):TOReviewScreen.kt#9igjgp");
                boolean changedInstance = ((i3 & b.p) == 32) | startRestartGroup.changedInstance(mviViewModel4);
                TOReviewScreenKt$TransferOnlyReview$1$1 rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new TOReviewScreenKt$TransferOnlyReview$1$1(mviViewModel4, navigateTo, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(navigationEvent, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, 0);
                ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localActivity);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final ComponentActivity componentActivity = (ComponentActivity) consume2;
                Object[] objArr = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1304066093, "CC(remember):TOReviewScreen.kt#9igjgp");
                boolean changed = startRestartGroup.changed(collectAsState);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState TransferOnlyReview$lambda$3$lambda$2;
                            TransferOnlyReview$lambda$3$lambda$2 = TOReviewScreenKt.TransferOnlyReview$lambda$3$lambda$2(State.this);
                            return TransferOnlyReview$lambda$3$lambda$2;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final MutableState mutableState2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) rememberedValue2, startRestartGroup, 0);
                Object[] objArr2 = new Object[0];
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1304068579, "CC(remember):TOReviewScreen.kt#9igjgp");
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            MutableState TransferOnlyReview$lambda$7$lambda$6;
                            TransferOnlyReview$lambda$7$lambda$6 = TOReviewScreenKt.TransferOnlyReview$lambda$7$lambda$6();
                            return TransferOnlyReview$lambda$7$lambda$6;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final MutableState mutableState3 = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) rememberedValue3, startRestartGroup, 48);
                Modifier testTag = TestTagKt.testTag(PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), "list");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1304083550, "CC(remember):TOReviewScreen.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(smithersContext) | startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(mviViewModel4) | startRestartGroup.changed(mutableState2) | startRestartGroup.changed(mutableState3) | startRestartGroup.changedInstance(componentActivity);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    i4 = 1;
                    Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit TransferOnlyReview$lambda$27$lambda$26;
                            TransferOnlyReview$lambda$27$lambda$26 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26(SmithersContext.this, collectAsState, mviViewModel4, mutableState2, mutableState3, componentActivity, (LazyListScope) obj);
                            return TransferOnlyReview$lambda$27$lambda$26;
                        }
                    };
                    mviViewModel3 = mviViewModel4;
                    mutableState = mutableState2;
                    startRestartGroup.updateRememberedValue(function1);
                    rememberedValue4 = function1;
                } else {
                    mutableState = mutableState2;
                    i4 = 1;
                    mviViewModel3 = mviViewModel4;
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                int i6 = i4;
                composer2 = startRestartGroup;
                MviViewModel<TOReview.State, TransferOnlyRoute, TOReview.UserIntent> mviViewModel5 = mviViewModel3;
                LazyDslKt.LazyColumn(testTag, null, null, false, null, null, null, false, null, (Function1) rememberedValue4, composer2, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
                if (!TransferOnlyReview$lambda$4(mutableState)) {
                    composer2.startReplaceGroup(1767995128);
                } else {
                    composer2.startReplaceGroup(1779066437);
                    ComposerKt.sourceInformation(composer2, "255@11264L3,252@11160L291");
                    Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, i6, null);
                    Unit unit = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1304318573, "CC(remember):TOReviewScreen.kt#9igjgp");
                    TOReviewScreenKt$TransferOnlyReview$3$1 rememberedValue5 = composer2.rememberedValue();
                    if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new PointerInputEventHandler() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$TransferOnlyReview$3$1
                            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                            public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                                return Unit.INSTANCE;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(fillMaxSize$default, unit, (PointerInputEventHandler) rememberedValue5);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, pointerInput);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
                    Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1181746132, "C258@11341L100:TOReviewScreen.kt#mooe5n");
                    ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 0L, 0.0f, 0L, 0, composer2, 0, 30);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mviViewModel2 = mviViewModel5;
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnlyReview$lambda$30;
                    TransferOnlyReview$lambda$30 = TOReviewScreenKt.TransferOnlyReview$lambda$30(MviViewModel.this, navigateTo, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnlyReview$lambda$30;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TransferOnlyReview$lambda$3$lambda$2(State state) {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(TransferOnlyReview$lambda$0(state).getWorking()), null, 2, null);
        return mutableStateOf$default;
    }

    private static final boolean TransferOnlyReview$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TransferOnlyReview$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState TransferOnlyReview$lambda$7$lambda$6() {
        MutableState mutableStateOf$default;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        return mutableStateOf$default;
    }

    private static final boolean TransferOnlyReview$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TransferOnlyReview$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReview$lambda$27$lambda$26(final SmithersContext smithersContext, State state, final MviViewModel mviViewModel, final MutableState mutableState, final MutableState mutableState2, final ComponentActivity componentActivity, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1927048801, true, new Function3() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferOnlyReview$lambda$27$lambda$26$lambda$10;
                TransferOnlyReview$lambda$27$lambda$26$lambda$10 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26$lambda$10(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferOnlyReview$lambda$27$lambda$26$lambda$10;
            }
        }), 3, null);
        final List<TransferEntity> transfers = TransferOnlyReview$lambda$0(state).getTransfers();
        final Function2 function2 = new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Object TransferOnlyReview$lambda$27$lambda$26$lambda$11;
                TransferOnlyReview$lambda$27$lambda$26$lambda$11 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26$lambda$11(((Integer) obj).intValue(), (TransferEntity) obj2);
                return TransferOnlyReview$lambda$27$lambda$26$lambda$11;
            }
        };
        LazyColumn.items(transfers.size(), new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$TransferOnlyReview$lambda$27$lambda$26$$inlined$itemsIndexed$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function2.this.invoke(Integer.valueOf(i), transfers.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$TransferOnlyReview$lambda$27$lambda$26$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                transfers.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$TransferOnlyReview$lambda$27$lambda$26$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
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
                final TransferEntity transferEntity = (TransferEntity) transfers.get(i);
                composer.startReplaceGroup(858572186);
                ComposerKt.sourceInformation(composer, "CN(index,transfer)*106@4672L3473,102@4529L3616,179@8158L9:TOReviewScreen.kt#mooe5n");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                CardBorder.Default r4 = CardBorder.Default.INSTANCE;
                final MviViewModel mviViewModel2 = mviViewModel;
                final SmithersContext smithersContext2 = smithersContext;
                CardSimpleKt.CardSimple(fillMaxWidth$default, r4, null, ComposableLambdaKt.rememberComposableLambda(-237203739, true, new Function2<Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$TransferOnlyReview$2$1$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        String mo10998smithersCeaDx_A;
                        ComposerKt.sourceInformation(composer2, "C107@4690L3441:TOReviewScreen.kt#mooe5n");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-237203739, i4, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyReview.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TOReviewScreen.kt:107)");
                        }
                        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
                        final TransferEntity transferEntity2 = TransferEntity.this;
                        final MviViewModel<TOReview.State, TransferOnlyRoute, TOReview.UserIntent> mviViewModel3 = mviViewModel2;
                        SmithersContext smithersContext3 = smithersContext2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default2);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
                        Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                        }
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1796178140, "C112@4869L1169:TOReviewScreen.kt#mooe5n");
                        Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null);
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1225paddingqDBjuR0$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                        Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                            m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                            m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                        }
                        Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -528243202, "C124@5458L10,125@5524L6,118@5146L429,128@5666L128,133@5956L6,127@5600L416:TOReviewScreen.kt#mooe5n");
                        TextKt.m2626Text4IGK_g(transferEntity2.getProviderName(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m8756getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getH6(), composer2, 0, 3120, 55288);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 398617791, "CC(remember):TOReviewScreen.kt#9igjgp");
                        boolean changedInstance = composer2.changedInstance(mviViewModel3) | composer2.changedInstance(transferEntity2);
                        Object rememberedValue = composer2.rememberedValue();
                        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$TransferOnlyReview$2$1$3$1$1$1$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    mviViewModel3.onIntent(new TOReview.UserIntent.DeleteTransfer(transferEntity2));
                                }
                            };
                            composer2.updateRememberedValue(rememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("delete-02"), null, ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, composer2, HugeIcons.$stable | 48, 48);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.startReplaceGroup(889261209);
                        ComposerKt.sourceInformation(composer2, "*138@6116L199,142@6340L10");
                        TOReviewScreenKt.FctDataRow(smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14825x8801c9cd(), new MfSParam[0]), transferEntity2.getPensionReference(), composer2, 0);
                        SpacersKt.Spacer16(composer2, 0);
                        Unit unit = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        composer2.startReplaceGroup(889272749);
                        ComposerKt.sourceInformation(composer2, "*154@6813L688,163@7526L10");
                        transferEntity2.getTransferredValue();
                        MonetaryValue monetaryValue = new MonetaryValue(smithersContext3.currentPlatform(), 0, 2, null);
                        monetaryValue.setValue(transferEntity2.getTransferredValue());
                        MonetaryValue monetaryValue2 = new MonetaryValue(smithersContext3.currentPlatform(), 0, 2, null);
                        monetaryValue2.setValue(transferEntity2.getTotalValue());
                        String mo10998smithersCeaDx_A2 = smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14822getPensionTransferTransferOnlyPageReviewTransferAmountJxLJQgU(), new MfSParam[0]);
                        MfS.Companion companion2 = MfS.INSTANCE;
                        String m14823x176bfa13 = MfSSmithersKey.INSTANCE.m14823x176bfa13();
                        MfSParam[] mfSParamArr = new MfSParam[3];
                        mfSParamArr[0] = new MfSParam(MfSParam.Key.IsFullTransfer.INSTANCE, transferEntity2.getTransferredValue().compareTo(BigDecimal.ZERO) <= 0);
                        mfSParamArr[1] = new MfSParam(MfSParam.Key.FullAmount.INSTANCE, monetaryValue2.get_formattedValueWithCurrency());
                        mfSParamArr[2] = new MfSParam(MfSParam.Key.TransferAmount.INSTANCE, monetaryValue.get_formattedValueWithCurrency());
                        TOReviewScreenKt.FctDataRow(mo10998smithersCeaDx_A2, companion2.m12700smithersCeaDx_A(m14823x176bfa13, mfSParamArr), composer2, 0);
                        SpacersKt.Spacer16(composer2, 0);
                        Unit unit2 = Unit.INSTANCE;
                        composer2.endReplaceGroup();
                        Boolean hasBankruptcyOrder = transferEntity2.getHasBankruptcyOrder();
                        if (hasBankruptcyOrder == null) {
                            composer2.startReplaceGroup(1798811278);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(1798811279);
                            ComposerKt.sourceInformation(composer2, "*167@7639L417,175@8081L10");
                            boolean booleanValue = hasBankruptcyOrder.booleanValue();
                            String mo10998smithersCeaDx_A3 = smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14824xd3630f6f(), new MfSParam[0]);
                            if (booleanValue) {
                                mo10998smithersCeaDx_A = smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13926getGenericYesJxLJQgU(), new MfSParam[0]);
                            } else {
                                mo10998smithersCeaDx_A = smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13916getGenericNoJxLJQgU(), new MfSParam[0]);
                            }
                            TOReviewScreenKt.FctDataRow(mo10998smithersCeaDx_A3, mo10998smithersCeaDx_A, composer2, 0);
                            SpacersKt.Spacer16(composer2, 0);
                            Unit unit3 = Unit.INSTANCE;
                            composer2.endReplaceGroup();
                            Unit unit4 = Unit.INSTANCE;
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
                    }
                }, composer, 54), composer, 3126, 4);
                SpacersKt.Spacer8(composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-548095914, true, new Function3() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferOnlyReview$lambda$27$lambda$26$lambda$17;
                TransferOnlyReview$lambda$27$lambda$26$lambda$17 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26$lambda$17(MviViewModel.this, mutableState, smithersContext, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferOnlyReview$lambda$27$lambda$26$lambda$17;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1661028567, true, new Function3() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferOnlyReview$lambda$27$lambda$26$lambda$25;
                TransferOnlyReview$lambda$27$lambda$26$lambda$25 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26$lambda$25(SmithersContext.this, mutableState2, mviViewModel, componentActivity, mutableState, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferOnlyReview$lambda$27$lambda$26$lambda$25;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReview$lambda$27$lambda$26$lambda$10(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C89@3958L10,90@4012L6,85@3716L335,94@4213L10,95@4270L6,92@4064L338:TOReviewScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1927048801, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyReview.<anonymous>.<anonymous>.<anonymous> (TOReviewScreen.kt:85)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14820getPensionTransferTransferOnlyPageReviewHeaderTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14819getPensionTransferTransferOnlyPageReviewHeaderMarkdownJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object TransferOnlyReview$lambda$27$lambda$26$lambda$11(int i, TransferEntity transfer) {
        Intrinsics.checkNotNullParameter(transfer, "transfer");
        return transfer.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReview$lambda$27$lambda$26$lambda$17(final MviViewModel mviViewModel, MutableState mutableState, final SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C186@8341L102,190@8503L1079,183@8206L1376,213@9595L10:TOReviewScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-548095914, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyReview.<anonymous>.<anonymous>.<anonymous> (TOReviewScreen.kt:183)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z = !TransferOnlyReview$lambda$4(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, 1560808924, "CC(remember):TOReviewScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(mviViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$14$lambda$13;
                        TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$14$lambda$13 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$14$lambda$13(MviViewModel.this);
                        return TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CardSimpleKt.CardSimple(ClickableKt.m687clickableoSLSa3U$default(fillMaxWidth$default, z, null, null, null, (Function0) rememberedValue, 14, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(524497736, true, new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$16;
                    TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$16 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$16(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$16;
                }
            }, composer, 54), composer, 3120, 4);
            SpacersKt.Spacer16(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$14$lambda$13(MviViewModel mviViewModel) {
        mviViewModel.onIntent(TOReview.UserIntent.AddNewTransfer.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReview$lambda$27$lambda$26$lambda$17$lambda$16(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C191@8521L1047:TOReviewScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(524497736, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyReview.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TOReviewScreen.kt:191)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1331378982, "C200@8943L6,201@9036L6,197@8765L331,208@9437L10,209@9503L6,203@9117L433:TOReviewScreen.kt#mooe5n");
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("plus-sign"), null, null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 212);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14810x83cbaba2(), new MfSParam[0]), RowScope.weight$default(rowScopeInstance, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65528);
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
    public static final Unit TransferOnlyReview$lambda$27$lambda$26$lambda$25(SmithersContext smithersContext, final MutableState mutableState, final MviViewModel mviViewModel, final ComponentActivity componentActivity, final MutableState mutableState2, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C216@9643L10,217@9666L1449:TOReviewScreen.kt#mooe5n");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1661028567, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyReview.<anonymous>.<anonymous>.<anonymous> (TOReviewScreen.kt:216)");
            }
            SpacersKt.Spacer32(composer, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1851523447, "C222@10017L199,226@10258L292,218@9712L856,235@10585L10,242@10941L133,236@10612L462,246@11091L10:TOReviewScreen.kt#mooe5n");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14809x9856db74(), new MfSParam[0]);
            CheckboxState checkboxState = TransferOnlyReview$lambda$8(mutableState) ? CheckboxState.Filled : CheckboxState.Empty;
            boolean z = !TransferOnlyReview$lambda$4(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 910113332, "CC(remember):TOReviewScreen.kt#9igjgp");
            boolean changed = composer.changed(mutableState) | composer.changedInstance(mviViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$19$lambda$18;
                        TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$19$lambda$18 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$19$lambda$18(MviViewModel.this, mutableState);
                        return TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 910121137, "CC(remember):TOReviewScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(componentActivity);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20;
                        TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20(ComponentActivity.this, (String) obj);
                        return Boolean.valueOf(TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.CheckboxMarkdown(mo10998smithersCeaDx_A, function0, null, z, null, (Function1) rememberedValue2, checkboxState, composer, 0, 20);
            SpacersKt.Spacer24(composer, 0);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14811getPensionTransferTransferOnlyPageReviewCtaConfirmJxLJQgU(), new MfSParam[0]);
            boolean z2 = !TransferOnlyReview$lambda$4(mutableState2) && TransferOnlyReview$lambda$8(mutableState);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 910142834, "CC(remember):TOReviewScreen.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState2) | composer.changedInstance(mviViewModel);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                        TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22 = TOReviewScreenKt.TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(MviViewModel.this, mutableState2);
                        return TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A2, fillMaxWidth$default, primary, null, null, null, z2, false, (Function0) rememberedValue3, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            SpacersKt.Spacer24(composer, 0);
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
    public static final Unit TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$19$lambda$18(MviViewModel mviViewModel, MutableState mutableState) {
        TransferOnlyReview$lambda$9(mutableState, !TransferOnlyReview$lambda$8(mutableState));
        mviViewModel.onIntent(new TOReview.UserIntent.ClickedTermsAndConditions(TransferOnlyReview$lambda$8(mutableState)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20(ComponentActivity componentActivity, String str) {
        if (str == null || componentActivity == null) {
            return false;
        }
        CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, componentActivity, str, false, false, false, 0L, 60, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferOnlyReview$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(MviViewModel mviViewModel, MutableState mutableState) {
        TransferOnlyReview$lambda$5(mutableState, true);
        mviViewModel.onIntent(TOReview.UserIntent.ConfirmAndContinue.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FctDataRow(final String str, String str2, Composer composer, final int i) {
        int i2;
        final String str3;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(430130937);
        ComposerKt.sourceInformation(startRestartGroup, "C(FctDataRow)N(title,value)272@11680L10,273@11730L6,267@11532L229,281@11915L10,282@11964L6,276@11767L232:TOReviewScreen.kt#mooe5n");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            str3 = str2;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(430130937, i2, -1, "com.moneyfarm.sections.pension.transferonly.screens.FctDataRow (TOReviewScreen.kt:266)");
            }
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), composer2, i2 & 14, 0, 65528);
            str3 = str2;
            TextKt.m2626Text4IGK_g(str3, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer2, (i2 >> 3) & 14, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FctDataRow$lambda$31;
                    FctDataRow$lambda$31 = TOReviewScreenKt.FctDataRow$lambda$31(str, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FctDataRow$lambda$31;
                }
            });
        }
    }

    public static final void TransferOnlyReview_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1342870288);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferOnlyReview_Preview)290@12113L1403:TOReviewScreen.kt#mooe5n");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1342870288, i, -1, "com.moneyfarm.sections.pension.transferonly.screens.TransferOnlyReview_Preview (TOReviewScreen.kt:289)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$TOReviewScreenKt.INSTANCE.m20157getLambda$225871885$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.transferonly.screens.TOReviewScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferOnlyReview_Preview$lambda$32;
                    TransferOnlyReview_Preview$lambda$32 = TOReviewScreenKt.TransferOnlyReview_Preview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferOnlyReview_Preview$lambda$32;
                }
            });
        }
    }

    private static final TOReview.State TransferOnlyReview$lambda$0(State<TOReview.State> state) {
        return state.getValue();
    }
}
