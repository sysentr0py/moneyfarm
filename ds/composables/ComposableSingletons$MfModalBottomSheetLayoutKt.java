package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MfModalBottomSheetLayout.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$MfModalBottomSheetLayoutKt {
    public static final ComposableSingletons$MfModalBottomSheetLayoutKt INSTANCE = new ComposableSingletons$MfModalBottomSheetLayoutKt();

    /* renamed from: lambda$-471707905, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f248lambda$471707905 = ComposableLambdaKt.composableLambdaInstance(-471707905, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__471707905$lambda$6;
            lambda__471707905$lambda$6 = ComposableSingletons$MfModalBottomSheetLayoutKt.lambda__471707905$lambda$6((Composer) obj, ((Integer) obj2).intValue());
            return lambda__471707905$lambda$6;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$252393448 = ComposableLambdaKt.composableLambdaInstance(252393448, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_252393448$lambda$12;
            lambda_252393448$lambda$12 = ComposableSingletons$MfModalBottomSheetLayoutKt.lambda_252393448$lambda$12((Composer) obj, ((Integer) obj2).intValue());
            return lambda_252393448$lambda$12;
        }
    });

    /* renamed from: getLambda$-471707905$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11686getLambda$471707905$designSystem_playStoreRelease() {
        return f248lambda$471707905;
    }

    public final Function2<Composer, Integer, Unit> getLambda$252393448$designSystem_playStoreRelease() {
        return lambda$252393448;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_252393448$lambda$12(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C115@4838L37,132@5303L294,117@4881L716:MfModalBottomSheetLayout.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(252393448, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt.lambda$252393448.<anonymous> (MfModalBottomSheetLayout.kt:115)");
            }
            final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, false, composer, 6, 14);
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(f248lambda$471707905, null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1109166954, true, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_252393448$lambda$12$lambda$11;
                    lambda_252393448$lambda$12$lambda$11 = ComposableSingletons$MfModalBottomSheetLayoutKt.lambda_252393448$lambda$12$lambda$11(ModalBottomSheetState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda_252393448$lambda$12$lambda$11;
                }
            }, composer, 54), composer, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__471707905$lambda$6(Composer composer, int i) {
        MutableState mutableState;
        String str;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C119@4944L309:MfModalBottomSheetLayout.kt#o4hur0");
        if (composer2.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-471707905, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt.lambda$-471707905.<anonymous> (MfModalBottomSheetLayout.kt:119)");
            }
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -123661600, "C120@4990L34,126@5169L70,126@5139L100:MfModalBottomSheetLayout.kt#o4hur0");
            ComposerKt.sourceInformationMarkerStart(composer2, -1112367305, "CC(remember):MfModalBottomSheetLayout.kt#9igjgp");
            Object rememberedValue = composer2.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer2.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState2 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (lambda__471707905$lambda$6$lambda$5$lambda$1(mutableState2)) {
                composer2.startReplaceGroup(-123576847);
                ComposerKt.sourceInformation(composer2, "123@5083L20");
                mutableState = mutableState2;
                str = "CC(remember):MfModalBottomSheetLayout.kt#9igjgp";
                TextKt.m2626Text4IGK_g("More content", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
                composer2 = composer;
            } else {
                mutableState = mutableState2;
                str = "CC(remember):MfModalBottomSheetLayout.kt#9igjgp";
                composer2.startReplaceGroup(-128600211);
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer2, -1112361541, str);
            Object rememberedValue2 = composer2.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState3 = mutableState;
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit lambda__471707905$lambda$6$lambda$5$lambda$4$lambda$3;
                        lambda__471707905$lambda$6$lambda$5$lambda$4$lambda$3 = ComposableSingletons$MfModalBottomSheetLayoutKt.lambda__471707905$lambda$6$lambda$5$lambda$4$lambda$3(MutableState.this);
                        return lambda__471707905$lambda$6$lambda$5$lambda$4$lambda$3;
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Toggle expand", null, null, null, null, null, false, false, (Function0) rememberedValue2, composer2, 100663302, 254);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final boolean lambda__471707905$lambda$6$lambda$5$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void lambda__471707905$lambda$6$lambda$5$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__471707905$lambda$6$lambda$5$lambda$4$lambda$3(MutableState mutableState) {
        lambda__471707905$lambda$6$lambda$5$lambda$2(mutableState, !lambda__471707905$lambda$6$lambda$5$lambda$1(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_252393448$lambda$12$lambda$11(final ModalBottomSheetState modalBottomSheetState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C133@5322L269,133@5313L278:MfModalBottomSheetLayout.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1109166954, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt.lambda$252393448.<anonymous>.<anonymous> (MfModalBottomSheetLayout.kt:133)");
            }
            ScaffoldKt.m2509Scaffold27mzLpw(null, null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(203936408, true, new Function3() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit lambda_252393448$lambda$12$lambda$11$lambda$10;
                    lambda_252393448$lambda$12$lambda$11$lambda$10 = ComposableSingletons$MfModalBottomSheetLayoutKt.lambda_252393448$lambda$12$lambda$11$lambda$10(ModalBottomSheetState.this, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return lambda_252393448$lambda$12$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 0, 12582912, 131071);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_252393448$lambda$12$lambda$11$lambda$10(final ModalBottomSheetState modalBottomSheetState, PaddingValues it, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)134@5336L245:MfModalBottomSheetLayout.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (composer.changed(it) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(203936408, i2, -1, "com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt.lambda$252393448.<anonymous>.<anonymous>.<anonymous> (MfModalBottomSheetLayout.kt:134)");
            }
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, it);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, padding);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1790857068, "C135@5415L24,137@5484L83,137@5457L110:MfModalBottomSheetLayout.kt#o4hur0");
            ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
                composer.updateRememberedValue(rememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 2020443189, "CC(remember):MfModalBottomSheetLayout.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$MfModalBottomSheetLayoutKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit lambda_252393448$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                        lambda_252393448$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = ComposableSingletons$MfModalBottomSheetLayoutKt.lambda_252393448$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(CoroutineScope.this, modalBottomSheetState);
                        return lambda_252393448$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Show sheet", null, null, null, null, null, false, false, (Function0) rememberedValue2, composer, 6, 254);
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
    public static final Unit lambda_252393448$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ComposableSingletons$MfModalBottomSheetLayoutKt$lambda$252393448$1$1$1$1$1$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }
}
