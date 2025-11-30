package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.composables.models.LinkSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureListItem.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\n\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b\u001a%\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u000e\u001a5\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0003¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b¨\u0006\u0016"}, d2 = {"FeatureItemRow", "", "content", "Lcom/moneyfarm/ds/composables/FeatureItem;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/ds/composables/FeatureItem;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FeatureItem_preview", "(Landroidx/compose/runtime/Composer;I)V", "FeatureItem_ctaLink_preview", "FeatureItem_ctaButton_preview", "FeatureItemsCard", "items", "", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FeatureItemsCardImpl", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "FeatureItemsCard_preview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FeatureListItemKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItemRow$lambda$2(FeatureItem featureItem, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FeatureItemRow(featureItem, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem_ctaButton_preview$lambda$15(int i, Composer composer, int i2) {
        FeatureItem_ctaButton_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem_ctaLink_preview$lambda$10(int i, Composer composer, int i2) {
        FeatureItem_ctaLink_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem_preview$lambda$5(int i, Composer composer, int i2) {
        FeatureItem_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItemsCard$lambda$18(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FeatureItemsCard(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItemsCardImpl$lambda$21(Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        FeatureItemsCardImpl(modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItemsCard_preview$lambda$24(int i, Composer composer, int i2) {
        FeatureItemsCard_preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FeatureItemRow(final FeatureItem content, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1654794236);
        ComposerKt.sourceInformation(startRestartGroup, "C(FeatureItemRow)N(content,modifier)28@1191L1060:FeatureListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = i | (startRestartGroup.changed(content) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1654794236, i3, -1, "com.moneyfarm.ds.composables.FeatureItemRow (FeatureListItem.kt:27)");
                }
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 956642018, "C36@1460L6,37@1541L6,33@1324L265,39@1598L10,40@1617L628:FeatureListItem.kt#o4hur0");
                Modifier modifier3 = companion;
                UniconKt.m12228UniconWithRoundBGlqbfp2Q(content.getIcon(), null, null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU(), false, 0, startRestartGroup, 48, 212);
                SpacersKt.Spacer16(startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion2);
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
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -944003728, "C44@1758L10,45@1816L6,41@1638L217,47@1868L9,51@2016L10,52@2073L6,48@1890L220:FeatureListItem.kt#o4hur0");
                TextKt.m2626Text4IGK_g(content.getTitle(), (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel2(), startRestartGroup, 48, 0, 65528);
                SpacersKt.Spacer4(startRestartGroup, 0);
                TextKt.m2626Text4IGK_g(content.getDescription(), (Modifier) Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getBody2(), startRestartGroup, 48, 0, 65528);
                startRestartGroup = startRestartGroup;
                if (content.getCta() == null) {
                    startRestartGroup.startReplaceGroup(-945648124);
                } else {
                    startRestartGroup.startReplaceGroup(-943513619);
                    ComposerKt.sourceInformation(startRestartGroup, "55@2166L9,56@2192L29");
                    SpacersKt.Spacer4(startRestartGroup, 0);
                    GenericCtaKt.GenericCta(content.getCta(), null, startRestartGroup, 0, 2);
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FeatureItemRow$lambda$2;
                        FeatureItemRow$lambda$2 = FeatureListItemKt.FeatureItemRow$lambda$2(FeatureItem.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return FeatureItemRow$lambda$2;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void FeatureItem_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(39572997);
        ComposerKt.sourceInformation(startRestartGroup, "C(FeatureItem_preview)74@2515L132,74@2500L147:FeatureListItem.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(39572997, i, -1, "com.moneyfarm.ds.composables.FeatureItem_preview (FeatureListItem.kt:67)");
            }
            final FeatureItem featureItem = new FeatureItem(HugeIcons.INSTANCE.getIcon("abacus"), "Title", "Description", null, 8, null);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1333621119, true, new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItem_preview$lambda$4;
                    FeatureItem_preview$lambda$4 = FeatureListItemKt.FeatureItem_preview$lambda$4(FeatureItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItem_preview$lambda$4;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItem_preview$lambda$5;
                    FeatureItem_preview$lambda$5 = FeatureListItemKt.FeatureItem_preview$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItem_preview$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem_preview$lambda$4(final FeatureItem featureItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@2533L108,75@2525L116:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1333621119, i, -1, "com.moneyfarm.ds.composables.FeatureItem_preview.<anonymous> (FeatureListItem.kt:75)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-249991227, true, new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItem_preview$lambda$4$lambda$3;
                    FeatureItem_preview$lambda$4$lambda$3 = FeatureListItemKt.FeatureItem_preview$lambda$4$lambda$3(FeatureItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItem_preview$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem_preview$lambda$4$lambda$3(FeatureItem featureItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@2547L84:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-249991227, i, -1, "com.moneyfarm.ds.composables.FeatureItem_preview.<anonymous>.<anonymous> (FeatureListItem.kt:76)");
            }
            FeatureItemRow(featureItem, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void FeatureItem_ctaLink_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1666049466);
        ComposerKt.sourceInformation(startRestartGroup, "C(FeatureItem_ctaLink_preview)91@2951L2,93@2980L122,93@2965L137:FeatureListItem.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1666049466, i, -1, "com.moneyfarm.ds.composables.FeatureItem_ctaLink_preview (FeatureListItem.kt:86)");
            }
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("abacus");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -949254980, "CC(remember):FeatureListItem.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda7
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
            final FeatureItem featureItem = new FeatureItem(icon, "Title", "Description", new LinkSimpleModel("I'm a clicker", false, false, null, null, (Function0) rememberedValue, 30, null));
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1939709386, true, new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItem_ctaLink_preview$lambda$9;
                    FeatureItem_ctaLink_preview$lambda$9 = FeatureListItemKt.FeatureItem_ctaLink_preview$lambda$9(FeatureItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItem_ctaLink_preview$lambda$9;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItem_ctaLink_preview$lambda$10;
                    FeatureItem_ctaLink_preview$lambda$10 = FeatureListItemKt.FeatureItem_ctaLink_preview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItem_ctaLink_preview$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem_ctaLink_preview$lambda$9(final FeatureItem featureItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@2998L98,94@2990L106:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1939709386, i, -1, "com.moneyfarm.ds.composables.FeatureItem_ctaLink_preview.<anonymous> (FeatureListItem.kt:94)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1588969338, true, new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItem_ctaLink_preview$lambda$9$lambda$8;
                    FeatureItem_ctaLink_preview$lambda$9$lambda$8 = FeatureListItemKt.FeatureItem_ctaLink_preview$lambda$9$lambda$8(FeatureItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItem_ctaLink_preview$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem_ctaLink_preview$lambda$9$lambda$8(FeatureItem featureItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C95@3012L74:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1588969338, i, -1, "com.moneyfarm.ds.composables.FeatureItem_ctaLink_preview.<anonymous>.<anonymous> (FeatureListItem.kt:95)");
            }
            FeatureItemRow(featureItem, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void FeatureItem_ctaButton_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1867397762);
        ComposerKt.sourceInformation(startRestartGroup, "C(FeatureItem_ctaButton_preview)111@3415L2,115@3446L178,115@3431L193:FeatureListItem.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1867397762, i, -1, "com.moneyfarm.ds.composables.FeatureItem_ctaButton_preview (FeatureListItem.kt:106)");
            }
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("abacus");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -727070556, "CC(remember):FeatureListItem.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda12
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
            final FeatureItem featureItem = new FeatureItem(icon, "Title", "Description", new ButtonSimpleModel("I'm a clicker too", false, false, null, null, null, (Function0) rememberedValue, 62, null));
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1523218434, true, new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItem_ctaButton_preview$lambda$14;
                    FeatureItem_ctaButton_preview$lambda$14 = FeatureListItemKt.FeatureItem_ctaButton_preview$lambda$14(FeatureItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItem_ctaButton_preview$lambda$14;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItem_ctaButton_preview$lambda$15;
                    FeatureItem_ctaButton_preview$lambda$15 = FeatureListItemKt.FeatureItem_ctaButton_preview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItem_ctaButton_preview$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem_ctaButton_preview$lambda$14(final FeatureItem featureItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C116@3464L154,116@3456L162:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1523218434, i, -1, "com.moneyfarm.ds.composables.FeatureItem_ctaButton_preview.<anonymous> (FeatureListItem.kt:116)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(807838786, true, new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItem_ctaButton_preview$lambda$14$lambda$13;
                    FeatureItem_ctaButton_preview$lambda$14$lambda$13 = FeatureListItemKt.FeatureItem_ctaButton_preview$lambda$14$lambda$13(FeatureItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItem_ctaButton_preview$lambda$14$lambda$13;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItem_ctaButton_preview$lambda$14$lambda$13(FeatureItem featureItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C117@3478L130:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(807838786, i, -1, "com.moneyfarm.ds.composables.FeatureItem_ctaButton_preview.<anonymous>.<anonymous> (FeatureListItem.kt:117)");
            }
            FeatureItemRow(featureItem, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void FeatureItemsCard(final List<FeatureItem> items, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(items, "items");
        Composer startRestartGroup = composer.startRestartGroup(1698550566);
        ComposerKt.sourceInformation(startRestartGroup, "C(FeatureItemsCard)N(items,modifier)127@3755L185,127@3724L216:FeatureListItem.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(items) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1698550566, i3, -1, "com.moneyfarm.ds.composables.FeatureItemsCard (FeatureListItem.kt:126)");
            }
            FeatureItemsCardImpl(modifier, ComposableLambdaKt.rememberComposableLambda(-918400402, true, new Function3() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit FeatureItemsCard$lambda$17;
                    FeatureItemsCard$lambda$17 = FeatureListItemKt.FeatureItemsCard$lambda$17(items, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return FeatureItemsCard$lambda$17;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i3 >> 3) & 14) | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItemsCard$lambda$18;
                    FeatureItemsCard$lambda$18 = FeatureListItemKt.FeatureItemsCard$lambda$18(items, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItemsCard$lambda$18;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItemsCard$lambda$17(List list, ColumnScope FeatureItemsCardImpl, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FeatureItemsCardImpl, "$this$FeatureItemsCardImpl");
        ComposerKt.sourceInformation(composer, "C*129@3801L123:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-918400402, i, -1, "com.moneyfarm.ds.composables.FeatureItemsCard.<anonymous> (FeatureListItem.kt:128)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FeatureItemRow((FeatureItem) it.next(), PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer, 48, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void FeatureItemsCardImpl(final Modifier modifier, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-420680840);
        ComposerKt.sourceInformation(startRestartGroup, "C(FeatureItemsCardImpl)N(modifier,content)143@4182L99,139@4071L210:FeatureListItem.kt#o4hur0");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-420680840, i3, -1, "com.moneyfarm.ds.composables.FeatureItemsCardImpl (FeatureListItem.kt:138)");
            }
            CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-360607254, true, new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItemsCardImpl$lambda$20;
                    FeatureItemsCardImpl$lambda$20 = FeatureListItemKt.FeatureItemsCardImpl$lambda$20(Function3.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItemsCardImpl$lambda$20;
                }
            }, startRestartGroup, 54), startRestartGroup, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItemsCardImpl$lambda$21;
                    FeatureItemsCardImpl$lambda$21 = FeatureListItemKt.FeatureItemsCardImpl$lambda$21(Modifier.this, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItemsCardImpl$lambda$21;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItemsCardImpl$lambda$20(Function3 function3, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C144@4192L83:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-360607254, i, -1, "com.moneyfarm.ds.composables.FeatureItemsCardImpl.<anonymous> (FeatureListItem.kt:144)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, 2102055034, "C147@4256L9:FeatureListItem.kt#o4hur0");
            function3.invoke(columnScopeInstance, composer, 6);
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

    public static final void FeatureItemsCard_preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-289867304);
        ComposerKt.sourceInformation(startRestartGroup, "C(FeatureItemsCard_preview)164@4550L166,164@4535L181:FeatureListItem.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-289867304, i, -1, "com.moneyfarm.ds.composables.FeatureItemsCard_preview (FeatureListItem.kt:157)");
            }
            final FeatureItem featureItem = new FeatureItem(HugeIcons.INSTANCE.getIcon("abacus"), "Title", "Description", null, 8, null);
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-140628260, true, new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItemsCard_preview$lambda$23;
                    FeatureItemsCard_preview$lambda$23 = FeatureListItemKt.FeatureItemsCard_preview$lambda$23(FeatureItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItemsCard_preview$lambda$23;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItemsCard_preview$lambda$24;
                    FeatureItemsCard_preview$lambda$24 = FeatureListItemKt.FeatureItemsCard_preview$lambda$24(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItemsCard_preview$lambda$24;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItemsCard_preview$lambda$23(final FeatureItem featureItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C165@4568L142,165@4560L150:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-140628260, i, -1, "com.moneyfarm.ds.composables.FeatureItemsCard_preview.<anonymous> (FeatureListItem.kt:165)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(188053528, true, new Function2() { // from class: com.moneyfarm.ds.composables.FeatureListItemKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FeatureItemsCard_preview$lambda$23$lambda$22;
                    FeatureItemsCard_preview$lambda$23$lambda$22 = FeatureListItemKt.FeatureItemsCard_preview$lambda$23$lambda$22(FeatureItem.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FeatureItemsCard_preview$lambda$23$lambda$22;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureItemsCard_preview$lambda$23$lambda$22(FeatureItem featureItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C166@4582L118:FeatureListItem.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(188053528, i, -1, "com.moneyfarm.ds.composables.FeatureItemsCard_preview.<anonymous>.<anonymous> (FeatureListItem.kt:166)");
            }
            FeatureItemsCard(CollectionsKt.listOf((Object[]) new FeatureItem[]{featureItem, featureItem, featureItem}), PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
