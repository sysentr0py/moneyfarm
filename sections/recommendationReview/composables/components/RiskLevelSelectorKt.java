package com.moneyfarm.sections.recommendationReview.composables.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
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

/* compiled from: RiskLevelSelector.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aw\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\u0010\u0006\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u00060\u0001j\u0002`\t\u0012\u0004\u0012\u00020\n0\b0\u00072\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\t0\u00072\n\u0010\f\u001a\u00060\u0001j\u0002`\t2\n\u0010\r\u001a\u00060\u0001j\u0002`\t2\u0016\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0001j\u0002`\t\u0012\u0004\u0012\u00020\u00030\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001aq\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0012\u001a\u0012\u0012\b\u0012\u00060\u0001j\u0002`\t\u0012\u0004\u0012\u00020\n0\b2\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\t0\u00072\n\u0010\f\u001a\u00060\u0001j\u0002`\t2\n\u0010\r\u001a\u00060\u0001j\u0002`\t2\u0016\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0001j\u0002`\t\u0012\u0004\u0012\u00020\u00030\u000fH\u0003¢\u0006\u0002\u0010\u0013\u001a \u0010\u0014\u001a\u00020\u00032\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0002\b\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u0019\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u001a\u001a\r\u0010\u001b\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u001a*\n\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006\u001c"}, d2 = {"RiskLevel", "", "RiskLevelSelector", "", "modifier", "Landroidx/compose/ui/Modifier;", "levels", "", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/recommendationReview/composables/components/RiskLevel;", "", "suggested", "recommended", "selected", "onItemClick", "Lkotlin/Function1;", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "RiskLevelSelectorItem", "level", "(Landroidx/compose/ui/Modifier;Lkotlin/Pair;Ljava/util/List;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DefaultContent", "(Landroidx/compose/runtime/Composer;I)V", "DefaultPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RiskLevelSelectorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DefaultContent$lambda$14(int i, Composer composer, int i2) {
        DefaultContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DefaultPreview$lambda$15(int i, Composer composer, int i2) {
        DefaultPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$10(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevelSelector$lambda$2(Modifier modifier, List list, List list2, int i, int i2, Function1 function1, int i3, int i4, Composer composer, int i5) {
        RiskLevelSelector(modifier, list, list2, i, i2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevelSelectorItem$lambda$6(Modifier modifier, Pair pair, List list, int i, int i2, Function1 function1, int i3, int i4, Composer composer, int i5) {
        RiskLevelSelectorItem(modifier, pair, list, i, i2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    public static final void RiskLevelSelector(Modifier modifier, final List<Pair<Integer, String>> levels, final List<Integer> list, final int i, final int i2, final Function1<? super Integer, Unit> function1, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        int i6;
        int i7;
        final Modifier modifier3;
        List<Integer> suggested = list;
        Function1<? super Integer, Unit> onItemClick = function1;
        Intrinsics.checkNotNullParameter(levels, "levels");
        Intrinsics.checkNotNullParameter(suggested, "suggested");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Composer startRestartGroup = composer.startRestartGroup(1301078740);
        ComposerKt.sourceInformation(startRestartGroup, "C(RiskLevelSelector)N(modifier,levels,suggested,recommended,selected,onItemClick)36@1927L468:RiskLevelSelector.kt#c2yee8");
        int i8 = i4 & 1;
        if (i8 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= startRestartGroup.changedInstance(levels) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= startRestartGroup.changedInstance(suggested) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 = i;
            i5 |= startRestartGroup.changed(i6) ? 2048 : 1024;
        } else {
            i6 = i;
        }
        if ((i3 & 24576) == 0) {
            i7 = i2;
            i5 |= startRestartGroup.changed(i7) ? 16384 : 8192;
        } else {
            i7 = i2;
        }
        if ((196608 & i3) == 0) {
            i5 |= startRestartGroup.changedInstance(onItemClick) ? 131072 : 65536;
        }
        int i9 = i5;
        if (!startRestartGroup.shouldExecute((74899 & i9) != 74898, i9 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i8 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1301078740, i9, -1, "com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelector (RiskLevelSelector.kt:35)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), startRestartGroup, 0);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 105465359, "C:RiskLevelSelector.kt#c2yee8");
            startRestartGroup.startReplaceGroup(-273692339);
            ComposerKt.sourceInformation(startRestartGroup, "*41@2103L276");
            Iterator<T> it = levels.iterator();
            while (it.hasNext()) {
                RiskLevelSelectorItem(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), (Pair) it.next(), suggested, i6, i7, onItemClick, startRestartGroup, 524160 & i9, 0);
                suggested = list;
                i6 = i;
                i7 = i2;
                onItemClick = function1;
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
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RiskLevelSelector$lambda$2;
                    RiskLevelSelector$lambda$2 = RiskLevelSelectorKt.RiskLevelSelector$lambda$2(Modifier.this, levels, list, i, i2, function1, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    return RiskLevelSelector$lambda$2;
                }
            });
        }
    }

    private static final void RiskLevelSelectorItem(Modifier modifier, final Pair<Integer, String> pair, final List<Integer> list, final int i, final int i2, final Function1<? super Integer, Unit> function1, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        Composer composer2;
        final Modifier modifier3;
        Style style;
        Pair pair2;
        Composer startRestartGroup = composer.startRestartGroup(-34758651);
        ComposerKt.sourceInformation(startRestartGroup, "C(RiskLevelSelectorItem)N(modifier,level,suggested,recommended,selected,onItemClick)81@3288L6,82@3332L17,85@3476L6,101@3969L10,102@4006L11,79@3221L802:RiskLevelSelector.kt#c2yee8");
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= startRestartGroup.changed(pair) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= startRestartGroup.changedInstance(list) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= startRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= startRestartGroup.changed(i2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= startRestartGroup.changedInstance(function1) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i5) != 74898, i5 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i6 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-34758651, i5, -1, "com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorItem (RiskLevelSelector.kt:61)");
            }
            boolean z = pair.getFirst().intValue() == i2;
            if (!list.isEmpty()) {
                if (pair.getFirst().intValue() == i) {
                    style = Style.Recommended;
                } else if (list.contains(pair.getFirst())) {
                    style = Style.Suggested;
                } else {
                    style = pair.getFirst().intValue() > ((Number) CollectionsKt.last((List) list)).intValue() ? Style.Disabled : Style.Default;
                }
            } else {
                style = Style.Disabled;
            }
            if (z) {
                startRestartGroup.startReplaceGroup(-407190668);
                ComposerKt.sourceInformation(startRestartGroup, "74@3090L6");
                pair2 = TuplesKt.to(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU()), Dp.m8846boximpl(Dp.m8848constructorimpl(2)));
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-407112362);
                ComposerKt.sourceInformation(startRestartGroup, "76@3169L6");
                pair2 = TuplesKt.to(Color.m6094boximpl(MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU()), Dp.m8846boximpl(Dp.m8848constructorimpl(1)));
                startRestartGroup.endReplaceGroup();
            }
            long m6114unboximpl = ((Color) pair2.component1()).m6114unboximpl();
            float m8862unboximpl = ((Dp) pair2.component2()).m8862unboximpl();
            startRestartGroup.startReplaceGroup(956710804);
            ComposerKt.sourceInformation(startRestartGroup, "");
            Modifier border = BorderKt.border(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(companion, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getSmall()), style.getBackgroundColor().invoke(startRestartGroup, 0).m6114unboximpl(), null, 2, null), BorderStrokeKt.m676BorderStrokecXLIe8U(m8862unboximpl, m6114unboximpl), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getSmall());
            if (style != Style.Disabled) {
                startRestartGroup.startReplaceGroup(2015930841);
                ComposerKt.sourceInformation(startRestartGroup, "90@3637L80");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2143242139, "CC(remember):RiskLevelSelector.kt#9igjgp");
                boolean z2 = ((458752 & i5) == 131072) | ((i5 & b.p) == 32);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit RiskLevelSelectorItem$lambda$5$lambda$4$lambda$3;
                            RiskLevelSelectorItem$lambda$5$lambda$4$lambda$3 = RiskLevelSelectorKt.RiskLevelSelectorItem$lambda$5$lambda$4$lambda$3(Function1.this, pair);
                            return RiskLevelSelectorItem$lambda$5$lambda$4$lambda$3;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                border = ClickableKt.m687clickableoSLSa3U$default(border, false, null, null, null, (Function0) rememberedValue, 15, null);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(2016120685);
                startRestartGroup.endReplaceGroup();
            }
            startRestartGroup.endReplaceGroup();
            Modifier modifier4 = companion;
            composer2 = startRestartGroup;
            TextKt.m2626Text4IGK_g(pair.getSecond(), PaddingKt.m1223paddingVpY3zN4$default(border, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 1, null), style.getTextColor().invoke(startRestartGroup, 0).m6114unboximpl(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), composer2, 0, 0, 65016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RiskLevelSelectorItem$lambda$6;
                    RiskLevelSelectorItem$lambda$6 = RiskLevelSelectorKt.RiskLevelSelectorItem$lambda$6(Modifier.this, pair, list, i, i2, function1, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    return RiskLevelSelectorItem$lambda$6;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RiskLevelSelectorItem$lambda$5$lambda$4$lambda$3(Function1 function1, Pair pair) {
        function1.invoke(pair.getFirst());
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(742051205);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)108@4113L140,108@4098L155:RiskLevelSelector.kt#c2yee8");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(742051205, i2, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Preview (RiskLevelSelector.kt:107)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1741913481, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$9;
                    Preview$lambda$9 = RiskLevelSelectorKt.Preview$lambda$9(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$9;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$10;
                    Preview$lambda$10 = RiskLevelSelectorKt.Preview$lambda$10(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$9(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C109@4131L116,109@4123L124:RiskLevelSelector.kt#c2yee8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1741913481, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Preview.<anonymous> (RiskLevelSelector.kt:109)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1922399173, true, new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$9$lambda$8;
                    Preview$lambda$9$lambda$8 = RiskLevelSelectorKt.Preview$lambda$9$lambda$8(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$9$lambda$8(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C110@4145L92:RiskLevelSelector.kt#c2yee8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1922399173, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Preview.<anonymous>.<anonymous> (RiskLevelSelector.kt:110)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2009346043, "C111@4214L9:RiskLevelSelector.kt#c2yee8");
            function2.invoke(composer, 0);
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

    public static final void DefaultContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1482890666);
        ComposerKt.sourceInformation(startRestartGroup, "C(DefaultContent)124@4465L2,119@4311L156:RiskLevelSelector.kt#c2yee8");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1482890666, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.DefaultContent (RiskLevelSelector.kt:119)");
            }
            List listOf = CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3, 4, 5, 6, 7});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOf, 10));
            Iterator it = listOf.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                arrayList.add(TuplesKt.to(Integer.valueOf(intValue), String.valueOf(intValue)));
            }
            ArrayList arrayList2 = arrayList;
            List listOf2 = CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 4});
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -871205588, "CC(remember):RiskLevelSelector.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit DefaultContent$lambda$13$lambda$12;
                        DefaultContent$lambda$13$lambda$12 = RiskLevelSelectorKt.DefaultContent$lambda$13$lambda$12(((Integer) obj).intValue());
                        return DefaultContent$lambda$13$lambda$12;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            RiskLevelSelector(null, arrayList2, listOf2, 3, 1, (Function1) rememberedValue, startRestartGroup, 224640, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DefaultContent$lambda$14;
                    DefaultContent$lambda$14 = RiskLevelSelectorKt.DefaultContent$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DefaultContent$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DefaultContent$lambda$13$lambda$12(int i) {
        return Unit.INSTANCE;
    }

    public static final void DefaultPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-444540037);
        ComposerKt.sourceInformation(startRestartGroup, "C(DefaultPreview)130@4627L40:RiskLevelSelector.kt#c2yee8");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-444540037, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.DefaultPreview (RiskLevelSelector.kt:129)");
            }
            Preview(ComposableSingletons$RiskLevelSelectorKt.INSTANCE.m20768getLambda$1734851112$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.RiskLevelSelectorKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DefaultPreview$lambda$15;
                    DefaultPreview$lambda$15 = RiskLevelSelectorKt.DefaultPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return DefaultPreview$lambda$15;
                }
            });
        }
    }
}
