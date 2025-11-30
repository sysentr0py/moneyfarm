package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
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
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.MiniCardActionKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import com.moneyfarm.sections.recommendationReview.models.ThemeModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Themes.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a \u0010\u0007\u001a\u00020\u00012\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\nH\u0003¢\u0006\u0002\u0010\u000b\u001a\r\u0010\f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\r\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\"\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Themes", "", "modifier", "Landroidx/compose/ui/Modifier;", "data", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$Themes;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$Themes;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ThemesDefaultContent", "(Landroidx/compose/runtime/Composer;I)V", "ThemesDefaultPreview", "ThemesWithAlertContent", "ThemesWithAlertPreview", "themes", "", "Lcom/moneyfarm/sections/recommendationReview/models/ThemeModel;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ThemesKt {
    private static final List<ThemeModel> themes = CollectionsKt.listOf((Object[]) new ThemeModel[]{new ThemeModel("sustainability", "Sustainability", R.drawable.illustration_thematics_sustainability, CollectionsKt.listOf(new Tag(MfTag.Style.Esg, "ESG", null, 4, null)), true, new ButtonSimpleModel("Remove", false, false, null, ButtonSimpleSize.Small.INSTANCE, ButtonSimpleStyle.Secondary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit unit;
            unit = Unit.INSTANCE;
            return unit;
        }
    }, 14, null), null, 64, null), new ThemeModel("technology", "Technology", R.drawable.illustration_thematics_technology, null, true, new ButtonSimpleModel("Add", false, false, null, ButtonSimpleSize.Small.INSTANCE, ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit unit;
            unit = Unit.INSTANCE;
            return unit;
        }
    }, 14, null), null, 72, null), new ThemeModel("society", "Society", R.drawable.illustration_thematics_society, null, true, new ButtonSimpleModel("Add", false, false, null, ButtonSimpleSize.Small.INSTANCE, ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit unit;
            unit = Unit.INSTANCE;
            return unit;
        }
    }, 14, null), null, 72, null), new ThemeModel("multi-trend", "Multi-trend", R.drawable.illustration_thematics_multitrend, null, true, new ButtonSimpleModel("Add", false, false, null, ButtonSimpleSize.Small.INSTANCE, ButtonSimpleStyle.Primary.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Unit unit;
            unit = Unit.INSTANCE;
            return unit;
        }
    }, 14, null), null, 72, null)});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$14(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Themes$lambda$10(Modifier modifier, RecommendationReviewUiState.Themes themes2, int i, int i2, Composer composer, int i3) {
        Themes(modifier, themes2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemesDefaultContent$lambda$15(int i, Composer composer, int i2) {
        ThemesDefaultContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemesDefaultPreview$lambda$16(int i, Composer composer, int i2) {
        ThemesDefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemesWithAlertContent$lambda$18(int i, Composer composer, int i2) {
        ThemesWithAlertContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThemesWithAlertPreview$lambda$19(int i, Composer composer, int i2) {
        ThemesWithAlertPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Themes(final Modifier modifier, final RecommendationReviewUiState.Themes data, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(-586583399);
        ComposerKt.sourceInformation(startRestartGroup, "C(Themes)N(modifier,data)41@1943L2199,41@1927L2215:Themes.kt#y0m8dg");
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
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-586583399, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.Themes (Themes.kt:40)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(943438201, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Themes$lambda$9;
                    Themes$lambda$9 = ThemesKt.Themes$lambda$9(Modifier.this, data, (Composer) obj, ((Integer) obj2).intValue());
                    return Themes$lambda$9;
                }
            }, startRestartGroup, 54), startRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Themes$lambda$10;
                    Themes$lambda$10 = ThemesKt.Themes$lambda$10(Modifier.this, data, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Themes$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Themes$lambda$9(Modifier modifier, final RecommendationReviewUiState.Themes themes2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C42@1976L7,47@2103L2033,44@1993L2143:Themes.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(943438201, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Themes.<anonymous> (Themes.kt:42)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-1828354581, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Themes$lambda$9$lambda$8;
                    Themes$lambda$9$lambda$8 = ThemesKt.Themes$lambda$9$lambda$8(SmithersContext.this, themes2, (Composer) obj, ((Integer) obj2).intValue());
                    return Themes$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Themes$lambda$9$lambda$8(SmithersContext smithersContext, final RecommendationReviewUiState.Themes themes2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C48@2117L2009:Themes.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1828354581, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Themes.<anonymous>.<anonymous> (Themes.kt:48)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1176054337, "C58@2579L10,59@2637L6,53@2287L393,62@2698L10,68@2986L23,69@3028L650,64@2726L952:Themes.kt#y0m8dg");
            int i2 = 0;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15942getPortfolioRecommendationsReviewThemesTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            SpacersKt.Spacer16(composer, 0);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            PaddingValues m1216PaddingValuesYgX7TsA$default = PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composer, 0, 3);
            Arrangement.HorizontalOrVertical horizontalOrVertical = m1080spacedBy0680j_4;
            ComposerKt.sourceInformationMarkerStart(composer, 1561980427, "CC(remember):Themes.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(themes2);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4;
                        Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4 = ThemesKt.Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4(RecommendationReviewUiState.Themes.this, (LazyListScope) obj);
                        return Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyRow(fillMaxWidth$default, rememberLazyListState, m1216PaddingValuesYgX7TsA$default, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue, composer, 6, 488);
            Composer composer2 = composer;
            composer2.startReplaceGroup(1562001941);
            ComposerKt.sourceInformation(composer2, "*85@3747L10,87@3779L315");
            Iterator<T> it = themes2.getAlerts().iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                SpacersKt.Spacer16(composer2, i2);
                AlertKt.Alert(null, (String) pair.getSecond(), PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), (AlertStyle) pair.getFirst(), null, false, composer2, 6, 48);
                composer2 = composer;
                i2 = i2;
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
    public static final Unit Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4(RecommendationReviewUiState.Themes themes2, LazyListScope LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        final List<ThemeModel> themes3 = themes2.getThemes();
        final ThemesKt$Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4$$inlined$items$default$1 themesKt$Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ThemeModel themeModel) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ThemeModel) obj);
            }
        };
        LazyRow.items(themes3.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(themes3.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$Themes$lambda$9$lambda$8$lambda$7$lambda$5$lambda$4$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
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
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                ThemeModel themeModel = (ThemeModel) themes3.get(i);
                composer.startReplaceGroup(-1408524000);
                ComposerKt.sourceInformation(composer, "CN(item)*71@3103L535:Themes.kt#y0m8dg");
                Modifier alpha = AlphaKt.alpha(Modifier.INSTANCE, themeModel.isEnabled() ? 1.0f : 0.5f);
                String label = themeModel.getLabel();
                int illustration = themeModel.getIllustration();
                List<Tag> tags = themeModel.getTags();
                ButtonSimpleModel cta = themeModel.getCta();
                if (cta == null || !themeModel.isEnabled()) {
                    cta = null;
                }
                if (cta == null) {
                    composer.startReplaceGroup(-1408197850);
                    ComposerKt.sourceInformation(composer, "");
                    ButtonSimpleModel cta2 = themeModel.getCta();
                    if (cta2 == null) {
                        composer.startReplaceGroup(-1408197851);
                        composer.endReplaceGroup();
                        cta = null;
                    } else {
                        composer.startReplaceGroup(1201500252);
                        ComposerKt.sourceInformation(composer, "77@3494L2");
                        ComposerKt.sourceInformationMarkerStart(composer, 1201501710, "CC(remember):Themes.kt#9igjgp");
                        ThemesKt$Themes$1$1$1$1$1$1$2$1 rememberedValue = composer.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0<Unit>() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$Themes$1$1$1$1$1$1$2$1
                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }
                            };
                            composer.updateRememberedValue(rememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        cta = ButtonSimpleModel.copy$default(cta2, null, false, false, null, null, null, (Function0) rememberedValue, 63, null);
                        composer.endReplaceGroup();
                    }
                } else {
                    composer.startReplaceGroup(1201498733);
                }
                composer.endReplaceGroup();
                MiniCardActionKt.MiniCardAction(alpha, label, illustration, tags, false, cta, themeModel.isEnabled() ? themeModel.getOnCardClick() : null, composer, 0, 16);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1490167961);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)103@4232L140,103@4217L155:Themes.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1490167961, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview (Themes.kt:102)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(684352107, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13;
                    Preview$lambda$13 = ThemesKt.Preview$lambda$13(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$14;
                    Preview$lambda$14 = ThemesKt.Preview$lambda$14(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C104@4250L116,104@4242L124:Themes.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(684352107, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous> (Themes.kt:104)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(482129319, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13$lambda$12;
                    Preview$lambda$13$lambda$12 = ThemesKt.Preview$lambda$13$lambda$12(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13$lambda$12(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C105@4264L92:Themes.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(482129319, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous>.<anonymous> (Themes.kt:105)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1455416487, "C106@4333L9:Themes.kt#y0m8dg");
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final void ThemesDefaultContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-804755806);
        ComposerKt.sourceInformation(startRestartGroup, "C(ThemesDefaultContent)115@4440L146:Themes.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-804755806, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ThemesDefaultContent (Themes.kt:114)");
            }
            Themes(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new RecommendationReviewUiState.Themes(themes, null, 2, 0 == true ? 1 : 0), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ThemesDefaultContent$lambda$15;
                    ThemesDefaultContent$lambda$15 = ThemesKt.ThemesDefaultContent$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ThemesDefaultContent$lambda$15;
                }
            });
        }
    }

    public static final void ThemesDefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-534620365);
        ComposerKt.sourceInformation(startRestartGroup, "C(ThemesDefaultPreview)127@4754L46:Themes.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-534620365, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ThemesDefaultPreview (Themes.kt:126)");
            }
            Preview(ComposableSingletons$ThemesKt.INSTANCE.getLambda$697047952$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ThemesDefaultPreview$lambda$16;
                    ThemesDefaultPreview$lambda$16 = ThemesKt.ThemesDefaultPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ThemesDefaultPreview$lambda$16;
                }
            });
        }
    }

    public static final void ThemesWithAlertContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1391266921);
        ComposerKt.sourceInformation(startRestartGroup, "C(ThemesWithAlertContent)135@4870L367:Themes.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1391266921, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ThemesWithAlertContent (Themes.kt:134)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            List<ThemeModel> list = themes;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(ThemeModel.copy$default((ThemeModel) it.next(), null, null, 0, null, false, null, null, b.o, null));
            }
            Themes(fillMaxWidth$default, new RecommendationReviewUiState.Themes(arrayList, CollectionsKt.listOf(TuplesKt.to(AlertStyle.Info.INSTANCE, "Thematic investing is available for medium to long time horizons, for actively managed portfolios and at more adventurous risks levels"))), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ThemesWithAlertContent$lambda$18;
                    ThemesWithAlertContent$lambda$18 = ThemesKt.ThemesWithAlertContent$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ThemesWithAlertContent$lambda$18;
                }
            });
        }
    }

    public static final void ThemesWithAlertPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1121131480);
        ComposerKt.sourceInformation(startRestartGroup, "C(ThemesWithAlertPreview)148@5407L48:Themes.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1121131480, i, -1, "com.moneyfarm.sections.recommendationReview.composables.ThemesWithAlertPreview (Themes.kt:147)");
            }
            Preview(ComposableSingletons$ThemesKt.INSTANCE.getLambda$1396114757$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.ThemesKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ThemesWithAlertPreview$lambda$19;
                    ThemesWithAlertPreview$lambda$19 = ThemesKt.ThemesWithAlertPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ThemesWithAlertPreview$lambda$19;
                }
            });
        }
    }
}
