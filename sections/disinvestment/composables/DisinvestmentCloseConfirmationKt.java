package com.moneyfarm.sections.disinvestment.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DisinvestmentCloseConfirmation.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aS\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"DisinvestmentCloseConfirmation", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "", "text", "ctaNegativeLabel", "onCtaNegativeClick", "Lkotlin/Function0;", "ctaPositiveLabel", "onCtaPositiveClick", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisinvestmentCloseConfirmationPreviewContent", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DisinvestmentCloseConfirmationPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DisinvestmentCloseConfirmationKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentCloseConfirmation$lambda$1(Modifier modifier, String str, String str2, String str3, Function0 function0, String str4, Function0 function02, int i, int i2, Composer composer, int i3) {
        DisinvestmentCloseConfirmation(modifier, str, str2, str3, function0, str4, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentCloseConfirmationPreview$lambda$7(int i, Composer composer, int i2) {
        DisinvestmentCloseConfirmationPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisinvestmentCloseConfirmationPreviewContent$lambda$6(Modifier modifier, int i, int i2, Composer composer, int i3) {
        DisinvestmentCloseConfirmationPreviewContent(modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void DisinvestmentCloseConfirmation(Modifier modifier, final String title, final String text, final String ctaNegativeLabel, final Function0<Unit> onCtaNegativeClick, final String ctaPositiveLabel, final Function0<Unit> onCtaPositiveClick, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ctaNegativeLabel, "ctaNegativeLabel");
        Intrinsics.checkNotNullParameter(onCtaNegativeClick, "onCtaNegativeClick");
        Intrinsics.checkNotNullParameter(ctaPositiveLabel, "ctaPositiveLabel");
        Intrinsics.checkNotNullParameter(onCtaPositiveClick, "onCtaPositiveClick");
        Composer startRestartGroup = composer.startRestartGroup(1576193731);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisinvestmentCloseConfirmation)N(modifier,title,text,ctaNegativeLabel,onCtaNegativeClick,ctaPositiveLabel,onCtaPositiveClick)28@1014L976:DisinvestmentCloseConfirmation.kt#vmrg1q");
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
            i3 |= startRestartGroup.changed(title) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(text) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(ctaNegativeLabel) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onCtaNegativeClick) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changed(ctaPositiveLabel) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onCtaPositiveClick) ? 1048576 : 524288;
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1576193731, i3, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentCloseConfirmation (DisinvestmentCloseConfirmation.kt:27)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1967539345, "C34@1196L10,35@1246L6,31@1081L200,38@1291L10,43@1425L10,44@1478L6,40@1311L206,47@1527L10,49@1547L205,56@1762L9,58@1781L203:DisinvestmentCloseConfirmation.kt#vmrg1q");
            Modifier modifier4 = companion;
            int i5 = i3;
            TextKt.m2626Text4IGK_g(title, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, ((i3 >> 3) & 14) | 48, 0, 65528);
            SpacersKt.Spacer16(startRestartGroup, 0);
            TextKt.m2626Text4IGK_g(text, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, ((i5 >> 6) & 14) | 48, 0, 65528);
            startRestartGroup = startRestartGroup;
            SpacersKt.Spacer16(startRestartGroup, 0);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(ctaNegativeLabel, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, onCtaNegativeClick, startRestartGroup, ((i5 >> 9) & 14) | 48 | (ButtonSimpleStyle.Secondary.$stable << 6) | ((i5 << 12) & 234881024), 248);
            SpacersKt.Spacer8(startRestartGroup, 0);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(ctaPositiveLabel, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, false, false, onCtaPositiveClick, startRestartGroup, ((i5 >> 15) & 14) | 48 | (ButtonSimpleStyle.Primary.$stable << 6) | ((i5 << 6) & 234881024), 248);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentCloseConfirmationKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisinvestmentCloseConfirmation$lambda$1;
                    DisinvestmentCloseConfirmation$lambda$1 = DisinvestmentCloseConfirmationKt.DisinvestmentCloseConfirmation$lambda$1(Modifier.this, title, text, ctaNegativeLabel, onCtaNegativeClick, ctaPositiveLabel, onCtaPositiveClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisinvestmentCloseConfirmation$lambda$1;
                }
            });
        }
    }

    public static final void DisinvestmentCloseConfirmationPreviewContent(final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(148747828);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisinvestmentCloseConfirmationPreviewContent)N(modifier)74@2345L2,76@2425L2,69@2092L341:DisinvestmentCloseConfirmation.kt#vmrg1q");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(148747828, i3, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentCloseConfirmationPreviewContent (DisinvestmentCloseConfirmation.kt:68)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1212753174, "CC(remember):DisinvestmentCloseConfirmation.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentCloseConfirmationKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1212755734, "CC(remember):DisinvestmentCloseConfirmation.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentCloseConfirmationKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            DisinvestmentCloseConfirmation(modifier2, "Are you sure you want to exit?", "If you leave now, you'll lose your progress.", "Continue my journey", function0, "Exit and go back", (Function0) rememberedValue2, startRestartGroup, (i3 & 14) | 1797552, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentCloseConfirmationKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisinvestmentCloseConfirmationPreviewContent$lambda$6;
                    DisinvestmentCloseConfirmationPreviewContent$lambda$6 = DisinvestmentCloseConfirmationKt.DisinvestmentCloseConfirmationPreviewContent$lambda$6(Modifier.this, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisinvestmentCloseConfirmationPreviewContent$lambda$6;
                }
            });
        }
    }

    public static final void DisinvestmentCloseConfirmationPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(538179470);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisinvestmentCloseConfirmationPreview)84@2595L154:DisinvestmentCloseConfirmation.kt#vmrg1q");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(538179470, i, -1, "com.moneyfarm.sections.disinvestment.composables.DisinvestmentCloseConfirmationPreview (DisinvestmentCloseConfirmation.kt:83)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$DisinvestmentCloseConfirmationKt.INSTANCE.getLambda$1711379602$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.disinvestment.composables.DisinvestmentCloseConfirmationKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisinvestmentCloseConfirmationPreview$lambda$7;
                    DisinvestmentCloseConfirmationPreview$lambda$7 = DisinvestmentCloseConfirmationKt.DisinvestmentCloseConfirmationPreview$lambda$7(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DisinvestmentCloseConfirmationPreview$lambda$7;
                }
            });
        }
    }
}
