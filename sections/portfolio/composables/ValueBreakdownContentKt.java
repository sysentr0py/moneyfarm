package com.moneyfarm.sections.portfolio.composables;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material.DividerKt;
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
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.NestedScrollInteropConnectionKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.databinding.EntryPortfolioDetailLinearChartTimeFramesBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.PrivateModeKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.ActionCardImage;
import com.moneyfarm.ds.composables.models.ActionCardInteraction;
import com.moneyfarm.ds.composables.models.ActionCardStyle;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.PortfolioDetailViewModel;
import com.moneyfarm.sections.portfolio.common.TimeFramesData;
import com.moneyfarm.sections.portfolio.common.ValueBreakdownData;
import com.moneyfarm.sections.portfolio.utils.PortfolioChartViewHolderCommons;
import com.moneyfarm.ui.common.ComposeBottomSheetCollector;
import com.moneyfarm.ui.models.ImageModel;
import com.moneyfarm.ui.models.TimeFrame;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ValueBreakdownContent.kt */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u001am\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000326\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u00052\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0012\u001aU\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u001626\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0017\u001a\u001d\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0002\u0010\u001a\u001aM\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u001c26\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u001d\u001a+\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u001f2\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00010\fH\u0003¢\u0006\u0002\u0010 \u001aE\u0010!\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010'H\u0007¢\u0006\u0002\u0010(\u001a\u0015\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010+\u001a\u0015\u0010,\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010-\u001a \u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\r\u00101\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012\u001a\r\u00102\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012\u001a\r\u00103\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012\u001a\r\u00104\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012\u001a\r\u00105\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0012¨\u00066"}, d2 = {"ValueBreakdownContent", "", "data", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;", "onShowInfoBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "onShowCustomBottomSheet", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/common/ComposeBottomSheetCollector$UIContent;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Divider", "(Landroidx/compose/runtime/Composer;I)V", "Title", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Title;", "loading", "", "(Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Title;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Entry", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Entry;", "(Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Entry;ZLandroidx/compose/runtime/Composer;I)V", HttpHeaders.LINK, "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Link;", "(Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$Link;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "LinkWithCustomUi", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi;", "(Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ValueBreakdownBottomSheet", "", "Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData$Item$LinkWithCustomUi$CustomValue;", "icon", "Lcom/moneyfarm/ds/HugeIcons;", "onClose", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/ds/HugeIcons;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Footer", "value", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Preview", "(Lcom/moneyfarm/sections/portfolio/common/ValueBreakdownData;Landroidx/compose/runtime/Composer;I)V", "valueBreakdownData", "withTimeFrames", "withFooter", "ValueBreakdownContentWithoutTimeFramesPreview", "ValueBreakdownContentWithoutTimeFramesWithFooterPreview", "ValueBreakdownContentWithTimeFramesPreview", "ValueBreakdownContentWithTimeFramesLoadingPreview", "ValueBreakdownBottomSheetPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ValueBreakdownContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Divider$lambda$14(int i, Composer composer, int i2) {
        Divider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Entry$lambda$27(ValueBreakdownData.Item.Entry entry, boolean z, int i, Composer composer, int i2) {
        Entry(entry, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Footer$lambda$44(String str, int i, Composer composer, int i2) {
        Footer(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Link$lambda$30(ValueBreakdownData.Item.Link link, Function2 function2, int i, Composer composer, int i2) {
        Link(link, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkWithCustomUi$lambda$37(ValueBreakdownData.Item.LinkWithCustomUi linkWithCustomUi, Function1 function1, int i, Composer composer, int i2) {
        LinkWithCustomUi(linkWithCustomUi, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$52(ValueBreakdownData valueBreakdownData, int i, Composer composer, int i2) {
        Preview(valueBreakdownData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Title$lambda$25(ValueBreakdownData.Item.Title title, boolean z, Function2 function2, int i, Composer composer, int i2) {
        Title(title, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownBottomSheet$lambda$43(String str, List list, HugeIcons hugeIcons, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        ValueBreakdownBottomSheet(str, list, hugeIcons, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownBottomSheetPreview$lambda$72(int i, Composer composer, int i2) {
        ValueBreakdownBottomSheetPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownContent$lambda$13(ValueBreakdownData valueBreakdownData, Function2 function2, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ValueBreakdownContent(valueBreakdownData, function2, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownContentWithTimeFramesLoadingPreview$lambda$71(int i, Composer composer, int i2) {
        ValueBreakdownContentWithTimeFramesLoadingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownContentWithTimeFramesPreview$lambda$70(int i, Composer composer, int i2) {
        ValueBreakdownContentWithTimeFramesPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownContentWithoutTimeFramesPreview$lambda$68(int i, Composer composer, int i2) {
        ValueBreakdownContentWithoutTimeFramesPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownContentWithoutTimeFramesWithFooterPreview$lambda$69(int i, Composer composer, int i2) {
        ValueBreakdownContentWithoutTimeFramesWithFooterPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ValueBreakdownContent(final ValueBreakdownData data, final Function2<? super String, ? super String, Unit> onShowInfoBottomSheet, final Function1<? super ComposeBottomSheetCollector.UIContent, Unit> onShowCustomBottomSheet, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onShowInfoBottomSheet, "onShowInfoBottomSheet");
        Intrinsics.checkNotNullParameter(onShowCustomBottomSheet, "onShowCustomBottomSheet");
        Composer startRestartGroup = composer.startRestartGroup(-1514292167);
        ComposerKt.sourceInformation(startRestartGroup, "C(ValueBreakdownContent)N(data,onShowInfoBottomSheet,onShowCustomBottomSheet,modifier)74@3562L21,73@3511L2455:ValueBreakdownContent.kt#ah8cpx");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onShowInfoBottomSheet) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onShowCustomBottomSheet) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1514292167, i3, -1, "com.moneyfarm.sections.portfolio.composables.ValueBreakdownContent (ValueBreakdownContent.kt:72)");
                }
                Modifier verticalScroll$default = ScrollKt.verticalScroll$default(modifier4, ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -262035619, "C79@3722L2163,76@3601L2284:ValueBreakdownContent.kt#ah8cpx");
                CardSimpleKt.CardSimple(PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(219524513, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ValueBreakdownContent$lambda$12$lambda$9;
                        ValueBreakdownContent$lambda$12$lambda$9 = ValueBreakdownContentKt.ValueBreakdownContent$lambda$12$lambda$9(ValueBreakdownData.this, onShowInfoBottomSheet, onShowCustomBottomSheet, (Composer) obj, ((Integer) obj2).intValue());
                        return ValueBreakdownContent$lambda$12$lambda$9;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3120, 4);
                String footer = data.getFooter();
                String str = footer;
                if (str == null || StringsKt.isBlank(str)) {
                    footer = null;
                }
                if (footer == null) {
                    startRestartGroup.startReplaceGroup(-259785920);
                } else {
                    startRestartGroup.startReplaceGroup(-259785919);
                    ComposerKt.sourceInformation(startRestartGroup, "*128@5948L10");
                    Footer(footer, startRestartGroup, 0);
                }
                startRestartGroup.endReplaceGroup();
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
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ValueBreakdownContent$lambda$13;
                        ValueBreakdownContent$lambda$13 = ValueBreakdownContentKt.ValueBreakdownContent$lambda$13(ValueBreakdownData.this, onShowInfoBottomSheet, onShowCustomBottomSheet, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ValueBreakdownContent$lambda$13;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownContent$lambda$12$lambda$9(ValueBreakdownData valueBreakdownData, Function2 function2, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C80@3736L2139:ValueBreakdownContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(219524513, i, -1, "com.moneyfarm.sections.portfolio.composables.ValueBreakdownContent.<anonymous>.<anonymous> (ValueBreakdownContent.kt:80)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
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
            ComposerKt.sourceInformationMarkerStart(composer, 1975145566, "C:ValueBreakdownContent.kt#ah8cpx");
            final TimeFramesData timeFramesData = valueBreakdownData.getTimeFramesData();
            if (timeFramesData == null) {
                composer.startReplaceGroup(1975143518);
            } else {
                composer.startReplaceGroup(1975143519);
                ComposerKt.sourceInformation(composer, "*90@4160L294,95@4489L615,86@3960L1166");
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null);
                ComposerKt.sourceInformationMarkerStart(composer, 946764811, "CC(remember):ValueBreakdownContent.kt#9igjgp");
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            ConstraintLayout ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$2$lambda$1;
                            ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$2$lambda$1 = ValueBreakdownContentKt.ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$2$lambda$1((Context) obj);
                            return ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$2$lambda$1;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                Function1 function12 = (Function1) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 946775660, "CC(remember):ValueBreakdownContent.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(timeFramesData);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4;
                            ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4 = ValueBreakdownContentKt.ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4(TimeFramesData.this, (ConstraintLayout) obj);
                            return ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                AndroidView_androidKt.AndroidView(function12, m1225paddingqDBjuR0$default, (Function1) rememberedValue2, composer, 6, 0);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(63753991);
            ComposerKt.sourceInformation(composer, "");
            int i2 = 0;
            for (Object obj : valueBreakdownData.getItems()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ValueBreakdownData.Item item = (ValueBreakdownData.Item) obj;
                if (item instanceof ValueBreakdownData.Item.Title) {
                    composer.startReplaceGroup(867669097);
                    ComposerKt.sourceInformation(composer, "116@5447L48");
                    if (i2 > 0) {
                        composer.startReplaceGroup(867709118);
                        ComposerKt.sourceInformation(composer, "113@5378L9");
                        Divider(composer, 0);
                    } else {
                        composer.startReplaceGroup(862404615);
                    }
                    composer.endReplaceGroup();
                    Title((ValueBreakdownData.Item.Title) item, valueBreakdownData.getLoading(), function2, composer, 0);
                    composer.endReplaceGroup();
                } else if (item instanceof ValueBreakdownData.Item.Entry) {
                    composer.startReplaceGroup(-664738444);
                    ComposerKt.sourceInformation(composer, "119@5583L25");
                    Entry((ValueBreakdownData.Item.Entry) item, valueBreakdownData.getLoading(), composer, 0);
                    composer.endReplaceGroup();
                } else if (item instanceof ValueBreakdownData.Item.Link) {
                    composer.startReplaceGroup(-664735684);
                    ComposerKt.sourceInformation(composer, "121@5669L33");
                    Link((ValueBreakdownData.Item.Link) item, function2, composer, 0);
                    composer.endReplaceGroup();
                } else {
                    if (!(item instanceof ValueBreakdownData.Item.LinkWithCustomUi)) {
                        composer.startReplaceGroup(-664749307);
                        composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer.startReplaceGroup(-664732310);
                    ComposerKt.sourceInformation(composer, "122@5774L47");
                    LinkWithCustomUi((ValueBreakdownData.Item.LinkWithCustomUi) item, function1, composer, 0);
                    composer.endReplaceGroup();
                    i2 = i3;
                }
                i2 = i3;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstraintLayout ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$2$lambda$1(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ConstraintLayout root = EntryPortfolioDetailLinearChartTimeFramesBinding.inflate(LayoutInflater.from(it), null, false).getRoot();
        root.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4(final TimeFramesData timeFramesData, ConstraintLayout it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntryPortfolioDetailLinearChartTimeFramesBinding bind = EntryPortfolioDetailLinearChartTimeFramesBinding.bind(it);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        PortfolioChartViewHolderCommons.INSTANCE.setup(bind, timeFramesData.getTimeFrames(), timeFramesData.getSelectedTimeFrame(), timeFramesData.getMinDateMillis(), timeFramesData.getMaxDateMillis(), new Function1() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4$lambda$3;
                ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4$lambda$3 = ValueBreakdownContentKt.ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4$lambda$3(TimeFramesData.this, (TimeFrame) obj);
                return ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4$lambda$3;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ValueBreakdownContent$lambda$12$lambda$9$lambda$8$lambda$6$lambda$5$lambda$4$lambda$3(TimeFramesData timeFramesData, TimeFrame item) {
        Intrinsics.checkNotNullParameter(item, "item");
        timeFramesData.getOnTimeFrameSelected().invoke(item);
        return Unit.INSTANCE;
    }

    private static final void Divider(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(299482357);
        ComposerKt.sourceInformation(startRestartGroup, "C(Divider)138@6183L6,134@6036L188:ValueBreakdownContent.kt#ah8cpx");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(299482357, i, -1, "com.moneyfarm.sections.portfolio.composables.Divider (ValueBreakdownContent.kt:133)");
            }
            DividerKt.m2371DivideroMI9zvI(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12586getLightest0d7_KjU(), 0.0f, 0.0f, startRestartGroup, 0, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Divider$lambda$14;
                    Divider$lambda$14 = ValueBreakdownContentKt.Divider$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return Divider$lambda$14;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Title(final ValueBreakdownData.Item.Title title, boolean z, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Modifier.Companion m687clickableoSLSa3U$default;
        int i3;
        int i4;
        Dp dp;
        final boolean z2 = z;
        Composer startRestartGroup = composer.startRestartGroup(-162405380);
        ComposerKt.sourceInformation(startRestartGroup, "C(Title)N(data,loading,onShowInfoBottomSheet)144@6385L2171:ValueBreakdownContent.kt#ah8cpx");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(title) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-162405380, i2, -1, "com.moneyfarm.sections.portfolio.composables.Title (ValueBreakdownContent.kt:143)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 932294278, "C148@6523L1649:ValueBreakdownContent.kt#ah8cpx");
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1599382798, "C151@6599L1172,184@7785L27,188@7889L13,189@7976L6,189@7924L65,191@8065L10,192@8123L6,186@7826L336:ValueBreakdownContent.kt#ah8cpx");
            final String info = title.getInfo();
            if (info == null) {
                startRestartGroup.startReplaceGroup(-1599380413);
                startRestartGroup.endReplaceGroup();
                m687clickableoSLSa3U$default = null;
            } else {
                startRestartGroup.startReplaceGroup(-1599380412);
                ComposerKt.sourceInformation(startRestartGroup, "*155@6759L103");
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 943618101, "CC(remember):ValueBreakdownContent.kt#9igjgp");
                boolean changed = ((i2 & 896) == 256) | ((i2 & 14) == 4) | startRestartGroup.changed(info);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit Title$lambda$24$lambda$21$lambda$17$lambda$16$lambda$15;
                            Title$lambda$24$lambda$21$lambda$17$lambda$16$lambda$15 = ValueBreakdownContentKt.Title$lambda$24$lambda$21$lambda$17$lambda$16$lambda$15(Function2.this, title, info);
                            return Title$lambda$24$lambda$21$lambda$17$lambda$16$lambda$15;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null);
                startRestartGroup.endReplaceGroup();
            }
            if (m687clickableoSLSa3U$default == null) {
                m687clickableoSLSa3U$default = Modifier.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m687clickableoSLSa3U$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor3);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2127277341, "C163@7039L10,164@7101L6,161@6951L193:ValueBreakdownContent.kt#ah8cpx");
            TextKt.m2626Text4IGK_g(title.getLabel(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), startRestartGroup, 0, 0, 65530);
            if (title.getInfo() == null) {
                startRestartGroup.startReplaceGroup(-2127064001);
                startRestartGroup.endReplaceGroup();
                i4 = i2;
                i3 = 0;
                dp = 0;
            } else {
                startRestartGroup.startReplaceGroup(-2127064000);
                ComposerKt.sourceInformation(startRestartGroup, "*168@7199L9,169@7229L510");
                SpacersKt.Spacer4(startRestartGroup, 0);
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), 1, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, m1223paddingVpY3zN4$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor4);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl4 = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl4, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                    m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                    m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                }
                Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -882410748, "C178@7658L6,174@7420L297:ValueBreakdownContent.kt#ah8cpx");
                i3 = 0;
                i4 = i2;
                dp = 0;
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(12)), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, startRestartGroup, HugeIcons.$stable | 432, 48);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Unit unit = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, i3);
            Modifier m12114privateModehXAe_Q4 = PrivateModeKt.m12114privateModehXAe_Q4(Modifier.INSTANCE, dp, startRestartGroup, 6, 1);
            CornerBasedShape small = MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getSmall();
            int i5 = i4 & b.p;
            String str = dp;
            TextKt.m2626Text4IGK_g(title.getValue(), MfShimmerKt.m12098mfShimmerFAJjwEA(m12114privateModehXAe_Q4, z2, 0L, small, 0L, null, null, startRestartGroup, i5, 58), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), startRestartGroup, 0, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String subtitle = title.getSubtitle();
            String str2 = subtitle;
            String str3 = (str2 == null || StringsKt.isBlank(str2)) ? str : subtitle;
            if (str3 == null) {
                startRestartGroup.startReplaceGroup(933935664);
                startRestartGroup.endReplaceGroup();
                z2 = z;
            } else {
                startRestartGroup.startReplaceGroup(933935665);
                ComposerKt.sourceInformation(startRestartGroup, "*198@8355L6,198@8303L65,200@8442L10,201@8499L6,197@8261L279");
                z2 = z;
                TextKt.m2626Text4IGK_g(str3, MfShimmerKt.m12098mfShimmerFAJjwEA(Modifier.INSTANCE, z2, 0L, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getSmall(), 0L, null, null, startRestartGroup, i5 | 6, 58), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, 0, 0, 65528);
                Unit unit3 = Unit.INSTANCE;
                startRestartGroup.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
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
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Title$lambda$25;
                    Title$lambda$25 = ValueBreakdownContentKt.Title$lambda$25(ValueBreakdownData.Item.Title.this, z2, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Title$lambda$25;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Title$lambda$24$lambda$21$lambda$17$lambda$16$lambda$15(Function2 function2, ValueBreakdownData.Item.Title title, String str) {
        function2.invoke(title.getLabel(), str);
        return Unit.INSTANCE;
    }

    private static final void Entry(final ValueBreakdownData.Item.Entry entry, final boolean z, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1749869406);
        ComposerKt.sourceInformation(startRestartGroup, "C(Entry)N(data,loading)209@8651L717:ValueBreakdownContent.kt#ah8cpx");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(entry) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1749869406, i2, -1, "com.moneyfarm.sections.portfolio.composables.Entry (ValueBreakdownContent.kt:208)");
            }
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 12, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1419162728, "C220@8961L10,221@9014L6,217@8845L202,226@9112L13,227@9195L6,227@9143L65,229@9276L10,230@9329L6,224@9057L305:ValueBreakdownContent.kt#ah8cpx");
            TextKt.m2626Text4IGK_g(entry.getLabel(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65528);
            TextKt.m2626Text4IGK_g(entry.getValue(), MfShimmerKt.m12098mfShimmerFAJjwEA(PrivateModeKt.m12114privateModehXAe_Q4(Modifier.INSTANCE, null, startRestartGroup, 6, 1), z, 0L, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getSmall(), 0L, null, null, startRestartGroup, i2 & b.p, 58), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65528);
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
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Entry$lambda$27;
                    Entry$lambda$27 = ValueBreakdownContentKt.Entry$lambda$27(ValueBreakdownData.Item.Entry.this, z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Entry$lambda$27;
                }
            });
        }
    }

    private static final void Link(final ValueBreakdownData.Item.Link link, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1073212864);
        ComposerKt.sourceInformation(startRestartGroup, "C(Link)N(data,onShowInfoBottomSheet)244@9715L61,237@9509L267:ValueBreakdownContent.kt#ah8cpx");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(link) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1073212864, i2, -1, "com.moneyfarm.sections.portfolio.composables.Link (ValueBreakdownContent.kt:236)");
            }
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 12, null);
            int i3 = i2;
            String label = link.getLabel();
            LinkSimpleStyle.Normal normal = LinkSimpleStyle.Normal.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -565400227, "CC(remember):ValueBreakdownContent.kt#9igjgp");
            boolean z = ((i3 & b.p) == 32) | ((i3 & 14) == 4);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit Link$lambda$29$lambda$28;
                        Link$lambda$29$lambda$28 = ValueBreakdownContentKt.Link$lambda$29$lambda$28(Function2.this, link);
                        return Link$lambda$29$lambda$28;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LinkSimpleKt.m12065LinkSimple64BRcE(label, m1225paddingqDBjuR0$default, 0, null, null, normal, null, false, (Function0) rememberedValue, startRestartGroup, LinkSimpleStyle.Normal.$stable << 15, 220);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Link$lambda$30;
                    Link$lambda$30 = ValueBreakdownContentKt.Link$lambda$30(ValueBreakdownData.Item.Link.this, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Link$lambda$30;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Link$lambda$29$lambda$28(Function2 function2, ValueBreakdownData.Item.Link link) {
        function2.invoke(link.getLabel(), link.getValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void LinkWithCustomUi(final ValueBreakdownData.Item.LinkWithCustomUi linkWithCustomUi, final Function1<? super ComposeBottomSheetCollector.UIContent, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1362326815);
        ComposerKt.sourceInformation(startRestartGroup, "C(LinkWithCustomUi)N(data,onShowInfoBottomSheet)251@9968L290,268@10469L52,261@10263L258:ValueBreakdownContent.kt#ah8cpx");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(linkWithCustomUi) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i3 = 1;
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1362326815, i2, -1, "com.moneyfarm.sections.portfolio.composables.LinkWithCustomUi (ValueBreakdownContent.kt:250)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -768949759, "CC(remember):ValueBreakdownContent.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new ComposeBottomSheetCollector.UIContent(null, ComposableLambdaKt.composableLambdaInstance(-966705267, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit LinkWithCustomUi$lambda$34$lambda$33;
                        LinkWithCustomUi$lambda$34$lambda$33 = ValueBreakdownContentKt.LinkWithCustomUi$lambda$34$lambda$33(ValueBreakdownData.Item.LinkWithCustomUi.this, function1, (Composer) obj, ((Integer) obj2).intValue());
                        return LinkWithCustomUi$lambda$34$lambda$33;
                    }
                }), i3, 0 == true ? 1 : 0);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final ComposeBottomSheetCollector.UIContent uIContent = (ComposeBottomSheetCollector.UIContent) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 12, null);
            int i4 = i2;
            String label = linkWithCustomUi.getLabel();
            LinkSimpleStyle.Normal normal = LinkSimpleStyle.Normal.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -768933965, "CC(remember):ValueBreakdownContent.kt#9igjgp");
            boolean z = (i4 & b.p) == 32;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LinkWithCustomUi$lambda$36$lambda$35;
                        LinkWithCustomUi$lambda$36$lambda$35 = ValueBreakdownContentKt.LinkWithCustomUi$lambda$36$lambda$35(Function1.this, uIContent);
                        return LinkWithCustomUi$lambda$36$lambda$35;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LinkSimpleKt.m12065LinkSimple64BRcE(label, m1225paddingqDBjuR0$default, 0, null, null, normal, null, false, (Function0) rememberedValue2, startRestartGroup, LinkSimpleStyle.Normal.$stable << 15, 220);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LinkWithCustomUi$lambda$37;
                    LinkWithCustomUi$lambda$37 = ValueBreakdownContentKt.LinkWithCustomUi$lambda$37(ValueBreakdownData.Item.LinkWithCustomUi.this, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LinkWithCustomUi$lambda$37;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkWithCustomUi$lambda$34$lambda$33(ValueBreakdownData.Item.LinkWithCustomUi linkWithCustomUi, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C257@10197L31,253@10039L203:ValueBreakdownContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-966705267, i, -1, "com.moneyfarm.sections.portfolio.composables.LinkWithCustomUi.<anonymous>.<anonymous> (ValueBreakdownContent.kt:253)");
            }
            String label = linkWithCustomUi.getLabel();
            List<ValueBreakdownData.Item.LinkWithCustomUi.CustomValue> value = linkWithCustomUi.getValue();
            HugeIcons icon = linkWithCustomUi.getIcon();
            ComposerKt.sourceInformationMarkerStart(composer, -1290820116, "CC(remember):ValueBreakdownContent.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LinkWithCustomUi$lambda$34$lambda$33$lambda$32$lambda$31;
                        LinkWithCustomUi$lambda$34$lambda$33$lambda$32$lambda$31 = ValueBreakdownContentKt.LinkWithCustomUi$lambda$34$lambda$33$lambda$32$lambda$31(Function1.this);
                        return LinkWithCustomUi$lambda$34$lambda$33$lambda$32$lambda$31;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ValueBreakdownBottomSheet(label, value, icon, null, (Function0) rememberedValue, composer, HugeIcons.$stable << 6, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkWithCustomUi$lambda$34$lambda$33$lambda$32$lambda$31(Function1 function1) {
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkWithCustomUi$lambda$36$lambda$35(Function1 function1, ComposeBottomSheetCollector.UIContent uIContent) {
        function1.invoke(uIContent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ValueBreakdownBottomSheet(final String title, final List<? extends ValueBreakdownData.Item.LinkWithCustomUi.CustomValue> data, final HugeIcons icon, Modifier modifier, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function0<Unit> function02;
        final Modifier modifier3;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Function0<Unit> function04;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer startRestartGroup = composer.startRestartGroup(-1013700675);
        ComposerKt.sourceInformation(startRestartGroup, "C(ValueBreakdownBottomSheet)N(title,data,icon,modifier,onClose)274@10718L2,276@10835L39,274@10724L2193:ValueBreakdownContent.kt#ah8cpx");
        int i4 = (i & 6) == 0 ? (startRestartGroup.changed(title) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(data) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? startRestartGroup.changed(icon) : startRestartGroup.changedInstance(icon) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            i3 = i2 & 16;
            if (i3 == 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                function02 = function0;
                i4 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
                if (!startRestartGroup.shouldExecute((i4 & 9363) != 9362, i4 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    function03 = function02;
                } else {
                    Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    if (i3 != 0) {
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 791233695, "CC(remember):ValueBreakdownContent.kt#9igjgp");
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit unit;
                                    unit = Unit.INSTANCE;
                                    return unit;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        function04 = (Function0) rememberedValue;
                    } else {
                        function04 = function02;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1013700675, i4, -1, "com.moneyfarm.sections.portfolio.composables.ValueBreakdownBottomSheet (ValueBreakdownContent.kt:274)");
                    }
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                    Modifier nestedScroll$default = NestedScrollModifierKt.nestedScroll$default(companion, NestedScrollInteropConnectionKt.rememberNestedScrollInteropConnection(null, startRestartGroup, 0, 1), null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, nestedScroll$default);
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1211195699, "C281@10972L6,282@11049L6,278@10884L209,287@11232L21,284@11098L1610,320@12713L202:ValueBreakdownContent.kt#ah8cpx");
                    int i6 = i4;
                    UniconKt.m12228UniconWithRoundBGlqbfp2Q(icon, null, null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, startRestartGroup, HugeIcons.$stable | 48 | ((i6 >> 6) & 14), 212);
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                    Modifier weight = columnScopeInstance.weight(ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null), 1.0f, false);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor2);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -938319526, "C290@11337L10,290@11375L6,290@11302L99:ValueBreakdownContent.kt#ah8cpx");
                    TextKt.m2626Text4IGK_g(title, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, i6 & 14, 0, 65530);
                    startRestartGroup = startRestartGroup;
                    startRestartGroup.startReplaceGroup(939566456);
                    ComposerKt.sourceInformation(startRestartGroup, "");
                    for (ValueBreakdownData.Item.LinkWithCustomUi.CustomValue customValue : data) {
                        if (customValue instanceof ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.InviteFriend) {
                            startRestartGroup.startReplaceGroup(1373175420);
                            ComposerKt.sourceInformation(startRestartGroup, "294@11586L7,295@11637L7,296@11665L620");
                            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localContext);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume2 = startRestartGroup.consume(localSmithers);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.InviteFriend inviteFriend = (ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.InviteFriend) customValue;
                            ActionCardKt.ActionCard(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), new ActionCardInteraction.Link(inviteFriend.getCtaLabel(), inviteFriend.getCtaClick()), new ActionCardImage.Right(Illustration.Url.m11305boximpl(Illustration.Url.m11306constructorimpl(ImageModel.INSTANCE.m21346cdnImageFfBw0HY((Context) consume, (SmithersContext) consume2, inviteFriend.m20292getImageKeyJxLJQgU()))), false), new ActionCardTitle.Medium(inviteFriend.getTitle(), false, 2, null), inviteFriend.getBody(), null, null, null, ActionCardStyle.Secondary.INSTANCE, startRestartGroup, 100663302, 224);
                            startRestartGroup.endReplaceGroup();
                        } else {
                            if (!(customValue instanceof ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.Markdown)) {
                                startRestartGroup.startReplaceGroup(875577263);
                                startRestartGroup.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                            }
                            startRestartGroup.startReplaceGroup(1374005817);
                            ComposerKt.sourceInformation(startRestartGroup, "311@12411L249");
                            Composer composer2 = startRestartGroup;
                            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(((ValueBreakdownData.Item.LinkWithCustomUi.CustomValue.Markdown) customValue).getText(), null, null, R.style.Body1, R.color.TextParagraphRegular, 0, 0, composer2, 0, 102);
                            startRestartGroup = composer2;
                            startRestartGroup.endReplaceGroup();
                        }
                    }
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Function0<Unit> function05 = function04;
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function05, startRestartGroup, (ButtonSimpleStyle.Secondary.$stable << 6) | 48 | ((i6 << 12) & 234881024), 248);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function03 = function05;
                    modifier3 = modifier4;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ValueBreakdownBottomSheet$lambda$43;
                            ValueBreakdownBottomSheet$lambda$43 = ValueBreakdownContentKt.ValueBreakdownBottomSheet$lambda$43(title, data, icon, modifier3, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return ValueBreakdownBottomSheet$lambda$43;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i4 & 9363) != 9362, i4 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i3 = i2 & 16;
        if (i3 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i4 & 9363) != 9362, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final void Footer(final String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(1682717960);
        ComposerKt.sourceInformation(startRestartGroup, "C(Footer)N(value)339@13247L10,340@13298L6,330@12971L356:ValueBreakdownContent.kt#ah8cpx");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1682717960, i2, -1, "com.moneyfarm.sections.portfolio.composables.Footer (ValueBreakdownContent.kt:329)");
            }
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), composer2, i2 & 14, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Footer$lambda$44;
                    Footer$lambda$44 = ValueBreakdownContentKt.Footer$lambda$44(str, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Footer$lambda$44;
                }
            });
        }
    }

    public static final void Preview(final ValueBreakdownData data, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(-1003767104);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(data)346@13411L332,346@13396L347:ValueBreakdownContent.kt#ah8cpx");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1003767104, i2, -1, "com.moneyfarm.sections.portfolio.composables.Preview (ValueBreakdownContent.kt:345)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-868146884, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$51;
                    Preview$lambda$51 = ValueBreakdownContentKt.Preview$lambda$51(ValueBreakdownData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$51;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$52;
                    Preview$lambda$52 = ValueBreakdownContentKt.Preview$lambda$52(ValueBreakdownData.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$52;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$51(final ValueBreakdownData valueBreakdownData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C347@13437L300,347@13421L316:ValueBreakdownContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-868146884, i, -1, "com.moneyfarm.sections.portfolio.composables.Preview.<anonymous> (ValueBreakdownContent.kt:347)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1165051932, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$51$lambda$50;
                    Preview$lambda$51$lambda$50 = ValueBreakdownContentKt.Preview$lambda$51$lambda$50(ValueBreakdownData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$51$lambda$50;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$51$lambda$50(final ValueBreakdownData valueBreakdownData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C348@13459L268,348@13451L276:ValueBreakdownContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1165051932, i, -1, "com.moneyfarm.sections.portfolio.composables.Preview.<anonymous>.<anonymous> (ValueBreakdownContent.kt:348)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1515080360, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$51$lambda$50$lambda$49;
                    Preview$lambda$51$lambda$50$lambda$49 = ValueBreakdownContentKt.Preview$lambda$51$lambda$50$lambda$49(ValueBreakdownData.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$51$lambda$50$lambda$49;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$51$lambda$50$lambda$49(ValueBreakdownData valueBreakdownData, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C352@13633L11,353@13692L3,349@13477L236:ValueBreakdownContent.kt#ah8cpx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1515080360, i, -1, "com.moneyfarm.sections.portfolio.composables.Preview.<anonymous>.<anonymous>.<anonymous> (ValueBreakdownContent.kt:349)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1692963, "CC(remember):ValueBreakdownContent.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Preview$lambda$51$lambda$50$lambda$49$lambda$46$lambda$45;
                        Preview$lambda$51$lambda$50$lambda$49$lambda$46$lambda$45 = ValueBreakdownContentKt.Preview$lambda$51$lambda$50$lambda$49$lambda$46$lambda$45((String) obj, (String) obj2);
                        return Preview$lambda$51$lambda$50$lambda$49$lambda$46$lambda$45;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1694843, "CC(remember):ValueBreakdownContent.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Preview$lambda$51$lambda$50$lambda$49$lambda$48$lambda$47;
                        Preview$lambda$51$lambda$50$lambda$49$lambda$48$lambda$47 = ValueBreakdownContentKt.Preview$lambda$51$lambda$50$lambda$49$lambda$48$lambda$47((ComposeBottomSheetCollector.UIContent) obj);
                        return Preview$lambda$51$lambda$50$lambda$49$lambda$48$lambda$47;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ValueBreakdownContent(valueBreakdownData, function2, (Function1) rememberedValue2, fillMaxWidth$default, composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$51$lambda$50$lambda$49$lambda$46$lambda$45(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$51$lambda$50$lambda$49$lambda$48$lambda$47(ComposeBottomSheetCollector.UIContent uIContent) {
        return Unit.INSTANCE;
    }

    public static final ValueBreakdownData valueBreakdownData(boolean z, boolean z2, boolean z3) {
        List createListBuilder = CollectionsKt.createListBuilder();
        createListBuilder.add(new ValueBreakdownData.Item.Title("Initial market value", "£5,123.45", "6 apr 2025", null, 8, null));
        createListBuilder.add(new ValueBreakdownData.Item.Title("Cash flow", "£2,345.67", null, "", 4, null));
        createListBuilder.add(new ValueBreakdownData.Item.Entry("Deposits", "£3,345.67"));
        createListBuilder.add(new ValueBreakdownData.Item.Entry("Cash withdrawals", "£1,000.00"));
        createListBuilder.add(new ValueBreakdownData.Item.Link("How do my decisions affect my returns?", ""));
        createListBuilder.add(new ValueBreakdownData.Item.Title("Market value", "£3,000.00", null, "", 4, null));
        createListBuilder.add(new ValueBreakdownData.Item.Entry("Market impact", "£1500.00"));
        createListBuilder.add(new ValueBreakdownData.Item.Entry("Dividends/Coupons", "£1,000.00"));
        createListBuilder.add(new ValueBreakdownData.Item.Title("Fees and Taxes", "£500.00", null, "", 4, null));
        createListBuilder.addAll(CollectionsKt.listOf(new ValueBreakdownData.Item.Entry("Management fees", "£50.00")));
        createListBuilder.add(new ValueBreakdownData.Item.Link("How do these expenses affect my returns?", ""));
        createListBuilder.add(new ValueBreakdownData.Item.Title("Final market value", "£3,456.78", "6 may 2025", null, 8, null));
        Unit unit = Unit.INSTANCE;
        List build = CollectionsKt.build(createListBuilder);
        String str = z2 ? "Note: Interest rates are calculated once per day. Any changes to your daily balance will be reflected in your interest day the next day" : null;
        TimeFramesData timeFramesData = new TimeFramesData(PortfolioDetailViewModel.INSTANCE.getSUPPORTED_TIME_FRAMES(), TimeFrame.Preset.ALL, "25 jul 2017 - 6 may 2025", 0L, 100L, new Function1() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit valueBreakdownData$lambda$66;
                valueBreakdownData$lambda$66 = ValueBreakdownContentKt.valueBreakdownData$lambda$66((TimeFrame) obj);
                return valueBreakdownData$lambda$66;
            }
        });
        if (!z) {
            timeFramesData = null;
        }
        return new ValueBreakdownData("", "Value breakdown", build, str, timeFramesData, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit valueBreakdownData$lambda$66(TimeFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void ValueBreakdownContentWithoutTimeFramesPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1828329304);
        ComposerKt.sourceInformation(startRestartGroup, "C(ValueBreakdownContentWithoutTimeFramesPreview)438@16475L95:ValueBreakdownContent.kt#ah8cpx");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1828329304, i, -1, "com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentWithoutTimeFramesPreview (ValueBreakdownContent.kt:437)");
            }
            Preview(valueBreakdownData(false, false, false), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ValueBreakdownContentWithoutTimeFramesPreview$lambda$68;
                    ValueBreakdownContentWithoutTimeFramesPreview$lambda$68 = ValueBreakdownContentKt.ValueBreakdownContentWithoutTimeFramesPreview$lambda$68(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ValueBreakdownContentWithoutTimeFramesPreview$lambda$68;
                }
            });
        }
    }

    public static final void ValueBreakdownContentWithoutTimeFramesWithFooterPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1232107001);
        ComposerKt.sourceInformation(startRestartGroup, "C(ValueBreakdownContentWithoutTimeFramesWithFooterPreview)445@16803L94:ValueBreakdownContent.kt#ah8cpx");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1232107001, i, -1, "com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentWithoutTimeFramesWithFooterPreview (ValueBreakdownContent.kt:444)");
            }
            Preview(valueBreakdownData(false, true, false), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ValueBreakdownContentWithoutTimeFramesWithFooterPreview$lambda$69;
                    ValueBreakdownContentWithoutTimeFramesWithFooterPreview$lambda$69 = ValueBreakdownContentKt.ValueBreakdownContentWithoutTimeFramesWithFooterPreview$lambda$69(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ValueBreakdownContentWithoutTimeFramesWithFooterPreview$lambda$69;
                }
            });
        }
    }

    public static final void ValueBreakdownContentWithTimeFramesPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-353877780);
        ComposerKt.sourceInformation(startRestartGroup, "C(ValueBreakdownContentWithTimeFramesPreview)452@17117L94:ValueBreakdownContent.kt#ah8cpx");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-353877780, i, -1, "com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentWithTimeFramesPreview (ValueBreakdownContent.kt:451)");
            }
            Preview(valueBreakdownData(true, false, false), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ValueBreakdownContentWithTimeFramesPreview$lambda$70;
                    ValueBreakdownContentWithTimeFramesPreview$lambda$70 = ValueBreakdownContentKt.ValueBreakdownContentWithTimeFramesPreview$lambda$70(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ValueBreakdownContentWithTimeFramesPreview$lambda$70;
                }
            });
        }
    }

    public static final void ValueBreakdownContentWithTimeFramesLoadingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2038811616);
        ComposerKt.sourceInformation(startRestartGroup, "C(ValueBreakdownContentWithTimeFramesLoadingPreview)459@17438L93:ValueBreakdownContent.kt#ah8cpx");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2038811616, i, -1, "com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentWithTimeFramesLoadingPreview (ValueBreakdownContent.kt:458)");
            }
            Preview(valueBreakdownData(true, false, true), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ValueBreakdownContentWithTimeFramesLoadingPreview$lambda$71;
                    ValueBreakdownContentWithTimeFramesLoadingPreview$lambda$71 = ValueBreakdownContentKt.ValueBreakdownContentWithTimeFramesLoadingPreview$lambda$71(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ValueBreakdownContentWithTimeFramesLoadingPreview$lambda$71;
                }
            });
        }
    }

    public static final void ValueBreakdownBottomSheetPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-586412466);
        ComposerKt.sourceInformation(startRestartGroup, "C(ValueBreakdownBottomSheetPreview)466@17741L1662:ValueBreakdownContent.kt#ah8cpx");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-586412466, i, -1, "com.moneyfarm.sections.portfolio.composables.ValueBreakdownBottomSheetPreview (ValueBreakdownContent.kt:465)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$ValueBreakdownContentKt.INSTANCE.m20300getLambda$1941330862$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.composables.ValueBreakdownContentKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ValueBreakdownBottomSheetPreview$lambda$72;
                    ValueBreakdownBottomSheetPreview$lambda$72 = ValueBreakdownContentKt.ValueBreakdownBottomSheetPreview$lambda$72(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ValueBreakdownBottomSheetPreview$lambda$72;
                }
            });
        }
    }
}
