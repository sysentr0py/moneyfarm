package com.moneyfarm.sections.dashboard.shared.composables;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.data.publicApi.HistorySeries;
import com.moneyfarm.ds.composables.PrivateModeKt;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons;
import com.moneyfarm.ui.common.DateValueFormatter;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: HeaderChart.kt */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a©\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\b2#\u0010\t\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0016\u001a)\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001e¨\u0006\u001f²\u0006\u0010\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u008a\u0084\u0002"}, d2 = {"HeaderChart", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/data/publicApi/HistorySeries;", "segments", "", "selectedSegment", "", "onEntrySelected", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "entry", "onDragEnd", "Lkotlin/Function0;", "onSegmentSelected", "index", "modifier", "Landroidx/compose/ui/Modifier;", "minLabel", "maxLabel", "(Ljava/util/List;Ljava/util/List;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "TextItem", "text", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "TextItem-qd-pcsU", "(Ljava/lang/String;ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "HeaderChartPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class HeaderChartKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderChart$lambda$18(List list, List list2, int i, Function1 function1, Function0 function0, Function1 function12, Modifier modifier, String str, String str2, int i2, int i3, Composer composer, int i4) {
        HeaderChart(list, list2, i, function1, function0, function12, modifier, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderChartPreview$lambda$20(int i, Composer composer, int i2) {
        HeaderChartPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextItem_qd_pcsU$lambda$19(String str, int i, Modifier modifier, int i2, int i3, Composer composer, int i4) {
        m18586TextItemqdpcsU(str, i, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void HeaderChart(final List<HistorySeries> entries, final List<String> segments, final int i, final Function1<? super HistorySeries, Unit> onEntrySelected, final Function0<Unit> onDragEnd, final Function1<? super Integer, Unit> onSegmentSelected, Modifier modifier, String str, String str2, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        String str3;
        int i6;
        Composer composer2;
        final String str4;
        final String str5;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        MutableState mutableStateOf$default;
        String str6;
        int i7;
        int i8;
        Composer composer3;
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(onEntrySelected, "onEntrySelected");
        Intrinsics.checkNotNullParameter(onDragEnd, "onDragEnd");
        Intrinsics.checkNotNullParameter(onSegmentSelected, "onSegmentSelected");
        Composer startRestartGroup = composer.startRestartGroup(362367652);
        ComposerKt.sourceInformation(startRestartGroup, "C(HeaderChart)N(entries,segments,selectedSegment,onEntrySelected,onDragEnd,onSegmentSelected,modifier,minLabel,maxLabel)46@1996L3145:HeaderChart.kt#9fyham");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(entries) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(segments) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= startRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= startRestartGroup.changedInstance(onEntrySelected) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= startRestartGroup.changedInstance(onDragEnd) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= startRestartGroup.changedInstance(onSegmentSelected) ? 131072 : 65536;
        }
        int i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 1572864;
        } else if ((1572864 & i2) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 1048576 : 524288;
            i5 = i3 & 128;
            if (i5 == 0) {
                i4 |= 12582912;
                str3 = str;
            } else {
                str3 = str;
                if ((i2 & 12582912) == 0) {
                    i4 |= startRestartGroup.changed(str3) ? 8388608 : 4194304;
                }
            }
            i6 = i3 & 256;
            if (i6 == 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                i4 |= startRestartGroup.changed(str2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            if (startRestartGroup.shouldExecute((i4 & 38347923) == 38347922, i4 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                str4 = str2;
                str5 = str3;
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i9 != 0 ? Modifier.INSTANCE : modifier2;
                String str7 = i5 != 0 ? null : str3;
                String str8 = i6 != 0 ? null : str2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(362367652, i4, -1, "com.moneyfarm.sections.dashboard.shared.composables.HeaderChart (HeaderChart.kt:45)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier4 = companion;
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1087154758, "C49@2063L45,67@2642L558,80@3223L249,63@2514L968,104@3888L876,131@4774L361:HeaderChart.kt#9fyham");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1488948583, "CC(remember):HeaderChart.kt#9igjgp");
                boolean changed = startRestartGroup.changed(entries);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(entries, null, 2, null);
                    startRestartGroup.updateRememberedValue(mutableStateOf$default);
                    rememberedValue = mutableStateOf$default;
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                String str9 = (str8 == null || StringsKt.isBlank(str8)) ? null : str8;
                if (str9 == null) {
                    startRestartGroup.startReplaceGroup(-1087132533);
                    startRestartGroup.endReplaceGroup();
                    composer3 = startRestartGroup;
                    str6 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    i8 = 16384;
                    i7 = 2048;
                } else {
                    startRestartGroup.startReplaceGroup(-1087132532);
                    ComposerKt.sourceInformation(startRestartGroup, "*57@2397L13,52@2174L320");
                    str6 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    i7 = 2048;
                    i8 = 16384;
                    m18586TextItemqdpcsU(str9, TextAlign.INSTANCE.m8705getEnde0LSkKk(), PrivateModeKt.m12114privateModehXAe_Q4(PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), 7, null), null, startRestartGroup, 0, 1), startRestartGroup, 0, 0);
                    composer3 = startRestartGroup;
                    Unit unit = Unit.INSTANCE;
                    composer3.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer3, 1488967624, "CC(remember):HeaderChart.kt#9igjgp");
                boolean z = ((i4 & 7168) == i7) | ((i4 & 57344) == i8);
                Object rememberedValue2 = composer3.rememberedValue();
                if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.composables.HeaderChartKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            LineChart HeaderChart$lambda$17$lambda$7$lambda$6;
                            HeaderChart$lambda$17$lambda$7$lambda$6 = HeaderChartKt.HeaderChart$lambda$17$lambda$7$lambda$6(Function1.this, onDragEnd, (Context) obj);
                            return HeaderChart$lambda$17$lambda$7$lambda$6;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue2);
                }
                Function1 function1 = (Function1) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerStart(composer3, 1488985907, "CC(remember):HeaderChart.kt#9igjgp");
                boolean changed2 = composer3.changed(mutableState);
                Object rememberedValue3 = composer3.rememberedValue();
                if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.dashboard.shared.composables.HeaderChartKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit HeaderChart$lambda$17$lambda$11$lambda$10;
                            HeaderChart$lambda$17$lambda$11$lambda$10 = HeaderChartKt.HeaderChart$lambda$17$lambda$11$lambda$10(MutableState.this, (LineChart) obj);
                            return HeaderChart$lambda$17$lambda$11$lambda$10;
                        }
                    };
                    composer3.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Composer composer4 = composer3;
                AndroidView_androidKt.AndroidView(function1, weight$default, (Function1) rememberedValue3, composer4, 0, 0);
                String str10 = (str7 == null || StringsKt.isBlank(str7)) ? null : str7;
                if (str10 == null) {
                    composer4.startReplaceGroup(-1085769525);
                    composer4.endReplaceGroup();
                } else {
                    composer4.startReplaceGroup(-1085769524);
                    ComposerKt.sourceInformation(composer4, "*98@3771L13,93@3548L320");
                    m18586TextItemqdpcsU(str10, TextAlign.INSTANCE.m8705getEnde0LSkKk(), PrivateModeKt.m12114privateModehXAe_Q4(PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), 7, null), null, composer4, 0, 1), composer4, 0, 0);
                    Unit unit3 = Unit.INSTANCE;
                    composer4.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                }
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 2, null);
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer4, 6);
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str6);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer4, m1223paddingVpY3zN4$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    composer4.createNode(constructor2);
                } else {
                    composer4.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer4);
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer4, -1615101226, "C113@4296L117,125@4638L116:HeaderChart.kt#9fyham");
                DateValueFormatter xAxisValueFormatter = PortfolioChartViewHolderCommons.INSTANCE.getXAxisValueFormatter(HeaderChart$lambda$17$lambda$1(mutableState));
                m18586TextItemqdpcsU(HeaderChart$lambda$17$lambda$16$format((HistorySeries) CollectionsKt.first((List) HeaderChart$lambda$17$lambda$1(mutableState)), xAxisValueFormatter), TextAlign.INSTANCE.m8704getCentere0LSkKk(), null, composer4, 0, 4);
                Integer valueOf = Integer.valueOf(HeaderChart$lambda$17$lambda$1(mutableState).size());
                if (valueOf.intValue() <= 2) {
                    valueOf = null;
                }
                if (valueOf == null) {
                    composer4.startReplaceGroup(-1614759298);
                    composer4.endReplaceGroup();
                    composer2 = composer4;
                } else {
                    composer4.startReplaceGroup(-1614759297);
                    ComposerKt.sourceInformation(composer4, "*119@4481L129");
                    composer2 = composer4;
                    m18586TextItemqdpcsU(HeaderChart$lambda$17$lambda$16$format(HeaderChart$lambda$17$lambda$1(mutableState).get(valueOf.intValue() / 2), xAxisValueFormatter), TextAlign.INSTANCE.m8704getCentere0LSkKk(), null, composer2, 0, 4);
                    Unit unit5 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                }
                m18586TextItemqdpcsU(HeaderChart$lambda$17$lambda$16$format((HistorySeries) CollectionsKt.last((List) HeaderChart$lambda$17$lambda$1(mutableState)), xAxisValueFormatter), TextAlign.INSTANCE.m8704getCentere0LSkKk(), null, composer2, 0, 4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SegmentedControlKt.SegmentedControl(Variant.Secondary.INSTANCE, segments, PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), i, onSegmentSelected, composer2, Variant.Secondary.$stable | (i4 & b.p) | ((i4 << 3) & 7168) | ((i4 >> 3) & 57344), 0);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str5 = str7;
                str4 = str8;
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.composables.HeaderChartKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit HeaderChart$lambda$18;
                        HeaderChart$lambda$18 = HeaderChartKt.HeaderChart$lambda$18(entries, segments, i, onEntrySelected, onDragEnd, onSegmentSelected, modifier3, str5, str4, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return HeaderChart$lambda$18;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        i5 = i3 & 128;
        if (i5 == 0) {
        }
        i6 = i3 & 256;
        if (i6 == 0) {
        }
        if (startRestartGroup.shouldExecute((i4 & 38347923) == 38347922, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final List<HistorySeries> HeaderChart$lambda$17$lambda$1(MutableState<List<HistorySeries>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LineChart HeaderChart$lambda$17$lambda$7$lambda$6(Function1 function1, Function0 function0, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LineChart lineChart = new LineChart(context);
        PortfolioChartViewHolderCommons.INSTANCE.init(lineChart, context, R.drawable.chart_handler_secondary_main);
        PortfolioChartViewHolderCommons.INSTANCE.setupTouchBehaviour(lineChart, function1, function0);
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setEnabled(false);
        xAxis.setDrawGridLines(false);
        xAxis.setDrawLabels(false);
        lineChart.setViewPortOffsets(0.0f, 0.0f, 0.0f, 0.0f);
        lineChart.setVisibility(8);
        return lineChart;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderChart$lambda$17$lambda$11$lambda$10(MutableState mutableState, final LineChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        PortfolioChartViewHolderCommons.INSTANCE.setupData(chart, HeaderChart$lambda$17$lambda$1(mutableState));
        chart.post(new Runnable() { // from class: com.moneyfarm.sections.dashboard.shared.composables.HeaderChartKt$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                HeaderChartKt.HeaderChart$lambda$17$lambda$11$lambda$10$lambda$9$lambda$8(LineChart.this);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HeaderChart$lambda$17$lambda$11$lambda$10$lambda$9$lambda$8(LineChart lineChart) {
        lineChart.setVisibility(0);
        lineChart.invalidate();
    }

    private static final String HeaderChart$lambda$17$lambda$16$format(HistorySeries historySeries, DateValueFormatter dateValueFormatter) {
        Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(historySeries.getDate());
        return StringsKt.trim((CharSequence) dateValueFormatter.getFormattedValue(parseServerDate != null ? (float) parseServerDate.getTime() : 0.0f)).toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005b  */
    /* renamed from: TextItem-qd-pcsU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m18586TextItemqdpcsU(final String str, int i, Modifier modifier, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        Modifier modifier2;
        Composer composer2;
        Modifier.Companion companion;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(1582866475);
        ComposerKt.sourceInformation(startRestartGroup, "C(TextItem)N(text,textAlign:c#ui.text.style.TextAlign,modifier)149@5338L6,150@5394L10,146@5251L220:HeaderChart.kt#9fyham");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 = i;
            i4 |= startRestartGroup.changed(i5) ? 32 : 16;
        } else {
            i5 = i;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                companion = modifier2;
            } else {
                companion = i6 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1582866475, i4, -1, "com.moneyfarm.sections.dashboard.shared.composables.TextItem (HeaderChart.kt:145)");
                }
                composer2 = startRestartGroup;
                TextKt.m2626Text4IGK_g(str, companion, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(i5), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), composer2, (i4 & 14) | ((i4 >> 3) & b.p) | ((i4 << 24) & 1879048192), 3072, 56824);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                final int i7 = i5;
                final Modifier modifier3 = companion;
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.composables.HeaderChartKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TextItem_qd_pcsU$lambda$19;
                        TextItem_qd_pcsU$lambda$19 = HeaderChartKt.TextItem_qd_pcsU$lambda$19(str, i7, modifier3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return TextItem_qd_pcsU$lambda$19;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i4 & 147) == 146, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void HeaderChartPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-678693804);
        ComposerKt.sourceInformation(startRestartGroup, "C(HeaderChartPreview)159@5545L1294:HeaderChart.kt#9fyham");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-678693804, i, -1, "com.moneyfarm.sections.dashboard.shared.composables.HeaderChartPreview (HeaderChart.kt:158)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$HeaderChartKt.INSTANCE.m18582getLambda$1274331311$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.dashboard.shared.composables.HeaderChartKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit HeaderChartPreview$lambda$20;
                    HeaderChartPreview$lambda$20 = HeaderChartKt.HeaderChartPreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return HeaderChartPreview$lambda$20;
                }
            });
        }
    }
}
