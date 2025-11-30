package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.MenuKt;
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
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.guidedjourney.shared.StepStyle;
import com.moneyfarm.sections.guidedjourney.uimodel.UiFeature;
import com.moneyfarm.sections.guidedjourney.uimodel.UiStep;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StepWithSummary.kt */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a'\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0003¢\u0006\u0002\u0010\f\u001a\u0015\u0010\r\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u000e\u001a.\u0010\u000f\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\tH\u0002\u001a \u0010\u0014\u001a\u00020\u00012\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001a\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001a\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001a\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001a¨\u0006 "}, d2 = {"StepWithSummary", "", "modifier", "Landroidx/compose/ui/Modifier;", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithSummary;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithSummary;Landroidx/compose/runtime/Composer;II)V", "Feature", "icon", "Lcom/moneyfarm/ds/IconInterface;", "label", "", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "Icon", "(Lcom/moneyfarm/ds/IconInterface;Landroidx/compose/runtime/Composer;I)V", "add", "", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiFeature;", "index", "", "Preview", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "StepSummaryContent", "(Landroidx/compose/runtime/Composer;I)V", "StepSummaryContentPreview", "StepSummaryWithSubtitleContent", "StepSummaryWithSubtitleContentPreview", "StepSummaryWithCaptionContent", "StepSummaryWithCaptionContentPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class StepWithSummaryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Feature$lambda$9(Modifier modifier, IconInterface iconInterface, String str, int i, int i2, Composer composer, int i3) {
        Feature(modifier, iconInterface, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Icon$lambda$10(IconInterface iconInterface, int i, Composer composer, int i2) {
        Icon(iconInterface, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepSummaryContent$lambda$20(int i, Composer composer, int i2) {
        StepSummaryContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepSummaryContentPreview$lambda$21(int i, Composer composer, int i2) {
        StepSummaryContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepSummaryWithCaptionContent$lambda$36(int i, Composer composer, int i2) {
        StepSummaryWithCaptionContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepSummaryWithCaptionContentPreview$lambda$37(int i, Composer composer, int i2) {
        StepSummaryWithCaptionContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepSummaryWithSubtitleContent$lambda$28(int i, Composer composer, int i2) {
        StepSummaryWithSubtitleContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepSummaryWithSubtitleContentPreview$lambda$29(int i, Composer composer, int i2) {
        StepSummaryWithSubtitleContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepWithSummary$lambda$7(Modifier modifier, UiStep.StepWithSummary stepWithSummary, int i, int i2, Composer composer, int i3) {
        StepWithSummary(modifier, stepWithSummary, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void StepWithSummary(Modifier modifier, final UiStep.StepWithSummary step, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(step, "step");
        Composer startRestartGroup = composer.startRestartGroup(-1528033762);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepWithSummary)N(modifier,step)*44@1965L21,42@1901L3701:StepWithSummary.kt#6rgw39");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(step) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1528033762, i3, -1, "com.moneyfarm.sections.guidedjourney.composables.StepWithSummary (StepWithSummary.kt:41)");
            }
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(modifier3, ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
            Modifier modifier4 = modifier3;
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, verticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -733703415, "C56@2397L10,57@2451L6,47@2064L422,65@2666L2057,60@2496L2227,140@5027L10,141@5080L6,132@4733L384,144@5127L469:StepWithSummary.kt#6rgw39");
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(step.getPageCommons().getHeading(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), composer2, 0, 0, 65016);
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(1013278076, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepWithSummary$lambda$6$lambda$5$lambda$4;
                    StepWithSummary$lambda$6$lambda$5$lambda$4 = StepWithSummaryKt.StepWithSummary$lambda$6$lambda$5$lambda$4(UiStep.StepWithSummary.this, step, (Composer) obj, ((Integer) obj2).intValue());
                    return StepWithSummary$lambda$6$lambda$5$lambda$4;
                }
            }, composer2, 54), composer2, 3120, 4);
            TextKt.m2626Text4IGK_g(step.getPageCommons().getRestartLabel(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 10, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer2, 0, 0, 65016);
            LinkSimpleKt.m12065LinkSimple64BRcE(step.getPageCommons().getRestartCta(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null), TextAlign.INSTANCE.m8704getCentere0LSkKk(), Arrangement.INSTANCE.getCenter(), null, LinkSimpleStyle.Small.INSTANCE, null, false, step.getPageCommons().getRestartCallback(), composer2, (LinkSimpleStyle.Small.$stable << 15) | 3072, 208);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepWithSummary$lambda$7;
                    StepWithSummary$lambda$7 = StepWithSummaryKt.StepWithSummary$lambda$7(Modifier.this, step, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return StepWithSummary$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepWithSummary$lambda$6$lambda$5$lambda$4(UiStep.StepWithSummary stepWithSummary, UiStep.StepWithSummary stepWithSummary2, Composer composer, int i) {
        int i2;
        ComposerKt.sourceInformation(composer, "C66@2680L2033:StepWithSummary.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1013278076, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepWithSummary.<anonymous>.<anonymous>.<anonymous> (StepWithSummary.kt:66)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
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
            ComposerKt.sourceInformationMarkerStart(composer, -1823252743, "C72@2866L42,71@2839L212,81@3193L10,82@3251L6,78@3069L225,96@3663L10,120@4379L10:StepWithSummary.kt#6rgw39");
            ImageKt.Image(PainterResources_androidKt.painterResource(stepWithSummary.getIllustrationRes(), composer, 0), (String) null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(88)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
            TextKt.m2626Text4IGK_g(stepWithSummary2.getTitle(), (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH2(), composer, 48, 0, 65528);
            Composer composer2 = composer;
            if (stepWithSummary2.getSubtitle() == null) {
                composer2.startReplaceGroup(-1822821256);
            } else {
                composer2.startReplaceGroup(-1822821255);
                ComposerKt.sourceInformation(composer2, "*86@3348L9,91@3518L10,92@3580L6,88@3379L248");
                SpacersKt.Spacer8(composer2, 0);
                TextKt.m2626Text4IGK_g(stepWithSummary2.getSubtitle(), (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getH5(), composer, 48, 0, 65528);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            SpacersKt.Spacer16(composer2, 0);
            composer2.startReplaceGroup(-1444262022);
            ComposerKt.sourceInformation(composer2, "*99@3741L121,104@3884L10");
            for (UiFeature uiFeature : stepWithSummary2.getFeatures()) {
                Feature(null, uiFeature.getIcon(), uiFeature.getLabel(), composer2, 0, 1);
                SpacersKt.Spacer16(composer2, 0);
            }
            composer2.endReplaceGroup();
            if (stepWithSummary2.getCaption() == null) {
                composer2.startReplaceGroup(-1822206123);
                composer2.endReplaceGroup();
                i2 = 0;
            } else {
                composer2.startReplaceGroup(-1822206122);
                ComposerKt.sourceInformation(composer2, "*108@3965L10,115@4233L10,116@4298L6,110@3997L346");
                SpacersKt.Spacer16(composer2, 0);
                TextKt.m2626Text4IGK_g(stepWithSummary2.getCaption(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12687getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer, 48, 0, 65016);
                composer2 = composer;
                composer2.endReplaceGroup();
                i2 = 0;
            }
            SpacersKt.Spacer16(composer2, i2);
            if (stepWithSummary2.getCta() == null || stepWithSummary2.getCtaCallback() == null) {
                composer2.startReplaceGroup(-1826127684);
            } else {
                composer2.startReplaceGroup(-1821708417);
                ComposerKt.sourceInformation(composer2, "122@4468L213");
                ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(stepWithSummary2.getCta(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, false, false, stepWithSummary2.getCtaCallback(), composer, 48, 252);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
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
        return Unit.INSTANCE;
    }

    private static final void Feature(Modifier modifier, final IconInterface iconInterface, final String str, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(1040605967);
        ComposerKt.sourceInformation(startRestartGroup, "C(Feature)N(modifier,icon,label)162@5711L312:StepWithSummary.kt#6rgw39");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(iconInterface) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1040605967, i3, -1, "com.moneyfarm.sections.guidedjourney.composables.Feature (StepWithSummary.kt:161)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1934750663, "C166@5816L17,168@5843L9,172@5929L10,173@5982L6,170@5862L155:StepWithSummary.kt#6rgw39");
            Icon(iconInterface, startRestartGroup, (i3 >> 3) & 14);
            SpacersKt.Spacer8(startRestartGroup, 0);
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(str, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), composer2, (i3 >> 6) & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Feature$lambda$9;
                    Feature$lambda$9 = StepWithSummaryKt.Feature$lambda$9(Modifier.this, iconInterface, str, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Feature$lambda$9;
                }
            });
        }
    }

    private static final void Icon(final IconInterface iconInterface, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1818320252);
        ComposerKt.sourceInformation(startRestartGroup, "C(Icon)N(icon)183@6220L6,179@6079L177:StepWithSummary.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(iconInterface) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1818320252, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.Icon (StepWithSummary.kt:179)");
            }
            UniconKt.m12227UniconfWhpE4E(iconInterface, null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12337getUniconSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, startRestartGroup, (i2 & 14) | 48, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Icon$lambda$10;
                    Icon$lambda$10 = StepWithSummaryKt.Icon$lambda$10(IconInterface.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Icon$lambda$10;
                }
            });
        }
    }

    static /* synthetic */ void add$default(List list, int i, String str, IconInterface iconInterface, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "Feature " + i;
        }
        if ((i2 & 4) != 0) {
            iconInterface = HugeIcons.INSTANCE.getIcon("filter-horizontal");
        }
        add(list, i, str, iconInterface);
    }

    private static final void add(List<UiFeature> list, int i, String str, IconInterface iconInterface) {
        list.add(new UiFeature(str, iconInterface));
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-290839430);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)197@6579L57,197@6564L72:StepWithSummary.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-290839430, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.Preview (StepWithSummary.kt:196)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(2068840062, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$12;
                    Preview$lambda$12 = StepWithSummaryKt.Preview$lambda$12(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$12;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13;
                    Preview$lambda$13 = StepWithSummaryKt.Preview$lambda$13(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$12(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C198@6597L33,198@6589L41:StepWithSummary.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2068840062, i, -1, "com.moneyfarm.sections.guidedjourney.composables.Preview.<anonymous> (StepWithSummary.kt:198)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1006269114, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$12$lambda$11;
                    Preview$lambda$12$lambda$11 = StepWithSummaryKt.Preview$lambda$12$lambda$11(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$12$lambda$11(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C199@6611L9:StepWithSummary.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1006269114, i, -1, "com.moneyfarm.sections.guidedjourney.composables.Preview.<anonymous>.<anonymous> (StepWithSummary.kt:199)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void StepSummaryContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-242956328);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepSummaryContent)223@7295L2,225@7331L2,206@6698L637:StepWithSummary.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-242956328, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepSummaryContent (StepWithSummary.kt:206)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            StepStyle stepStyle = StepStyle.Recommendation;
            int i2 = R.drawable.product_illustration_gia_small;
            List createListBuilder = CollectionsKt.createListBuilder();
            int i3 = 0;
            int i4 = 0;
            while (i3 < 4) {
                int i5 = i4 + 1;
                add$default(createListBuilder, i5, null, null, 6, null);
                i3++;
                i4 = i5;
            }
            Unit unit = Unit.INSTANCE;
            List build = CollectionsKt.build(createListBuilder);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1552776262, "CC(remember):StepWithSummary.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit2;
                        unit2 = Unit.INSTANCE;
                        return unit2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            UiStep.StepWithSummary.PageCommons pageCommons = new UiStep.StepWithSummary.PageCommons("Page common heading", "Restart common label.", HttpHeaders.LINK, (Function0) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1552775110, "CC(remember):StepWithSummary.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit2;
                        unit2 = Unit.INSTANCE;
                        return unit2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            StepKt.Step(fillMaxSize$default, new UiStep.StepWithSummary(AddPensionActivity.STEP_ID, stepStyle, "Step title", null, null, i2, build, pageCommons, "Cta label", (Function0) rememberedValue2), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepSummaryContent$lambda$20;
                    StepSummaryContent$lambda$20 = StepWithSummaryKt.StepSummaryContent$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepSummaryContent$lambda$20;
                }
            });
        }
    }

    public static final void StepSummaryContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-852916182);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepSummaryContentPreview)232@7496L44:StepWithSummary.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-852916182, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepSummaryContentPreview (StepWithSummary.kt:231)");
            }
            Preview(ComposableSingletons$StepWithSummaryKt.INSTANCE.m18842getLambda$288845523$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepSummaryContentPreview$lambda$21;
                    StepSummaryContentPreview$lambda$21 = StepWithSummaryKt.StepSummaryContentPreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepSummaryContentPreview$lambda$21;
                }
            });
        }
    }

    public static final void StepSummaryWithSubtitleContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1401539446);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepSummaryWithSubtitleContent)256@8222L2,258@8258L2,239@7614L648:StepWithSummary.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1401539446, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepSummaryWithSubtitleContent (StepWithSummary.kt:239)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            StepStyle stepStyle = StepStyle.Recommendation;
            int i2 = R.drawable.product_illustration_gia_small;
            List createListBuilder = CollectionsKt.createListBuilder();
            int i3 = 0;
            int i4 = 0;
            while (i3 < 4) {
                int i5 = i4 + 1;
                add$default(createListBuilder, i5, null, null, 6, null);
                i3++;
                i4 = i5;
            }
            Unit unit = Unit.INSTANCE;
            List build = CollectionsKt.build(createListBuilder);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1740301640, "CC(remember):StepWithSummary.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit2;
                        unit2 = Unit.INSTANCE;
                        return unit2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            UiStep.StepWithSummary.PageCommons pageCommons = new UiStep.StepWithSummary.PageCommons("Page common heading", "Restart common label.", HttpHeaders.LINK, (Function0) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1740300488, "CC(remember):StepWithSummary.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit2;
                        unit2 = Unit.INSTANCE;
                        return unit2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            StepKt.Step(fillMaxSize$default, new UiStep.StepWithSummary(AddPensionActivity.STEP_ID, stepStyle, "Step title", "Step subtitle", null, i2, build, pageCommons, "Cta label", (Function0) rememberedValue2), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepSummaryWithSubtitleContent$lambda$28;
                    StepSummaryWithSubtitleContent$lambda$28 = StepWithSummaryKt.StepSummaryWithSubtitleContent$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepSummaryWithSubtitleContent$lambda$28;
                }
            });
        }
    }

    public static final void StepSummaryWithSubtitleContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-872098100);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepSummaryWithSubtitleContentPreview)265@8435L56:StepWithSummary.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-872098100, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepSummaryWithSubtitleContentPreview (StepWithSummary.kt:264)");
            }
            Preview(ComposableSingletons$StepWithSummaryKt.INSTANCE.m18843getLambda$572034225$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepSummaryWithSubtitleContentPreview$lambda$29;
                    StepSummaryWithSubtitleContentPreview$lambda$29 = StepWithSummaryKt.StepSummaryWithSubtitleContentPreview$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepSummaryWithSubtitleContentPreview$lambda$29;
                }
            });
        }
    }

    public static final void StepSummaryWithCaptionContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1082811168);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepSummaryWithCaptionContent)289@9171L2,291@9207L2,272@8564L647:StepWithSummary.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1082811168, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepSummaryWithCaptionContent (StepWithSummary.kt:272)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            StepStyle stepStyle = StepStyle.Recommendation;
            int i2 = R.drawable.product_illustration_gia_small;
            List createListBuilder = CollectionsKt.createListBuilder();
            int i3 = 0;
            int i4 = 0;
            while (i3 < 4) {
                int i5 = i4 + 1;
                add$default(createListBuilder, i5, null, null, 6, null);
                i3++;
                i4 = i5;
            }
            Unit unit = Unit.INSTANCE;
            List build = CollectionsKt.build(createListBuilder);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1199425182, "CC(remember):StepWithSummary.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit2;
                        unit2 = Unit.INSTANCE;
                        return unit2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            UiStep.StepWithSummary.PageCommons pageCommons = new UiStep.StepWithSummary.PageCommons("Page common heading", "Restart common label.", HttpHeaders.LINK, (Function0) rememberedValue);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1199424030, "CC(remember):StepWithSummary.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit2;
                        unit2 = Unit.INSTANCE;
                        return unit2;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            StepKt.Step(fillMaxSize$default, new UiStep.StepWithSummary(AddPensionActivity.STEP_ID, stepStyle, "Step title", null, "Step caption", i2, build, pageCommons, "Cta label", (Function0) rememberedValue2), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepSummaryWithCaptionContent$lambda$36;
                    StepSummaryWithCaptionContent$lambda$36 = StepWithSummaryKt.StepSummaryWithCaptionContent$lambda$36(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepSummaryWithCaptionContent$lambda$36;
                }
            });
        }
    }

    public static final void StepSummaryWithCaptionContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(177764898);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepSummaryWithCaptionContentPreview)298@9383L55:StepWithSummary.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(177764898, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepSummaryWithCaptionContentPreview (StepWithSummary.kt:297)");
            }
            Preview(ComposableSingletons$StepWithSummaryKt.INSTANCE.getLambda$1434370367$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithSummaryKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepSummaryWithCaptionContentPreview$lambda$37;
                    StepSummaryWithCaptionContentPreview$lambda$37 = StepWithSummaryKt.StepSummaryWithCaptionContentPreview$lambda$37(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepSummaryWithCaptionContentPreview$lambda$37;
                }
            });
        }
    }
}
