package com.moneyfarm.ds.composables.charts;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.SurfaceKt;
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
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.HorizontalBarData;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HorizontalBarChart.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"HorizontalBarChart", "", "modifier", "Landroidx/compose/ui/Modifier;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "items", "", "Lcom/moneyfarm/ds/composables/models/HorizontalBarData;", "HorizontalBarChart-3IgeMak", "(Landroidx/compose/ui/Modifier;JLjava/util/List;Landroidx/compose/runtime/Composer;II)V", "PreviewHorizontalBarChart", "(Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class HorizontalBarChartKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalBarChart_3IgeMak$lambda$3(Modifier modifier, long j, List list, int i, int i2, Composer composer, int i3) {
        m12265HorizontalBarChart3IgeMak(modifier, j, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewHorizontalBarChart$lambda$4(int i, Composer composer, int i2) {
        PreviewHorizontalBarChart(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* renamed from: HorizontalBarChart-3IgeMak, reason: not valid java name */
    public static final void m12265HorizontalBarChart3IgeMak(Modifier modifier, long j, final List<HorizontalBarData> items, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        long j2;
        final Modifier.Companion companion;
        final long j3;
        int i4;
        Intrinsics.checkNotNullParameter(items, "items");
        Composer startRestartGroup = composer.startRestartGroup(-1233140605);
        ComposerKt.sourceInformation(startRestartGroup, "C(HorizontalBarChart)N(modifier,backgroundColor:c#ui.graphics.Color,items)19@917L750,19@884L783:HorizontalBarChart.kt#9vfvqh");
        int i5 = i2 & 1;
        if (i5 != 0) {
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
            if ((i2 & 2) == 0) {
                j2 = j;
                if (startRestartGroup.changed(j2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                j2 = j;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            j2 = j;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(items) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "18@816L6");
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                companion = modifier2;
            } else {
                companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i2 & 2) != 0) {
                    j2 = MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
                    i3 &= -113;
                }
            }
            long j4 = j2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1233140605, i3, -1, "com.moneyfarm.ds.composables.charts.HorizontalBarChart (HorizontalBarChart.kt:18)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, j4, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1011290169, true, new Function2() { // from class: com.moneyfarm.ds.composables.charts.HorizontalBarChartKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HorizontalBarChart_3IgeMak$lambda$2;
                    HorizontalBarChart_3IgeMak$lambda$2 = HorizontalBarChartKt.HorizontalBarChart_3IgeMak$lambda$2(Modifier.this, items, (Composer) obj, ((Integer) obj2).intValue());
                    return HorizontalBarChart_3IgeMak$lambda$2;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i3 << 3) & 896) | 1572864, 59);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            j3 = j4;
        } else {
            startRestartGroup.skipToGroupEnd();
            companion = modifier2;
            j3 = j2;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.HorizontalBarChartKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HorizontalBarChart_3IgeMak$lambda$3;
                    HorizontalBarChart_3IgeMak$lambda$3 = HorizontalBarChartKt.HorizontalBarChart_3IgeMak$lambda$3(Modifier.this, j3, items, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return HorizontalBarChart_3IgeMak$lambda$3;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalBarChart_3IgeMak$lambda$2(Modifier modifier, List list, Composer composer, int i) {
        float m8848constructorimpl;
        float m8848constructorimpl2;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C20@927L734:HorizontalBarChart.kt#9vfvqh");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1011290169, i, -1, "com.moneyfarm.ds.composables.charts.HorizontalBarChart.<anonymous> (HorizontalBarChart.kt:20)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer2);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -2116527043, "C:HorizontalBarChart.kt#9vfvqh");
            composer2.startReplaceGroup(-68274880);
            ComposerKt.sourceInformation(composer2, "*28@1523L114");
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                HorizontalBarData horizontalBarData = (HorizontalBarData) obj;
                if (i2 == 0) {
                    m8848constructorimpl = Dimens.ShapeSize.INSTANCE.m12341getSmallD9Ej5fM();
                } else {
                    m8848constructorimpl = Dp.m8848constructorimpl(0);
                }
                if (i2 == 0) {
                    m8848constructorimpl2 = Dimens.ShapeSize.INSTANCE.m12341getSmallD9Ej5fM();
                } else {
                    m8848constructorimpl2 = Dp.m8848constructorimpl(0);
                }
                SurfaceKt.m2553SurfaceFjzlyU(RowScope.weight$default(rowScopeInstance, SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM()), horizontalBarData.getValue(), false, 2, null), RoundedCornerShapeKt.m1587RoundedCornerShapea9UjIt4(m8848constructorimpl, i2 == CollectionsKt.getLastIndex(list) ? Dimens.ShapeSize.INSTANCE.m12341getSmallD9Ej5fM() : Dp.m8848constructorimpl(0), i2 == CollectionsKt.getLastIndex(list) ? Dimens.ShapeSize.INSTANCE.m12341getSmallD9Ej5fM() : Dp.m8848constructorimpl(0), m8848constructorimpl2), horizontalBarData.m12310getColor0d7_KjU(), 0L, null, 0.0f, ComposableSingletons$HorizontalBarChartKt.INSTANCE.getLambda$2110934333$designSystem_playStoreRelease(), composer2, 1572864, 56);
                composer2 = composer;
                i2 = i3;
                rowScopeInstance = rowScopeInstance;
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

    public static final void PreviewHorizontalBarChart(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1676359761);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewHorizontalBarChart)37@1739L444:HorizontalBarChart.kt#9vfvqh");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1676359761, i, -1, "com.moneyfarm.ds.composables.charts.PreviewHorizontalBarChart (HorizontalBarChart.kt:36)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$HorizontalBarChartKt.INSTANCE.getLambda$803829965$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.HorizontalBarChartKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewHorizontalBarChart$lambda$4;
                    PreviewHorizontalBarChart$lambda$4 = HorizontalBarChartKt.PreviewHorizontalBarChart$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewHorizontalBarChart$lambda$4;
                }
            });
        }
    }
}
