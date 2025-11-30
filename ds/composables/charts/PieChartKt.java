package com.moneyfarm.ds.composables.charts;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableDoubleState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotDoubleStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.PieChartData;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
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
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PieChart.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\u001a1\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"PieChart", "", "data", "", "Lcom/moneyfarm/ds/composables/models/PieChartData;", "barWidth", "Landroidx/compose/ui/unit/Dp;", "modifier", "Landroidx/compose/ui/Modifier;", "PieChart-uFdPcIQ", "(Ljava/util/List;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PieChartPreview", "(Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease", ECommerceParamNames.TOTAL, "", "lastValue"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PieChartKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PieChartPreview$lambda$13(int i, Composer composer, int i2) {
        PieChartPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PieChart_uFdPcIQ$lambda$12(List list, float f, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m12291PieChartuFdPcIQ(list, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x004a  */
    /* renamed from: PieChart-uFdPcIQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m12291PieChartuFdPcIQ(final List<PieChartData> data, float f, Modifier modifier, Composer composer, final int i, final int i2) {
        final float f2;
        int i3;
        Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(1665309344);
        ComposerKt.sourceInformation(startRestartGroup, "C(PieChart)N(data,barWidth:c#ui.unit.Dp,modifier)28@1232L61,32@1404L44,34@1454L622:PieChart.kt#9vfvqh");
        int i4 = (i & 6) == 0 ? (startRestartGroup.changedInstance(data) ? 4 : 2) | i : i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            f2 = f;
            i4 |= startRestartGroup.changed(f2) ? 32 : 16;
            i3 = i2 & 4;
            if (i3 == 0) {
                i4 |= 384;
            } else if ((i & 384) == 0) {
                modifier2 = modifier;
                i4 |= startRestartGroup.changed(modifier2) ? 256 : 128;
                if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                } else {
                    float m8848constructorimpl = i5 != 0 ? Dp.m8848constructorimpl(40) : f2;
                    if (i3 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1665309344, i4, -1, "com.moneyfarm.ds.composables.charts.PieChart (PieChart.kt:27)");
                    }
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1660517827, "CC(remember):PieChart.kt#9igjgp");
                    boolean changed = startRestartGroup.changed(data);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.ds.composables.charts.PieChartKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                double PieChart_uFdPcIQ$lambda$2$lambda$1;
                                PieChart_uFdPcIQ$lambda$2$lambda$1 = PieChartKt.PieChart_uFdPcIQ$lambda$2$lambda$1(data);
                                return Double.valueOf(PieChart_uFdPcIQ$lambda$2$lambda$1);
                            }
                        });
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    State state = (State) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.startReplaceGroup(-1660515196);
                    ComposerKt.sourceInformation(startRestartGroup, "*30@1369L7");
                    List<PieChartData> list = data;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (PieChartData pieChartData : list) {
                        arrayList.add(TuplesKt.to(Float.valueOf((float) ((360 * pieChartData.getValue()) / PieChart_uFdPcIQ$lambda$3(state))), pieChartData.getColor().invoke(startRestartGroup, 0)));
                        m8848constructorimpl = m8848constructorimpl;
                    }
                    float f3 = m8848constructorimpl;
                    final ArrayList arrayList2 = arrayList;
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1660512340, "CC(remember):PieChart.kt#9igjgp");
                    boolean changed2 = startRestartGroup.changed(data);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotDoubleStateKt.mutableDoubleStateOf(0.0d);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    final MutableDoubleState mutableDoubleState = (MutableDoubleState) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(AspectRatioKt.aspectRatio$default(modifier2, 1.0f, false, 2, null), Dp.m8848constructorimpl(f3 / 2));
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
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
                    Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1412234182, "C43@1678L392,39@1567L503:PieChart.kt#9vfvqh");
                    Modifier rotate = RotateKt.rotate(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), -90.0f);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -231535282, "CC(remember):PieChart.kt#9igjgp");
                    boolean changedInstance = startRestartGroup.changedInstance(arrayList2) | startRestartGroup.changed(mutableDoubleState) | ((i4 & b.p) == 32);
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        f2 = f3;
                        rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.charts.PieChartKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit PieChart_uFdPcIQ$lambda$11$lambda$10$lambda$9;
                                PieChart_uFdPcIQ$lambda$11$lambda$10$lambda$9 = PieChartKt.PieChart_uFdPcIQ$lambda$11$lambda$10$lambda$9(arrayList2, f2, mutableDoubleState, (DrawScope) obj);
                                return PieChart_uFdPcIQ$lambda$11$lambda$10$lambda$9;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    } else {
                        f2 = f3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    CanvasKt.Canvas(rotate, (Function1) rememberedValue3, startRestartGroup, 0);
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
                final Modifier modifier3 = modifier2;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final float f4 = f2;
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.PieChartKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit PieChart_uFdPcIQ$lambda$12;
                            PieChart_uFdPcIQ$lambda$12 = PieChartKt.PieChart_uFdPcIQ$lambda$12(data, f4, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return PieChart_uFdPcIQ$lambda$12;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            }
            final Modifier modifier32 = modifier2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        f2 = f;
        i3 = i2 & 4;
        if (i3 == 0) {
        }
        modifier2 = modifier;
        if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
        }
        final Modifier modifier322 = modifier2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double PieChart_uFdPcIQ$lambda$2$lambda$1(List list) {
        Iterator it = list.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += ((PieChartData) it.next()).getValue();
        }
        return d;
    }

    private static final double PieChart_uFdPcIQ$lambda$6(MutableDoubleState mutableDoubleState) {
        return mutableDoubleState.getDoubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PieChart_uFdPcIQ$lambda$11$lambda$10$lambda$9(List list, float f, MutableDoubleState mutableDoubleState, DrawScope drawScope) {
        DrawScope Canvas = drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            DrawScope.m6662drawArcyD3GUKo$default(Canvas, ((Color) pair.getSecond()).m6114unboximpl(), (float) PieChart_uFdPcIQ$lambda$6(mutableDoubleState), ((Number) pair.getFirst()).floatValue(), false, 0L, 0L, 0.0f, new Stroke(Canvas.mo808toPx0680j_4(f), 0.0f, StrokeCap.INSTANCE.m6474getButtKaPHkGw(), 0, null, 26, null), null, 0, 880, null);
            mutableDoubleState.setDoubleValue(PieChart_uFdPcIQ$lambda$6(mutableDoubleState) + ((Number) pair.getFirst()).doubleValue());
            Canvas = drawScope;
        }
        return Unit.INSTANCE;
    }

    public static final void PieChartPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1309528977);
        ComposerKt.sourceInformation(startRestartGroup, "C(PieChartPreview)62@2215L1013:PieChart.kt#9vfvqh");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1309528977, i, -1, "com.moneyfarm.ds.composables.charts.PieChartPreview (PieChart.kt:61)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$PieChartKt.INSTANCE.m12255getLambda$2074049813$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.charts.PieChartKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PieChartPreview$lambda$13;
                    PieChartPreview$lambda$13 = PieChartKt.PieChartPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PieChartPreview$lambda$13;
                }
            });
        }
    }

    private static final double PieChart_uFdPcIQ$lambda$3(State<Double> state) {
        return state.getValue().doubleValue();
    }
}
