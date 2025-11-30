package com.moneyfarm.sections.account.pension;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.InboxConversationsKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.pension.PensionInboxIntent;
import com.moneyfarm.sections.account.pension.PensionInboxState;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PensionInboxScreen.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\u0016\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"PensionInboxScreen", "", "viewModel", "Lcom/moneyfarm/sections/account/pension/PensionInboxViewModel;", "(Lcom/moneyfarm/sections/account/pension/PensionInboxViewModel;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "currentState", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/account/pension/PensionInboxState;", "Lcom/moneyfarm/sections/account/pension/NavigationDirection;", "sendingNewMessage", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PensionInboxScreenKt {

    /* compiled from: PensionInboxScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NavigationDirection.values().length];
            try {
                iArr[NavigationDirection.Forward.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NavigationDirection.Backward.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$32(PensionInboxViewModel pensionInboxViewModel, int i, Composer composer, int i2) {
        PensionInboxScreen(pensionInboxViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PensionInboxScreen(final PensionInboxViewModel viewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-189454010);
        ComposerKt.sourceInformation(startRestartGroup, "C(PensionInboxScreen)N(viewModel)41@1781L7,42@1822L7,43@1891L16,44@1937L34,46@1989L67,46@1977L79,51@2091L301,62@2399L6791,50@2062L7128:PensionInboxScreen.kt#8reoby");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-189454010, i2, -1, "com.moneyfarm.sections.account.pension.PensionInboxScreen (PensionInboxScreen.kt:40)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            final ComponentActivity componentActivity = (ComponentActivity) consume2;
            final State collectAsState = SnapshotStateKt.collectAsState(viewModel.getState(), null, startRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1676669016, "CC(remember):PensionInboxScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1676667319, "CC(remember):PensionInboxScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionInboxScreen$lambda$5$lambda$4;
                        PensionInboxScreen$lambda$5$lambda$4 = PensionInboxScreenKt.PensionInboxScreen$lambda$5$lambda$4(PensionInboxViewModel.this);
                        return PensionInboxScreen$lambda$5$lambda$4;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BackHandlerKt.BackHandler(false, (Function0) rememberedValue2, startRestartGroup, 0, 1);
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1156653179, true, new Function2() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInboxScreen$lambda$7;
                    PensionInboxScreen$lambda$7 = PensionInboxScreenKt.PensionInboxScreen$lambda$7(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInboxScreen$lambda$7;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-13280642, true, new Function3() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PensionInboxScreen$lambda$31;
                    PensionInboxScreen$lambda$31 = PensionInboxScreenKt.PensionInboxScreen$lambda$31(State.this, viewModel, componentActivity, smithersContext, mutableState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PensionInboxScreen$lambda$31;
                }
            }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInboxScreen$lambda$32;
                    PensionInboxScreen$lambda$32 = PensionInboxScreenKt.PensionInboxScreen$lambda$32(PensionInboxViewModel.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInboxScreen$lambda$32;
                }
            });
        }
    }

    private static final boolean PensionInboxScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void PensionInboxScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$5$lambda$4(PensionInboxViewModel pensionInboxViewModel) {
        pensionInboxViewModel.onIntent(PensionInboxIntent.NavigateBack.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$7(final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2140L97,52@2105L277:PensionInboxScreen.kt#8reoby");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1156653179, i, -1, "com.moneyfarm.sections.account.pension.PensionInboxScreen.<anonymous> (PensionInboxScreen.kt:52)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1095678844, true, new Function2() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInboxScreen$lambda$7$lambda$6;
                    PensionInboxScreen$lambda$7$lambda$6 = PensionInboxScreenKt.PensionInboxScreen$lambda$7$lambda$6(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInboxScreen$lambda$7$lambda$6;
                }
            }, composer, 54), null, null, true, ComposableSingletons$PensionInboxScreenKt.INSTANCE.getLambda$2040358136$app_playStoreRelease(), null, null, composer, 27654, 102);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$7$lambda$6(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C54@2162L57:PensionInboxScreen.kt#8reoby");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1095678844, i, -1, "com.moneyfarm.sections.account.pension.PensionInboxScreen.<anonymous>.<anonymous> (PensionInboxScreen.kt:54)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12774getAccountPensionTransfersJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$31(final State state, final PensionInboxViewModel pensionInboxViewModel, final ComponentActivity componentActivity, final SmithersContext smithersContext, final MutableState mutableState, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)63@2420L6764:PensionInboxScreen.kt#8reoby");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-13280642, i2, -1, "com.moneyfarm.sections.account.pension.PensionInboxScreen.<anonymous> (PensionInboxScreen.kt:63)");
            }
            Modifier padding2 = PaddingKt.padding(Modifier.INSTANCE, padding);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, padding2);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1134281389, "C68@2564L6078:PensionInboxScreen.kt#8reoby");
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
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
            Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -736316702, "C71@2723L1109,90@3883L4745,69@2621L6007:PensionInboxScreen.kt#8reoby");
            Pair<PensionInboxState, NavigationDirection> PensionInboxScreen$lambda$0 = PensionInboxScreen$lambda$0(state);
            ComposerKt.sourceInformationMarkerStart(composer, 807530207, "CC(remember):PensionInboxScreen.kt#9igjgp");
            boolean changed = composer.changed(state);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        ContentTransform PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$9$lambda$8;
                        PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$9$lambda$8 = PensionInboxScreenKt.PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$9$lambda$8(State.this, (AnimatedContentTransitionScope) obj);
                        return PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AnimatedContentKt.AnimatedContent(PensionInboxScreen$lambda$0, null, (Function1) rememberedValue, null, "", null, ComposableLambdaKt.rememberComposableLambda(-544250627, true, new Function4() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26;
                    PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26 = PensionInboxScreenKt.PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26(PensionInboxViewModel.this, componentActivity, smithersContext, mutableState, (AnimatedContentScope) obj, (Pair) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26;
                }
            }, composer, 54), composer, 1597440, 42);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (!PensionInboxScreen$lambda$2(mutableState)) {
                composer.startReplaceGroup(1131531998);
            } else {
                composer.startReplaceGroup(1140157903);
                ComposerKt.sourceInformation(composer, "181@8832L6,182@8925L3,178@8697L463");
                Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6103copywmQWz5c$default(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getPrimary().m12618getRegular0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -101760665, "CC(remember):PensionInboxScreen.kt#9igjgp");
                PensionInboxScreenKt$PensionInboxScreen$3$1$2$1 rememberedValue2 = composer.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new PointerInputEventHandler() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$PensionInboxScreen$3$1$2$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            return Unit.INSTANCE;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m646backgroundbw27NRU$default, unit, (PointerInputEventHandler) rememberedValue2);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, pointerInput);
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
                Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 2104272906, "C185@9026L116:PensionInboxScreen.kt#8reoby");
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(boxScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 0L, 0.0f, 0L, 0, composer, 0, 30);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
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
    public static final ContentTransform PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$9$lambda$8(State state, AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        int i = WhenMappings.$EnumSwitchMapping$0[PensionInboxScreen$lambda$0(state).getSecond().ordinal()];
        if (i == 1) {
            return AnimatedContentKt.togetherWith(AnimatedContentTransitionScope.m428slideIntoContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m441getLeftDKzdypw(), AnimationSpecKt.tween$default(300, 0, null, 6, null), null, 4, null), AnimatedContentTransitionScope.m429slideOutOfContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m441getLeftDKzdypw(), AnimationSpecKt.tween$default(300, 0, null, 6, null), null, 4, null));
        }
        if (i == 2) {
            return AnimatedContentKt.togetherWith(AnimatedContentTransitionScope.m428slideIntoContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m442getRightDKzdypw(), AnimationSpecKt.tween$default(300, 0, null, 6, null), null, 4, null), AnimatedContentTransitionScope.m429slideOutOfContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m442getRightDKzdypw(), AnimationSpecKt.tween$default(300, 0, null, 6, null), null, 4, null));
        }
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(300, 0, null, 6, null), 0.0f, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26(final PensionInboxViewModel pensionInboxViewModel, ComponentActivity componentActivity, SmithersContext smithersContext, final MutableState mutableState, AnimatedContentScope AnimatedContent, Pair targetState, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        ComposerKt.sourceInformation(composer, "CN(targetState):PensionInboxScreen.kt#8reoby");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-544250627, i, -1, "com.moneyfarm.sections.account.pension.PensionInboxScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PensionInboxScreen.kt:91)");
        }
        final PensionInboxState pensionInboxState = (PensionInboxState) targetState.getFirst();
        if (Intrinsics.areEqual(pensionInboxState, PensionInboxState.Empty.INSTANCE)) {
            composer.startReplaceGroup(961162876);
            ComposerKt.sourceInformation(composer, "92@4010L1247");
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1239156865, "C106@4982L147,96@4198L1033:PensionInboxScreen.kt#8reoby");
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12777getAccountPensionTransfersInboxEmptyTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12776getAccountPensionTransfersInboxEmptyMarkdownJxLJQgU(), new MfSParam[0]);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("mail-01");
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12775getAccountPensionTransfersInboxEmptyCtaJxLJQgU(), new MfSParam[0]);
            EmptyStateData.Cta.Style style = EmptyStateData.Cta.Style.Link;
            ComposerKt.sourceInformationMarkerStart(composer, -1979611250, "CC(remember):PensionInboxScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(pensionInboxViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$12$lambda$11$lambda$10;
                        PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$12$lambda$11$lambda$10 = PensionInboxScreenKt.PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$12$lambda$11$lambda$10(PensionInboxViewModel.this);
                        return PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$12$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Generic(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, icon, new EmptyStateData.Cta(mo10998smithersCeaDx_A3, style, (Function0) rememberedValue), 1, null), m1221padding3ABfNKs, 0, composer, EmptyStateData.Generic.$stable, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
        } else if (pensionInboxState instanceof PensionInboxState.Error) {
            composer.startReplaceGroup(961204530);
            ComposerKt.sourceInformation(composer, "114@5313L1205");
            Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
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
            Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -842654048, "C125@6047L415,118@5501L991:PensionInboxScreen.kt#8reoby");
            Modifier m1221padding3ABfNKs2 = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A5 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A6 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -304260157, "CC(remember):PensionInboxScreen.kt#9igjgp");
            boolean changed = composer.changed(pensionInboxState) | composer.changedInstance(pensionInboxViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$15$lambda$14$lambda$13;
                        PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$15$lambda$14$lambda$13 = PensionInboxScreenKt.PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$15$lambda$14$lambda$13(PensionInboxState.this, pensionInboxViewModel);
                        return PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$15$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A4, mo10998smithersCeaDx_A5, mo10998smithersCeaDx_A6, (Function0) rememberedValue2, 1, null), m1221padding3ABfNKs2, 0, composer, EmptyStateData.Error.$stable, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(pensionInboxState, PensionInboxState.Loading.INSTANCE)) {
            composer.startReplaceGroup(961244084);
            ComposerKt.sourceInformation(composer, "141@7010L2,135@6573L439");
            int i2 = R.drawable.ic_adviser_inbox;
            ComposerKt.sourceInformationMarkerStart(composer, 961257631, "CC(remember):PensionInboxScreen.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda13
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
            InboxConversationsKt.ConversationItem(true, i2, "12 Feb 2024, 6:43 PM", "Some long over simplified explanatory message", false, (Function0) rememberedValue3, composer, 224646);
            composer.endReplaceGroup();
        } else if (pensionInboxState instanceof PensionInboxState.Conversations) {
            composer.startReplaceGroup(-265699941);
            ComposerKt.sourceInformation(composer, "147@7306L131,150@7485L153,144@7106L562");
            PensionInboxState.Conversations conversations = (PensionInboxState.Conversations) pensionInboxState;
            List<PensionConversationEntity> conversations2 = conversations.getConversations();
            boolean isRefreshing = conversations.isRefreshing();
            ComposerKt.sourceInformationMarkerStart(composer, 961267232, "CC(remember):PensionInboxScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(pensionInboxViewModel);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$19$lambda$18;
                        PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$19$lambda$18 = PensionInboxScreenKt.PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$19$lambda$18(PensionInboxViewModel.this);
                        return PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$19$lambda$18;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0 function0 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 961272982, "CC(remember):PensionInboxScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(pensionInboxViewModel);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$21$lambda$20;
                        PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$21$lambda$20 = PensionInboxScreenKt.PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$21$lambda$20(PensionInboxViewModel.this, (PensionConversationEntity) obj);
                        return PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$21$lambda$20;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ConversationScreenKt.ConversationScreen(conversations2, isRefreshing, function0, (Function1) rememberedValue5, composer, 0);
            composer.endReplaceGroup();
        } else if (pensionInboxState instanceof PensionInboxState.Messages) {
            composer.startReplaceGroup(-265024079);
            ComposerKt.sourceInformation(composer, "162@8034L143,165@8227L226,160@7928L555");
            PensionInboxState.Messages messages = (PensionInboxState.Messages) pensionInboxState;
            if (messages.getNewMessageAdded()) {
                PensionInboxScreen$lambda$3(mutableState, false);
            }
            ComposerKt.sourceInformationMarkerStart(composer, 961290540, "CC(remember):PensionInboxScreen.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(pensionInboxViewModel) | composer.changed(pensionInboxState);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$23$lambda$22;
                        PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$23$lambda$22 = PensionInboxScreenKt.PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$23$lambda$22(PensionInboxViewModel.this, pensionInboxState);
                        return PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$23$lambda$22;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            Function0 function02 = (Function0) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 961296799, "CC(remember):PensionInboxScreen.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(pensionInboxViewModel) | composer.changed(pensionInboxState);
            Object rememberedValue7 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function1() { // from class: com.moneyfarm.sections.account.pension.PensionInboxScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24;
                        PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24 = PensionInboxScreenKt.PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24(PensionInboxViewModel.this, pensionInboxState, mutableState, (String) obj);
                        return PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24;
                    }
                };
                composer.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MessageScreenKt.MessageScreen(messages, function02, (Function1) rememberedValue7, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (!Intrinsics.areEqual(pensionInboxState, PensionInboxState.FinishActivity.INSTANCE)) {
                composer.startReplaceGroup(961163439);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(961307877);
            composer.endReplaceGroup();
            componentActivity.finish();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$12$lambda$11$lambda$10(PensionInboxViewModel pensionInboxViewModel) {
        pensionInboxViewModel.onIntent(PensionInboxIntent.RefreshConversations.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$15$lambda$14$lambda$13(PensionInboxState pensionInboxState, PensionInboxViewModel pensionInboxViewModel) {
        PensionInboxState.Error error = (PensionInboxState.Error) pensionInboxState;
        if (error.getConversation() == null) {
            pensionInboxViewModel.onIntent(PensionInboxIntent.RefreshConversations.INSTANCE);
        } else {
            pensionInboxViewModel.onIntent(new PensionInboxIntent.LoadMessages(error.getConversation()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$19$lambda$18(PensionInboxViewModel pensionInboxViewModel) {
        pensionInboxViewModel.onIntent(PensionInboxIntent.RefreshConversations.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$21$lambda$20(PensionInboxViewModel pensionInboxViewModel, PensionConversationEntity conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        pensionInboxViewModel.onIntent(new PensionInboxIntent.LoadMessages(conversation));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$23$lambda$22(PensionInboxViewModel pensionInboxViewModel, PensionInboxState pensionInboxState) {
        pensionInboxViewModel.onIntent(new PensionInboxIntent.LoadMessages(((PensionInboxState.Messages) pensionInboxState).getConversation()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInboxScreen$lambda$31$lambda$30$lambda$27$lambda$26$lambda$25$lambda$24(PensionInboxViewModel pensionInboxViewModel, PensionInboxState pensionInboxState, MutableState mutableState, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        PensionInboxScreen$lambda$3(mutableState, true);
        pensionInboxViewModel.onIntent(new PensionInboxIntent.SendNewMessage(((PensionInboxState.Messages) pensionInboxState).getConversation(), message));
        return Unit.INSTANCE;
    }

    private static final Pair<PensionInboxState, NavigationDirection> PensionInboxScreen$lambda$0(State<? extends Pair<? extends PensionInboxState, ? extends NavigationDirection>> state) {
        return (Pair) state.getValue();
    }
}
