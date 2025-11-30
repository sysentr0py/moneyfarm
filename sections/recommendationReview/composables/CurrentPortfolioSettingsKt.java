package com.moneyfarm.sections.recommendationReview.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.InfoSmallCardKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recommendationReview.models.RecommendationReviewUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CurrentPortfolioSettings.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\n\u001a%\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0002\u0010\u0010\u001a \u0010\u0011\u001a\u00020\u00012\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\b\u0013H\u0003¢\u0006\u0002\u0010\u0014\u001a+\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010 \u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010!\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010\"\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010#\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010$\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d¨\u0006%"}, d2 = {"CurrentPortfolioSettings", "", "modifier", "Landroidx/compose/ui/Modifier;", "data", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings;Landroidx/compose/runtime/Composer;II)V", "SettingsEntries", "sm", "Lcom/moneyfarm/core/strings/SmithersContext;", "(Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings;Lcom/moneyfarm/core/strings/SmithersContext;Landroidx/compose/runtime/Composer;I)V", "SettingsEntry", "label", "Lkotlin/Function0;", "", "value", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "CurrentPortfolioSettingsContent", "description", "suitable", "", "thematicCardState", "Lcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;", "(Ljava/lang/String;ZLcom/moneyfarm/sections/recommendationReview/models/RecommendationReviewUiState$CurrentPortfolioSettings$ThematicCardState;Landroidx/compose/runtime/Composer;II)V", "CurrentPortfolioSettingsSuitableContent", "(Landroidx/compose/runtime/Composer;I)V", "CurrentPortfolioSettingsSuitablePreview", "CurrentPortfolioSettingsUnsuitableContent", "CurrentPortfolioSettingsUnsuitablePreview", "CurrentPortfolioSettingsThemesToUnlockContent", "CurrentPortfolioSettingsThemesToUnlockPreview", "CurrentPortfolioSettingsThemesUnlockedContent", "CurrentPortfolioSettingsThemesUnlockedPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CurrentPortfolioSettingsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettings$lambda$10(Modifier modifier, RecommendationReviewUiState.CurrentPortfolioSettings currentPortfolioSettings, int i, int i2, Composer composer, int i3) {
        CurrentPortfolioSettings(modifier, currentPortfolioSettings, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettingsContent$lambda$31(String str, boolean z, RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState thematicCardState, int i, int i2, Composer composer, int i3) {
        CurrentPortfolioSettingsContent(str, z, thematicCardState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettingsSuitableContent$lambda$32(int i, Composer composer, int i2) {
        CurrentPortfolioSettingsSuitableContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettingsSuitablePreview$lambda$33(int i, Composer composer, int i2) {
        CurrentPortfolioSettingsSuitablePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettingsThemesToUnlockContent$lambda$38(int i, Composer composer, int i2) {
        CurrentPortfolioSettingsThemesToUnlockContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettingsThemesToUnlockPreview$lambda$39(int i, Composer composer, int i2) {
        CurrentPortfolioSettingsThemesToUnlockPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettingsThemesUnlockedContent$lambda$42(int i, Composer composer, int i2) {
        CurrentPortfolioSettingsThemesUnlockedContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettingsThemesUnlockedPreview$lambda$43(int i, Composer composer, int i2) {
        CurrentPortfolioSettingsThemesUnlockedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettingsUnsuitableContent$lambda$34(int i, Composer composer, int i2) {
        CurrentPortfolioSettingsUnsuitableContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettingsUnsuitablePreview$lambda$35(int i, Composer composer, int i2) {
        CurrentPortfolioSettingsUnsuitablePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$30(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsEntries$lambda$23(RecommendationReviewUiState.CurrentPortfolioSettings currentPortfolioSettings, SmithersContext smithersContext, int i, Composer composer, int i2) {
        SettingsEntries(currentPortfolioSettings, smithersContext, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsEntry$lambda$24(Function0 function0, String str, int i, Composer composer, int i2) {
        SettingsEntry(function0, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsEntry$lambda$26(Function0 function0, String str, int i, Composer composer, int i2) {
        SettingsEntry(function0, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CurrentPortfolioSettings(final Modifier modifier, final RecommendationReviewUiState.CurrentPortfolioSettings data, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(828465953);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettings)N(modifier,data)37@1807L3664,37@1791L3680:CurrentPortfolioSettings.kt#y0m8dg");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? startRestartGroup.changed(data) : startRestartGroup.changedInstance(data) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(828465953, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettings (CurrentPortfolioSettings.kt:36)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(741196289, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettings$lambda$9;
                    CurrentPortfolioSettings$lambda$9 = CurrentPortfolioSettingsKt.CurrentPortfolioSettings$lambda$9(Modifier.this, data, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettings$lambda$9;
                }
            }, startRestartGroup, 54), startRestartGroup, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettings$lambda$10;
                    CurrentPortfolioSettings$lambda$10 = CurrentPortfolioSettingsKt.CurrentPortfolioSettings$lambda$10(Modifier.this, data, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettings$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettings$lambda$9(Modifier modifier, final RecommendationReviewUiState.CurrentPortfolioSettings currentPortfolioSettings, Composer composer, int i) {
        int i2;
        Object obj;
        ComposerKt.sourceInformation(composer, "C38@1840L7,40@1857L3608:CurrentPortfolioSettings.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(741196289, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettings.<anonymous> (CurrentPortfolioSettings.kt:38)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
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
            ComposerKt.sourceInformationMarkerStart(composer, -102589897, "C44@2093L10,45@2147L6,41@1914L272,48@2200L10,53@2346L1066,50@2224L1188,85@3426L10,128@5362L10,129@5416L6,125@5177L278:CurrentPortfolioSettings.kt#y0m8dg");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15960getPortfolioRecommendationsTitleJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 48, 0, 65528);
            SpacersKt.Spacer16(composer, 0);
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(116871017, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$1;
                    CurrentPortfolioSettings$lambda$9$lambda$8$lambda$1 = CurrentPortfolioSettingsKt.CurrentPortfolioSettings$lambda$9$lambda$8$lambda$1(SmithersContext.this, currentPortfolioSettings, (Composer) obj2, ((Integer) obj3).intValue());
                    return CurrentPortfolioSettings$lambda$9$lambda$8$lambda$1;
                }
            }, composer, 54), composer, 3126, 4);
            SpacersKt.Spacer24(composer, 0);
            RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState thematicCardState = currentPortfolioSettings.getThematicCardState();
            if (thematicCardState instanceof RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.ToUnlock) {
                composer.startReplaceGroup(-101071735);
                ComposerKt.sourceInformation(composer, "95@3997L232,89@3553L698,102@4273L10");
                obj = null;
                i2 = 0;
                InfoSmallCardKt.InfoSmallCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15963getPortfolioRecommendationsUnlockThemesTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15962getPortfolioRecommendationsUnlockThemesTextJxLJQgU(), new MfSParam[0]), Integer.valueOf(R.drawable.illustration_thematics_plant), null, CardStyle.Tertiary.INSTANCE, ComposableLambdaKt.rememberComposableLambda(-105931497, true, new Function3() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4;
                        CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4 = CurrentPortfolioSettingsKt.CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4(SmithersContext.this, currentPortfolioSettings, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        return CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4;
                    }
                }, composer, 54), composer, 1572870 | (CardStyle.Tertiary.$stable << 15), 16);
                SpacersKt.Spacer24(composer, 0);
                composer.endReplaceGroup();
            } else {
                i2 = 0;
                obj = null;
                if (thematicCardState instanceof RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.ToThematicFlow) {
                    composer.startReplaceGroup(-100251630);
                    ComposerKt.sourceInformation(composer, "112@4818L229,106@4380L689,119@5091L10");
                    InfoSmallCardKt.InfoSmallCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15858getPortfolioRecommendationsAddThemesTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15857getPortfolioRecommendationsAddThemesTextJxLJQgU(), new MfSParam[0]), Integer.valueOf(R.drawable.illustration_thematics_plant), null, CardStyle.Tertiary.INSTANCE, ComposableLambdaKt.rememberComposableLambda(-53844992, true, new Function3() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7;
                            CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7 = CurrentPortfolioSettingsKt.CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7(SmithersContext.this, currentPortfolioSettings, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            return CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7;
                        }
                    }, composer, 54), composer, (CardStyle.Tertiary.$stable << 15) | 1572870, 16);
                    SpacersKt.Spacer24(composer, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-418851493);
                    composer.endReplaceGroup();
                }
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15950getPortfolioRecommendationsReviewTitleJxLJQgU(), new MfSParam[i2]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 48, 0, 65528);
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
    public static final Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$1(SmithersContext smithersContext, RecommendationReviewUiState.CurrentPortfolioSettings currentPortfolioSettings, Composer composer, int i) {
        AlertStyle.Warning warning;
        ComposerKt.sourceInformation(composer, "C54@2364L1034:CurrentPortfolioSettings.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(116871017, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettings.<anonymous>.<anonymous>.<anonymous> (CurrentPortfolioSettings.kt:54)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 857674591, "C62@2753L10,63@2815L6,59@2543L319,66@2884L10,68@2916L25,70@2963L10,72@2995L385:CurrentPortfolioSettings.kt#y0m8dg");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15879getPortfolioRecommendationsCurrentTitleJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 48, 0, 65528);
            SpacersKt.Spacer16(composer, 0);
            SettingsEntries(currentPortfolioSettings, smithersContext, composer, 0);
            SpacersKt.Spacer16(composer, 0);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            String description = currentPortfolioSettings.getDescription();
            if (currentPortfolioSettings.getSuitable()) {
                warning = AlertStyle.Positive.INSTANCE;
            } else {
                warning = AlertStyle.Warning.INSTANCE;
            }
            AlertKt.Alert(null, description, fillMaxWidth$default, warning, null, false, composer, 390, 48);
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
    public static final Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4(SmithersContext smithersContext, final RecommendationReviewUiState.CurrentPortfolioSettings currentPortfolioSettings, ColumnScope InfoSmallCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InfoSmallCard, "$this$InfoSmallCard");
        ComposerKt.sourceInformation(composer, "C96@4107L96,96@4027L176:CurrentPortfolioSettings.kt#y0m8dg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-105931497, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettings.<anonymous>.<anonymous>.<anonymous> (CurrentPortfolioSettings.kt:96)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15961getPortfolioRecommendationsUnlockThemesCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 1279050103, "CC(remember):CurrentPortfolioSettings.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(currentPortfolioSettings);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2;
                        CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2 = CurrentPortfolioSettingsKt.CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2(RecommendationReviewUiState.CurrentPortfolioSettings.this);
                        return CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, null, null, null, null, false, (Function0) rememberedValue, composer, 0, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2(RecommendationReviewUiState.CurrentPortfolioSettings currentPortfolioSettings) {
        ((RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.ToUnlock) currentPortfolioSettings.getThematicCardState()).getOnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7(SmithersContext smithersContext, final RecommendationReviewUiState.CurrentPortfolioSettings currentPortfolioSettings, ColumnScope InfoSmallCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(InfoSmallCard, "$this$InfoSmallCard");
        ComposerKt.sourceInformation(composer, "C113@4925L96,113@4848L173:CurrentPortfolioSettings.kt#y0m8dg");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-53844992, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettings.<anonymous>.<anonymous>.<anonymous> (CurrentPortfolioSettings.kt:113)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15856getPortfolioRecommendationsAddThemesCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -205426240, "CC(remember):CurrentPortfolioSettings.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(currentPortfolioSettings);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = CurrentPortfolioSettingsKt.CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(RecommendationReviewUiState.CurrentPortfolioSettings.this);
                        return CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, null, 0, null, null, null, null, false, (Function0) rememberedValue, composer, 0, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CurrentPortfolioSettings$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(RecommendationReviewUiState.CurrentPortfolioSettings currentPortfolioSettings) {
        ((RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.ToThematicFlow) currentPortfolioSettings.getThematicCardState()).getOnClick().invoke();
        return Unit.INSTANCE;
    }

    private static final void SettingsEntries(final RecommendationReviewUiState.CurrentPortfolioSettings currentPortfolioSettings, final SmithersContext smithersContext, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1928271651);
        ComposerKt.sourceInformation(startRestartGroup, "C(SettingsEntries)N(data,sm)137@5602L1048:CurrentPortfolioSettings.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? startRestartGroup.changed(currentPortfolioSettings) : startRestartGroup.changedInstance(currentPortfolioSettings) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? startRestartGroup.changed(smithersContext) : startRestartGroup.changedInstance(smithersContext) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1928271651, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.SettingsEntries (CurrentPortfolioSettings.kt:136)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1121199571, "C142@5774L77,141@5739L162,146@5945L79,145@5910L166,150@6120L83,149@6085L174,154@6303L88,153@6268L184,158@6496L74,157@6461L183:CurrentPortfolioSettings.kt#y0m8dg");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 36168020, "CC(remember):CurrentPortfolioSettings.kt#9igjgp");
            int i3 = i2 & b.p;
            boolean z = i3 == 32 || ((i2 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String SettingsEntries$lambda$22$lambda$12$lambda$11;
                        SettingsEntries$lambda$22$lambda$12$lambda$11 = CurrentPortfolioSettingsKt.SettingsEntries$lambda$22$lambda$12$lambda$11(SmithersContext.this);
                        return SettingsEntries$lambda$22$lambda$12$lambda$11;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SettingsEntry((Function0) rememberedValue, currentPortfolioSettings.getRiskLevelText(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 36173494, "CC(remember):CurrentPortfolioSettings.kt#9igjgp");
            boolean z2 = i3 == 32 || ((i2 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String SettingsEntries$lambda$22$lambda$14$lambda$13;
                        SettingsEntries$lambda$22$lambda$14$lambda$13 = CurrentPortfolioSettingsKt.SettingsEntries$lambda$22$lambda$14$lambda$13(SmithersContext.this);
                        return SettingsEntries$lambda$22$lambda$14$lambda$13;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SettingsEntry((Function0) rememberedValue2, currentPortfolioSettings.getTimeHorizonText(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 36179098, "CC(remember):CurrentPortfolioSettings.kt#9igjgp");
            boolean z3 = i3 == 32 || ((i2 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (z3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String SettingsEntries$lambda$22$lambda$16$lambda$15;
                        SettingsEntries$lambda$22$lambda$16$lambda$15 = CurrentPortfolioSettingsKt.SettingsEntries$lambda$22$lambda$16$lambda$15(SmithersContext.this);
                        return SettingsEntries$lambda$22$lambda$16$lambda$15;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SettingsEntry((Function0) rememberedValue3, currentPortfolioSettings.getInvestmentFocusText(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 36184959, "CC(remember):CurrentPortfolioSettings.kt#9igjgp");
            boolean z4 = i3 == 32 || ((i2 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (z4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String SettingsEntries$lambda$22$lambda$18$lambda$17;
                        SettingsEntries$lambda$22$lambda$18$lambda$17 = CurrentPortfolioSettingsKt.SettingsEntries$lambda$22$lambda$18$lambda$17(SmithersContext.this);
                        return SettingsEntries$lambda$22$lambda$18$lambda$17;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SettingsEntry((Function0) rememberedValue4, currentPortfolioSettings.getInvestmentAllocationText(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 36191121, "CC(remember):CurrentPortfolioSettings.kt#9igjgp");
            boolean z5 = i3 == 32 || ((i2 & 64) != 0 && startRestartGroup.changedInstance(smithersContext));
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (z5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String SettingsEntries$lambda$22$lambda$20$lambda$19;
                        SettingsEntries$lambda$22$lambda$20$lambda$19 = CurrentPortfolioSettingsKt.SettingsEntries$lambda$22$lambda$20$lambda$19(SmithersContext.this);
                        return SettingsEntries$lambda$22$lambda$20$lambda$19;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            Function0 function0 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String themesText = currentPortfolioSettings.getThemesText();
            boolean z6 = themesText.length() > 0;
            Boolean.valueOf(z6).getClass();
            SettingsEntry(function0, z6 ? themesText : null, startRestartGroup, 0);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SettingsEntries$lambda$23;
                    SettingsEntries$lambda$23 = CurrentPortfolioSettingsKt.SettingsEntries$lambda$23(RecommendationReviewUiState.CurrentPortfolioSettings.this, smithersContext, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SettingsEntries$lambda$23;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsEntries$lambda$22$lambda$12$lambda$11(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15867getPortfolioRecommendationsCurrentRiskLevelLabelJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsEntries$lambda$22$lambda$14$lambda$13(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15878getPortfolioRecommendationsCurrentTimeHorizonLabelJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsEntries$lambda$22$lambda$16$lambda$15(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15866getPortfolioRecommendationsCurrentInvestmentStyleLabelJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsEntries$lambda$22$lambda$18$lambda$17(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15861x85c7db56(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SettingsEntries$lambda$22$lambda$20$lambda$19(SmithersContext smithersContext) {
        return smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15877getPortfolioRecommendationsCurrentThemesLabelJxLJQgU(), new MfSParam[0]);
    }

    private static final void SettingsEntry(final Function0<String> function0, String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final String str2 = str;
        Composer startRestartGroup = composer.startRestartGroup(-95323058);
        ComposerKt.sourceInformation(startRestartGroup, "C(SettingsEntry)N(label,value)168@6756L607:CurrentPortfolioSettings.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-95323058, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.SettingsEntry (CurrentPortfolioSettings.kt:165)");
            }
            if (str2 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit SettingsEntry$lambda$24;
                            SettingsEntry$lambda$24 = CurrentPortfolioSettingsKt.SettingsEntry$lambda$24(Function0.this, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                            return SettingsEntry$lambda$24;
                        }
                    });
                    return;
                }
                return;
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical top = Alignment.INSTANCE.getTop();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, top, startRestartGroup, 48);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 928238240, "C176@7017L10,177@7070L6,174@6948L157,182@7229L10,183@7283L6,179@7114L243:CurrentPortfolioSettings.kt#y0m8dg");
            TextKt.m2626Text4IGK_g(function0.invoke(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65530);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            TextStyle label2 = MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2();
            composer2 = startRestartGroup;
            str2 = str;
            TextKt.m2626Text4IGK_g(str2, fillMaxWidth$default2, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8705getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, label2, composer2, ((i2 >> 3) & 14) | 48, 0, 65016);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup2 = composer2.endRestartGroup();
        if (endRestartGroup2 != null) {
            endRestartGroup2.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SettingsEntry$lambda$26;
                    SettingsEntry$lambda$26 = CurrentPortfolioSettingsKt.SettingsEntry$lambda$26(Function0.this, str2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SettingsEntry$lambda$26;
                }
            });
        }
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-197430625);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)191@7453L140,191@7438L155:CurrentPortfolioSettings.kt#y0m8dg");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-197430625, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview (CurrentPortfolioSettings.kt:190)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2137733981, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$29;
                    Preview$lambda$29 = CurrentPortfolioSettingsKt.Preview$lambda$29(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$29;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$30;
                    Preview$lambda$30 = CurrentPortfolioSettingsKt.Preview$lambda$30(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$30;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$29(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C192@7471L116,192@7463L124:CurrentPortfolioSettings.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2137733981, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous> (CurrentPortfolioSettings.kt:192)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1918418721, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$29$lambda$28;
                    Preview$lambda$29$lambda$28 = CurrentPortfolioSettingsKt.Preview$lambda$29$lambda$28(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$29$lambda$28;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$29$lambda$28(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C193@7485L92:CurrentPortfolioSettings.kt#y0m8dg");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1918418721, i, -1, "com.moneyfarm.sections.recommendationReview.composables.Preview.<anonymous>.<anonymous> (CurrentPortfolioSettings.kt:193)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 863801249, "C194@7554L9:CurrentPortfolioSettings.kt#y0m8dg");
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

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void CurrentPortfolioSettingsContent(String str, boolean z, RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState thematicCardState, Composer composer, final int i, final int i2) {
        String str2;
        int i3;
        boolean z2;
        int i4;
        final String str3;
        final RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState thematicCardState2;
        Composer composer2;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        int i5;
        RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.NotVisible notVisible = thematicCardState;
        Composer startRestartGroup = composer.startRestartGroup(-1828082966);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettingsContent)N(description,suitable,thematicCardState)207@7979L523:CurrentPortfolioSettings.kt#y0m8dg");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                str2 = str;
                if (startRestartGroup.changed(str2)) {
                    i5 = 4;
                    i3 = i5 | i;
                }
            } else {
                str2 = str;
            }
            i5 = 2;
            i3 = i5 | i;
        } else {
            str2 = str;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= (i & 512) == 0 ? startRestartGroup.changed(notVisible) : startRestartGroup.changedInstance(notVisible) ? 256 : 128;
            }
            if (!startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if ((i2 & 1) != 0) {
                        i3 &= -15;
                        str2 = "Your current portfolio is well suited to your current financial goals. We're happy that the portfolio we provide you with works with your investor profile and time horizon.";
                    }
                    if (i6 != 0) {
                        z2 = true;
                    }
                    if (i4 != 0) {
                        notVisible = RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.NotVisible.INSTANCE;
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 1) != 0) {
                        i3 &= -15;
                    }
                }
                RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState thematicCardState3 = notVisible;
                String str4 = str2;
                boolean z4 = z2;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1828082966, i3, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsContent (CurrentPortfolioSettings.kt:206)");
                }
                CurrentPortfolioSettings(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new RecommendationReviewUiState.CurrentPortfolioSettings("5 of 7", "Very long term", "Regular asset mix", "Actively managed", "Crypto, Technology", str4, z4, thematicCardState3), startRestartGroup, 6, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2 = startRestartGroup;
                str3 = str4;
                z3 = z4;
                thematicCardState2 = thematicCardState3;
            } else {
                startRestartGroup.skipToGroupEnd();
                str3 = str2;
                thematicCardState2 = notVisible;
                composer2 = startRestartGroup;
                z3 = z2;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CurrentPortfolioSettingsContent$lambda$31;
                        CurrentPortfolioSettingsContent$lambda$31 = CurrentPortfolioSettingsKt.CurrentPortfolioSettingsContent$lambda$31(str3, z3, thematicCardState2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return CurrentPortfolioSettingsContent$lambda$31;
                    }
                });
                return;
            }
            return;
        }
        z2 = z;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void CurrentPortfolioSettingsSuitableContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-465686472);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettingsSuitableContent)225@8589L33:CurrentPortfolioSettings.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-465686472, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsSuitableContent (CurrentPortfolioSettings.kt:224)");
            }
            CurrentPortfolioSettingsContent(null, false, null, startRestartGroup, 0, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettingsSuitableContent$lambda$32;
                    CurrentPortfolioSettingsSuitableContent$lambda$32 = CurrentPortfolioSettingsKt.CurrentPortfolioSettingsSuitableContent$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettingsSuitableContent$lambda$32;
                }
            });
        }
    }

    public static final void CurrentPortfolioSettingsSuitablePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1187152247);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettingsSuitablePreview)232@8809L65:CurrentPortfolioSettings.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1187152247, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsSuitablePreview (CurrentPortfolioSettings.kt:231)");
            }
            Preview(ComposableSingletons$CurrentPortfolioSettingsKt.INSTANCE.m20662getLambda$396287924$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettingsSuitablePreview$lambda$33;
                    CurrentPortfolioSettingsSuitablePreview$lambda$33 = CurrentPortfolioSettingsKt.CurrentPortfolioSettingsSuitablePreview$lambda$33(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettingsSuitablePreview$lambda$33;
                }
            });
        }
    }

    public static final void CurrentPortfolioSettingsUnsuitableContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(752961169);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettingsUnsuitableContent)240@8963L455:CurrentPortfolioSettings.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(752961169, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsUnsuitableContent (CurrentPortfolioSettings.kt:239)");
            }
            CurrentPortfolioSettingsContent("Your current portfolio no longer matches your investor profile so we’re advising a new portfolio for your investment. Your recommendation covers a range of three portfolios so you can choose the one that feels right for you. If you’d like to discuss these options or anything else please call us on [0800 433 4574](tel:08004334574).", false, null, startRestartGroup, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettingsUnsuitableContent$lambda$34;
                    CurrentPortfolioSettingsUnsuitableContent$lambda$34 = CurrentPortfolioSettingsKt.CurrentPortfolioSettingsUnsuitableContent$lambda$34(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettingsUnsuitableContent$lambda$34;
                }
            });
        }
    }

    public static final void CurrentPortfolioSettingsUnsuitablePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(31495394);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettingsUnsuitablePreview)252@9607L67:CurrentPortfolioSettings.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(31495394, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsUnsuitablePreview (CurrentPortfolioSettings.kt:251)");
            }
            Preview(ComposableSingletons$CurrentPortfolioSettingsKt.INSTANCE.m20661getLambda$157101595$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettingsUnsuitablePreview$lambda$35;
                    CurrentPortfolioSettingsUnsuitablePreview$lambda$35 = CurrentPortfolioSettingsKt.CurrentPortfolioSettingsUnsuitablePreview$lambda$35(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettingsUnsuitablePreview$lambda$35;
                }
            });
        }
    }

    public static final void CurrentPortfolioSettingsThemesToUnlockContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(492751706);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettingsThemesToUnlockContent)261@9855L2,260@9767L96:CurrentPortfolioSettings.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(492751706, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsThemesToUnlockContent (CurrentPortfolioSettings.kt:259)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1087992572, "CC(remember):CurrentPortfolioSettings.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CurrentPortfolioSettingsContent(null, false, new RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.ToUnlock((Function0) rememberedValue), startRestartGroup, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettingsThemesToUnlockContent$lambda$38;
                    CurrentPortfolioSettingsThemesToUnlockContent$lambda$38 = CurrentPortfolioSettingsKt.CurrentPortfolioSettingsThemesToUnlockContent$lambda$38(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettingsThemesToUnlockContent$lambda$38;
                }
            });
        }
    }

    public static final void CurrentPortfolioSettingsThemesToUnlockPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-228714069);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettingsThemesToUnlockPreview)269@10056L71:CurrentPortfolioSettings.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-228714069, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsThemesToUnlockPreview (CurrentPortfolioSettings.kt:268)");
            }
            Preview(ComposableSingletons$CurrentPortfolioSettingsKt.INSTANCE.getLambda$300162350$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettingsThemesToUnlockPreview$lambda$39;
                    CurrentPortfolioSettingsThemesToUnlockPreview$lambda$39 = CurrentPortfolioSettingsKt.CurrentPortfolioSettingsThemesToUnlockPreview$lambda$39(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettingsThemesToUnlockPreview$lambda$39;
                }
            });
        }
    }

    public static final void CurrentPortfolioSettingsThemesUnlockedContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(943796126);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettingsThemesUnlockedContent)278@10314L2,277@10220L102:CurrentPortfolioSettings.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(943796126, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsThemesUnlockedContent (CurrentPortfolioSettings.kt:276)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 749983488, "CC(remember):CurrentPortfolioSettings.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CurrentPortfolioSettingsContent(null, false, new RecommendationReviewUiState.CurrentPortfolioSettings.ThematicCardState.ToThematicFlow((Function0) rememberedValue), startRestartGroup, 0, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettingsThemesUnlockedContent$lambda$42;
                    CurrentPortfolioSettingsThemesUnlockedContent$lambda$42 = CurrentPortfolioSettingsKt.CurrentPortfolioSettingsThemesUnlockedContent$lambda$42(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettingsThemesUnlockedContent$lambda$42;
                }
            });
        }
    }

    public static final void CurrentPortfolioSettingsThemesUnlockedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(222330351);
        ComposerKt.sourceInformation(startRestartGroup, "C(CurrentPortfolioSettingsThemesUnlockedPreview)286@10515L71:CurrentPortfolioSettings.kt#y0m8dg");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(222330351, i, -1, "com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsThemesUnlockedPreview (CurrentPortfolioSettings.kt:285)");
            }
            Preview(ComposableSingletons$CurrentPortfolioSettingsKt.INSTANCE.getLambda$751206770$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.CurrentPortfolioSettingsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CurrentPortfolioSettingsThemesUnlockedPreview$lambda$43;
                    CurrentPortfolioSettingsThemesUnlockedPreview$lambda$43 = CurrentPortfolioSettingsKt.CurrentPortfolioSettingsThemesUnlockedPreview$lambda$43(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CurrentPortfolioSettingsThemesUnlockedPreview$lambda$43;
                }
            });
        }
    }
}
