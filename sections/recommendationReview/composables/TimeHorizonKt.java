package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.draw.AlphaKt;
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
import com.moneyfarm.domain.entities.recommendations.TimeHorizonEntity;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recommendationReview.interactors.GetRecommendationReviewStateUseCase;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: TimeHorizon.kt */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\u001a3\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a1\u0010\n\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u000e\u001a?\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0014\u001a \u0010\u0015\u001a\u00020\u00012\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a\b\u0010\u0019\u001a\u00020\u0005H\u0007\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\u001a\b\u0010\u001c\u001a\u00020\u0005H\u0007\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\u001a\b\u0010\u001e\u001a\u00020\u0005H\u0007\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\u001a\b\u0010 \u001a\u00020\u0005H\u0007\u001a\r\u0010!\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001b\"\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"TimeHorizon", "", "modifier", "Landroidx/compose/ui/Modifier;", "data", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$TimeHorizon;", "onItemClick", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$TimeHorizon;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TimeHorizonEntries", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "onClick", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$TimeHorizon;Lcom/moneyfarm/core/strings/SmithersContext;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "TimeHorizonEntry", "timeHorizon", "text", "Lkotlin/Function0;", "", "(Lcom/moneyfarm/domain/entities/recommendations/TimeHorizonEntity;Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$TimeHorizon;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "timeHorizonDefaultContent", "TimeHorizonDefaultPreview", "(Landroidx/compose/runtime/Composer;I)V", "timeHorizonWithoutVeryLongContent", "TimeHorizonWithoutVeryLongPreview", "timeHorizonWithVeryLongDisabledContent", "TimeHorizonWithVeryLongDisabledPreview", "timeHorizonLiquidityPlusContent", "TimeHorizonLiquidityPlusPreview", "supportedTimeHorizonsDefault", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class TimeHorizonKt {
    private static final List<TimeHorizonEntity> supportedTimeHorizonsDefault = CollectionsKt.listOf((Object[]) new TimeHorizonEntity[]{new TimeHorizonEntity.Short(2, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getSHORT()), new TimeHorizonEntity.Medium(6, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getMEDIUM()), new TimeHorizonEntity.Long(10, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getLONG()), new TimeHorizonEntity.VeryLong(20, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getVERY_LONG())});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$17(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizon$lambda$4(Modifier modifier, RecommendationReviewUiState.TimeHorizon timeHorizon, Function1 function1, int i, int i2, Composer composer, int i3) {
        TimeHorizon(modifier, timeHorizon, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizonDefaultPreview$lambda$18(int i, Composer composer, int i2) {
        TimeHorizonDefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizonEntries$lambda$9(RecommendationReviewUiState.TimeHorizon timeHorizon, SmithersContext smithersContext, Function1 function1, int i, Composer composer, int i2) {
        TimeHorizonEntries(timeHorizon, smithersContext, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizonEntry$lambda$13(TimeHorizonEntity timeHorizonEntity, Function0 function0, RecommendationReviewUiState.TimeHorizon timeHorizon, Function1 function1, int i, Composer composer, int i2) {
        TimeHorizonEntry(timeHorizonEntity, function0, timeHorizon, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizonLiquidityPlusPreview$lambda$23(int i, Composer composer, int i2) {
        TimeHorizonLiquidityPlusPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizonWithVeryLongDisabledPreview$lambda$22(int i, Composer composer, int i2) {
        TimeHorizonWithVeryLongDisabledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizonWithoutVeryLongPreview$lambda$20(int i, Composer composer, int i2) {
        TimeHorizonWithoutVeryLongPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TimeHorizon(final Modifier modifier, final RecommendationReviewUiState.TimeHorizon data, final Function1<? super TimeHorizonEntity, Unit> onItemClick, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Composer startRestartGroup = composer.startRestartGroup(1669843230);
        ComposerKt.sourceInformation(startRestartGroup, "C(TimeHorizon)N(modifier,data,onItemClick)36@2181L1120,36@2165L1136:TimeHorizon.kt#y0m8dg");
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
            i3 |= startRestartGroup.changedInstance(onItemClick) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1669843230, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.TimeHorizon (TimeHorizon.kt:35)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1351025090, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TimeHorizon$lambda$3;
                    TimeHorizon$lambda$3 = TimeHorizonKt.TimeHorizon$lambda$3(Modifier.this, data, onItemClick, (Composer) obj, ((Integer) obj2).intValue());
                    return TimeHorizon$lambda$3;
                }
            }, startRestartGroup, 54), startRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TimeHorizon$lambda$4;
                    TimeHorizon$lambda$4 = TimeHorizonKt.TimeHorizon$lambda$4(Modifier.this, data, onItemClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return TimeHorizon$lambda$4;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizon$lambda$3(Modifier modifier, final RecommendationReviewUiState.TimeHorizon timeHorizon, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C37@2214L7,42@2341L954,39@2231L1064:TimeHorizon.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1351025090, i, -1, "com.moneyfarm.sections.recommendationReview.composables.TimeHorizon.<anonymous> (TimeHorizon.kt:37)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-640436724, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TimeHorizon$lambda$3$lambda$2;
                    TimeHorizon$lambda$3$lambda$2 = TimeHorizonKt.TimeHorizon$lambda$3$lambda$2(SmithersContext.this, timeHorizon, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return TimeHorizon$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizon$lambda$3$lambda$2(SmithersContext smithersContext, RecommendationReviewUiState.TimeHorizon timeHorizon, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C43@2355L930:TimeHorizon.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-640436724, i, -1, "com.moneyfarm.sections.recommendationReview.composables.TimeHorizon.<anonymous>.<anonymous> (TimeHorizon.kt:43)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -310776360, "C51@2722L10,52@2780L6,48@2514L309,55@2841L10,57@2869L41:TimeHorizon.kt#y0m8dg");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15949getPortfolioRecommendationsReviewTimeHorizonTitleJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 48, 0, 65528);
            SpacersKt.Spacer16(composer, 0);
            TimeHorizonEntries(timeHorizon, smithersContext, function1, composer, 0);
            Pair<AlertStyle, String> notification = timeHorizon.getNotification();
            if (notification == null) {
                composer.startReplaceGroup(-310360249);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-310360248);
                ComposerKt.sourceInformation(composer, "*60@2989L10,62@3021L232");
                SpacersKt.Spacer16(composer, 0);
                AlertKt.Alert(null, notification.getSecond(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), notification.getFirst(), null, false, composer, 390, 48);
                composer.endReplaceGroup();
            }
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

    private static final void TimeHorizonEntries(RecommendationReviewUiState.TimeHorizon timeHorizon, final SmithersContext smithersContext, Function1<? super TimeHorizonEntity, Unit> function1, Composer composer, final int i) {
        final RecommendationReviewUiState.TimeHorizon timeHorizon2;
        final Function1<? super TimeHorizonEntity, Unit> function12;
        Composer startRestartGroup = composer.startRestartGroup(1786018889);
        ComposerKt.sourceInformation(startRestartGroup, "C(TimeHorizonEntries)N(data,sm,onClick)76@3460L1121:TimeHorizon.kt#y0m8dg");
        int i2 = (i & 6) == 0 ? (startRestartGroup.changedInstance(timeHorizon) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            timeHorizon2 = timeHorizon;
            function12 = function1;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1786018889, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.TimeHorizonEntries (TimeHorizon.kt:75)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1477731571, "C:TimeHorizon.kt#y0m8dg");
            startRestartGroup.startReplaceGroup(-229425098);
            ComposerKt.sourceInformation(startRestartGroup, "*83@3745L742,81@3661L904");
            for (final TimeHorizonEntity timeHorizonEntity : timeHorizon.getSupportedTimeHorizon()) {
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 784076031, "CC(remember):TimeHorizon.kt#9igjgp");
                boolean changedInstance = ((i2 & b.p) == 32 || ((i2 & 64) != 0 && startRestartGroup.changedInstance(smithersContext))) | startRestartGroup.changedInstance(timeHorizonEntity);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            String TimeHorizonEntries$lambda$8$lambda$7$lambda$6$lambda$5;
                            TimeHorizonEntries$lambda$8$lambda$7$lambda$6$lambda$5 = TimeHorizonKt.TimeHorizonEntries$lambda$8$lambda$7$lambda$6$lambda$5(SmithersContext.this, timeHorizonEntity);
                            return TimeHorizonEntries$lambda$8$lambda$7$lambda$6$lambda$5;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                TimeHorizonEntry(timeHorizonEntity, (Function0) rememberedValue, timeHorizon, function1, startRestartGroup, ((i2 << 6) & 896) | ((i2 << 3) & 7168));
            }
            timeHorizon2 = timeHorizon;
            function12 = function1;
            startRestartGroup.endReplaceGroup();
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TimeHorizonEntries$lambda$9;
                    TimeHorizonEntries$lambda$9 = TimeHorizonKt.TimeHorizonEntries$lambda$9(RecommendationReviewUiState.TimeHorizon.this, smithersContext, function12, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TimeHorizonEntries$lambda$9;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TimeHorizonEntries$lambda$8$lambda$7$lambda$6$lambda$5(SmithersContext smithersContext, TimeHorizonEntity timeHorizonEntity) {
        String m17584getUndefinedJxLJQgU;
        if (timeHorizonEntity instanceof TimeHorizonEntity.Short) {
            m17584getUndefinedJxLJQgU = MfSSmithersKey.INSTANCE.m15946getPortfolioRecommendationsReviewTimeHorizonOptionShortJxLJQgU();
        } else if (timeHorizonEntity instanceof TimeHorizonEntity.Medium) {
            m17584getUndefinedJxLJQgU = MfSSmithersKey.INSTANCE.m15945getPortfolioRecommendationsReviewTimeHorizonOptionMediumJxLJQgU();
        } else if (timeHorizonEntity instanceof TimeHorizonEntity.Long) {
            m17584getUndefinedJxLJQgU = MfSSmithersKey.INSTANCE.m15944getPortfolioRecommendationsReviewTimeHorizonOptionLongJxLJQgU();
        } else if (timeHorizonEntity instanceof TimeHorizonEntity.VeryLong) {
            m17584getUndefinedJxLJQgU = MfSSmithersKey.INSTANCE.m15948xf9f855bb();
        } else {
            if (!(timeHorizonEntity instanceof TimeHorizonEntity.Undefined)) {
                throw new NoWhenBranchMatchedException();
            }
            m17584getUndefinedJxLJQgU = MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU();
        }
        return smithersContext.mo10998smithersCeaDx_A(m17584getUndefinedJxLJQgU, new MfSParam[0]);
    }

    private static final void TimeHorizonEntry(final TimeHorizonEntity timeHorizonEntity, Function0<String> function0, final RecommendationReviewUiState.TimeHorizon timeHorizon, final Function1<? super TimeHorizonEntity, Unit> function1, Composer composer, final int i) {
        int i2;
        Function0<String> function02;
        boolean z;
        Composer startRestartGroup = composer.startRestartGroup(1910267990);
        ComposerKt.sourceInformation(startRestartGroup, "C(TimeHorizonEntry)N(timeHorizon,text,data,onClick):TimeHorizon.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(timeHorizonEntity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function02 = function0;
            i2 |= startRestartGroup.changedInstance(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(timeHorizon) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        boolean z2 = true;
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1910267990, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.TimeHorizonEntry (TimeHorizon.kt:102)");
            }
            if (!timeHorizon.getSupportedTimeHorizon().contains(timeHorizonEntity)) {
                startRestartGroup.startReplaceGroup(472468780);
            } else {
                startRestartGroup.startReplaceGroup(477265441);
                ComposerKt.sourceInformation(startRestartGroup, "111@5158L24,105@4900L311");
                boolean contains = timeHorizon.getEnabledTimeHorizon().contains(timeHorizonEntity);
                Modifier alpha = AlphaKt.alpha(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), contains ? 1.0f : 0.5f);
                String invoke = function02.invoke();
                IntRange yearRange = timeHorizonEntity.getYearRange();
                int first = yearRange.getFirst();
                int last = yearRange.getLast();
                int defaultYear = timeHorizon.getSelectedTimeHorizon().getDefaultYear();
                if (first > defaultYear || defaultYear > last) {
                    z = true;
                    z2 = false;
                } else {
                    z = true;
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1816521358, "CC(remember):TimeHorizon.kt#9igjgp");
                if ((i2 & 7168) != 2048) {
                    z = false;
                }
                boolean changedInstance = startRestartGroup.changedInstance(timeHorizonEntity) | z;
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TimeHorizonEntry$lambda$11$lambda$10;
                            TimeHorizonEntry$lambda$11$lambda$10 = TimeHorizonKt.TimeHorizonEntry$lambda$11$lambda$10(Function1.this, timeHorizonEntity);
                            return TimeHorizonEntry$lambda$11$lambda$10;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                Function0 function03 = (Function0) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (!contains) {
                    function03 = null;
                }
                TickersKt.Radiobox(invoke, function03, alpha, null, z2, startRestartGroup, 0, 8);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            final Function0<String> function04 = function02;
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TimeHorizonEntry$lambda$13;
                    TimeHorizonEntry$lambda$13 = TimeHorizonKt.TimeHorizonEntry$lambda$13(TimeHorizonEntity.this, function04, timeHorizon, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TimeHorizonEntry$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeHorizonEntry$lambda$11$lambda$10(Function1 function1, TimeHorizonEntity timeHorizonEntity) {
        function1.invoke(timeHorizonEntity);
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(616182831);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)118@5307L140,118@5292L155:TimeHorizon.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(616182831, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview (TimeHorizon.kt:117)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(2098195371, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$16;
                    Preview$lambda$16 = TimeHorizonKt.Preview$lambda$16(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$16;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$17;
                    Preview$lambda$17 = TimeHorizonKt.Preview$lambda$17(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$16(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C119@5325L116,119@5317L124:TimeHorizon.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2098195371, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous> (TimeHorizon.kt:119)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(956055023, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$16$lambda$15;
                    Preview$lambda$16$lambda$15 = TimeHorizonKt.Preview$lambda$16$lambda$15(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$16$lambda$15;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$16$lambda$15(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C120@5339L92:TimeHorizon.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(956055023, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous>.<anonymous> (TimeHorizon.kt:120)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1744071995, "C121@5408L9:TimeHorizon.kt#y0m8dg");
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

    public static final RecommendationReviewUiState.TimeHorizon timeHorizonDefaultContent() {
        List<TimeHorizonEntity> list = supportedTimeHorizonsDefault;
        return new RecommendationReviewUiState.TimeHorizon(new TimeHorizonEntity.Long(10, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getLONG()), list, list, null, 8, null);
    }

    public static final void TimeHorizonDefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(47681163);
        ComposerKt.sourceInformation(startRestartGroup, "C(TimeHorizonDefaultPreview)138@5923L144:TimeHorizon.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(47681163, i, -1, "com.moneyfarm.sections.recommendationReview.composables.TimeHorizonDefaultPreview (TimeHorizon.kt:137)");
            }
            Preview(ComposableSingletons$TimeHorizonKt.INSTANCE.m20701getLambda$1930345816$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TimeHorizonDefaultPreview$lambda$18;
                    TimeHorizonDefaultPreview$lambda$18 = TimeHorizonKt.TimeHorizonDefaultPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TimeHorizonDefaultPreview$lambda$18;
                }
            });
        }
    }

    public static final RecommendationReviewUiState.TimeHorizon timeHorizonWithoutVeryLongContent() {
        List<TimeHorizonEntity> list = supportedTimeHorizonsDefault;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((TimeHorizonEntity) obj) instanceof TimeHorizonEntity.VeryLong)) {
                arrayList.add(obj);
            }
        }
        return new RecommendationReviewUiState.TimeHorizon(new TimeHorizonEntity.Long(10, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getLONG()), arrayList, supportedTimeHorizonsDefault, null, 8, null);
    }

    public static final void TimeHorizonWithoutVeryLongPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(58126770);
        ComposerKt.sourceInformation(startRestartGroup, "C(TimeHorizonWithoutVeryLongPreview)157@6604L152:TimeHorizon.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(58126770, i, -1, "com.moneyfarm.sections.recommendationReview.composables.TimeHorizonWithoutVeryLongPreview (TimeHorizon.kt:156)");
            }
            Preview(ComposableSingletons$TimeHorizonKt.INSTANCE.getLambda$1314732239$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TimeHorizonWithoutVeryLongPreview$lambda$20;
                    TimeHorizonWithoutVeryLongPreview$lambda$20 = TimeHorizonKt.TimeHorizonWithoutVeryLongPreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TimeHorizonWithoutVeryLongPreview$lambda$20;
                }
            });
        }
    }

    public static final RecommendationReviewUiState.TimeHorizon timeHorizonWithVeryLongDisabledContent() {
        List<TimeHorizonEntity> list = supportedTimeHorizonsDefault;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((TimeHorizonEntity) obj) instanceof TimeHorizonEntity.VeryLong)) {
                arrayList.add(obj);
            }
        }
        return new RecommendationReviewUiState.TimeHorizon(new TimeHorizonEntity.Long(10, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getLONG()), list, arrayList, null, 8, null);
    }

    public static final void TimeHorizonWithVeryLongDisabledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-651052584);
        ComposerKt.sourceInformation(startRestartGroup, "C(TimeHorizonWithVeryLongDisabledPreview)176@7303L157:TimeHorizon.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-651052584, i, -1, "com.moneyfarm.sections.recommendationReview.composables.TimeHorizonWithVeryLongDisabledPreview (TimeHorizon.kt:175)");
            }
            Preview(ComposableSingletons$TimeHorizonKt.INSTANCE.m20703getLambda$946053925$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TimeHorizonWithVeryLongDisabledPreview$lambda$22;
                    TimeHorizonWithVeryLongDisabledPreview$lambda$22 = TimeHorizonKt.TimeHorizonWithVeryLongDisabledPreview$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TimeHorizonWithVeryLongDisabledPreview$lambda$22;
                }
            });
        }
    }

    public static final RecommendationReviewUiState.TimeHorizon timeHorizonLiquidityPlusContent() {
        List<TimeHorizonEntity> list = supportedTimeHorizonsDefault;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof TimeHorizonEntity.Short) {
                arrayList.add(obj);
            }
        }
        return new RecommendationReviewUiState.TimeHorizon(new TimeHorizonEntity.Long(2, GetRecommendationReviewStateUseCase.Companion.DefaultTimeHorizonEntity.INSTANCE.getLONG()), list, arrayList, TuplesKt.to(AlertStyle.Info.INSTANCE, "A Liquidity+ portfolio is for short-term investment of up to two years only. If your investment goals or time horizon do not match these criteria, you should consider alternative investment options."));
    }

    public static final void TimeHorizonLiquidityPlusPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(827398656);
        ComposerKt.sourceInformation(startRestartGroup, "C(TimeHorizonLiquidityPlusPreview)197@8246L150:TimeHorizon.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(827398656, i, -1, "com.moneyfarm.sections.recommendationReview.composables.TimeHorizonLiquidityPlusPreview (TimeHorizon.kt:196)");
            }
            Preview(ComposableSingletons$TimeHorizonKt.INSTANCE.m20702getLambda$462912419$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.TimeHorizonKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TimeHorizonLiquidityPlusPreview$lambda$23;
                    TimeHorizonLiquidityPlusPreview$lambda$23 = TimeHorizonKt.TimeHorizonLiquidityPlusPreview$lambda$23(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TimeHorizonLiquidityPlusPreview$lambda$23;
                }
            });
        }
    }
}
