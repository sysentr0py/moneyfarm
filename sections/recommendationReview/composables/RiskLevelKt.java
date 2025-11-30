package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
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
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.charts.PieChartKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.PieChartData;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: RiskLevel.kt */
@Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001aM\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\f\u001a1\u0010\r\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u0011\u001a7\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0013\u001a7\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0015\u001a=\u0010\u0016\u001a\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u001a\u001a9\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00192\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u001c\u001a\u0015\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u001eH\u0003¢\u0006\u0002\u0010\u001f\u001a\u0015\u0010 \u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020!H\u0003¢\u0006\u0002\u0010\"\u001a/\u0010#\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020$2\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010%\u001a \u0010&\u001a\u00020\u00012\u0011\u0010'\u001a\r\u0012\u0004\u0012\u00020\u00010(¢\u0006\u0002\b)H\u0003¢\u0006\u0002\u0010*\u001a\b\u0010+\u001a\u00020\u0005H\u0007\u001a\r\u0010,\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010-\u001a\b\u0010.\u001a\u00020\u0005H\u0007\u001a\r\u0010/\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010-\u001a\b\u00100\u001a\u00020\u0005H\u0007\u001a\r\u00101\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010-¨\u00062"}, d2 = {"RiskLevel", "", "modifier", "Landroidx/compose/ui/Modifier;", "data", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel;", "onInfoClick", "Lkotlin/Function2;", "", "onRiskLevelClick", "Lkotlin/Function1;", "", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "RiskLevelSelectorCard", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$RiskLevelData;", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$RiskLevelData;Lcom/moneyfarm/core/strings/SmithersContext;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RiskLevelSummaryCard", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel;Lcom/moneyfarm/core/strings/SmithersContext;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "RiskLevelInfo", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$RiskLevelData;Lcom/moneyfarm/core/strings/SmithersContext;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "AssetAllocation", "assets", "", "Lcom/moneyfarm/ds/composables/models/PieChartData;", "(Ljava/util/List;Lcom/moneyfarm/core/strings/SmithersContext;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "AssetsItem", "(Lcom/moneyfarm/ds/composables/models/PieChartData;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ExpectedReturns", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$ExpectedReturnsData;", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$ExpectedReturnsData;Landroidx/compose/runtime/Composer;I)V", "Pension", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$PensionData;", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$PensionData;Landroidx/compose/runtime/Composer;I)V", "P0Info", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$P0InfoData;", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$RiskLevel$P0InfoData;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Preview", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "defaultContent", "DefaultPreview", "(Landroidx/compose/runtime/Composer;I)V", "pensionContent", "PensionPreview", "p0Content", "P0Preview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RiskLevelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetAllocation$lambda$22(List list, SmithersContext smithersContext, Function2 function2, int i, Composer composer, int i2) {
        AssetAllocation(list, smithersContext, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetsItem$lambda$26(PieChartData pieChartData, Function2 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        AssetsItem(pieChartData, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DefaultPreview$lambda$41(int i, Composer composer, int i2) {
        DefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpectedReturns$lambda$28(RecommendationReviewUiState.RiskLevel.ExpectedReturnsData expectedReturnsData, int i, Composer composer, int i2) {
        ExpectedReturns(expectedReturnsData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P0Info$lambda$35(RecommendationReviewUiState.RiskLevel.P0InfoData p0InfoData, Function2 function2, int i, Composer composer, int i2) {
        P0Info(p0InfoData, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P0Preview$lambda$44(int i, Composer composer, int i2) {
        P0Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Pension$lambda$30(RecommendationReviewUiState.RiskLevel.PensionData pensionData, int i, Composer composer, int i2) {
        Pension(pensionData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionPreview$lambda$43(int i, Composer composer, int i2) {
        PensionPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$39(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevel$lambda$2(Modifier modifier, RecommendationReviewUiState.RiskLevel riskLevel, Function2 function2, Function1 function1, int i, int i2, Composer composer, int i3) {
        RiskLevel(modifier, riskLevel, function2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevelInfo$lambda$17(RecommendationReviewUiState.RiskLevel.RiskLevelData riskLevelData, SmithersContext smithersContext, Function2 function2, int i, Composer composer, int i2) {
        RiskLevelInfo(riskLevelData, smithersContext, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevelSelectorCard$lambda$6(RecommendationReviewUiState.RiskLevel.RiskLevelData riskLevelData, SmithersContext smithersContext, Function1 function1, int i, Composer composer, int i2) {
        RiskLevelSelectorCard(riskLevelData, smithersContext, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevelSummaryCard$lambda$13(RecommendationReviewUiState.RiskLevel riskLevel, SmithersContext smithersContext, Function2 function2, int i, Composer composer, int i2) {
        RiskLevelSummaryCard(riskLevel, smithersContext, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RiskLevel(final Modifier modifier, final RecommendationReviewUiState.RiskLevel data, final Function2<? super String, ? super String, Unit> onInfoClick, final Function1<? super Integer, Unit> onRiskLevelClick, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onInfoClick, "onInfoClick");
        Intrinsics.checkNotNullParameter(onRiskLevelClick, "onRiskLevelClick");
        Composer startRestartGroup = composer.startRestartGroup(-2122850391);
        ComposerKt.sourceInformation(startRestartGroup, "C(RiskLevel)N(modifier,data,onInfoClick,onRiskLevelClick)48@2351L242,48@2335L258:RiskLevel.kt#y0m8dg");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(data) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onInfoClick) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onRiskLevelClick) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2122850391, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.RiskLevel (RiskLevel.kt:47)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1502184649, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RiskLevel$lambda$1;
                    RiskLevel$lambda$1 = RiskLevelKt.RiskLevel$lambda$1(Modifier.this, data, onRiskLevelClick, onInfoClick, (Composer) obj, ((Integer) obj2).intValue());
                    return RiskLevel$lambda$1;
                }
            }, startRestartGroup, 54), startRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RiskLevel$lambda$2;
                    RiskLevel$lambda$2 = RiskLevelKt.RiskLevel$lambda$2(Modifier.this, data, onInfoClick, onRiskLevelClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RiskLevel$lambda$2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevel$lambda$1(Modifier modifier, RecommendationReviewUiState.RiskLevel riskLevel, Function1 function1, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C49@2384L7,51@2401L186:RiskLevel.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1502184649, i, -1, "com.moneyfarm.sections.recommendationReview.composables.RiskLevel.<anonymous> (RiskLevel.kt:49)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1081304263, "C52@2458L63,53@2534L43:RiskLevel.kt#y0m8dg");
            RiskLevelSelectorCard(riskLevel.getRiskLevelData(), smithersContext, function1, composer, 0);
            RiskLevelSummaryCard(riskLevel, smithersContext, function2, composer, 0);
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

    private static final void RiskLevelSelectorCard(final RecommendationReviewUiState.RiskLevel.RiskLevelData riskLevelData, final SmithersContext smithersContext, final Function1<? super Integer, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1199212875);
        ComposerKt.sourceInformation(startRestartGroup, "C(RiskLevelSelectorCard)N(data,sm,onRiskLevelClick):RiskLevel.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(riskLevelData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1199212875, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.RiskLevelSelectorCard (RiskLevel.kt:59)");
            }
            if (riskLevelData.getRiskLevels().isEmpty()) {
                startRestartGroup.startReplaceGroup(210213783);
            } else {
                startRestartGroup.startReplaceGroup(213050593);
                ComposerKt.sourceInformation(startRestartGroup, "64@2916L1860,61@2806L1970,110@4786L10");
                CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-6872098, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RiskLevelSelectorCard$lambda$5;
                        RiskLevelSelectorCard$lambda$5 = RiskLevelKt.RiskLevelSelectorCard$lambda$5(SmithersContext.this, riskLevelData, function1, (Composer) obj, ((Integer) obj2).intValue());
                        return RiskLevelSelectorCard$lambda$5;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3126, 4);
                SpacersKt.Spacer16(startRestartGroup, 0);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RiskLevelSelectorCard$lambda$6;
                    RiskLevelSelectorCard$lambda$6 = RiskLevelKt.RiskLevelSelectorCard$lambda$6(RecommendationReviewUiState.RiskLevel.RiskLevelData.this, smithersContext, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RiskLevelSelectorCard$lambda$6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevelSelectorCard$lambda$5(SmithersContext smithersContext, RecommendationReviewUiState.RiskLevel.RiskLevelData riskLevelData, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@2930L1836:RiskLevel.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-6872098, i, -1, "com.moneyfarm.sections.recommendationReview.composables.RiskLevelSelectorCard.<anonymous> (RiskLevel.kt:65)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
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
            ComposerKt.sourceInformationMarkerStart(composer, -1807605508, "C73@3295L10,74@3353L6,70@3089L307,77@3414L10,79@3442L307,87@3767L985:RiskLevel.kt#y0m8dg");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15937getPortfolioRecommendationsReviewRiskLevelTitleJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 48, 0, 65528);
            SpacersKt.Spacer16(composer, 0);
            RiskLevelSelectorKt.RiskLevelSelector(null, riskLevelData.getRiskLevels(), riskLevelData.getSuggestedRiskLevels(), riskLevelData.getRecommendedRiskLevel(), riskLevelData.getSelectedRiskLevel(), function1, composer, 0, 1);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 383408751, "C96@4220L10,97@4287L6,92@3950L382,103@4622L10,104@4689L6,99@4353L381:RiskLevel.kt#y0m8dg");
            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15936getPortfolioRecommendationsReviewRiskLevelRangeLowJxLJQgU(), new MfSParam[0]), weight$default, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8709getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getFooter1(), composer, 0, 0, 65016);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15935getPortfolioRecommendationsReviewRiskLevelRangeHighJxLJQgU(), new MfSParam[0]), weight$default2, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8705getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getFooter1(), composer, 0, 0, 65016);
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void RiskLevelSummaryCard(final RecommendationReviewUiState.RiskLevel riskLevel, final SmithersContext smithersContext, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(24513403);
        ComposerKt.sourceInformation(startRestartGroup, "C(RiskLevelSummaryCard)N(data,sm,onInfoClick)119@5060L658,116@4962L756:RiskLevel.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(riskLevel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(24513403, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.RiskLevelSummaryCard (RiskLevel.kt:115)");
            }
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-758549779, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RiskLevelSummaryCard$lambda$12;
                    RiskLevelSummaryCard$lambda$12 = RiskLevelKt.RiskLevelSummaryCard$lambda$12(RecommendationReviewUiState.RiskLevel.this, smithersContext, function2, (Composer) obj, ((Integer) obj2).intValue());
                    return RiskLevelSummaryCard$lambda$12;
                }
            }, startRestartGroup, 54), startRestartGroup, 3126, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RiskLevelSummaryCard$lambda$13;
                    RiskLevelSummaryCard$lambda$13 = RiskLevelKt.RiskLevelSummaryCard$lambda$13(RecommendationReviewUiState.RiskLevel.this, smithersContext, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RiskLevelSummaryCard$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevelSummaryCard$lambda$12(RecommendationReviewUiState.RiskLevel riskLevel, SmithersContext smithersContext, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C120@5070L642:RiskLevel.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-758549779, i, -1, "com.moneyfarm.sections.recommendationReview.composables.RiskLevelSummaryCard.<anonymous> (RiskLevel.kt:120)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1626969283, "C126@5283L50:RiskLevel.kt#y0m8dg");
            RiskLevelInfo(riskLevel.getRiskLevelData(), smithersContext, function2, composer, 0);
            RecommendationReviewUiState.RiskLevel.P0InfoData p0InfoData = riskLevel.getP0InfoData();
            if (p0InfoData == null) {
                composer.startReplaceGroup(-1626900093);
            } else {
                composer.startReplaceGroup(-1626900092);
                ComposerKt.sourceInformation(composer, "*129@5386L23");
                P0Info(p0InfoData, function2, composer, 0);
            }
            composer.endReplaceGroup();
            List<PieChartData> pieChartData = riskLevel.getPieChartData();
            if (pieChartData == null) {
                composer.startReplaceGroup(-1626808426);
            } else {
                composer.startReplaceGroup(-1626808425);
                ComposerKt.sourceInformation(composer, "*133@5478L36");
                AssetAllocation(pieChartData, smithersContext, function2, composer, 0);
            }
            composer.endReplaceGroup();
            RecommendationReviewUiState.RiskLevel.ExpectedReturnsData expectedReturnsData = riskLevel.getExpectedReturnsData();
            if (expectedReturnsData == null) {
                composer.startReplaceGroup(-1626697849);
            } else {
                composer.startReplaceGroup(-1626697848);
                ComposerKt.sourceInformation(composer, "*137@5590L19");
                ExpectedReturns(expectedReturnsData, composer, 0);
            }
            composer.endReplaceGroup();
            RecommendationReviewUiState.RiskLevel.PensionData pensionData = riskLevel.getPensionData();
            if (pensionData == null) {
                composer.startReplaceGroup(-1626611793);
            } else {
                composer.startReplaceGroup(-1626611792);
                ComposerKt.sourceInformation(composer, "*141@5677L11");
                Pension(pensionData, composer, 0);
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

    private static final void RiskLevelInfo(final RecommendationReviewUiState.RiskLevel.RiskLevelData riskLevelData, final SmithersContext smithersContext, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(758505515);
        ComposerKt.sourceInformation(startRestartGroup, "C(RiskLevelInfo)N(data,sm,onInfoClick)149@5885L492:RiskLevel.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(riskLevelData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(758505515, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.RiskLevelInfo (RiskLevel.kt:148)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 306059883, "C154@6041L10,155@6094L6,152@5952L177,158@6139L9,160@6226L145,160@6158L213:RiskLevel.kt#y0m8dg");
            int i3 = i2;
            TextKt.m2626Text4IGK_g(riskLevelData.getSelectedRiskLevelTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
            startRestartGroup = startRestartGroup;
            SpacersKt.Spacer8(startRestartGroup, 0);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13908getGenericCtaLearnMoreJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 702618054, "CC(remember):RiskLevel.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(riskLevelData) | ((i3 & 896) == 256);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit RiskLevelInfo$lambda$16$lambda$15$lambda$14;
                        RiskLevelInfo$lambda$16$lambda$15$lambda$14 = RiskLevelKt.RiskLevelInfo$lambda$16$lambda$15$lambda$14(Function2.this, riskLevelData);
                        return RiskLevelInfo$lambda$16$lambda$15$lambda$14;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, null, null, null, null, false, (Function0) rememberedValue, startRestartGroup, 0, 254);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RiskLevelInfo$lambda$17;
                    RiskLevelInfo$lambda$17 = RiskLevelKt.RiskLevelInfo$lambda$17(RecommendationReviewUiState.RiskLevel.RiskLevelData.this, smithersContext, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RiskLevelInfo$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevelInfo$lambda$16$lambda$15$lambda$14(Function2 function2, RecommendationReviewUiState.RiskLevel.RiskLevelData riskLevelData) {
        function2.invoke(riskLevelData.getSelectedRiskLevelTitle(), riskLevelData.getSelectedRiskLevelDescription());
        return Unit.INSTANCE;
    }

    private static final void AssetAllocation(List<PieChartData> list, final SmithersContext smithersContext, Function2<? super String, ? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        final List<PieChartData> list2;
        final Function2<? super String, ? super String, Unit> function22;
        Composer startRestartGroup = composer.startRestartGroup(-1140207597);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetAllocation)N(assets,sm,onInfoClick)171@6515L1249:RiskLevel.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            list2 = list;
            function22 = function2;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1140207597, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.AssetAllocation (RiskLevel.kt:170)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 593984948, "C175@6757L10,176@6811L6,172@6568L278,179@6856L10,181@6876L882:RiskLevel.kt#y0m8dg");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15891getPortfolioRecommendationsReviewDetailAllocationTitleJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), startRestartGroup, 48, 0, 65528);
            SpacersKt.Spacer16(startRestartGroup, 0);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default2);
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
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1657500006, "C187@7058L135,193@7207L541:RiskLevel.kt#y0m8dg");
            float m8848constructorimpl = Dp.m8848constructorimpl(94);
            int i3 = i2;
            startRestartGroup = startRestartGroup;
            PieChartKt.m12291PieChartuFdPcIQ(list, Dp.m8848constructorimpl(16), SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, m8848constructorimpl), startRestartGroup, (i2 & 14) | 432, 0);
            Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, m8848constructorimpl), 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default3);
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
            Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1742765970, "C:RiskLevel.kt#y0m8dg");
            startRestartGroup.startReplaceGroup(56218474);
            ComposerKt.sourceInformation(startRestartGroup, "*200@7469L247");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                AssetsItem((PieChartData) it.next(), function2, ColumnScope.weight$default(columnScopeInstance2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), startRestartGroup, ((i3 >> 3) & b.p) | PieChartData.$stable, 0);
            }
            list2 = list;
            function22 = function2;
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetAllocation$lambda$22;
                    AssetAllocation$lambda$22 = RiskLevelKt.AssetAllocation$lambda$22(list2, smithersContext, function22, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetAllocation$lambda$22;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void AssetsItem(final PieChartData pieChartData, final Function2<? super String, ? super String, Unit> function2, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(632017872);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetsItem)N(data,onInfoClick,modifier)219@8009L151,215@7899L1274:RiskLevel.kt#y0m8dg");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(pieChartData) : startRestartGroup.changedInstance(pieChartData) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(632017872, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.AssetsItem (RiskLevel.kt:214)");
                }
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1778794119, "CC(remember):RiskLevel.kt#9igjgp");
                boolean z = ((i3 & 14) == 4 || ((i3 & 8) != 0 && startRestartGroup.changedInstance(pieChartData))) | ((i3 & b.p) == 32);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AssetsItem$lambda$24$lambda$23;
                            AssetsItem$lambda$24$lambda$23 = RiskLevelKt.AssetsItem$lambda$24$lambda$23(Function2.this, pieChartData);
                            return AssetsItem$lambda$24$lambda$23;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(fillMaxSize$default, false, null, null, null, (Function0) rememberedValue, 15, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m687clickableoSLSa3U$default);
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
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1966567049, "C233@8458L7,228@8247L229,236@8486L9,240@8577L10,241@8630L6,238@8505L160,244@8675L9,249@8856L6,246@8694L245,253@8949L38,257@9078L10,258@9132L6,255@8997L170:RiskLevel.kt#y0m8dg");
                float f = 2;
                BoxKt.Box(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxHeight$default(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(3)), 0.0f, 1, null), RoundedCornerShapeKt.m1588RoundedCornerShapea9UjIt4$default(Dp.m8848constructorimpl(f), 0.0f, 0.0f, Dp.m8848constructorimpl(f), 6, null)), pieChartData.getColor().invoke(startRestartGroup, 0).m6114unboximpl(), null, 2, null), startRestartGroup, 0);
                SpacersKt.Spacer8(startRestartGroup, 0);
                Modifier modifier4 = companion;
                composer2 = startRestartGroup;
                TextKt.m2626Text4IGK_g(pieChartData.getTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), composer2, 0, 0, 65530);
                SpacersKt.Spacer4(composer2, 0);
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getInterface().getNeutral().m12587getRegular0d7_KjU(), false, 0, composer2, HugeIcons.$stable | 48, 48);
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                TextKt.m2626Text4IGK_g(pieChartData.getFormattedValue(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getLabel2(), composer2, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit AssetsItem$lambda$26;
                        AssetsItem$lambda$26 = RiskLevelKt.AssetsItem$lambda$26(PieChartData.this, function2, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return AssetsItem$lambda$26;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetsItem$lambda$24$lambda$23(Function2 function2, PieChartData pieChartData) {
        function2.invoke(pieChartData.getTitle(), pieChartData.getDescription());
        return Unit.INSTANCE;
    }

    private static final void ExpectedReturns(final RecommendationReviewUiState.RiskLevel.ExpectedReturnsData expectedReturnsData, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(363183163);
        ComposerKt.sourceInformation(startRestartGroup, "C(ExpectedReturns)N(data)265@9288L834:RiskLevel.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(expectedReturnsData) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(363183163, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.ExpectedReturns (RiskLevel.kt:264)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 365207799, "C269@9461L10,270@9515L6,266@9341L209,273@9560L10,278@9749L10,279@9802L6,275@9580L257,282@9847L10,287@10028L10,288@10081L6,284@9867L249:RiskLevel.kt#y0m8dg");
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(expectedReturnsData.getTitle(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), composer2, 48, 0, 65528);
            SpacersKt.Spacer16(composer2, 0);
            TextKt.m2626Text4IGK_g(expectedReturnsData.getExpectedReturnsTitle() + StringUtils.SPACE + expectedReturnsData.getExpectedReturnsValue(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer2, 48, 0, 65528);
            SpacersKt.Spacer16(composer2, 0);
            TextKt.m2626Text4IGK_g(expectedReturnsData.getBestReturnsTitle() + StringUtils.SPACE + expectedReturnsData.getBestReturnsValue(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer2, 48, 0, 65528);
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
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ExpectedReturns$lambda$28;
                    ExpectedReturns$lambda$28 = RiskLevelKt.ExpectedReturns$lambda$28(RecommendationReviewUiState.RiskLevel.ExpectedReturnsData.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ExpectedReturns$lambda$28;
                }
            });
        }
    }

    private static final void Pension(final RecommendationReviewUiState.RiskLevel.PensionData pensionData, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-434689611);
        ComposerKt.sourceInformation(startRestartGroup, "C(Pension)N(data)295@10221L464:RiskLevel.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(pensionData) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-434689611, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.Pension (RiskLevel.kt:294)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 432998511, "C299@10394L10,300@10448L6,296@10274L209,303@10493L10,307@10591L10,308@10644L6,305@10513L166:RiskLevel.kt#y0m8dg");
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(pensionData.getTitle(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), composer2, 48, 0, 65528);
            SpacersKt.Spacer16(composer2, 0);
            TextKt.m2626Text4IGK_g(pensionData.getDescription(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody1(), composer2, 0, 0, 65530);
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
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Pension$lambda$30;
                    Pension$lambda$30 = RiskLevelKt.Pension$lambda$30(RecommendationReviewUiState.RiskLevel.PensionData.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Pension$lambda$30;
                }
            });
        }
    }

    private static final void P0Info(RecommendationReviewUiState.RiskLevel.P0InfoData p0InfoData, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final RecommendationReviewUiState.RiskLevel.P0InfoData p0InfoData2 = p0InfoData;
        Composer startRestartGroup = composer.startRestartGroup(-30457549);
        ComposerKt.sourceInformation(startRestartGroup, "C(P0Info)N(data,onInfoClick)315@10821L1295:RiskLevel.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(p0InfoData2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-30457549, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.P0Info (RiskLevel.kt:314)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1520330450, "C319@10994L10,320@11048L6,316@10874L209,323@11093L9,325@11112L569,343@11691L9,347@11793L10,348@11846L6,345@11710L169,351@11889L9,353@11946L164,353@11908L202:RiskLevel.kt#y0m8dg");
            int i3 = i2;
            boolean z = false;
            TextKt.m2626Text4IGK_g(p0InfoData2.getTitle(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), startRestartGroup, 48, 0, 65528);
            SpacersKt.Spacer8(startRestartGroup, 0);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default2);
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
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1878147535, "C329@11304L10,330@11361L6,326@11166L234,333@11414L9,338@11578L10,339@11632L6,335@11437L234:RiskLevel.kt#y0m8dg");
            TextKt.m2626Text4IGK_g(p0InfoData.getSubtitle(), rowScopeInstance.alignByBaseline(Modifier.INSTANCE), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65528);
            SpacersKt.Spacer4(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(p0InfoData.getPerformance(), rowScopeInstance.alignByBaseline(Modifier.INSTANCE), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, 0, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SpacersKt.Spacer8(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(p0InfoData.getDescriptionShort(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
            SpacersKt.Spacer8(startRestartGroup, 0);
            String ctaMoreLabel = p0InfoData.getCtaMoreLabel();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -643660511, "CC(remember):RiskLevel.kt#9igjgp");
            boolean z2 = (i3 & b.p) == 32;
            if ((i3 & 14) == 4) {
                z = true;
            }
            boolean z3 = z | z2;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z3 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                p0InfoData2 = p0InfoData;
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit P0Info$lambda$34$lambda$33$lambda$32;
                        P0Info$lambda$34$lambda$33$lambda$32 = RiskLevelKt.P0Info$lambda$34$lambda$33$lambda$32(Function2.this, p0InfoData2);
                        return P0Info$lambda$34$lambda$33$lambda$32;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            } else {
                p0InfoData2 = p0InfoData;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LinkSimpleKt.m12065LinkSimple64BRcE(ctaMoreLabel, null, 0, null, null, null, null, false, (Function0) rememberedValue, startRestartGroup, 0, 254);
            composer2 = startRestartGroup;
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
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit P0Info$lambda$35;
                    P0Info$lambda$35 = RiskLevelKt.P0Info$lambda$35(RecommendationReviewUiState.RiskLevel.P0InfoData.this, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return P0Info$lambda$35;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P0Info$lambda$34$lambda$33$lambda$32(Function2 function2, RecommendationReviewUiState.RiskLevel.P0InfoData p0InfoData) {
        function2.invoke(p0InfoData.getTitle(), p0InfoData.getSubtitle() + "\n#### " + p0InfoData.getPerformance() + StringUtils.LF + p0InfoData.getDescriptionLong());
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-108319640);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)364@12206L140,364@12191L155:RiskLevel.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-108319640, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview (RiskLevel.kt:363)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(27300580, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$38;
                    Preview$lambda$38 = RiskLevelKt.Preview$lambda$38(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$38;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$39;
                    Preview$lambda$39 = RiskLevelKt.Preview$lambda$39(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$39;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$38(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C365@12224L116,365@12216L124:RiskLevel.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(27300580, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous> (RiskLevel.kt:365)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1447339560, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$38$lambda$37;
                    Preview$lambda$38$lambda$37 = RiskLevelKt.Preview$lambda$38$lambda$37(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$38$lambda$37;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$38$lambda$37(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C366@12238L92:RiskLevel.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1447339560, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous>.<anonymous> (RiskLevel.kt:366)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            ComposerKt.sourceInformationMarkerStart(composer, -269755796, "C367@12307L9:RiskLevel.kt#y0m8dg");
            function2.invoke(composer, 0);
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

    public static final RecommendationReviewUiState.RiskLevel defaultContent() {
        List listOf = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            arrayList.add(TuplesKt.to(Integer.valueOf(intValue), String.valueOf(intValue)));
        }
        return new RecommendationReviewUiState.RiskLevel(new RecommendationReviewUiState.RiskLevel.RiskLevelData(arrayList, CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 4}), 3, 1, "We think this is just right", "We think this is just right for you!"), CollectionsKt.listOf((Object[]) new PieChartData[]{new PieChartData("Bonds", "", "34%", 34.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$defaultContent$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20748invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20748invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-1090226821);
                ComposerKt.sourceInformation(composer, "C389@13031L6:RiskLevel.kt#y0m8dg");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1090226821, i, -1, "com.moneyfarm.sections.recommendationReview.composables.defaultContent.<anonymous> (RiskLevel.kt:389)");
                }
                long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12414getMain0d7_KjU;
            }
        }), new PieChartData("Equity", "", "59%", 59.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$defaultContent$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20749invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20749invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-143059878);
                ComposerKt.sourceInformation(composer, "C395@13232L6:RiskLevel.kt#y0m8dg");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-143059878, i, -1, "com.moneyfarm.sections.recommendationReview.composables.defaultContent.<anonymous> (RiskLevel.kt:395)");
                }
                long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12422getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12422getMain0d7_KjU;
            }
        }), new PieChartData("Cash and other", "", "7%", 7.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$defaultContent$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20750invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20750invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(804107065);
                ComposerKt.sourceInformation(composer, "C401@13441L6:RiskLevel.kt#y0m8dg");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(804107065, i, -1, "com.moneyfarm.sections.recommendationReview.composables.defaultContent.<anonymous> (RiskLevel.kt:401)");
                }
                long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12430getMain0d7_KjU;
            }
        })}), new RecommendationReviewUiState.RiskLevel.ExpectedReturnsData("In 10 years", "50% chance of having at least:", "£9,451", "2.5% chance of having at least:", "£27,768"), null, null, 24, null);
    }

    public static final void DefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(206284338);
        ComposerKt.sourceInformation(startRestartGroup, "C(DefaultPreview)416@13967L202:RiskLevel.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(206284338, i, -1, "com.moneyfarm.sections.recommendationReview.composables.DefaultPreview (RiskLevel.kt:415)");
            }
            Preview(ComposableSingletons$RiskLevelKt.INSTANCE.getLambda$567183093$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DefaultPreview$lambda$41;
                    DefaultPreview$lambda$41 = RiskLevelKt.DefaultPreview$lambda$41(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DefaultPreview$lambda$41;
                }
            });
        }
    }

    public static final RecommendationReviewUiState.RiskLevel pensionContent() {
        List listOf = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            arrayList.add(TuplesKt.to(Integer.valueOf(intValue), String.valueOf(intValue)));
        }
        return new RecommendationReviewUiState.RiskLevel(new RecommendationReviewUiState.RiskLevel.RiskLevelData(arrayList, CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 4}), 3, 1, "We think this is just right", "We think this is just right for you!"), CollectionsKt.listOf((Object[]) new PieChartData[]{new PieChartData("Bonds", "", "34%", 34.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$pensionContent$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20753invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20753invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(1889115784);
                ComposerKt.sourceInformation(composer, "C442@14854L6:RiskLevel.kt#y0m8dg");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1889115784, i, -1, "com.moneyfarm.sections.recommendationReview.composables.pensionContent.<anonymous> (RiskLevel.kt:442)");
                }
                long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12414getMain0d7_KjU;
            }
        }), new PieChartData("Equity", "", "59%", 59.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$pensionContent$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20754invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20754invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-1458684569);
                ComposerKt.sourceInformation(composer, "C448@15055L6:RiskLevel.kt#y0m8dg");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1458684569, i, -1, "com.moneyfarm.sections.recommendationReview.composables.pensionContent.<anonymous> (RiskLevel.kt:448)");
                }
                long m12422getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getEquity().m12422getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12422getMain0d7_KjU;
            }
        }), new PieChartData("Cash and other", "", "7%", 7.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$pensionContent$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20755invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20755invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-511517626);
                ComposerKt.sourceInformation(composer, "C454@15264L6:RiskLevel.kt#y0m8dg");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-511517626, i, -1, "com.moneyfarm.sections.recommendationReview.composables.pensionContent.<anonymous> (RiskLevel.kt:454)");
                }
                long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12430getMain0d7_KjU;
            }
        })}), new RecommendationReviewUiState.RiskLevel.ExpectedReturnsData("In 10 years", "50% chance of having at least:", "£9,451", "2.5% chance of having at least:", "£27,768"), null, new RecommendationReviewUiState.RiskLevel.PensionData("Potential pension outcomes in 2052", "Figures based on government calculations and shown in today's equivalent money assuming medium performance of 2.5% annually, after fees and inflation."), 8, null);
    }

    public static final void PensionPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(882526469);
        ComposerKt.sourceInformation(startRestartGroup, "C(PensionPreview)473@16095L202:RiskLevel.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(882526469, i, -1, "com.moneyfarm.sections.recommendationReview.composables.PensionPreview (RiskLevel.kt:472)");
            }
            Preview(ComposableSingletons$RiskLevelKt.INSTANCE.getLambda$1243425224$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionPreview$lambda$43;
                    PensionPreview$lambda$43 = RiskLevelKt.PensionPreview$lambda$43(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionPreview$lambda$43;
                }
            });
        }
    }

    public static final RecommendationReviewUiState.RiskLevel p0Content() {
        return new RecommendationReviewUiState.RiskLevel(new RecommendationReviewUiState.RiskLevel.RiskLevelData(null, null, 0, 0, "We think this is just right", "We think this is just right for you!", 15, null), CollectionsKt.listOf((Object[]) new PieChartData[]{new PieChartData("Bonds", "", "33%", 33.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$p0Content$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20751invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20751invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(1575999820);
                ComposerKt.sourceInformation(composer, "C495@16795L6:RiskLevel.kt#y0m8dg");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1575999820, i, -1, "com.moneyfarm.sections.recommendationReview.composables.p0Content.<anonymous> (RiskLevel.kt:495)");
                }
                long m12414getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getBond().m12414getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12414getMain0d7_KjU;
            }
        }), new PieChartData("Cash and other", "", "67%", 67.0d, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$p0Content$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
                return Color.m6094boximpl(m20752invokeWaAFU9c(composer, num.intValue()));
            }

            /* renamed from: invoke-WaAFU9c, reason: not valid java name */
            public final long m20752invokeWaAFU9c(Composer composer, int i) {
                composer.startReplaceGroup(-1753404659);
                ComposerKt.sourceInformation(composer, "C501@17004L6:RiskLevel.kt#y0m8dg");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1753404659, i, -1, "com.moneyfarm.sections.recommendationReview.composables.p0Content.<anonymous> (RiskLevel.kt:501)");
                }
                long m12430getMain0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAllocation().getOther().m12430getMain0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12430getMain0d7_KjU;
            }
        })}), null, new RecommendationReviewUiState.RiskLevel.P0InfoData("Gross annualised yield", "Currently above", "5.2%", "Based on the weighted average of the gross yields regularly published by the money markets funds held in Liquidity+.", "", "Learn more", ""), null, 20, null);
    }

    public static final void P0Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-122596297);
        ComposerKt.sourceInformation(startRestartGroup, "C(P0Preview)518@17622L197:RiskLevel.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-122596297, i, -1, "com.moneyfarm.sections.recommendationReview.composables.P0Preview (RiskLevel.kt:517)");
            }
            Preview(ComposableSingletons$RiskLevelKt.INSTANCE.m20690getLambda$1639987820$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.RiskLevelKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit P0Preview$lambda$44;
                    P0Preview$lambda$44 = RiskLevelKt.P0Preview$lambda$44(i, (Composer) obj, ((Integer) obj2).intValue());
                    return P0Preview$lambda$44;
                }
            });
        }
    }
}
