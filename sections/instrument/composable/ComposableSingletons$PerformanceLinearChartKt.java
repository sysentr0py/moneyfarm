package com.moneyfarm.sections.instrument.composable;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.MaterialTheme;
import androidx.compose.material.MenuKt;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ChartUtils;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.sections.instrument.trading.model.MarketStatus;
import com.moneyfarm.sections.instrument.trading.model.UIMarketStatus;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import com.moneyfarm.ui.models.TimeFrame;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PerformanceLinearChart.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ComposableSingletons$PerformanceLinearChartKt {
    public static final ComposableSingletons$PerformanceLinearChartKt INSTANCE = new ComposableSingletons$PerformanceLinearChartKt();
    private static Function2<Composer, Integer, Unit> lambda$1701159081 = ComposableLambdaKt.composableLambdaInstance(1701159081, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1701159081$lambda$3;
            lambda_1701159081$lambda$3 = ComposableSingletons$PerformanceLinearChartKt.lambda_1701159081$lambda$3((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1701159081$lambda$3;
        }
    });

    /* renamed from: lambda$-2064523482, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f584lambda$2064523482 = ComposableLambdaKt.composableLambdaInstance(-2064523482, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2064523482$lambda$4;
            lambda__2064523482$lambda$4 = ComposableSingletons$PerformanceLinearChartKt.lambda__2064523482$lambda$4((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2064523482$lambda$4;
        }
    });

    /* renamed from: lambda$-2111499770, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f585lambda$2111499770 = ComposableLambdaKt.composableLambdaInstance(-2111499770, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__2111499770$lambda$5;
            lambda__2111499770$lambda$5 = ComposableSingletons$PerformanceLinearChartKt.lambda__2111499770$lambda$5((Composer) obj, ((Integer) obj2).intValue());
            return lambda__2111499770$lambda$5;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$528874132 = ComposableLambdaKt.composableLambdaInstance(528874132, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_528874132$lambda$18;
            lambda_528874132$lambda$18 = ComposableSingletons$PerformanceLinearChartKt.lambda_528874132$lambda$18((Composer) obj, ((Integer) obj2).intValue());
            return lambda_528874132$lambda$18;
        }
    });

    /* renamed from: lambda$-1683462796, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f583lambda$1683462796 = ComposableLambdaKt.composableLambdaInstance(-1683462796, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1683462796$lambda$19;
            lambda__1683462796$lambda$19 = ComposableSingletons$PerformanceLinearChartKt.lambda__1683462796$lambda$19((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1683462796$lambda$19;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$961733932 = ComposableLambdaKt.composableLambdaInstance(961733932, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_961733932$lambda$20;
            lambda_961733932$lambda$20 = ComposableSingletons$PerformanceLinearChartKt.lambda_961733932$lambda$20((Composer) obj, ((Integer) obj2).intValue());
            return lambda_961733932$lambda$20;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1049003596 = ComposableLambdaKt.composableLambdaInstance(1049003596, false, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1049003596$lambda$21;
            lambda_1049003596$lambda$21 = ComposableSingletons$PerformanceLinearChartKt.lambda_1049003596$lambda$21((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1049003596$lambda$21;
        }
    });

    /* renamed from: getLambda$-1683462796$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18976getLambda$1683462796$app_playStoreRelease() {
        return f583lambda$1683462796;
    }

    /* renamed from: getLambda$-2064523482$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18977getLambda$2064523482$app_playStoreRelease() {
        return f584lambda$2064523482;
    }

    /* renamed from: getLambda$-2111499770$app_playStoreRelease, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18978getLambda$2111499770$app_playStoreRelease() {
        return f585lambda$2111499770;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1049003596$app_playStoreRelease() {
        return lambda$1049003596;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1701159081$app_playStoreRelease() {
        return lambda$1701159081;
    }

    public final Function2<Composer, Integer, Unit> getLambda$528874132$app_playStoreRelease() {
        return lambda$528874132;
    }

    public final Function2<Composer, Integer, Unit> getLambda$961733932$app_playStoreRelease() {
        return lambda$961733932;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1701159081$lambda$3(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C362@14531L2449:PerformanceLinearChart.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1701159081, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt.lambda$1701159081.<anonymous> (PerformanceLinearChart.kt:362)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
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
            ComposerKt.sourceInformationMarkerStart(composer, -1594349760, "C364@14598L651,383@15262L40,385@15346L877,410@16236L41,417@16499L15,412@16316L212,424@16733L15,420@16570L192,431@16941L15,427@16808L162:PerformanceLinearChart.kt#rko8ef");
            float f = 16;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8848constructorimpl(f), Dp.m8848constructorimpl(f), Dp.m8848constructorimpl(f), 0.0f, 8, null), 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2046326806, "C374@14989L15,370@14841L181,376@15039L39,380@15202L15,377@15095L140:PerformanceLinearChart.kt#rko8ef");
            BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.m1278width3ABfNKs(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(32)), Dp.m8848constructorimpl(MenuKt.InTransitionDuration)), true, 0L, null, 0L, null, null, composer, 54, 62), composer, 0);
            float f2 = 8;
            SpacerKt.Spacer(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(f2)), composer, 6);
            BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(24)), true, 0L, null, 0L, null, null, composer, 54, 62), composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(f2)), composer, 6);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8848constructorimpl(f), 0.0f, Dp.m8848constructorimpl(f), 0.0f, 10, null), 0.0f, 1, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dp.m8848constructorimpl(f2));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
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
            Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1991528396, "C396@15791L15,392@15644L180,400@15921L10,401@15979L15,398@15841L171,407@16176L15,403@16029L180:PerformanceLinearChart.kt#rko8ef");
            float f3 = 20;
            BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.m1278width3ABfNKs(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(f3)), Dp.m8848constructorimpl(80)), true, 0L, null, 0L, null, null, composer, 54, 62), composer, 0);
            TextKt.m2626Text4IGK_g("•", MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, true, 0L, null, 0L, null, null, composer, 54, 62), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBody2(), composer, 6, 0, 65532);
            BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.m1278width3ABfNKs(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(f3)), Dp.m8848constructorimpl(60)), true, 0L, null, 0L, null, null, composer, 54, 62), composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(f)), composer, 6);
            BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(216)), Dp.m8848constructorimpl(f), 0.0f, 2, null), true, 0L, null, 0L, null, null, composer, 54, 62), composer, 0);
            BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1222paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(f2), Dp.m8848constructorimpl(f2)), true, 0L, null, 0L, null, null, composer, 54, 62), composer, 0);
            BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(f2)), true, 0L, null, 0L, null, null, composer, 54, 62), composer, 0);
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
    public static final Unit lambda__2111499770$lambda$5(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C441@17101L70:PerformanceLinearChart.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2111499770, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt.lambda$-2111499770.<anonymous> (PerformanceLinearChart.kt:441)");
            }
            SmithersContextKt.SmithersContext(null, f584lambda$2064523482, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2064523482$lambda$4(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C442@17131L30:PerformanceLinearChart.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2064523482, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt.lambda$-2064523482.<anonymous> (PerformanceLinearChart.kt:442)");
            }
            PerformanceLinearChartKt.SkeletonPerformanceChartView(null, composer, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1683462796$lambda$19(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C451@17290L3112:PerformanceLinearChart.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1683462796, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt.lambda$-1683462796.<anonymous> (PerformanceLinearChart.kt:451)");
            }
            SmithersContextKt.SmithersContext(null, lambda$528874132, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_528874132$lambda$18(Composer composer, int i) {
        BigDecimal bigDecimal;
        ComposerKt.sourceInformation(composer, "C452@17320L3072:PerformanceLinearChart.kt#rko8ef");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(528874132, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt.lambda$528874132.<anonymous> (PerformanceLinearChart.kt:452)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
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
            ComposerKt.sourceInformationMarkerStart(composer, 1094810348, "C453@17361L63,454@17469L56,455@17563L24,457@17631L1248,457@17605L1274,499@19696L62,510@20272L2,483@18897L1481:PerformanceLinearChart.kt#rko8ef");
            ComposerKt.sourceInformationMarkerStart(composer, 312408669, "CC(remember):PerformanceLinearChart.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composer.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 312412118, "CC(remember):PerformanceLinearChart.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TimeFrame.Preset.SIX_MONTHS, null, 2, null);
                composer.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composer, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
                composer.updateRememberedValue(rememberedValue3);
            }
            CoroutineScope coroutineScope = (CoroutineScope) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeFrame lambda_528874132$lambda$18$lambda$17$lambda$10 = lambda_528874132$lambda$18$lambda$17$lambda$10(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 312418494, "CC(remember):PerformanceLinearChart.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(coroutineScope);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = (Function2) new ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$1$1(coroutineScope, mutableState2, mutableState, null);
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(lambda_528874132$lambda$18$lambda$17$lambda$10, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer, 0);
            List<HistoryMarketPriceEntity> lambda_528874132$lambda$18$lambda$17$lambda$7 = lambda_528874132$lambda$18$lambda$17$lambda$7(mutableState);
            EnumEntries<TimeFrame.Preset> entries = TimeFrame.Preset.getEntries();
            List<String> legendMappedPoints = ChartUtils.INSTANCE.getLegendMappedPoints(lambda_528874132$lambda$18$lambda$17$lambda$7(mutableState), lambda_528874132$lambda$18$lambda$17$lambda$10(mutableState2), new UIMarketStatus(MarketStatus.Open, "2025-07-18T08:00:00Z", "2025-07-18T18:00:00Z", "", "", "", ""));
            PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener = new PerformanceLinearChartView.OnPerformanceLinearChartListener() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$lambda$528874132$1$1$2
            };
            TimeFrame lambda_528874132$lambda$18$lambda$17$lambda$102 = lambda_528874132$lambda$18$lambda$17$lambda$10(mutableState2);
            HistoryMarketPriceEntity historyMarketPriceEntity = (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) lambda_528874132$lambda$18$lambda$17$lambda$7(mutableState));
            BigDecimal price = historyMarketPriceEntity != null ? historyMarketPriceEntity.getPrice() : null;
            HistoryMarketPriceEntity historyMarketPriceEntity2 = (HistoryMarketPriceEntity) CollectionsKt.lastOrNull((List) lambda_528874132$lambda$18$lambda$17$lambda$7(mutableState));
            if (historyMarketPriceEntity2 == null || (bigDecimal = historyMarketPriceEntity2.getPrice()) == null) {
                bigDecimal = BigDecimal.ZERO;
            }
            BigDecimal bigDecimal2 = bigDecimal;
            Intrinsics.checkNotNull(bigDecimal2);
            HistoryMarketPriceEntity historyMarketPriceEntity3 = new HistoryMarketPriceEntity(null, bigDecimal2, false, 4, null);
            PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener2 = onPerformanceLinearChartListener;
            EnumEntries<TimeFrame.Preset> enumEntries = entries;
            ComposerKt.sourceInformationMarkerStart(composer, 312483388, "CC(remember):PerformanceLinearChart.kt#9igjgp");
            Object rememberedValue5 = composer.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit lambda_528874132$lambda$18$lambda$17$lambda$14$lambda$13;
                        lambda_528874132$lambda$18$lambda$17$lambda$14$lambda$13 = ComposableSingletons$PerformanceLinearChartKt.lambda_528874132$lambda$18$lambda$17$lambda$14$lambda$13(MutableState.this, (TimeFrame) obj);
                        return lambda_528874132$lambda$18$lambda$17$lambda$14$lambda$13;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            Function1 function1 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 312501760, "CC(remember):PerformanceLinearChart.kt#9igjgp");
            Object rememberedValue6 = composer.rememberedValue();
            if (rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PerformanceLinearChartKt.PerformanceLinearChartView(null, onPerformanceLinearChartListener2, null, lambda_528874132$lambda$18$lambda$17$lambda$102, price, historyMarketPriceEntity3, lambda_528874132$lambda$18$lambda$17$lambda$7, legendMappedPoints, enumEntries, true, true, false, function1, (Function0) rememberedValue6, composer, 805306368, 3510, 5);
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

    private static final List<HistoryMarketPriceEntity> lambda_528874132$lambda$18$lambda$17$lambda$7(MutableState<List<HistoryMarketPriceEntity>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeFrame lambda_528874132$lambda$18$lambda$17$lambda$10(MutableState<TimeFrame> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_528874132$lambda$18$lambda$17$lambda$14$lambda$13(MutableState mutableState, TimeFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1049003596$lambda$21(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C523@20510L65:PerformanceLinearChart.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1049003596, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt.lambda$1049003596.<anonymous> (PerformanceLinearChart.kt:523)");
            }
            SmithersContextKt.SmithersContext(null, lambda$961733932, composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_961733932$lambda$20(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C524@20540L25:PerformanceLinearChart.kt#rko8ef");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(961733932, i, -1, "com.moneyfarm.sections.instrument.composable.ComposableSingletons$PerformanceLinearChartKt.lambda$961733932.<anonymous> (PerformanceLinearChart.kt:524)");
            }
            PerformanceLinearChartKt.ChartEmptyState(Modifier.INSTANCE, composer, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
