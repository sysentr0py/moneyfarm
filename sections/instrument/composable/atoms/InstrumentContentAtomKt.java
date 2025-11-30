package com.moneyfarm.sections.instrument.composable.atoms;

import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.composables.charts.HorizontalBarChartKt;
import com.moneyfarm.ds.composables.models.HorizontalBarData;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.SectionInstrumentDetail;
import com.moneyfarm.sections.instrument.model.InstrumentInsight;
import com.moneyfarm.sections.instrument.model.InstrumentInsightType;
import com.moneyfarm.ui.compose.SimpleCardWithHeaderKt;
import defpackage.getReadableAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentContentAtom.kt */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aB\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\f\u001aF\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0015H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0019\u001a\u0011\u0010\u001b\u001a\u00020\u001c*\u00020\u001dH\u0002¢\u0006\u0002\u0010\u001e\u001a\u0011\u0010\u001f\u001a\u00020 *\u00020\u001dH\u0003¢\u0006\u0002\u0010!¨\u0006\""}, d2 = {"InstrumentContentAtom", "", "modifier", "Landroidx/compose/ui/Modifier;", "section", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$InstrumentContent;", "onInsightSelectionChange", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsightType;", "Lkotlin/ParameterName;", "name", "type", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$InstrumentContent;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "InsightContentItem", "itemPadding", "Landroidx/compose/ui/unit/Dp;", "label", "", "description", "header", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "InsightContentItem-EUb7tLY", "(Landroidx/compose/ui/Modifier;FLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "PreviewInstrumentContentSector", "(Landroidx/compose/runtime/Composer;I)V", "PreviewInstrumentContentGeography", "toLabel", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Sector;", "(Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Sector;)Ljava/lang/String;", "toColor", "Landroidx/compose/ui/graphics/Color;", "(Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity$GroupCriteria$Sector;Landroidx/compose/runtime/Composer;I)J", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentContentAtomKt {

    /* compiled from: InstrumentContentAtom.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstrumentCollectionEntity.GroupCriteria.Sector.values().length];
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.ConsumerCyclicals.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.Energy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.Finance.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.ConsumerNonCyclicals.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.Industrials.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.NonEnergyMaterials.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.Technology.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.Telecommunications.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.Utilities.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.NonCorporate.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[InstrumentCollectionEntity.GroupCriteria.Sector.Other.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InsightContentItem_EUb7tLY$lambda$14(Modifier modifier, float f, String str, String str2, Function2 function2, int i, int i2, Composer composer, int i3) {
        m19022InsightContentItemEUb7tLY(modifier, f, str, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentContentAtom$lambda$11(Modifier modifier, SectionInstrumentDetail.InstrumentContent instrumentContent, Function1 function1, int i, int i2, Composer composer, int i3) {
        InstrumentContentAtom(modifier, instrumentContent, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentContentGeography$lambda$16(int i, Composer composer, int i2) {
        PreviewInstrumentContentGeography(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewInstrumentContentSector$lambda$15(int i, Composer composer, int i2) {
        PreviewInstrumentContentSector(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void InstrumentContentAtom(Modifier modifier, final SectionInstrumentDetail.InstrumentContent section, final Function1<? super InstrumentInsightType, Unit> onInsightSelectionChange, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(onInsightSelectionChange, "onInsightSelectionChange");
        Composer startRestartGroup = composer.startRestartGroup(1089211939);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentContentAtom)N(modifier,section,onInsightSelectionChange)58@2711L3105,48@2317L3499:InstrumentContentAtom.kt#4ltmz1");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(section) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onInsightSelectionChange) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1089211939, i3, -1, "com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtom (InstrumentContentAtom.kt:47)");
            }
            Modifier modifier3 = modifier;
            SimpleCardWithHeaderKt.SimpleCardSectionScaffold(modifier3, ComposableSingletons$InstrumentContentAtomKt.INSTANCE.getLambda$2065348950$app_playStoreRelease(), null, ComposableLambdaKt.rememberComposableLambda(2057349976, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentContentAtom$lambda$10;
                    InstrumentContentAtom$lambda$10 = InstrumentContentAtomKt.InstrumentContentAtom$lambda$10(SectionInstrumentDetail.InstrumentContent.this, onInsightSelectionChange, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentContentAtom$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, (i3 & 14) | 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentContentAtom$lambda$11;
                    InstrumentContentAtom$lambda$11 = InstrumentContentAtomKt.InstrumentContentAtom$lambda$11(Modifier.this, section, onInsightSelectionChange, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentContentAtom$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentContentAtom$lambda$10(final SectionInstrumentDetail.InstrumentContent instrumentContent, final Function1 function1, Composer composer, int i) {
        int i2;
        ComposerKt.sourceInformation(composer, "C59@2721L3089:InstrumentContentAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2057349976, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtom.<anonymous> (InstrumentContentAtom.kt:59)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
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
            ComposerKt.sourceInformationMarkerStart(composer, -570144819, "C69@3192L109,63@2880L435,74@3329L2471:InstrumentContentAtom.kt#4ltmz1");
            Variant.Secondary secondary = Variant.Secondary.INSTANCE;
            List<InstrumentInsightType> availableSelections = instrumentContent.getAvailableSelections();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableSelections, 10));
            Iterator<T> it = availableSelections.iterator();
            while (it.hasNext()) {
                arrayList.add(((InstrumentInsightType) it.next()).name());
            }
            ArrayList arrayList2 = arrayList;
            List<InstrumentInsightType> availableSelections2 = instrumentContent.getAvailableSelections();
            InstrumentInsightType currentSelection = instrumentContent.getCurrentSelection();
            Iterator<InstrumentInsightType> it2 = availableSelections2.iterator();
            int i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (currentSelection.equals(it2.next())) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1680952581, "CC(remember):InstrumentContentAtom.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changedInstance(instrumentContent);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InstrumentContentAtom$lambda$10$lambda$9$lambda$2$lambda$1;
                        InstrumentContentAtom$lambda$10$lambda$9$lambda$2$lambda$1 = InstrumentContentAtomKt.InstrumentContentAtom$lambda$10$lambda$9$lambda$2$lambda$1(Function1.this, instrumentContent, ((Integer) obj).intValue());
                        return InstrumentContentAtom$lambda$10$lambda$9$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SegmentedControlKt.SegmentedControl(secondary, arrayList2, null, i2, (Function1) rememberedValue, composer, Variant.Secondary.$stable, 4);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, -93217283, "C:InstrumentContentAtom.kt#4ltmz1");
            if (instrumentContent.getCurrentSelection() != InstrumentInsightType.Sectors) {
                composer.startReplaceGroup(-96680418);
            } else {
                composer.startReplaceGroup(-93215982);
                ComposerKt.sourceInformation(composer, "81@3809L48");
                composer.startReplaceGroup(-834288691);
                ComposerKt.sourceInformation(composer, "");
                List<InstrumentInsight> instrumentInsights = instrumentContent.getInstrumentInsights();
                ArrayList arrayList3 = new ArrayList();
                for (InstrumentInsight instrumentInsight : instrumentInsights) {
                    HorizontalBarData horizontalBarData = null;
                    InstrumentInsight.Sector sector = instrumentInsight instanceof InstrumentInsight.Sector ? (InstrumentInsight.Sector) instrumentInsight : null;
                    if (sector == null) {
                        composer.startReplaceGroup(515714131);
                        composer.endReplaceGroup();
                    } else {
                        composer.startReplaceGroup(515714132);
                        ComposerKt.sourceInformation(composer, "*78@3730L9");
                        HorizontalBarData horizontalBarData2 = new HorizontalBarData((float) sector.getPercentage(), toColor(sector.getCode(), composer, 0), null);
                        composer.endReplaceGroup();
                        horizontalBarData = horizontalBarData2;
                    }
                    if (horizontalBarData != null) {
                        arrayList3.add(horizontalBarData);
                    }
                }
                composer.endReplaceGroup();
                HorizontalBarChartKt.m12265HorizontalBarChart3IgeMak(null, 0L, arrayList3, composer, 0, 3);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-834275409);
            ComposerKt.sourceInformation(composer, "");
            for (final InstrumentInsight instrumentInsight2 : instrumentContent.getInstrumentInsights()) {
                if (instrumentInsight2 instanceof InstrumentInsight.Geography) {
                    composer.startReplaceGroup(553082484);
                    ComposerKt.sourceInformation(composer, "88@4274L551,85@4035L790");
                    InstrumentInsight.Geography geography = (InstrumentInsight.Geography) instrumentInsight2;
                    m19022InsightContentItemEUb7tLY(null, 0.0f, MfS.INSTANCE.smithers("countries." + geography.getCountry().getCode(), new MfSParam[0]), MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(geography.getPercentage()), ComposableLambdaKt.rememberComposableLambda(1845962907, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5;
                            InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5 = InstrumentContentAtomKt.InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5(InstrumentInsight.this, (Composer) obj, ((Integer) obj2).intValue());
                            return InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5;
                        }
                    }, composer, 54), composer, 24576, 3);
                    composer.endReplaceGroup();
                } else {
                    if (!(instrumentInsight2 instanceof InstrumentInsight.Sector)) {
                        composer.startReplaceGroup(553081102);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(553109662);
                    ComposerKt.sourceInformation(composer, "104@5169L577,100@4882L864");
                    InstrumentInsight.Sector sector2 = (InstrumentInsight.Sector) instrumentInsight2;
                    m19022InsightContentItemEUb7tLY(null, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), MfS.INSTANCE.m12700smithersCeaDx_A(toLabel(sector2.getCode()), new MfSParam[0]), MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(sector2.getPercentage()), ComposableLambdaKt.rememberComposableLambda(-1559896508, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                            InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 = InstrumentContentAtomKt.InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(InstrumentInsight.this, (Composer) obj, ((Integer) obj2).intValue());
                            return InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                        }
                    }, composer, 54), composer, 24576, 1);
                    composer.endReplaceGroup();
                }
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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
    public static final Unit InstrumentContentAtom$lambda$10$lambda$9$lambda$2$lambda$1(Function1 function1, SectionInstrumentDetail.InstrumentContent instrumentContent, int i) {
        function1.invoke(instrumentContent.getAvailableSelections().get(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5(InstrumentInsight instrumentInsight, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@4331L7,91@4416L49,90@4367L432:InstrumentContentAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1845962907, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtom.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentContentAtom.kt:89)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ImageKt.Image(PainterResources_androidKt.painterResource(getReadableAddress.getFlag(((InstrumentInsight.Geography) instrumentInsight).getCountry(), (Context) consume), composer, 0), "", SizeKt.m1273size3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer, 24624, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentContentAtom$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(InstrumentInsight instrumentInsight, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C109@5439L9,105@5199L521:InstrumentContentAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1559896508, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtom.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentContentAtom.kt:105)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(SizeKt.m1259height3ABfNKs(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM()), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM()), RoundedCornerShapeKt.m1588RoundedCornerShapea9UjIt4$default(Dimens.ShapeSize.INSTANCE.m12341getSmallD9Ej5fM(), 0.0f, 0.0f, Dimens.ShapeSize.INSTANCE.m12341getSmallD9Ej5fM(), 6, null), toColor(((InstrumentInsight.Sector) instrumentInsight).getCode(), composer, 0), 0L, null, 0.0f, ComposableSingletons$InstrumentContentAtomKt.INSTANCE.m19008getLambda$656294528$app_playStoreRelease(), composer, 1572864, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010f  */
    /* renamed from: InsightContentItem-EUb7tLY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void m19022InsightContentItemEUb7tLY(Modifier modifier, float f, final String str, final String str2, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        float f2;
        Composer composer2;
        final Modifier modifier3;
        final Modifier modifier4;
        final float m12344getSD9Ej5fM;
        int i4;
        Composer startRestartGroup = composer.startRestartGroup(907991808);
        ComposerKt.sourceInformation(startRestartGroup, "C(InsightContentItem)N(modifier,itemPadding:c#ui.unit.Dp,label,description,header)125@6035L6,125@6065L675,125@6004L736:InstrumentContentAtom.kt#4ltmz1");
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
                f2 = f;
                if (startRestartGroup.changed(f2)) {
                    i4 = 32;
                    i3 |= i4;
                }
            } else {
                f2 = f;
            }
            i4 = 16;
            i3 |= i4;
        } else {
            f2 = f;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                modifier4 = modifier2;
            } else {
                Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    modifier4 = companion;
                    m12344getSD9Ej5fM = Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM();
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(907991808, i3, -1, "com.moneyfarm.sections.instrument.composable.atoms.InsightContentItem (InstrumentContentAtom.kt:124)");
                    }
                    Modifier modifier5 = modifier4;
                    f2 = m12344getSD9Ej5fM;
                    composer2 = startRestartGroup;
                    SurfaceKt.m2553SurfaceFjzlyU(null, null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(624373828, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit InsightContentItem_EUb7tLY$lambda$13;
                            InsightContentItem_EUb7tLY$lambda$13 = InstrumentContentAtomKt.InsightContentItem_EUb7tLY$lambda$13(Modifier.this, m12344getSD9Ej5fM, function2, str, str2, (Composer) obj, ((Integer) obj2).intValue());
                            return InsightContentItem_EUb7tLY$lambda$13;
                        }
                    }, startRestartGroup, 54), composer2, 1572864, 59);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier5;
                } else {
                    modifier4 = companion;
                }
            }
            m12344getSD9Ej5fM = f2;
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
            }
            Modifier modifier52 = modifier4;
            f2 = m12344getSD9Ej5fM;
            composer2 = startRestartGroup;
            SurfaceKt.m2553SurfaceFjzlyU(null, null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(624373828, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InsightContentItem_EUb7tLY$lambda$13;
                    InsightContentItem_EUb7tLY$lambda$13 = InstrumentContentAtomKt.InsightContentItem_EUb7tLY$lambda$13(Modifier.this, m12344getSD9Ej5fM, function2, str, str2, (Composer) obj, ((Integer) obj2).intValue());
                    return InsightContentItem_EUb7tLY$lambda$13;
                }
            }, startRestartGroup, 54), composer2, 1572864, 59);
            if (ComposerKt.isTraceInProgress()) {
            }
            modifier3 = modifier52;
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        final float f3 = f2;
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InsightContentItem_EUb7tLY$lambda$14;
                    InsightContentItem_EUb7tLY$lambda$14 = InstrumentContentAtomKt.InsightContentItem_EUb7tLY$lambda$14(Modifier.this, f3, str, str2, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return InsightContentItem_EUb7tLY$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InsightContentItem_EUb7tLY$lambda$13(Modifier modifier, float f, Function2 function2, String str, String str2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C126@6075L659:InstrumentContentAtom.kt#4ltmz1");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(624373828, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.InsightContentItem.<anonymous> (InstrumentContentAtom.kt:126)");
            }
            Modifier height = IntrinsicKt.height(modifier, IntrinsicSize.Min);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(f);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, height);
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
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 13049804, "C131@6293L8,135@6437L10,136@6494L6,132@6314L219,140@6627L10,141@6685L6,138@6546L178:InstrumentContentAtom.kt#4ltmz1");
            function2.invoke(composer, 0);
            TextKt.m2626Text4IGK_g(str, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65530);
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

    public static final void PreviewInstrumentContentSector(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1795350928);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInstrumentContentSector)150@6826L1071:InstrumentContentAtom.kt#4ltmz1");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1795350928, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PreviewInstrumentContentSector (InstrumentContentAtom.kt:149)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentContentAtomKt.INSTANCE.m19007getLambda$1615326604$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentContentSector$lambda$15;
                    PreviewInstrumentContentSector$lambda$15 = InstrumentContentAtomKt.PreviewInstrumentContentSector$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentContentSector$lambda$15;
                }
            });
        }
    }

    public static final void PreviewInstrumentContentGeography(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(611540618);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewInstrumentContentGeography)181@7986L843:InstrumentContentAtom.kt#4ltmz1");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(611540618, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.PreviewInstrumentContentGeography (InstrumentContentAtom.kt:180)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentContentAtomKt.INSTANCE.m19009getLambda$697975802$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.atoms.InstrumentContentAtomKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewInstrumentContentGeography$lambda$16;
                    PreviewInstrumentContentGeography$lambda$16 = InstrumentContentAtomKt.PreviewInstrumentContentGeography$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewInstrumentContentGeography$lambda$16;
                }
            });
        }
    }

    private static final String toLabel(InstrumentCollectionEntity.GroupCriteria.Sector sector) {
        switch (WhenMappings.$EnumSwitchMapping$0[sector.ordinal()]) {
            case 1:
                return MfSSmithersKey.INSTANCE.m15688getPortfolioInsightSectorConsumerDiscretionaryJxLJQgU();
            case 2:
                return MfSSmithersKey.INSTANCE.m15690getPortfolioInsightSectorEnergyJxLJQgU();
            case 3:
                return MfSSmithersKey.INSTANCE.m15691getPortfolioInsightSectorFinancialsJxLJQgU();
            case 4:
                return MfSSmithersKey.INSTANCE.m15689getPortfolioInsightSectorConsumerStaplesJxLJQgU();
            case 5:
                return MfSSmithersKey.INSTANCE.m15692getPortfolioInsightSectorIndustrialJxLJQgU();
            case 6:
                return MfSSmithersKey.INSTANCE.m15694getPortfolioInsightSectorMaterialsJxLJQgU();
            case 7:
                return MfSSmithersKey.INSTANCE.m15693getPortfolioInsightSectorInformationTechnologyJxLJQgU();
            case 8:
                return MfSSmithersKey.INSTANCE.m15687getPortfolioInsightSectorCommunicationServicesJxLJQgU();
            case 9:
                return MfSSmithersKey.INSTANCE.m15697getPortfolioInsightSectorUtilitiesJxLJQgU();
            case 10:
                return MfSSmithersKey.INSTANCE.m15695getPortfolioInsightSectorNonCorporateJxLJQgU();
            case 11:
                return MfSSmithersKey.INSTANCE.m15696getPortfolioInsightSectorOtherJxLJQgU();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final long toColor(InstrumentCollectionEntity.GroupCriteria.Sector sector, Composer composer, int i) {
        long m12469getSixth0d7_KjU;
        ComposerKt.sourceInformationMarkerStart(composer, -558985537, "C(toColor):InstrumentContentAtom.kt#4ltmz1");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-558985537, i, -1, "com.moneyfarm.sections.instrument.composable.atoms.toColor (InstrumentContentAtom.kt:216)");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[sector.ordinal()]) {
            case 1:
                composer.startReplaceGroup(-314157276);
                ComposerKt.sourceInformation(composer, "224@11216L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12469getSixth0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 2:
                composer.startReplaceGroup(-314175484);
                ComposerKt.sourceInformation(composer, "219@10647L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12463getFifth0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 3:
                composer.startReplaceGroup(-314168409);
                ComposerKt.sourceInformation(composer, "221@10868L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12471getTertiary0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 4:
                composer.startReplaceGroup(-314164538);
                ComposerKt.sourceInformation(composer, "222@10989L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12468getSeventh0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 5:
                composer.startReplaceGroup(-314160987);
                ComposerKt.sourceInformation(composer, "223@11100L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12464getFourth0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 6:
                composer.startReplaceGroup(-314153563);
                ComposerKt.sourceInformation(composer, "225@11332L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12461getEighth0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 7:
                composer.startReplaceGroup(-314182426);
                ComposerKt.sourceInformation(composer, "217@10430L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12466getPrimary0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 8:
                composer.startReplaceGroup(-314171772);
                ComposerKt.sourceInformation(composer, "220@10763L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12465getNinth0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 9:
                composer.startReplaceGroup(-314178936);
                ComposerKt.sourceInformation(composer, "218@10539L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12467getSecondary0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 10:
                composer.startReplaceGroup(-314150012);
                ComposerKt.sourceInformation(composer, "226@11443L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12470getTenth0d7_KjU();
                composer.endReplaceGroup();
                break;
            case 11:
                composer.startReplaceGroup(-314146713);
                ComposerKt.sourceInformation(composer, "227@11546L6");
                m12469getSixth0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getChart().getStacked().m12462getEleventh0d7_KjU();
                composer.endReplaceGroup();
                break;
            default:
                composer.startReplaceGroup(-314184903);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12469getSixth0d7_KjU;
    }
}
