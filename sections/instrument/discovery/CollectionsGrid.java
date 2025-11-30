package com.moneyfarm.sections.instrument.discovery;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.PaddingUtilsKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.XOCollectionGroupUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOCollectionGroupPage.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0012H\u0087\u0002¢\u0006\u0002\u0010\u0013R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/CollectionsGrid;", "", "<init>", "()V", "PreviewEntries", "", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Item;", "getPreviewEntries$annotations", "getPreviewEntries", "()Ljava/util/List;", "invoke", "", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "type", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;", "collections", "onCollectionClick", "Lkotlin/Function1;", "(Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CollectionsGrid {
    public static final int $stable = 0;
    public static final CollectionsGrid INSTANCE = new CollectionsGrid();

    /* compiled from: XOCollectionGroupPage.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[XOCollectionGroupUIModel.Type.values().length];
            try {
                iArr[XOCollectionGroupUIModel.Type.Sectors.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XOCollectionGroupUIModel.Type.Geographies.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getPreviewEntries$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8(CollectionsGrid collectionsGrid, PaddingValues paddingValues, XOCollectionGroupUIModel.Type type, List list, Function1 function1, int i, Composer composer, int i2) {
        collectionsGrid.invoke(paddingValues, type, list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private CollectionsGrid() {
    }

    public final List<XOCollectionGroupUIModel.Item> getPreviewEntries() {
        return CollectionsKt.listOf((Object[]) new XOCollectionGroupUIModel.Item[]{new XOCollectionGroupUIModel.Item("", "Financials", 33, null), new XOCollectionGroupUIModel.Item("", "Za Warudo", 33, null), new XOCollectionGroupUIModel.Item("", "Energy", 33, null), new XOCollectionGroupUIModel.Item("", "Consumeeeeeeeeer Staples", 33, null), new XOCollectionGroupUIModel.Item("", "Consumer Discretionary", 33, null), new XOCollectionGroupUIModel.Item("", "Communication Services", 33, null), new XOCollectionGroupUIModel.Item("", "Communication Services", 33, null)});
    }

    public final void invoke(final PaddingValues padding, final XOCollectionGroupUIModel.Type type, final List<XOCollectionGroupUIModel.Item> collections, final Function1<? super XOCollectionGroupUIModel.Item, Unit> onCollectionClick, Composer composer, final int i) {
        int i2;
        String m13494getDiscoverExecutionOnlyAllSectorsCountJxLJQgU;
        String m13495getDiscoverExecutionOnlyAllSectorsDescriptionJxLJQgU;
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(collections, "collections");
        Intrinsics.checkNotNullParameter(onCollectionClick, "onCollectionClick");
        Composer startRestartGroup = composer.startRestartGroup(1227328342);
        ComposerKt.sourceInformation(startRestartGroup, "C(invoke)N(padding,type,collections,onCollectionClick)144@5099L7,166@5987L2099,158@5658L2428:XOCollectionGroupPage.kt#6i9sck");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(padding) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(type.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(collections) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onCollectionClick) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1227328342, i2, -1, "com.moneyfarm.sections.instrument.discovery.CollectionsGrid.invoke (XOCollectionGroupPage.kt:143)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            int i3 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i3 == 1) {
                m13494getDiscoverExecutionOnlyAllSectorsCountJxLJQgU = MfSSmithersKey.INSTANCE.m13494getDiscoverExecutionOnlyAllSectorsCountJxLJQgU();
                m13495getDiscoverExecutionOnlyAllSectorsDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m13495getDiscoverExecutionOnlyAllSectorsDescriptionJxLJQgU();
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m13494getDiscoverExecutionOnlyAllSectorsCountJxLJQgU = MfSSmithersKey.INSTANCE.m13491getDiscoverExecutionOnlyAllGeographiesCountJxLJQgU();
                m13495getDiscoverExecutionOnlyAllSectorsDescriptionJxLJQgU = MfSSmithersKey.INSTANCE.m13492getDiscoverExecutionOnlyAllGeographiesDescriptionJxLJQgU();
            }
            final String str = m13495getDiscoverExecutionOnlyAllSectorsDescriptionJxLJQgU;
            final String str2 = m13494getDiscoverExecutionOnlyAllSectorsCountJxLJQgU;
            PaddingValues plus = PaddingUtilsKt.plus(padding, PaddingKt.m1217PaddingValuesa9UjIt4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()));
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1653431543, "CC(remember):XOCollectionGroupPage.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(smithersContext) | startRestartGroup.changed(str2) | startRestartGroup.changedInstance(collections) | startRestartGroup.changed(str) | ((i2 & 7168) == 2048);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.CollectionsGrid$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit invoke$lambda$7$lambda$6;
                        invoke$lambda$7$lambda$6 = CollectionsGrid.invoke$lambda$7$lambda$6(collections, smithersContext, str2, str, onCollectionClick, (LazyListScope) obj);
                        return invoke$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(function1);
                rememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyDslKt.LazyColumn(null, null, plus, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, 491);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.CollectionsGrid$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit invoke$lambda$8;
                    invoke$lambda$8 = CollectionsGrid.invoke$lambda$8(CollectionsGrid.this, padding, type, collections, onCollectionClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return invoke$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(final List list, final SmithersContext smithersContext, final String str, final String str2, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(249152811, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.CollectionsGrid$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit invoke$lambda$7$lambda$6$lambda$0;
                invoke$lambda$7$lambda$6$lambda$0 = CollectionsGrid.invoke$lambda$7$lambda$6$lambda$0(SmithersContext.this, str, list, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return invoke$lambda$7$lambda$6$lambda$0;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(341011042, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.CollectionsGrid$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit invoke$lambda$7$lambda$6$lambda$1;
                invoke$lambda$7$lambda$6$lambda$1 = CollectionsGrid.invoke$lambda$7$lambda$6$lambda$1(SmithersContext.this, str2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return invoke$lambda$7$lambda$6$lambda$1;
            }
        }), 3, null);
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, list.size() - 1, 2);
        if (progressionLastElement >= 0) {
            final int i = 0;
            while (true) {
                LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1431548723, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.CollectionsGrid$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit invoke$lambda$7$lambda$6$lambda$5;
                        invoke$lambda$7$lambda$6$lambda$5 = CollectionsGrid.invoke$lambda$7$lambda$6$lambda$5(i, list, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return invoke$lambda$7$lambda$6$lambda$5;
                    }
                }), 3, null);
                if (i == progressionLastElement) {
                    break;
                }
                i += 2;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$0(SmithersContext smithersContext, String str, List list, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C170@6164L6,171@6234L10,168@6024L245:XOCollectionGroupPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(249152811, i, -1, "com.moneyfarm.sections.instrument.discovery.CollectionsGrid.invoke.<anonymous>.<anonymous>.<anonymous> (XOCollectionGroupPage.kt:168)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(str, new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, list.size())), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$1(SmithersContext smithersContext, String str, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C177@6417L6,178@6489L10,175@6319L204:XOCollectionGroupPage.kt#6i9sck");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(341011042, i, -1, "com.moneyfarm.sections.instrument.discovery.CollectionsGrid.invoke.<anonymous>.<anonymous>.<anonymous> (XOCollectionGroupPage.kt:175)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(str, new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5(int i, List list, final Function1 function1, LazyItemScope item, Composer composer, int i2) {
        int i3;
        int i4;
        Composer composer2;
        Composer composer3 = composer;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer3, "C185@6767L1277:XOCollectionGroupPage.kt#6i9sck");
        if (!composer3.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1431548723, i2, -1, "com.moneyfarm.sections.instrument.discovery.CollectionsGrid.invoke.<anonymous>.<anonymous>.<anonymous> (XOCollectionGroupPage.kt:185)");
            }
            Modifier height = IntrinsicKt.height(Modifier.INSTANCE, IntrinsicSize.Max);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer3, 0);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer3, height);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor);
            } else {
                composer3.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer3);
            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -731521473, "C:XOCollectionGroupPage.kt#6i9sck");
            composer3.startReplaceGroup(-1131976124);
            ComposerKt.sourceInformation(composer3, "");
            int i5 = i + 2;
            int i6 = i;
            while (i6 < i5) {
                if (i6 < list.size()) {
                    composer3.startReplaceGroup(-731420724);
                    ComposerKt.sourceInformation(composer3, "199@7644L33,192@7211L466");
                    final XOCollectionGroupUIModel.Item item2 = (XOCollectionGroupUIModel.Item) list.get(i6);
                    int i7 = i5;
                    XOPageCommonUI xOPageCommonUI = XOPageCommonUI.INSTANCE;
                    Modifier fillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(composer3, -1131955854, "CC(remember):XOCollectionGroupPage.kt#9igjgp");
                    boolean changed = composer3.changed(function1) | composer3.changed(item2);
                    Object rememberedValue = composer3.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.CollectionsGrid$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                                invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2 = CollectionsGrid.invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Function1.this, item2);
                                return invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2;
                            }
                        };
                        composer3.updateRememberedValue(rememberedValue);
                    }
                    Function0<Unit> function0 = (Function0) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    i4 = i6;
                    i3 = i7;
                    xOPageCommonUI.CollectionGroupCard(item2, fillMaxHeight$default, false, function0, composer3, 24960, 0);
                    composer2 = composer3;
                    composer2.endReplaceGroup();
                } else {
                    i3 = i5;
                    i4 = i6;
                    composer2 = composer3;
                    composer2.startReplaceGroup(-730816906);
                    ComposerKt.sourceInformation(composer2, "203@7928L38");
                    SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer2, 0);
                    composer2.endReplaceGroup();
                }
                i6 = i4 + 1;
                composer3 = composer2;
                i5 = i3;
            }
            Composer composer4 = composer3;
            composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2(Function1 function1, XOCollectionGroupUIModel.Item item) {
        function1.invoke(item);
        return Unit.INSTANCE;
    }
}
