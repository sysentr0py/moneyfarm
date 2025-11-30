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
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StatusIcon;
import com.moneyfarm.ds.composables.StepChoiceKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestmentStyle.kt */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a3\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a1\u0010\n\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u000e\u001ac\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00122\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0018\u001a \u0010\u0019\u001a\u00020\u00012\u0011\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\u001bH\u0003¢\u0006\u0002\u0010\u001c\u001a\b\u0010\u001d\u001a\u00020\u0005H\u0007\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001f\u001a\b\u0010 \u001a\u00020\u0005H\u0007\u001a\r\u0010!\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001f\u001a\b\u0010\"\u001a\u00020\u0005H\u0007\u001a\r\u0010#\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001f¨\u0006$"}, d2 = {"InvestmentStyle", "", "modifier", "Landroidx/compose/ui/Modifier;", "data", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentStyle;", "onItemClick", "Lkotlin/Function1;", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentStyle;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "InvestmentStyleEntries", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "onClick", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentStyle;Lcom/moneyfarm/core/strings/SmithersContext;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "InvestmentStyleEntry", "style", "title", "Lkotlin/Function0;", "", "subtitle", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", "(Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$InvestmentStyle;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "investmentStyleDefaultContent", "InvestmentStyleDefaultPreview", "(Landroidx/compose/runtime/Composer;I)V", "investmentStyleWithCashDisabledContent", "InvestmentStyleWithCashDisabledPreview", "investmentStyleWithoutCashContent", "InvestmentStyleWithoutCashPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InvestmentStyleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentStyle$lambda$3(Modifier modifier, RecommendationReviewUiState.InvestmentStyle investmentStyle, Function1 function1, int i, int i2, Composer composer, int i3) {
        InvestmentStyle(modifier, investmentStyle, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentStyleDefaultPreview$lambda$30(int i, Composer composer, int i2) {
        InvestmentStyleDefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentStyleEntries$lambda$19(RecommendationReviewUiState.InvestmentStyle investmentStyle, SmithersContext smithersContext, Function1 function1, int i, Composer composer, int i2) {
        InvestmentStyleEntries(investmentStyle, smithersContext, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentStyleEntry$lambda$25(InvestmentStyleEntity investmentStyleEntity, Function0 function0, Function0 function02, Function0 function03, RecommendationReviewUiState.InvestmentStyle investmentStyle, Function1 function1, int i, int i2, Composer composer, int i3) {
        InvestmentStyleEntry(investmentStyleEntity, function0, function02, function03, investmentStyle, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentStyleWithCashDisabledPreview$lambda$31(int i, Composer composer, int i2) {
        InvestmentStyleWithCashDisabledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentStyleWithoutCashPreview$lambda$32(int i, Composer composer, int i2) {
        InvestmentStyleWithoutCashPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$29(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InvestmentStyle(final Modifier modifier, final RecommendationReviewUiState.InvestmentStyle data, final Function1<? super InvestmentStyleEntity, Unit> onItemClick, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Composer startRestartGroup = composer.startRestartGroup(745613966);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentStyle)N(modifier,data,onItemClick)32@1556L767,32@1540L783:InvestmentStyle.kt#y0m8dg");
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
                ComposerKt.traceEventStart(745613966, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentStyle (InvestmentStyle.kt:31)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(127643566, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentStyle$lambda$2;
                    InvestmentStyle$lambda$2 = InvestmentStyleKt.InvestmentStyle$lambda$2(Modifier.this, data, onItemClick, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentStyle$lambda$2;
                }
            }, startRestartGroup, 54), startRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentStyle$lambda$3;
                    InvestmentStyle$lambda$3 = InvestmentStyleKt.InvestmentStyle$lambda$3(Modifier.this, data, onItemClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentStyle$lambda$3;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentStyle$lambda$2(Modifier modifier, final RecommendationReviewUiState.InvestmentStyle investmentStyle, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C33@1589L7,38@1716L601,35@1606L711:InvestmentStyle.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(127643566, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentStyle.<anonymous> (InvestmentStyle.kt:33)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(302719612, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentStyle$lambda$2$lambda$1;
                    InvestmentStyle$lambda$2$lambda$1 = InvestmentStyleKt.InvestmentStyle$lambda$2$lambda$1(SmithersContext.this, investmentStyle, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentStyle$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentStyle$lambda$2$lambda$1(SmithersContext smithersContext, RecommendationReviewUiState.InvestmentStyle investmentStyle, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1730L577:InvestmentStyle.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(302719612, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentStyle.<anonymous>.<anonymous> (InvestmentStyle.kt:39)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1182105687, "C47@2101L10,48@2159L6,44@1889L313,51@2220L10,53@2248L45:InvestmentStyle.kt#y0m8dg");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15930getPortfolioRecommendationsReviewInvestmentStyleTitleJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 48, 0, 65528);
            SpacersKt.Spacer16(composer, 0);
            InvestmentStyleEntries(investmentStyle, smithersContext, function1, composer, 0);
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

    private static final void InvestmentStyleEntries(RecommendationReviewUiState.InvestmentStyle investmentStyle, final SmithersContext smithersContext, Function1<? super InvestmentStyleEntity, Unit> function1, Composer composer, final int i) {
        int i2;
        final RecommendationReviewUiState.InvestmentStyle investmentStyle2 = investmentStyle;
        final Function1<? super InvestmentStyleEntity, Unit> function12 = function1;
        Composer startRestartGroup = composer.startRestartGroup(474953401);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentStyleEntries)N(data,sm,onClick)61@2494L1439:InvestmentStyle.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(investmentStyle2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function12) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(474953401, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleEntries (InvestmentStyle.kt:60)");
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -606102523, "C67@2725L95,68@2845L101,65@2632L380,74@3110L91,75@3226L97,76@3344L137,72@3021L526,82@3646L92,83@3763L98,80@3556L371:InvestmentStyle.kt#y0m8dg");
            InvestmentStyleEntity investmentStyleEntity = InvestmentStyleEntity.Classic;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 396092078, "CC(remember):InvestmentStyle.kt#9igjgp");
            int i4 = i3 & b.p;
            boolean z = i4 == 32 || ((i3 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String InvestmentStyleEntries$lambda$18$lambda$5$lambda$4;
                        InvestmentStyleEntries$lambda$18$lambda$5$lambda$4 = InvestmentStyleKt.InvestmentStyleEntries$lambda$18$lambda$5$lambda$4(SmithersContext.this);
                        return InvestmentStyleEntries$lambda$18$lambda$5$lambda$4;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 396095924, "CC(remember):InvestmentStyle.kt#9igjgp");
            boolean z2 = i4 == 32 || ((i3 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String InvestmentStyleEntries$lambda$18$lambda$7$lambda$6;
                        InvestmentStyleEntries$lambda$18$lambda$7$lambda$6 = InvestmentStyleKt.InvestmentStyleEntries$lambda$18$lambda$7$lambda$6(SmithersContext.this);
                        return InvestmentStyleEntries$lambda$18$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i5 = ((i3 << 12) & 57344) | 6 | ((i3 << 9) & 458752);
            InvestmentStyleEntry(investmentStyleEntity, function0, function02, null, investmentStyle2, function12, startRestartGroup, i5, 8);
            InvestmentStyleEntity investmentStyleEntity2 = InvestmentStyleEntity.ESG;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 396104394, "CC(remember):InvestmentStyle.kt#9igjgp");
            boolean z3 = i4 == 32 || ((i3 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (z3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String InvestmentStyleEntries$lambda$18$lambda$9$lambda$8;
                        InvestmentStyleEntries$lambda$18$lambda$9$lambda$8 = InvestmentStyleKt.InvestmentStyleEntries$lambda$18$lambda$9$lambda$8(SmithersContext.this);
                        return InvestmentStyleEntries$lambda$18$lambda$9$lambda$8;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            Function0 function03 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 396108112, "CC(remember):InvestmentStyle.kt#9igjgp");
            boolean z4 = i4 == 32 || ((i3 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (z4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String InvestmentStyleEntries$lambda$18$lambda$11$lambda$10;
                        InvestmentStyleEntries$lambda$18$lambda$11$lambda$10 = InvestmentStyleKt.InvestmentStyleEntries$lambda$18$lambda$11$lambda$10(SmithersContext.this);
                        return InvestmentStyleEntries$lambda$18$lambda$11$lambda$10;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            Function0 function04 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 396111928, "CC(remember):InvestmentStyle.kt#9igjgp");
            boolean z5 = i4 == 32 || ((i3 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (z5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        List InvestmentStyleEntries$lambda$18$lambda$13$lambda$12;
                        InvestmentStyleEntries$lambda$18$lambda$13$lambda$12 = InvestmentStyleKt.InvestmentStyleEntries$lambda$18$lambda$13$lambda$12(SmithersContext.this);
                        return InvestmentStyleEntries$lambda$18$lambda$13$lambda$12;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            InvestmentStyleEntry(investmentStyleEntity2, function03, function04, (Function0) rememberedValue5, investmentStyle, function1, startRestartGroup, i5, 0);
            InvestmentStyleEntity investmentStyleEntity3 = InvestmentStyleEntity.Cash;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 396121547, "CC(remember):InvestmentStyle.kt#9igjgp");
            boolean z6 = i4 == 32 || ((i3 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (z6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String InvestmentStyleEntries$lambda$18$lambda$15$lambda$14;
                        InvestmentStyleEntries$lambda$18$lambda$15$lambda$14 = InvestmentStyleKt.InvestmentStyleEntries$lambda$18$lambda$15$lambda$14(SmithersContext.this);
                        return InvestmentStyleEntries$lambda$18$lambda$15$lambda$14;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            Function0 function05 = (Function0) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 396125297, "CC(remember):InvestmentStyle.kt#9igjgp");
            boolean z7 = i4 == 32 || ((i3 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (z7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String InvestmentStyleEntries$lambda$18$lambda$17$lambda$16;
                        InvestmentStyleEntries$lambda$18$lambda$17$lambda$16 = InvestmentStyleKt.InvestmentStyleEntries$lambda$18$lambda$17$lambda$16(SmithersContext.this);
                        return InvestmentStyleEntries$lambda$18$lambda$17$lambda$16;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            investmentStyle2 = investmentStyle;
            function12 = function1;
            InvestmentStyleEntry(investmentStyleEntity3, function05, (Function0) rememberedValue7, null, investmentStyle2, function12, startRestartGroup, i5, 8);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentStyleEntries$lambda$19;
                    InvestmentStyleEntries$lambda$19 = InvestmentStyleKt.InvestmentStyleEntries$lambda$19(RecommendationReviewUiState.InvestmentStyle.this, smithersContext, function12, i, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentStyleEntries$lambda$19;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InvestmentStyleEntries$lambda$18$lambda$5$lambda$4(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15926x5a7584df(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InvestmentStyleEntries$lambda$18$lambda$7$lambda$6(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15925x5158b5c3(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InvestmentStyleEntries$lambda$18$lambda$9$lambda$8(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15929x5eb584d8(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InvestmentStyleEntries$lambda$18$lambda$11$lambda$10(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15928xb34d16fc(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List InvestmentStyleEntries$lambda$18$lambda$13$lambda$12(SmithersContext smithersContext) {
        return CollectionsKt.listOf(new Tag(MfTag.Style.Esg, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15927x48378323(), new MfSParam[0]), null, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InvestmentStyleEntries$lambda$18$lambda$15$lambda$14(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15924xba0dff18(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InvestmentStyleEntries$lambda$18$lambda$17$lambda$16(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15923x1e70e13c(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List InvestmentStyleEntry$lambda$21$lambda$20() {
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void InvestmentStyleEntry(final InvestmentStyleEntity investmentStyleEntity, Function0<String> function0, final Function0<String> function02, Function0<? extends List<Tag>> function03, final RecommendationReviewUiState.InvestmentStyle investmentStyle, final Function1<? super InvestmentStyleEntity, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Function0<String> function04;
        Function0<String> function05;
        Function0<? extends List<Tag>> function06;
        RecommendationReviewUiState.InvestmentStyle investmentStyle2;
        Composer composer2;
        final Function0<? extends List<Tag>> function07;
        ScopeUpdateScope endRestartGroup;
        Function0<? extends List<Tag>> function08;
        Composer startRestartGroup = composer.startRestartGroup(1642857630);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentStyleEntry)N(style,title,subtitle,tags,data,onClick)95@4098L15:InvestmentStyle.kt#y0m8dg");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(investmentStyleEntity.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            function04 = function0;
            i3 |= startRestartGroup.changedInstance(function04) ? 32 : 16;
        } else {
            function04 = function0;
        }
        if ((i & 384) == 0) {
            function05 = function02;
            i3 |= startRestartGroup.changedInstance(function05) ? 256 : 128;
        } else {
            function05 = function02;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            function06 = function03;
            i3 |= startRestartGroup.changedInstance(function06) ? 2048 : 1024;
            if ((i & 24576) != 0) {
                investmentStyle2 = investmentStyle;
                i3 |= startRestartGroup.changedInstance(investmentStyle2) ? 16384 : 8192;
            } else {
                investmentStyle2 = investmentStyle;
            }
            if ((196608 & i) == 0) {
                i3 |= startRestartGroup.changedInstance(function1) ? 131072 : 65536;
            }
            if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                function07 = function06;
            } else {
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1761777331, "CC(remember):InvestmentStyle.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                List InvestmentStyleEntry$lambda$21$lambda$20;
                                InvestmentStyleEntry$lambda$21$lambda$20 = InvestmentStyleKt.InvestmentStyleEntry$lambda$21$lambda$20();
                                return InvestmentStyleEntry$lambda$21$lambda$20;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    function08 = (Function0) rememberedValue;
                } else {
                    function08 = function06;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1642857630, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleEntry (InvestmentStyle.kt:98)");
                }
                if (investmentStyle2.getSupportedStyles().contains(investmentStyleEntity)) {
                    startRestartGroup.startReplaceGroup(1219657699);
                    ComposerKt.sourceInformation(startRestartGroup, "111@4693L18,101@4332L408");
                    boolean contains = investmentStyle2.getEnabledStyles().contains(investmentStyleEntity);
                    Modifier alpha = AlphaKt.alpha(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), contains ? 1.0f : 0.5f);
                    String invoke = function04.invoke();
                    String invoke2 = function05.invoke();
                    List<Tag> invoke3 = function08.invoke();
                    StatusIcon.Radio radio = new StatusIcon.Radio(investmentStyle2.getSelectedInvestmentStyle() == investmentStyleEntity);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1761758288, "CC(remember):InvestmentStyle.kt#9igjgp");
                    boolean z = ((458752 & i3) == 131072) | ((i3 & 14) == 4);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit InvestmentStyleEntry$lambda$23$lambda$22;
                                InvestmentStyleEntry$lambda$23$lambda$22 = InvestmentStyleKt.InvestmentStyleEntry$lambda$23$lambda$22(Function1.this, investmentStyleEntity);
                                return InvestmentStyleEntry$lambda$23$lambda$22;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    Function0 function09 = (Function0) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    StepChoiceKt.StepChoice(alpha, null, invoke, invoke2, null, radio, invoke3, contains ? function09 : null, startRestartGroup, StatusIcon.Radio.$stable << 15, 18);
                    composer2 = startRestartGroup;
                } else {
                    composer2 = startRestartGroup;
                    composer2.startReplaceGroup(1215410916);
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function07 = function08;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                final Function0<String> function010 = function04;
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit InvestmentStyleEntry$lambda$25;
                        InvestmentStyleEntry$lambda$25 = InvestmentStyleKt.InvestmentStyleEntry$lambda$25(InvestmentStyleEntity.this, function010, function02, function07, investmentStyle, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return InvestmentStyleEntry$lambda$25;
                    }
                });
                return;
            }
            return;
        }
        function06 = function03;
        if ((i & 24576) != 0) {
        }
        if ((196608 & i) == 0) {
        }
        if (startRestartGroup.shouldExecute((74899 & i3) == 74898, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InvestmentStyleEntry$lambda$23$lambda$22(Function1 function1, InvestmentStyleEntity investmentStyleEntity) {
        function1.invoke(investmentStyleEntity);
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1355021983);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)118@4836L140,118@4821L155:InvestmentStyle.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1355021983, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview (InvestmentStyle.kt:117)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1875273701, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$28;
                    Preview$lambda$28 = InvestmentStyleKt.Preview$lambda$28(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$28;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$29;
                    Preview$lambda$29 = InvestmentStyleKt.Preview$lambda$29(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$29;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$28(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C119@4854L116,119@4846L124:InvestmentStyle.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1875273701, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous> (InvestmentStyle.kt:119)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-43308961, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$28$lambda$27;
                    Preview$lambda$28$lambda$27 = InvestmentStyleKt.Preview$lambda$28$lambda$27(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$28$lambda$27;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$28$lambda$27(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C120@4868L92:InvestmentStyle.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-43308961, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous>.<anonymous> (InvestmentStyle.kt:120)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -889281195, "C121@4937L9:InvestmentStyle.kt#y0m8dg");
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

    public static final RecommendationReviewUiState.InvestmentStyle investmentStyleDefaultContent() {
        return new RecommendationReviewUiState.InvestmentStyle(SetsKt.setOf((Object[]) new InvestmentStyleEntity[]{InvestmentStyleEntity.Classic, InvestmentStyleEntity.ESG, InvestmentStyleEntity.Cash}), SetsKt.setOf((Object[]) new InvestmentStyleEntity[]{InvestmentStyleEntity.Classic, InvestmentStyleEntity.ESG, InvestmentStyleEntity.Cash}), InvestmentStyleEntity.Classic);
    }

    public static final void InvestmentStyleDefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1157999243);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentStyleDefaultPreview)138@5546L152:InvestmentStyle.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1157999243, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleDefaultPreview (InvestmentStyle.kt:137)");
            }
            Preview(ComposableSingletons$InvestmentStyleKt.INSTANCE.m20679getLambda$1880362584$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentStyleDefaultPreview$lambda$30;
                    InvestmentStyleDefaultPreview$lambda$30 = InvestmentStyleKt.InvestmentStyleDefaultPreview$lambda$30(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentStyleDefaultPreview$lambda$30;
                }
            });
        }
    }

    public static final RecommendationReviewUiState.InvestmentStyle investmentStyleWithCashDisabledContent() {
        return new RecommendationReviewUiState.InvestmentStyle(SetsKt.setOf((Object[]) new InvestmentStyleEntity[]{InvestmentStyleEntity.Classic, InvestmentStyleEntity.ESG, InvestmentStyleEntity.Cash}), SetsKt.setOf((Object[]) new InvestmentStyleEntity[]{InvestmentStyleEntity.Classic, InvestmentStyleEntity.ESG}), InvestmentStyleEntity.Classic);
    }

    public static final void InvestmentStyleWithCashDisabledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-263876105);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentStyleWithCashDisabledPreview)157@6258L161:InvestmentStyle.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-263876105, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleWithCashDisabledPreview (InvestmentStyle.kt:156)");
            }
            Preview(ComposableSingletons$InvestmentStyleKt.INSTANCE.m20678getLambda$1831797894$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentStyleWithCashDisabledPreview$lambda$31;
                    InvestmentStyleWithCashDisabledPreview$lambda$31 = InvestmentStyleKt.InvestmentStyleWithCashDisabledPreview$lambda$31(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentStyleWithCashDisabledPreview$lambda$31;
                }
            });
        }
    }

    public static final RecommendationReviewUiState.InvestmentStyle investmentStyleWithoutCashContent() {
        return new RecommendationReviewUiState.InvestmentStyle(SetsKt.setOf((Object[]) new InvestmentStyleEntity[]{InvestmentStyleEntity.Classic, InvestmentStyleEntity.ESG}), SetsKt.setOf((Object[]) new InvestmentStyleEntity[]{InvestmentStyleEntity.Classic, InvestmentStyleEntity.ESG}), InvestmentStyleEntity.Classic);
    }

    public static final void InvestmentStyleWithoutCashPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(302579697);
        ComposerKt.sourceInformation(startRestartGroup, "C(InvestmentStyleWithoutCashPreview)176@6941L156:InvestmentStyle.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(302579697, i, -1, "com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleWithoutCashPreview (InvestmentStyle.kt:175)");
            }
            Preview(ComposableSingletons$InvestmentStyleKt.INSTANCE.getLambda$1678536846$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.InvestmentStyleKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InvestmentStyleWithoutCashPreview$lambda$32;
                    InvestmentStyleWithoutCashPreview$lambda$32 = InvestmentStyleKt.InvestmentStyleWithoutCashPreview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InvestmentStyleWithoutCashPreview$lambda$32;
                }
            });
        }
    }
}
