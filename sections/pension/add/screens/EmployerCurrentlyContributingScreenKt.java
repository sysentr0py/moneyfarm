package com.moneyfarm.sections.pension.add.screens;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EmployerCurrentlyContributingScreen.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a!\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\f\u0010\b\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010\t\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"EmployerCurrentlyContributingScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "defaultValue", "", "(Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Ljava/lang/Boolean;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "currentlyContributing", "sending", "showAlert"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EmployerCurrentlyContributingScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerCurrentlyContributingScreen$lambda$19(AddPensionViewModel addPensionViewModel, Boolean bool, int i, int i2, Composer composer, int i3) {
        EmployerCurrentlyContributingScreen(addPensionViewModel, bool, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void EmployerCurrentlyContributingScreen(AddPensionViewModel addPensionViewModel, Boolean bool, Composer composer, final int i, final int i2) {
        int i3;
        Boolean bool2;
        final Boolean bool3;
        ScopeUpdateScope endRestartGroup;
        Continuation continuation;
        final AddPensionViewModel viewModel = addPensionViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer startRestartGroup = composer.startRestartGroup(-300066888);
        ComposerKt.sourceInformation(startRestartGroup, "C(EmployerCurrentlyContributingScreen)N(viewModel,defaultValue)32@1485L7,33@1526L41,34@1587L34,35@1643L34,37@1683L2833,102@4543L263,102@4522L284:EmployerCurrentlyContributingScreen.kt#ig31en");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            bool2 = bool;
            i3 |= startRestartGroup.changed(bool2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                bool3 = bool2;
            } else {
                Boolean bool4 = i4 != 0 ? null : bool2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-300066888, i3, -1, "com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreen (EmployerCurrentlyContributingScreen.kt:31)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -601464287, "CC(remember):EmployerCurrentlyContributingScreen.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool4, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -601462342, "CC(remember):EmployerCurrentlyContributingScreen.kt#9igjgp");
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final MutableState mutableState2 = (MutableState) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -601460550, "CC(remember):EmployerCurrentlyContributingScreen.kt#9igjgp");
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                final MutableState mutableState3 = (MutableState) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1240001030, "C44@2059L1335,72@3417L1010,41@1791L2646:EmployerCurrentlyContributingScreen.kt#ig31en");
                viewModel = addPensionViewModel;
                BaseAddPensionComposablesKt.BaseAddPensionScreen(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14595xdee83ea1(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14594x76c28512(), new MfSParam[0]), ComposableLambdaKt.rememberComposableLambda(943421239, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$13;
                        EmployerCurrentlyContributingScreen$lambda$17$lambda$13 = EmployerCurrentlyContributingScreenKt.EmployerCurrentlyContributingScreen$lambda$17$lambda$13(SmithersContext.this, mutableState, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerCurrentlyContributingScreen$lambda$17$lambda$13;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1591648696, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$16;
                        EmployerCurrentlyContributingScreen$lambda$17$lambda$16 = EmployerCurrentlyContributingScreenKt.EmployerCurrentlyContributingScreen$lambda$17$lambda$16(SmithersContext.this, viewModel, mutableState3, mutableState, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerCurrentlyContributingScreen$lambda$17$lambda$16;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3456);
                if (!EmployerCurrentlyContributingScreen$lambda$4(mutableState2)) {
                    bool3 = bool4;
                    continuation = null;
                    startRestartGroup.startReplaceGroup(1238139076);
                } else {
                    startRestartGroup.startReplaceGroup(1242564977);
                    ComposerKt.sourceInformation(startRestartGroup, "98@4473L27");
                    bool3 = bool4;
                    continuation = null;
                    ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, startRestartGroup, 0, 31);
                    startRestartGroup = startRestartGroup;
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -601367521, "CC(remember):EmployerCurrentlyContributingScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(viewModel);
                EmployerCurrentlyContributingScreenKt$EmployerCurrentlyContributingScreen$2$1 rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new EmployerCurrentlyContributingScreenKt$EmployerCurrentlyContributingScreen$2$1(viewModel, mutableState2, mutableState3, continuation);
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit EmployerCurrentlyContributingScreen$lambda$19;
                        EmployerCurrentlyContributingScreen$lambda$19 = EmployerCurrentlyContributingScreenKt.EmployerCurrentlyContributingScreen$lambda$19(AddPensionViewModel.this, bool3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return EmployerCurrentlyContributingScreen$lambda$19;
                    }
                });
                return;
            }
            return;
        }
        bool2 = bool;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final Boolean EmployerCurrentlyContributingScreen$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean EmployerCurrentlyContributingScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmployerCurrentlyContributingScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean EmployerCurrentlyContributingScreen$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmployerCurrentlyContributingScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$13(SmithersContext smithersContext, MutableState mutableState, MutableState mutableState2, Composer composer, int i) {
        final MutableState mutableState3;
        ComposerKt.sourceInformation(composer, "C50@2378L10,51@2436L6,45@2077L402,58@2835L77,53@2496L434,67@3286L76,62@2947L433:EmployerCurrentlyContributingScreen.kt#ig31en");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(943421239, i, -1, "com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreen.<anonymous>.<anonymous> (EmployerCurrentlyContributingScreen.kt:45)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14593x32a6192a(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13916getGenericNoJxLJQgU(), new MfSParam[0]);
            CheckboxState checkboxState = Intrinsics.areEqual((Object) EmployerCurrentlyContributingScreen$lambda$1(mutableState), (Object) false) ? CheckboxState.Filled : CheckboxState.Empty;
            boolean z = !EmployerCurrentlyContributingScreen$lambda$4(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 389736132, "CC(remember):EmployerCurrentlyContributingScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState3 = mutableState;
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$10$lambda$9;
                        EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$10$lambda$9 = EmployerCurrentlyContributingScreenKt.EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$10$lambda$9(MutableState.this);
                        return EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$10$lambda$9;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            } else {
                mutableState3 = mutableState;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.Checkbox(mo10998smithersCeaDx_A, (Function0) rememberedValue, m1225paddingqDBjuR0$default, z, null, checkboxState, composer, 48, 16);
            Modifier m1225paddingqDBjuR0$default2 = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13926getGenericYesJxLJQgU(), new MfSParam[0]);
            CheckboxState checkboxState2 = Intrinsics.areEqual((Object) EmployerCurrentlyContributingScreen$lambda$1(mutableState3), (Object) true) ? CheckboxState.Filled : CheckboxState.Empty;
            boolean z2 = !EmployerCurrentlyContributingScreen$lambda$4(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 389750563, "CC(remember):EmployerCurrentlyContributingScreen.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$12$lambda$11;
                        EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$12$lambda$11 = EmployerCurrentlyContributingScreenKt.EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$12$lambda$11(MutableState.this);
                        return EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TickersKt.Checkbox(mo10998smithersCeaDx_A2, (Function0) rememberedValue2, m1225paddingqDBjuR0$default2, z2, null, checkboxState2, composer, 48, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$10$lambda$9(MutableState mutableState) {
        mutableState.setValue(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$13$lambda$12$lambda$11(MutableState mutableState) {
        mutableState.setValue(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$16(SmithersContext smithersContext, final AddPensionViewModel addPensionViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C90@4207L206,82@3820L593:EmployerCurrentlyContributingScreen.kt#ig31en");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1591648696, i, -1, "com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreen.<anonymous>.<anonymous> (EmployerCurrentlyContributingScreen.kt:73)");
            }
            if (!EmployerCurrentlyContributingScreen$lambda$7(mutableState)) {
                composer2.startReplaceGroup(363964042);
            } else {
                composer2.startReplaceGroup(367398346);
                ComposerKt.sourceInformation(composer2, "74@3472L312");
                AlertKt.Alert(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13921getGenericPlaceholderApiFailureSaveAlertErrorMessageJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), AlertStyle.Error.INSTANCE, null, false, composer, (AlertStyle.Error.$stable << 9) | 6, 48);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
            boolean z = (EmployerCurrentlyContributingScreen$lambda$1(mutableState2) == null || EmployerCurrentlyContributingScreen$lambda$4(mutableState3)) ? false : true;
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 566064966, "CC(remember):EmployerCurrentlyContributingScreen.kt#9igjgp");
            boolean changedInstance = composer2.changedInstance(addPensionViewModel);
            Object rememberedValue = composer2.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$16$lambda$15$lambda$14;
                        EmployerCurrentlyContributingScreen$lambda$17$lambda$16$lambda$15$lambda$14 = EmployerCurrentlyContributingScreenKt.EmployerCurrentlyContributingScreen$lambda$17$lambda$16$lambda$15$lambda$14(AddPensionViewModel.this, mutableState3, mutableState, mutableState2);
                        return EmployerCurrentlyContributingScreen$lambda$17$lambda$16$lambda$15$lambda$14;
                    }
                };
                composer2.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1221padding3ABfNKs, primary, null, null, null, z, false, (Function0) rememberedValue, composer2, ButtonSimpleStyle.Primary.$stable << 6, 184);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmployerCurrentlyContributingScreen$lambda$17$lambda$16$lambda$15$lambda$14(AddPensionViewModel addPensionViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        EmployerCurrentlyContributingScreen$lambda$5(mutableState, true);
        EmployerCurrentlyContributingScreen$lambda$8(mutableState2, false);
        Boolean EmployerCurrentlyContributingScreen$lambda$1 = EmployerCurrentlyContributingScreen$lambda$1(mutableState3);
        Intrinsics.checkNotNull(EmployerCurrentlyContributingScreen$lambda$1);
        addPensionViewModel.onIntent(new AddPensionIntent.EmployerCurrentContributionSave(EmployerCurrentlyContributingScreen$lambda$1.booleanValue()));
        return Unit.INSTANCE;
    }
}
