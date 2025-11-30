package com.moneyfarm.ds.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextMeasurerHelperKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.tooling.preview.PreviewParameter;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import io.sentry.protocol.Device;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StickyButton.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aA\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u000b\u001a1\u0010\f\u001a\u00020\u00012\"\b\u0001\u0010\r\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eH\u0001¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"StickyButton", "", "buttons", "", "Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;", "modifier", "Landroidx/compose/ui/Modifier;", Device.JsonKeys.ORIENTATION, "Lcom/moneyfarm/ds/composables/StickyButtonOrientation;", "footerText", "", "([Lcom/moneyfarm/ds/composables/models/ButtonSimpleModel;Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/StickyButtonOrientation;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "StickyButton_Preview", "previewParams", "Lkotlin/Triple;", "(Lkotlin/Triple;Landroidx/compose/runtime/Composer;I)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class StickyButtonKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StickyButton$lambda$11(ButtonSimpleModel[] buttonSimpleModelArr, Modifier modifier, StickyButtonOrientation stickyButtonOrientation, String str, int i, int i2, Composer composer, int i3) {
        StickyButton(buttonSimpleModelArr, modifier, stickyButtonOrientation, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StickyButton_Preview$lambda$15(Triple triple, int i, Composer composer, int i2) {
        StickyButton_Preview(triple, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void StickyButton(final ButtonSimpleModel[] buttons, Modifier modifier, StickyButtonOrientation stickyButtonOrientation, String str, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str2;
        int i4;
        Composer composer2;
        final Modifier.Companion companion;
        final String str3;
        final StickyButtonOrientation stickyButtonOrientation2;
        ScopeUpdateScope endRestartGroup;
        int i5;
        String str4;
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Composer startRestartGroup = composer.startRestartGroup(-1695211520);
        ComposerKt.sourceInformation(startRestartGroup, "C(StickyButton)N(buttons,modifier,orientation,footerText)36@1580L3339:StickyButton.kt#o4hur0");
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i | 48;
            modifier2 = modifier;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 32 : 16) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(stickyButtonOrientation == null ? -1 : stickyButtonOrientation.ordinal()) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 2048 : 1024;
            startRestartGroup.startMovableGroup(-1305664575, Integer.valueOf(buttons.length));
            i4 = i3 | (!startRestartGroup.changed(buttons.length) ? 4 : 0);
            for (ButtonSimpleModel buttonSimpleModel : buttons) {
                i4 |= startRestartGroup.changed(buttonSimpleModel) ? 4 : 0;
            }
            startRestartGroup.endMovableGroup();
            if ((i4 & 14) == 0) {
                i4 |= 2;
            }
            if (startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                companion = modifier2;
                str3 = str2;
                stickyButtonOrientation2 = stickyButtonOrientation;
            } else {
                companion = i6 != 0 ? Modifier.INSTANCE : modifier2;
                stickyButtonOrientation2 = i7 != 0 ? StickyButtonOrientation.Horizontal : stickyButtonOrientation;
                String str5 = i8 != 0 ? null : str2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1695211520, i4, -1, "com.moneyfarm.ds.composables.StickyButton (StickyButton.kt:33)");
                }
                int length = buttons.length;
                if (1 > length || length >= 3) {
                    throw new IllegalArgumentException(("StickyButton expects 1 or 2 buttons, but got " + buttons.length + FileUtils.HIDDEN_PREFIX).toString());
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 666527886, "C37@1618L43,38@1670L10,42@1767L2682,40@1690L2759,119@4903L10:StickyButton.kt#o4hur0");
                DividerKt.m2371DivideroMI9zvI(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0.0f, 0.0f, startRestartGroup, 6, 14);
                SpacersKt.Spacer16(startRestartGroup, 0);
                BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1904154164, true, new Function3() { // from class: com.moneyfarm.ds.composables.StickyButtonKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit StickyButton$lambda$10$lambda$8;
                        StickyButton$lambda$10$lambda$8 = StickyButtonKt.StickyButton$lambda$10$lambda$8(buttons, stickyButtonOrientation2, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return StickyButton$lambda$10$lambda$8;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3078, 6);
                composer2 = startRestartGroup;
                if (str5 == null) {
                    composer2.startReplaceGroup(669269028);
                    composer2.endReplaceGroup();
                    i5 = 0;
                    str4 = str5;
                } else {
                    composer2.startReplaceGroup(669269029);
                    ComposerKt.sourceInformation(composer2, "*115@4784L10,116@4843L6,109@4489L395");
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), 0.0f, 1, null);
                    int m8704getCentere0LSkKk = TextAlign.INSTANCE.m8704getCentere0LSkKk();
                    TextStyle footer1 = MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getFooter1();
                    long m12677getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getText().getParagraph().m12677getLight0d7_KjU();
                    TextAlign m8697boximpl = TextAlign.m8697boximpl(m8704getCentere0LSkKk);
                    i5 = 0;
                    str4 = str5;
                    TextKt.m2626Text4IGK_g(str4, fillMaxWidth$default, m12677getLight0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, m8697boximpl, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, footer1, composer2, 0, 0, 65016);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                }
                SpacersKt.Spacer16(composer2, i5);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StickyButtonKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit StickyButton$lambda$11;
                        StickyButton$lambda$11 = StickyButtonKt.StickyButton$lambda$11(buttons, companion, stickyButtonOrientation2, str3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return StickyButton$lambda$11;
                    }
                });
                return;
            }
            return;
        }
        str2 = str;
        startRestartGroup.startMovableGroup(-1305664575, Integer.valueOf(buttons.length));
        i4 = i3 | (!startRestartGroup.changed(buttons.length) ? 4 : 0);
        while (r13 < r11) {
        }
        startRestartGroup.endMovableGroup();
        if ((i4 & 14) == 0) {
        }
        if (startRestartGroup.shouldExecute((i4 & 1171) == 1170, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StickyButton$lambda$10$lambda$8(ButtonSimpleModel[] buttonSimpleModelArr, StickyButtonOrientation stickyButtonOrientation, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer2, "C43@1800L22,44@1862L7,49@2080L10,51@2128L237:StickyButton.kt#o4hur0");
        int i2 = (i & 6) == 0 ? i | (composer2.changed(BoxWithConstraints) ? 4 : 2) : i;
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1904154164, i2, -1, "com.moneyfarm.ds.composables.StickyButton.<anonymous>.<anonymous> (StickyButton.kt:43)");
            }
            TextMeasurer rememberTextMeasurer = TextMeasurerHelperKt.rememberTextMeasurer(0, composer2, 0, 1);
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Density density = (Density) consume;
            float f = 2;
            float m8848constructorimpl = Dp.m8848constructorimpl(Dp.m8848constructorimpl(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM() * f) + Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            float m12346getXsD9Ej5fM = Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM();
            float m12348getXxsD9Ej5fM = Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM();
            TextStyle button = MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getButton();
            ComposerKt.sourceInformationMarkerStart(composer2, -236071719, "CC(remember):StickyButton.kt#9igjgp");
            boolean changed = composer2.changed(buttonSimpleModelArr);
            ArrayList rememberedValue = composer2.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                ArrayList arrayList = new ArrayList(buttonSimpleModelArr.length);
                int i3 = 0;
                for (int length = buttonSimpleModelArr.length; i3 < length; length = length) {
                    arrayList.add(Dp.m8846boximpl(density.mo805toDpu2uoSUM((int) (TextMeasurer.m8255measurewNUYSr0$default(rememberTextMeasurer, buttonSimpleModelArr[i3].getLabel(), button, 0, false, 0, 0L, null, null, null, false, PointerIconCompat.TYPE_GRAB, null).getSize() >> 32))));
                    i3++;
                }
                rememberedValue = arrayList;
                composer2.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Dp dp = (Dp) CollectionsKt.maxOrNull((Iterable) rememberedValue);
            boolean z = Dp.m8847compareTo0680j_4(BoxWithConstraints.mo1109getMaxWidthD9Ej5fM(), Dp.m8848constructorimpl(Dp.m8848constructorimpl(Dp.m8848constructorimpl(Dp.m8848constructorimpl((dp != null ? dp.m8862unboximpl() : Dp.m8848constructorimpl((float) 0)) + m8848constructorimpl) * ((float) buttonSimpleModelArr.length)) + Dp.m8848constructorimpl(((float) (buttonSimpleModelArr.length - 1)) * m12346getXsD9Ej5fM)) + Dp.m8848constructorimpl(Dp.m8848constructorimpl(m12348getXxsD9Ej5fM * f) * ((float) buttonSimpleModelArr.length)))) > 0;
            if (stickyButtonOrientation == StickyButtonOrientation.Horizontal && z) {
                composer2.startReplaceGroup(1272409518);
                ComposerKt.sourceInformation(composer2, "68@2832L776");
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(m12346getXsD9Ej5fM);
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1223paddingVpY3zN4$default);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -2064559830, "C:StickyButton.kt#o4hur0");
                composer2.startReplaceGroup(1318874865);
                ComposerKt.sourceInformation(composer2, "*75@3148L420");
                int i4 = 0;
                for (int length2 = buttonSimpleModelArr.length; i4 < length2; length2 = length2) {
                    ButtonSimpleModel buttonSimpleModel = buttonSimpleModelArr[i4];
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(buttonSimpleModel.getLabel(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 0.5f, false, 2, null), buttonSimpleModel.getStyle(), null, buttonSimpleModel.getIcon(), null, buttonSimpleModel.getEnabled(), buttonSimpleModel.isLoading(), buttonSimpleModel.getOnClick(), composer2, 0, 40);
                    i4++;
                    rowScopeInstance = rowScopeInstance;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1273217099);
                ComposerKt.sourceInformation(composer2, "87@3646L779");
                Modifier m1223paddingVpY3zN4$default2 = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(m12346getXsD9Ej5fM);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, m1223paddingVpY3zN4$default2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                ComposerKt.sourceInformationMarkerStart(composer2, 1157699501, "C:StickyButton.kt#o4hur0");
                composer2.startReplaceGroup(1007176718);
                ComposerKt.sourceInformation(composer2, "*94@3963L422");
                int i5 = 0;
                for (int length3 = buttonSimpleModelArr.length; i5 < length3; length3 = length3) {
                    ButtonSimpleModel buttonSimpleModel2 = buttonSimpleModelArr[i5];
                    ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(buttonSimpleModel2.getLabel(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), buttonSimpleModel2.getStyle(), null, buttonSimpleModel2.getIcon(), null, buttonSimpleModel2.getEnabled(), buttonSimpleModel2.isLoading(), buttonSimpleModel2.getOnClick(), composer2, 48, 40);
                    i5++;
                    composer2 = composer;
                }
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void StickyButton_Preview(@PreviewParameter(provider = StickyButtonPreviewProvider.class) final Triple<ButtonSimpleModel[], ? extends StickyButtonOrientation, String> previewParams, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(previewParams, "previewParams");
        Composer startRestartGroup = composer.startRestartGroup(316014903);
        ComposerKt.sourceInformation(startRestartGroup, "C(StickyButton_Preview)N(previewParams)125@5156L234,125@5141L249:StickyButton.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(previewParams) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(316014903, i2, -1, "com.moneyfarm.ds.composables.StickyButton_Preview (StickyButton.kt:125)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1706302387, true, new Function2() { // from class: com.moneyfarm.ds.composables.StickyButtonKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StickyButton_Preview$lambda$14;
                    StickyButton_Preview$lambda$14 = StickyButtonKt.StickyButton_Preview$lambda$14(Triple.this, (Composer) obj, ((Integer) obj2).intValue());
                    return StickyButton_Preview$lambda$14;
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.StickyButtonKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StickyButton_Preview$lambda$15;
                    StickyButton_Preview$lambda$15 = StickyButtonKt.StickyButton_Preview$lambda$15(Triple.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return StickyButton_Preview$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StickyButton_Preview$lambda$14(final Triple triple, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C126@5170L218,126@5162L226:StickyButton.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1706302387, i, -1, "com.moneyfarm.ds.composables.StickyButton_Preview.<anonymous> (StickyButton.kt:126)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-776946953, true, new Function2() { // from class: com.moneyfarm.ds.composables.StickyButtonKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StickyButton_Preview$lambda$14$lambda$13;
                    StickyButton_Preview$lambda$14$lambda$13 = StickyButtonKt.StickyButton_Preview$lambda$14$lambda$13(Triple.this, (Composer) obj, ((Integer) obj2).intValue());
                    return StickyButton_Preview$lambda$14$lambda$13;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StickyButton_Preview$lambda$14$lambda$13(Triple triple, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C127@5180L202:StickyButton.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-776946953, i, -1, "com.moneyfarm.ds.composables.StickyButton_Preview.<anonymous>.<anonymous> (StickyButton.kt:127)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -944213019, "C128@5259L113:StickyButton.kt#o4hur0");
            ButtonSimpleModel[] buttonSimpleModelArr = (ButtonSimpleModel[]) triple.getFirst();
            StickyButton((ButtonSimpleModel[]) Arrays.copyOf(buttonSimpleModelArr, buttonSimpleModelArr.length), null, (StickyButtonOrientation) triple.getSecond(), (String) triple.getThird(), composer, 0, 2);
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
}
