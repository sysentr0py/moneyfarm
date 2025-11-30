package com.moneyfarm.sections.portfolio.composables;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.portfolio.common.EsgScoreData;
import com.moneyfarm.ui.compose.EsgFooterKt;
import defpackage.AnnotatedStringEntry;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: EsgScoreContent.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000326\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u000f\u001a\b\u0010\u0010\u001a\u00020\u0003H\u0007\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"EsgScoreContent", "", "data", "Lcom/moneyfarm/sections/portfolio/common/EsgScoreData;", "onShowInfoBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/portfolio/common/EsgScoreData;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Preview", "(Lcom/moneyfarm/sections/portfolio/common/EsgScoreData;Landroidx/compose/runtime/Composer;I)V", "esgScoreData", "EsgScorePreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EsgScoreContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EsgScoreContent$lambda$4(EsgScoreData esgScoreData, Function2 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        EsgScoreContent(esgScoreData, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EsgScorePreview$lambda$11(int i, Composer composer, int i2) {
        EsgScorePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$10(EsgScoreData esgScoreData, int i, Composer composer, int i2) {
        Preview(esgScoreData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void EsgScoreContent(final EsgScoreData data, final Function2<? super String, ? super String, Unit> onShowInfoBottomSheet, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onShowInfoBottomSheet, "onShowInfoBottomSheet");
        Composer startRestartGroup = composer.startRestartGroup(1258439229);
        ComposerKt.sourceInformation(startRestartGroup, "C(EsgScoreContent)N(data,onShowInfoBottomSheet,modifier)29@1244L914,26@1161L997:EsgScoreContent.kt#ah8cpx");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onShowInfoBottomSheet) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1258439229, i3, -1, "com.moneyfarm.sections.portfolio.composables.EsgScoreContent (EsgScoreContent.kt:25)");
            }
            Modifier modifier3 = modifier;
            CardSimpleKt.CardSimple(modifier3, CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-969819857, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EsgScoreContent$lambda$3;
                    EsgScoreContent$lambda$3 = EsgScoreContentKt.EsgScoreContent$lambda$3(EsgScoreData.this, onShowInfoBottomSheet, (Composer) obj, ((Integer) obj2).intValue());
                    return EsgScoreContent$lambda$3;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i3 >> 6) & 14) | 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EsgScoreContent$lambda$4;
                    EsgScoreContent$lambda$4 = EsgScoreContentKt.EsgScoreContent$lambda$4(EsgScoreData.this, onShowInfoBottomSheet, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return EsgScoreContent$lambda$4;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EsgScoreContent$lambda$3(final EsgScoreData esgScoreData, final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C30@1254L898:EsgScoreContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-969819857, i, -1, "com.moneyfarm.sections.portfolio.composables.EsgScoreContent.<anonymous> (EsgScoreContent.kt:30)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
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
            ComposerKt.sourceInformationMarkerStart(composer, 1342860859, "C40@1737L6,42@1823L10,43@1880L6,36@1467L452,47@1990L96,46@1933L209:EsgScoreContent.kt#ah8cpx");
            TextKt.m2627TextIbK3jfQ(isNotAttached.annotateString(esgScoreData.getTitle() + StringUtils.SPACE + esgScoreData.getRate() + StringUtils.SPACE + esgScoreData.getText(), new AnnotatedStringEntry(esgScoreData.getTitle(), null, true, false, false, 26, null), new AnnotatedStringEntry(esgScoreData.getRate(), Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12664getPositive0d7_KjU()), true, false, false, 24, null)), null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 131066);
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -95213083, "CC(remember):EsgScoreContent.kt#9igjgp");
            boolean changed = composer.changed(function2) | composer.changed(esgScoreData);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit EsgScoreContent$lambda$3$lambda$2$lambda$1$lambda$0;
                        EsgScoreContent$lambda$3$lambda$2$lambda$1$lambda$0 = EsgScoreContentKt.EsgScoreContent$lambda$3$lambda$2$lambda$1$lambda$0(Function2.this, esgScoreData);
                        return EsgScoreContent$lambda$3$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EsgFooterKt.EsgFooter(esgScoreData.getFooterLabel(), ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null), composer, 0, 0);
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
    public static final Unit EsgScoreContent$lambda$3$lambda$2$lambda$1$lambda$0(Function2 function2, EsgScoreData esgScoreData) {
        function2.invoke(esgScoreData.getInfoTitle(), esgScoreData.getInfoMarkdown());
        return Unit.INSTANCE;
    }

    public static final void Preview(final EsgScoreData data, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(1618230546);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(data)58@2236L351,58@2221L366:EsgScoreContent.kt#ah8cpx");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1618230546, i2, -1, "com.moneyfarm.sections.portfolio.composables.Preview (EsgScoreContent.kt:57)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(745700750, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$9;
                    Preview$lambda$9 = EsgScoreContentKt.Preview$lambda$9(EsgScoreData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$9;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$10;
                    Preview$lambda$10 = EsgScoreContentKt.Preview$lambda$10(EsgScoreData.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$9(final EsgScoreData esgScoreData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C59@2262L319,59@2246L335:EsgScoreContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(745700750, i, -1, "com.moneyfarm.sections.portfolio.composables.Preview.<anonymous> (EsgScoreContent.kt:59)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1182659694, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$9$lambda$8;
                    Preview$lambda$9$lambda$8 = EsgScoreContentKt.Preview$lambda$9$lambda$8(EsgScoreData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$9$lambda$8(final EsgScoreData esgScoreData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C60@2284L287,60@2276L295:EsgScoreContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1182659694, i, -1, "com.moneyfarm.sections.portfolio.composables.Preview.<anonymous>.<anonymous> (EsgScoreContent.kt:60)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1007985750, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$9$lambda$8$lambda$7;
                    Preview$lambda$9$lambda$8$lambda$7 = EsgScoreContentKt.Preview$lambda$9$lambda$8$lambda$7(EsgScoreData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$9$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$9$lambda$8$lambda$7(EsgScoreData esgScoreData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@2528L11,61@2302L255:EsgScoreContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1007985750, i, -1, "com.moneyfarm.sections.portfolio.composables.Preview.<anonymous>.<anonymous>.<anonymous> (EsgScoreContent.kt:61)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1988310965, "CC(remember):EsgScoreContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Preview$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        Preview$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = EsgScoreContentKt.Preview$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5((String) obj, (String) obj2);
                        return Preview$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EsgScoreContent(esgScoreData, (Function2) rememberedValue, m1221padding3ABfNKs, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    public static final EsgScoreData esgScoreData() {
        return new EsgScoreData("ESG score:", "to disruptions arising from environmental, societal and governance risks than the corresponding portfolio with a regular mix of assets", "AAA - 33% more resilience", "ESG data provided by", "Title used only inside bottomsheet", "Markdown used only inside bottomsheet");
    }

    public static final void EsgScorePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1958763192);
        ComposerKt.sourceInformation(startRestartGroup, "C(EsgScorePreview)87@3189L30:EsgScoreContent.kt#ah8cpx");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1958763192, i, -1, "com.moneyfarm.sections.portfolio.composables.EsgScorePreview (EsgScoreContent.kt:86)");
            }
            Preview(esgScoreData(), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.EsgScoreContentKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EsgScorePreview$lambda$11;
                    EsgScorePreview$lambda$11 = EsgScoreContentKt.EsgScorePreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return EsgScorePreview$lambda$11;
                }
            });
        }
    }
}
