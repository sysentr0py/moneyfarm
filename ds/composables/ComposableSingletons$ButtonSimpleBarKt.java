package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.theme.Dimens;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ButtonSimpleBar.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ComposableSingletons$ButtonSimpleBarKt {
    public static final ComposableSingletons$ButtonSimpleBarKt INSTANCE = new ComposableSingletons$ButtonSimpleBarKt();
    private static Function2<Composer, Integer, Unit> lambda$1728282082 = ComposableLambdaKt.composableLambdaInstance(1728282082, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1728282082$lambda$14;
            lambda_1728282082$lambda$14 = ComposableSingletons$ButtonSimpleBarKt.lambda_1728282082$lambda$14((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1728282082$lambda$14;
        }
    });

    /* renamed from: lambda$-692839700, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f152lambda$692839700 = ComposableLambdaKt.composableLambdaInstance(-692839700, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__692839700$lambda$19;
            lambda__692839700$lambda$19 = ComposableSingletons$ButtonSimpleBarKt.lambda__692839700$lambda$19((Composer) obj, ((Integer) obj2).intValue());
            return lambda__692839700$lambda$19;
        }
    });

    /* renamed from: lambda$-1243093853, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f151lambda$1243093853 = ComposableLambdaKt.composableLambdaInstance(-1243093853, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda15
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1243093853$lambda$24;
            lambda__1243093853$lambda$24 = ComposableSingletons$ButtonSimpleBarKt.lambda__1243093853$lambda$24((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1243093853$lambda$24;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1046382564 = ComposableLambdaKt.composableLambdaInstance(1046382564, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda16
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1046382564$lambda$27;
            lambda_1046382564$lambda$27 = ComposableSingletons$ButtonSimpleBarKt.lambda_1046382564$lambda$27((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1046382564$lambda$27;
        }
    });

    /* renamed from: lambda$-1132238604, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f150lambda$1132238604 = ComposableLambdaKt.composableLambdaInstance(-1132238604, false, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda17
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1132238604$lambda$29;
            lambda__1132238604$lambda$29 = ComposableSingletons$ButtonSimpleBarKt.lambda__1132238604$lambda$29((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1132238604$lambda$29;
        }
    });

    /* renamed from: getLambda$-1132238604$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11510getLambda$1132238604$designSystem_playStoreRelease() {
        return f150lambda$1132238604;
    }

    /* renamed from: getLambda$-1243093853$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11511getLambda$1243093853$designSystem_playStoreRelease() {
        return f151lambda$1243093853;
    }

    /* renamed from: getLambda$-692839700$designSystem_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m11512getLambda$692839700$designSystem_playStoreRelease() {
        return f152lambda$692839700;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1046382564$designSystem_playStoreRelease() {
        return lambda$1046382564;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1728282082$designSystem_playStoreRelease() {
        return lambda$1728282082;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1728282082$lambda$14(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C54@1867L947:ButtonSimpleBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1728282082, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt.lambda$1728282082.<anonymous> (ButtonSimpleBar.kt:54)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1577922205, "C58@2042L264,58@2026L280,68@2331L316,68@2315L332,79@2672L136,79@2656L152:ButtonSimpleBar.kt#o4hur0");
            ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(-1211133478, true, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_1728282082$lambda$14$lambda$13$lambda$4;
                    lambda_1728282082$lambda$14$lambda$13$lambda$4 = ComposableSingletons$ButtonSimpleBarKt.lambda_1728282082$lambda$14$lambda$13$lambda$4(ColumnScope.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda_1728282082$lambda$14$lambda$13$lambda$4;
                }
            }, composer, 54), composer, 384, 3);
            ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(-1724397103, true, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_1728282082$lambda$14$lambda$13$lambda$9;
                    lambda_1728282082$lambda$14$lambda$13$lambda$9 = ComposableSingletons$ButtonSimpleBarKt.lambda_1728282082$lambda$14$lambda$13$lambda$9(ColumnScope.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda_1728282082$lambda$14$lambda$13$lambda$9;
                }
            }, composer, 54), composer, 384, 3);
            ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(-560815918, true, new Function2() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit lambda_1728282082$lambda$14$lambda$13$lambda$12;
                    lambda_1728282082$lambda$14$lambda$13$lambda$12 = ComposableSingletons$ButtonSimpleBarKt.lambda_1728282082$lambda$14$lambda$13$lambda$12(ColumnScope.this, (Composer) obj, ((Integer) obj2).intValue());
                    return lambda_1728282082$lambda$14$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 384, 3);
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
    public static final Unit lambda_1728282082$lambda$14$lambda$13$lambda$4(ColumnScope columnScope, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C62@2171L2,59@2056L117,66@2294L2,63@2186L110:ButtonSimpleBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1211133478, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt.lambda$1728282082.<anonymous>.<anonymous>.<anonymous> (ButtonSimpleBar.kt:59)");
            }
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 36868988, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda7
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
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Compact", null, secondary, null, null, null, false, false, (Function0) rememberedValue, composer, 100663686, 250);
            Modifier weight$default = ColumnScope.weight$default(columnScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 36872924, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Large", weight$default, null, null, null, null, false, false, (Function0) rememberedValue2, composer, 100663302, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1728282082$lambda$14$lambda$13$lambda$9(ColumnScope columnScope, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C73@2510L2,69@2345L167,77@2635L2,74@2525L112:ButtonSimpleBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1724397103, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt.lambda$1728282082.<anonymous>.<anonymous>.<anonymous> (ButtonSimpleBar.kt:69)");
            }
            Modifier weight$default = ColumnScope.weight$default(columnScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 711766003, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda4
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
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Secondary", weight$default, secondary, null, null, null, false, false, (Function0) rememberedValue, composer, 100663686, 248);
            Modifier weight$default2 = ColumnScope.weight$default(columnScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 711770003, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Primary", weight$default2, null, null, null, null, false, false, (Function0) rememberedValue2, composer, 100663302, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1728282082$lambda$14$lambda$13$lambda$12(ColumnScope columnScope, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C83@2796L2,80@2686L112:ButtonSimpleBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-560815918, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt.lambda$1728282082.<anonymous>.<anonymous>.<anonymous> (ButtonSimpleBar.kt:80)");
            }
            Modifier weight$default = ColumnScope.weight$default(columnScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -2073181228, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda1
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
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Primary", weight$default, null, null, null, null, false, false, (Function0) rememberedValue, composer, 100663302, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1132238604$lambda$29(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C91@2933L1162:ButtonSimpleBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1132238604, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt.lambda$-1132238604.<anonymous> (ButtonSimpleBar.kt:91)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1898203436, "C95@3092L391,106@3492L381,117@3882L207:ButtonSimpleBar.kt#o4hur0");
            ButtonSimpleBarKt.ButtonSimpleBar(null, ButtonSimpleBarOrientation.Vertical, f152lambda$692839700, composer, 432, 1);
            ButtonSimpleBarKt.ButtonSimpleBar(null, ButtonSimpleBarOrientation.Vertical, f151lambda$1243093853, composer, 432, 1);
            ButtonSimpleBarKt.ButtonSimpleBar(null, ButtonSimpleBarOrientation.Vertical, lambda$1046382564, composer, 432, 1);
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
    public static final Unit lambda__692839700$lambda$19(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C99@3287L2,96@3173L116,104@3471L2,100@3302L171:ButtonSimpleBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-692839700, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt.lambda$-692839700.<anonymous> (ButtonSimpleBar.kt:96)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -99016722, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda2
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
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Primary", fillMaxWidth$default, null, null, null, null, false, false, (Function0) rememberedValue, composer, 100663350, 252);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -99010834, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Secondary", fillMaxWidth$default2, secondary, null, null, null, false, false, (Function0) rememberedValue2, composer, 100663734, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1243093853$lambda$24(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C110@3687L2,107@3573L116,115@3861L2,111@3702L161:ButtonSimpleBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1243093853, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt.lambda$-1243093853.<anonymous> (ButtonSimpleBar.kt:107)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -612280347, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda0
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
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Primary", fillMaxWidth$default, null, null, null, null, false, false, (Function0) rememberedValue, composer, 100663350, 252);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Link link = ButtonSimpleStyle.Link.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -612274779, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(HttpHeaders.LINK, fillMaxWidth$default2, link, null, null, null, false, false, (Function0) rememberedValue2, composer, 100663734, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1046382564$lambda$27(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C121@4077L2,118@3963L116:ButtonSimpleBar.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1046382564, i, -1, "com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt.lambda$1046382564.<anonymous> (ButtonSimpleBar.kt:118)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 551300838, "CC(remember):ButtonSimpleBar.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.ComposableSingletons$ButtonSimpleBarKt$$ExternalSyntheticLambda6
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
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0("Primary", fillMaxWidth$default, null, null, null, null, false, false, (Function0) rememberedValue, composer, 100663350, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
