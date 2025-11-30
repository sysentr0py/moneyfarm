package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.ActionCardTitle;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import io.sentry.SentryLogEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ActionCardSkeleton.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aG\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\u000b\u001a!\u0010\f\u001a\u00020\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\u000e\u001a \u0010\u000f\u001a\u00020\u00012\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0015¨\u0006\u0018"}, d2 = {"ActionCardSkeleton", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "Lcom/moneyfarm/ds/composables/models/ActionCardTitle;", SentryLogEvent.JsonKeys.BODY, "", "imageLeft", "Landroidx/compose/ui/graphics/Shape;", "imageRight", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/models/ActionCardTitle;Ljava/lang/String;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;II)V", "Title", "data", "(Lcom/moneyfarm/ds/composables/models/ActionCardTitle;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ActionCardSkeletonNoImagePreview", "(Landroidx/compose/runtime/Composer;I)V", "ActionCardSkeletonImageLeftPreview", "ActionCardSkeletonImageRightPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ActionCardSkeletonKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardSkeleton$lambda$7(Modifier modifier, ActionCardTitle actionCardTitle, String str, Shape shape, Shape shape2, int i, int i2, Composer composer, int i3) {
        ActionCardSkeleton(modifier, actionCardTitle, str, shape, shape2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardSkeletonImageLeftPreview$lambda$16(int i, Composer composer, int i2) {
        ActionCardSkeletonImageLeftPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardSkeletonImageRightPreview$lambda$17(int i, Composer composer, int i2) {
        ActionCardSkeletonImageRightPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardSkeletonNoImagePreview$lambda$15(int i, Composer composer, int i2) {
        ActionCardSkeletonNoImagePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$14(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Title$lambda$10(ActionCardTitle actionCardTitle, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Title(actionCardTitle, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ActionCardSkeleton(Modifier modifier, ActionCardTitle actionCardTitle, String str, Shape shape, Shape shape2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        ActionCardTitle actionCardTitle2;
        int i4;
        int i5;
        Shape shape3;
        int i6;
        Shape shape4;
        Composer composer2;
        final Modifier modifier3;
        final ActionCardTitle actionCardTitle3;
        final Shape shape5;
        final Shape shape6;
        final String str2;
        ScopeUpdateScope endRestartGroup;
        RowScopeInstance rowScopeInstance;
        Modifier modifier4;
        String str3;
        String str4;
        int i7;
        int i8;
        Shape shape7;
        Shape shape8;
        Composer startRestartGroup = composer.startRestartGroup(-155162352);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardSkeleton)N(modifier,title,body,imageLeft,imageRight)31@1393L6,33@1464L6,36@1569L6,37@1646L12,38@1705L6,29@1327L1932:ActionCardSkeleton.kt#o4hur0");
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            actionCardTitle2 = actionCardTitle;
            i3 |= startRestartGroup.changed(actionCardTitle2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(str) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    shape3 = shape;
                    i3 |= startRestartGroup.changed(shape3) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        shape4 = shape2;
                        i3 |= startRestartGroup.changed(shape4) ? 16384 : 8192;
                        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            actionCardTitle3 = actionCardTitle2;
                            shape5 = shape3;
                            shape6 = shape4;
                            str2 = str;
                        } else {
                            Modifier.Companion companion = i9 != 0 ? Modifier.INSTANCE : modifier2;
                            ActionCardTitle actionCardTitle4 = i10 != 0 ? null : actionCardTitle2;
                            String str5 = i4 != 0 ? null : str;
                            if (i5 != 0) {
                                shape3 = null;
                            }
                            Shape shape9 = i6 != 0 ? null : shape4;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-155162352, i3, -1, "com.moneyfarm.ds.composables.ActionCardSkeleton (ActionCardSkeleton.kt:28)");
                            }
                            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(BorderKt.m658borderxT4_qwU(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(companion, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), null, 2, null), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getWidth(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12585getLight0d7_KjU(), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium()), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 54);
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
                            Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                            }
                            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1693888586, "C52@2120L928:ActionCardSkeleton.kt#o4hur0");
                            if (shape3 != null) {
                                startRestartGroup.startReplaceGroup(-1693913449);
                                ComposerKt.sourceInformation(startRestartGroup, "*48@2065L21,45@1945L155");
                                rowScopeInstance = rowScopeInstance2;
                                modifier4 = companion;
                                str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                                str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                                i7 = 0;
                                i8 = 6;
                                shape7 = shape3;
                                composer2 = startRestartGroup;
                                BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12331getActionCardDuoToneIconSizeD9Ej5fM()), false, 0L, shape3, 0L, null, null, startRestartGroup, 6, 59), composer2, 0);
                                Unit unit = Unit.INSTANCE;
                                composer2.endReplaceGroup();
                                Unit unit2 = Unit.INSTANCE;
                            } else {
                                startRestartGroup.startReplaceGroup(-1693913450);
                                startRestartGroup.endReplaceGroup();
                                composer2 = startRestartGroup;
                                str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                                rowScopeInstance = rowScopeInstance2;
                                modifier4 = companion;
                                shape7 = shape3;
                                str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                                i7 = 0;
                                i8 = 6;
                            }
                            Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer2, i8);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str3);
                            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i7));
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, weight$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str4);
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer2);
                            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                            }
                            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -1904474312, "C56@2269L769:ActionCardSkeleton.kt#o4hur0");
                            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.HorizontalOrVertical m1080spacedBy0680j_43 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_43, Alignment.INSTANCE.getStart(), composer2, i8);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str3);
                            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i7));
                            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str4);
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer2);
                            Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                            }
                            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -1730085861, "C60@2440L113:ActionCardSkeleton.kt#o4hur0");
                            Title(actionCardTitle4, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer2, ((i3 >> 3) & 14) | 48, i7);
                            String str6 = str5;
                            String str7 = (str6 == null || StringsKt.isBlank(str6)) ? null : str5;
                            if (str7 == null) {
                                composer2.startReplaceGroup(-1729921532);
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(-1729921531);
                                ComposerKt.sourceInformation(composer2, "*69@2793L6,69@2760L46,71@2890L10,72@2955L6,66@2637L369");
                                Composer composer3 = composer2;
                                TextKt.m2626Text4IGK_g(str7, MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, 0L, MoneyfarmTheme.INSTANCE.getShapes(composer2, i8).getSmall(), 0L, null, null, composer3, 6, 59), MoneyfarmTheme.INSTANCE.getColors(composer3, i8).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, i8).getBody2(), composer3, 0, 0, 65528);
                                composer2 = composer3;
                                Unit unit3 = Unit.INSTANCE;
                                composer2.endReplaceGroup();
                                Unit unit4 = Unit.INSTANCE;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (shape9 == null) {
                                composer2.startReplaceGroup(-1692779594);
                                composer2.endReplaceGroup();
                                shape8 = shape9;
                            } else {
                                composer2.startReplaceGroup(-1692779593);
                                ComposerKt.sourceInformation(composer2, "*82@3208L21,79@3088L155");
                                Composer composer4 = composer2;
                                shape8 = shape9;
                                composer2 = composer4;
                                BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12331getActionCardDuoToneIconSizeD9Ej5fM()), false, 0L, shape8, 0L, null, null, composer4, 6, 59), composer2, i7);
                                Unit unit5 = Unit.INSTANCE;
                                composer2.endReplaceGroup();
                                Unit unit6 = Unit.INSTANCE;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            actionCardTitle3 = actionCardTitle4;
                            shape6 = shape8;
                            str2 = str5;
                            modifier3 = modifier4;
                            shape5 = shape7;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardSkeletonKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit ActionCardSkeleton$lambda$7;
                                    ActionCardSkeleton$lambda$7 = ActionCardSkeletonKt.ActionCardSkeleton$lambda$7(Modifier.this, actionCardTitle3, str2, shape5, shape6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                    return ActionCardSkeleton$lambda$7;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    shape4 = shape2;
                    if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                shape3 = shape;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                shape4 = shape2;
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            shape3 = shape;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            shape4 = shape2;
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        actionCardTitle2 = actionCardTitle;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        shape3 = shape;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        shape4 = shape2;
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Title(final ActionCardTitle actionCardTitle, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Pair pair;
        Composer startRestartGroup = composer.startRestartGroup(1047704804);
        ComposerKt.sourceInformation(startRestartGroup, "C(Title)N(data,modifier):ActionCardSkeleton.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(actionCardTitle) ? 4 : 2) | i;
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
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1047704804, i3, -1, "com.moneyfarm.ds.composables.Title (ActionCardSkeleton.kt:89)");
                }
                Pair pair2 = null;
                if (actionCardTitle == null) {
                    startRestartGroup.startReplaceGroup(646596089);
                    startRestartGroup.endReplaceGroup();
                    pair = null;
                } else if (actionCardTitle instanceof ActionCardTitle.Medium) {
                    startRestartGroup.startReplaceGroup(1821974638);
                    ComposerKt.sourceInformation(startRestartGroup, "92@3455L10");
                    pair = TuplesKt.to(((ActionCardTitle.Medium) actionCardTitle).getTitle(), MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getH6());
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (!(actionCardTitle instanceof ActionCardTitle.Large)) {
                        startRestartGroup.startReplaceGroup(1821972491);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(1821977166);
                    ComposerKt.sourceInformation(startRestartGroup, "93@3534L10");
                    pair = TuplesKt.to(((ActionCardTitle.Large) actionCardTitle).getTitle(), MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getH5());
                    startRestartGroup.endReplaceGroup();
                }
                if (pair != null && !StringsKt.isBlank((CharSequence) pair.getFirst())) {
                    pair2 = pair;
                }
                if (pair2 == null) {
                    startRestartGroup.startReplaceGroup(646806052);
                    startRestartGroup.endReplaceGroup();
                    modifier3 = companion;
                } else {
                    startRestartGroup.startReplaceGroup(646806053);
                    ComposerKt.sourceInformation(startRestartGroup, "*96@3693L6,96@3660L46,95@3622L147");
                    int i5 = (i3 >> 3) & 14;
                    Modifier modifier4 = companion;
                    modifier3 = modifier4;
                    TextKt.m2626Text4IGK_g((String) pair2.component1(), MfShimmerKt.m12098mfShimmerFAJjwEA(modifier4, false, 0L, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall(), 0L, null, null, startRestartGroup, i5, 59), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) pair2.component2(), startRestartGroup, 0, 0, 65532);
                    startRestartGroup = startRestartGroup;
                    startRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardSkeletonKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Title$lambda$10;
                        Title$lambda$10 = ActionCardSkeletonKt.Title$lambda$10(ActionCardTitle.this, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return Title$lambda$10;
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

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1145716298);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)105@3865L140,105@3850L155:ActionCardSkeleton.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1145716298, i2, -1, "com.moneyfarm.ds.composables.Preview (ActionCardSkeleton.kt:104)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-241365198, true, new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardSkeletonKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13;
                    Preview$lambda$13 = ActionCardSkeletonKt.Preview$lambda$13(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardSkeletonKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$14;
                    Preview$lambda$14 = ActionCardSkeletonKt.Preview$lambda$14(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C106@3883L116,106@3875L124:ActionCardSkeleton.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-241365198, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (ActionCardSkeleton.kt:106)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(2089692022, true, new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardSkeletonKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13$lambda$12;
                    Preview$lambda$13$lambda$12 = ActionCardSkeletonKt.Preview$lambda$13$lambda$12(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13$lambda$12(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C107@3897L92:ActionCardSkeleton.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2089692022, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (ActionCardSkeleton.kt:107)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1116783838, "C108@3966L9:ActionCardSkeleton.kt#o4hur0");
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

    public static final void ActionCardSkeletonNoImagePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-413823046);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardSkeletonNoImagePreview)118@4181L196:ActionCardSkeleton.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-413823046, i, -1, "com.moneyfarm.ds.composables.ActionCardSkeletonNoImagePreview (ActionCardSkeleton.kt:117)");
            }
            Preview(ComposableSingletons$ActionCardSkeletonKt.INSTANCE.m11466getLambda$52924291$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardSkeletonKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardSkeletonNoImagePreview$lambda$15;
                    ActionCardSkeletonNoImagePreview$lambda$15 = ActionCardSkeletonKt.ActionCardSkeletonNoImagePreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardSkeletonNoImagePreview$lambda$15;
                }
            });
        }
    }

    public static final void ActionCardSkeletonImageLeftPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2119316626);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardSkeletonImageLeftPreview)131@4555L233:ActionCardSkeleton.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2119316626, i, -1, "com.moneyfarm.ds.composables.ActionCardSkeletonImageLeftPreview (ActionCardSkeleton.kt:130)");
            }
            Preview(ComposableSingletons$ActionCardSkeletonKt.INSTANCE.getLambda$1050669205$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardSkeletonKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardSkeletonImageLeftPreview$lambda$16;
                    ActionCardSkeletonImageLeftPreview$lambda$16 = ActionCardSkeletonKt.ActionCardSkeletonImageLeftPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardSkeletonImageLeftPreview$lambda$16;
                }
            });
        }
    }

    public static final void ActionCardSkeletonImageRightPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1345530449);
        ComposerKt.sourceInformation(startRestartGroup, "C(ActionCardSkeletonImageRightPreview)145@4967L234:ActionCardSkeleton.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1345530449, i, -1, "com.moneyfarm.ds.composables.ActionCardSkeletonImageRightPreview (ActionCardSkeleton.kt:144)");
            }
            Preview(ComposableSingletons$ActionCardSkeletonKt.INSTANCE.m11465getLambda$1717768530$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.ActionCardSkeletonKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ActionCardSkeletonImageRightPreview$lambda$17;
                    ActionCardSkeletonImageRightPreview$lambda$17 = ActionCardSkeletonKt.ActionCardSkeletonImageRightPreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ActionCardSkeletonImageRightPreview$lambda$17;
                }
            });
        }
    }
}
