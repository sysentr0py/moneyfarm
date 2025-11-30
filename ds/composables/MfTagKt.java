package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfTag.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"MfTagPreview", "", "style", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "(Lcom/moneyfarm/ds/composables/MfTag$Style;Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfTagKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTagPreview$lambda$5(MfTag.Style style, int i, Composer composer, int i2) {
        MfTagPreview(style, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MfTagPreview(@PreviewParameter(provider = TagStyleProvider.class) final MfTag.Style style, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(1595589605);
        ComposerKt.sourceInformation(startRestartGroup, "C(MfTagPreview)N(style)166@6380L945,166@6365L960:MfTag.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1595589605, i2, -1, "com.moneyfarm.ds.composables.MfTagPreview (MfTag.kt:166)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-216705439, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfTagKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTagPreview$lambda$4;
                    MfTagPreview$lambda$4 = MfTagKt.MfTagPreview$lambda$4(MfTag.Style.this, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTagPreview$lambda$4;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfTagKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTagPreview$lambda$5;
                    MfTagPreview$lambda$5 = MfTagKt.MfTagPreview$lambda$5(MfTag.Style.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTagPreview$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTagPreview$lambda$4(final MfTag.Style style, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C167@6394L929,167@6386L937:MfTag.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-216705439, i, -1, "com.moneyfarm.ds.composables.MfTagPreview.<anonymous> (MfTag.kt:167)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1742668379, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfTagKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTagPreview$lambda$4$lambda$3;
                    MfTagPreview$lambda$4$lambda$3 = MfTagKt.MfTagPreview$lambda$4$lambda$3(MfTag.Style.this, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTagPreview$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTagPreview$lambda$4$lambda$3(final MfTag.Style style, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C168@6404L913:MfTag.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1742668379, i, -1, "com.moneyfarm.ds.composables.MfTagPreview.<anonymous>.<anonymous> (MfTag.kt:168)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, centerHorizontally, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1398136249, "C173@6640L243,191@7153L59,183@6903L309,195@7248L59,195@7232L75:MfTag.kt#o4hur0");
            MfTag.INSTANCE.IconOnly(style, null, ComposableSingletons$MfTagKt.INSTANCE.m11698getLambda$1946672250$designSystem_playStoreRelease(), composer, 3456, 2);
            MfTag.INSTANCE.WithText(style, null, ComposableSingletons$MfTagKt.INSTANCE.m11699getLambda$269093676$designSystem_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(996527102, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfTagKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$0;
                    MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$0 = MfTagKt.MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$0(MfTag.Style.this, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$0;
                }
            }, composer, 54), composer, 28032, 2);
            MfTag.INSTANCE.WithText(style, null, null, ComposableLambdaKt.rememberComposableLambda(-1037819467, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfTagKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$1;
                    MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$1 = MfTagKt.MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$1(MfTag.Style.this, (Composer) obj, ((Integer) obj2).intValue());
                    return MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$1;
                }
            }, composer, 54), composer, 27648, 6);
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
    public static final Unit MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$0(MfTag.Style style, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C192@7171L27:MfTag.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(996527102, i, -1, "com.moneyfarm.ds.composables.MfTagPreview.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MfTag.kt:192)");
            }
            TextKt.m2626Text4IGK_g("Style " + style.name(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MfTagPreview$lambda$4$lambda$3$lambda$2$lambda$1(MfTag.Style style, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C196@7266L27:MfTag.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1037819467, i, -1, "com.moneyfarm.ds.composables.MfTagPreview.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MfTag.kt:196)");
            }
            TextKt.m2626Text4IGK_g("Style " + style.name(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
