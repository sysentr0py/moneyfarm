package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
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
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.InfoBarKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StickyButtonKt;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiAnalysisFullActivity.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"AiAnalysisFullScreen", "", "content", "", "formattedDate", "readingTimeMinutes", "", "createdAt", "Ljava/util/Date;", "portfolioId", "onRegenerateReport", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Date;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AiAnalysisFullScreen_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "daysRemaining", "isButtonEnabled", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AiAnalysisFullActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisFullScreen$lambda$16(String str, String str2, int i, Date date, String str3, Function0 function0, int i2, Composer composer, int i3) {
        AiAnalysisFullScreen(str, str2, i, date, str3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisFullScreen_Preview$lambda$17(int i, Composer composer, int i2) {
        AiAnalysisFullScreen_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AiAnalysisFullScreen(final String content, final String formattedDate, final int i, Date date, final String portfolioId, final Function0<Unit> onRegenerateReport, Composer composer, final int i2) {
        int i3;
        Date date2;
        Composer composer2;
        final SmithersContext smithersContext;
        final MutableIntState mutableIntState;
        AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1 aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(formattedDate, "formattedDate");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(onRegenerateReport, "onRegenerateReport");
        Composer startRestartGroup = composer.startRestartGroup(-228081708);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiAnalysisFullScreen)N(content,formattedDate,readingTimeMinutes,createdAt,portfolioId,onRegenerateReport)99@4332L7,103@4420L33,104@4481L34,106@4564L667,106@4521L710,128@5266L330,138@5603L2197,127@5237L2563:AiAnalysisFullActivity.kt#f1cwjp");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changed(content) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changed(formattedDate) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= startRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(date) ? 2048 : 1024;
        }
        if ((196608 & i2) == 0) {
            i3 |= startRestartGroup.changedInstance(onRegenerateReport) ? 131072 : 65536;
        }
        int i4 = i3;
        if (!startRestartGroup.shouldExecute((66707 & i4) != 66706, i4 & 1)) {
            date2 = date;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-228081708, i4, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullScreen (AiAnalysisFullActivity.kt:98)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext2 = (SmithersContext) consume;
            long millis = TimeUnit.DAYS.toMillis(90L);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -143179979, "CC(remember):AiAnalysisFullActivity.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(1);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableIntState mutableIntState2 = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -143178026, "CC(remember):AiAnalysisFullActivity.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Long valueOf = Long.valueOf(millis);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -143174737, "CC(remember):AiAnalysisFullActivity.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(date) | startRestartGroup.changed(millis);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                smithersContext = smithersContext2;
                AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1 aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$12 = new AiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1(date, millis, mutableState, mutableIntState2, null);
                mutableState = mutableState;
                mutableIntState = mutableIntState2;
                date2 = date;
                aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1 = aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$12;
                startRestartGroup.updateRememberedValue(aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1);
            } else {
                smithersContext = smithersContext2;
                aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1 = rememberedValue3;
                date2 = date;
                mutableIntState = mutableIntState2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(date2, valueOf, (Function2) aiAnalysisFullActivityKt$AiAnalysisFullScreen$1$1, startRestartGroup, (i4 >> 9) & 14);
            final SmithersContext smithersContext3 = smithersContext;
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-2094004747, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivityKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisFullScreen$lambda$8;
                    AiAnalysisFullScreen$lambda$8 = AiAnalysisFullActivityKt.AiAnalysisFullScreen$lambda$8(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisFullScreen$lambda$8;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(713472412, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivityKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AiAnalysisFullScreen$lambda$15;
                    AiAnalysisFullScreen$lambda$15 = AiAnalysisFullActivityKt.AiAnalysisFullScreen$lambda$15(SmithersContext.this, onRegenerateReport, formattedDate, i, content, mutableState, mutableIntState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AiAnalysisFullScreen$lambda$15;
                }
            }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            final Date date3 = date2;
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivityKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisFullScreen$lambda$16;
                    AiAnalysisFullScreen$lambda$16 = AiAnalysisFullActivityKt.AiAnalysisFullScreen$lambda$16(content, formattedDate, i, date3, portfolioId, onRegenerateReport, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisFullScreen$lambda$16;
                }
            });
        }
    }

    private static final int AiAnalysisFullScreen$lambda$1(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AiAnalysisFullScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AiAnalysisFullScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisFullScreen$lambda$8(final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C130@5315L94,129@5280L306:AiAnalysisFullActivity.kt#f1cwjp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2094004747, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullScreen.<anonymous> (AiAnalysisFullActivity.kt:129)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1455137118, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivityKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisFullScreen$lambda$8$lambda$7;
                    AiAnalysisFullScreen$lambda$8$lambda$7 = AiAnalysisFullActivityKt.AiAnalysisFullScreen$lambda$8$lambda$7(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisFullScreen$lambda$8$lambda$7;
                }
            }, composer, 54), null, null, false, ComposableSingletons$AiAnalysisFullActivityKt.INSTANCE.m20257getLambda$1172522654$app_playStoreRelease(), null, null, composer, 24582, b.n);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisFullScreen$lambda$8$lambda$7(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C130@5317L90:AiAnalysisFullActivity.kt#f1cwjp");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1455137118, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullScreen.<anonymous>.<anonymous> (AiAnalysisFullActivity.kt:130)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15784x814a321(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAnalysisFullScreen$lambda$15(SmithersContext smithersContext, final Function0 function0, final String str, final int i, final String str2, final MutableState mutableState, MutableIntState mutableIntState, PaddingValues paddingValues, Composer composer, int i2) {
        int i3;
        String mo10998smithersCeaDx_A;
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        ComposerKt.sourceInformation(composer, "CN(paddingValues)139@5630L2164:AiAnalysisFullActivity.kt#f1cwjp");
        if ((i2 & 6) == 0) {
            i3 = i2 | (composer.changed(paddingValues) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (!composer.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(713472412, i3, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullScreen.<anonymous> (AiAnalysisFullActivity.kt:139)");
            }
            Modifier padding = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), paddingValues);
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
            ComposerKt.sourceInformationMarkerStart(composer, -463553766, "C144@5765L163,149@5960L21,150@5994L1076,188@7607L145,183@7383L401:AiAnalysisFullActivity.kt#f1cwjp");
            InfoBarKt.InfoBar(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14949getPortfolioAiReportFullReportDisclaimerJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, composer, 48, 12);
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -117535111, "C158@6283L773,156@6198L858:AiAnalysisFullActivity.kt#f1cwjp");
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, ComposableLambdaKt.rememberComposableLambda(983788926, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivityKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisFullScreen$lambda$15$lambda$14$lambda$11$lambda$10;
                    AiAnalysisFullScreen$lambda$15$lambda$14$lambda$11$lambda$10 = AiAnalysisFullActivityKt.AiAnalysisFullScreen$lambda$15$lambda$14$lambda$11$lambda$10(str, i, str2, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisFullScreen$lambda$15$lambda$14$lambda$11$lambda$10;
                }
            }, composer, 54), composer, 3078, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (AiAnalysisFullScreen$lambda$4(mutableState)) {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14947getPortfolioAiReportFullReportCtaRedoJxLJQgU(), new MfSParam[0]);
            } else {
                mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14948getPortfolioAiReportFullReportCtaRedoDisabledJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Days.INSTANCE, AiAnalysisFullScreen$lambda$1(mutableIntState)));
            }
            String str3 = mo10998smithersCeaDx_A;
            ButtonSimpleModel[] buttonSimpleModelArr = new ButtonSimpleModel[1];
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            boolean AiAnalysisFullScreen$lambda$4 = AiAnalysisFullScreen$lambda$4(mutableState);
            ButtonSimpleStyle.Secondary secondary2 = secondary;
            ComposerKt.sourceInformationMarkerStart(composer, 400745719, "CC(remember):AiAnalysisFullActivity.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivityKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AiAnalysisFullScreen$lambda$15$lambda$14$lambda$13$lambda$12;
                        AiAnalysisFullScreen$lambda$15$lambda$14$lambda$13$lambda$12 = AiAnalysisFullActivityKt.AiAnalysisFullScreen$lambda$15$lambda$14$lambda$13$lambda$12(Function0.this, mutableState);
                        return AiAnalysisFullScreen$lambda$15$lambda$14$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            buttonSimpleModelArr[0] = new ButtonSimpleModel(str3, AiAnalysisFullScreen$lambda$4, false, null, null, secondary2, (Function0) rememberedValue, 28, null);
            StickyButtonKt.StickyButton(buttonSimpleModelArr, null, null, null, composer, 0, 14);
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
    public static final Unit AiAnalysisFullScreen$lambda$15$lambda$14$lambda$11$lambda$10(String str, int i, String str2, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C159@6305L733:AiAnalysisFullActivity.kt#f1cwjp");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(983788926, i2, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiAnalysisFullActivity.kt:159)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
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
            ComposerKt.sourceInformationMarkerStart(composer, -1550471726, "C164@6572L10,165@6643L6,162@6431L265,167@6721L9,168@6755L261:AiAnalysisFullActivity.kt#f1cwjp");
            TextKt.m2626Text4IGK_g(str + " · " + i + " min read", (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getFooter1(), composer, 0, 0, 65530);
            SpacersKt.Spacer8(composer, 0);
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str2, null, null, R.style.Body2, R.color.TextTitleRegular, 0, 0, composer, 0, 102);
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
    public static final Unit AiAnalysisFullScreen$lambda$15$lambda$14$lambda$13$lambda$12(Function0 function0, MutableState mutableState) {
        if (AiAnalysisFullScreen$lambda$4(mutableState)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void AiAnalysisFullScreen_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(495579779);
        ComposerKt.sourceInformation(startRestartGroup, "C(AiAnalysisFullScreen_Preview)202@7866L1362:AiAnalysisFullActivity.kt#f1cwjp");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(495579779, i, -1, "com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullScreen_Preview (AiAnalysisFullActivity.kt:201)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AiAnalysisFullActivityKt.INSTANCE.getLambda$467872422$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.aianalysis.AiAnalysisFullActivityKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AiAnalysisFullScreen_Preview$lambda$17;
                    AiAnalysisFullScreen_Preview$lambda$17 = AiAnalysisFullActivityKt.AiAnalysisFullScreen_Preview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AiAnalysisFullScreen_Preview$lambda$17;
                }
            });
        }
    }
}
