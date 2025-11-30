package com.moneyfarm.ui.compose;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.SelectorChevron;
import com.moneyfarm.ds.composables.SelectorKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.composables.models.ButtonIcon;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.ui.viewmodels.VMCellPhoneAppointment;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BookAppointment.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a'\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\f\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\f\"\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"BookAppointment", "", "data", "Lcom/moneyfarm/ui/compose/BookAppointmentData;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/ui/compose/BookAppointmentData;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DayItem", "item", "Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ui/viewmodels/VMCellPhoneAppointment$DayEntry;Lcom/moneyfarm/ui/compose/BookAppointmentData;Landroidx/compose/runtime/Composer;I)V", "BookAppointmentWithDaySelectedData", "(Landroidx/compose/runtime/Composer;I)V", "BookAppointmentWithDaySelectedPreview", "BookAppointmentWithoutDaySelectedData", "BookAppointmentWithoutDaySelectedPreview", "selectedDay", "bookAppointmentPreviewData", "getBookAppointmentPreviewData$annotations", "()V", "getBookAppointmentPreviewData", "()Lcom/moneyfarm/ui/compose/BookAppointmentData;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BookAppointmentKt {
    private static final BookAppointmentData bookAppointmentPreviewData;
    private static final VMCellPhoneAppointment.DayEntry selectedDay;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookAppointment$lambda$6(BookAppointmentData bookAppointmentData, Modifier modifier, int i, int i2, Composer composer, int i3) {
        BookAppointment(bookAppointmentData, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookAppointmentWithDaySelectedData$lambda$16(int i, Composer composer, int i2) {
        BookAppointmentWithDaySelectedData(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookAppointmentWithDaySelectedPreview$lambda$17(int i, Composer composer, int i2) {
        BookAppointmentWithDaySelectedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookAppointmentWithoutDaySelectedData$lambda$18(int i, Composer composer, int i2) {
        BookAppointmentWithoutDaySelectedData(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookAppointmentWithoutDaySelectedPreview$lambda$19(int i, Composer composer, int i2) {
        BookAppointmentWithoutDaySelectedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayItem$lambda$15(Modifier modifier, VMCellPhoneAppointment.DayEntry dayEntry, BookAppointmentData bookAppointmentData, int i, Composer composer, int i2) {
        DayItem(modifier, dayEntry, bookAppointmentData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayItem$lambda$8$lambda$7(Modifier modifier, VMCellPhoneAppointment.DayEntry dayEntry, BookAppointmentData bookAppointmentData, int i, Composer composer, int i2) {
        DayItem(modifier, dayEntry, bookAppointmentData, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getBookAppointmentPreviewData$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x057f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BookAppointment(final BookAppointmentData data, Modifier modifier, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        ScopeUpdateScope endRestartGroup;
        RowScopeInstance rowScopeInstance;
        SelectorChevron selectorChevron;
        float f;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(-444629594);
        ComposerKt.sourceInformation(startRestartGroup, "C(BookAppointment)N(data,modifier)57@2321L2029:BookAppointment.kt#b118cj");
        int i3 = (i & 6) == 0 ? (startRestartGroup.changedInstance(data) ? 4 : 2) | i : i;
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
                    ComposerKt.traceEventStart(-444629594, i3, -1, "com.moneyfarm.ui.compose.BookAppointment (BookAppointment.kt:56)");
                }
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                Modifier modifier3 = companion;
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 663754758, "C63@2515L6,64@2577L10,61@2443L161,67@2614L381,80@3005L381,93@3396L586,113@3992L352:BookAppointment.kt#b118cj");
                int i5 = i3;
                TextKt.m2626Text4IGK_g(data.getTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), startRestartGroup, 0, 0, 65530);
                startRestartGroup = startRestartGroup;
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -54026180, "C:BookAppointment.kt#b118cj");
                startRestartGroup.startReplaceGroup(-971574105);
                ComposerKt.sourceInformation(startRestartGroup, "*72@2800L171");
                for (int i6 = 0; i6 < 3; i6++) {
                    DayItem(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), (VMCellPhoneAppointment.DayEntry) CollectionsKt.getOrNull(data.getWeekEntry().getDays(), i6), data, startRestartGroup, (i5 << 6) & 896);
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_43 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(m1080spacedBy0680j_43, Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default2);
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
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1363069171, "C:BookAppointment.kt#b118cj");
                startRestartGroup.startReplaceGroup(-1202956016);
                ComposerKt.sourceInformation(startRestartGroup, "*85@3191L171");
                for (int i7 = 3; i7 < 6; i7++) {
                    DayItem(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), (VMCellPhoneAppointment.DayEntry) CollectionsKt.getOrNull(data.getWeekEntry().getDays(), i7), data, startRestartGroup, (i5 << 6) & 896);
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default3);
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
                Updater.m5404setimpl(m5397constructorimpl4, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl4.getInserting() || !Intrinsics.areEqual(m5397constructorimpl4.rememberedValue(), Integer.valueOf(hashCode4))) {
                    m5397constructorimpl4.updateRememberedValue(Integer.valueOf(hashCode4));
                    m5397constructorimpl4.apply(Integer.valueOf(hashCode4), setCompositeKeyHash4);
                }
                Updater.m5404setimpl(m5397constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1612356283, "C104@3744L38,106@3796L176:BookAppointment.kt#b118cj");
                String prevWeekLabel = data.getPrevWeekLabel();
                if (prevWeekLabel == null) {
                    startRestartGroup.startReplaceGroup(1612367999);
                    startRestartGroup.endReplaceGroup();
                    rowScopeInstance = rowScopeInstance4;
                    selectorChevron = null;
                    f = 0.0f;
                } else {
                    startRestartGroup.startReplaceGroup(1612368000);
                    ComposerKt.sourceInformation(startRestartGroup, "*97@3531L185");
                    rowScopeInstance = rowScopeInstance4;
                    selectorChevron = null;
                    f = 0.0f;
                    LinkSimpleKt.m12065LinkSimple64BRcE(prevWeekLabel, null, 0, null, null, null, new ButtonIcon.Left(HugeIcons.INSTANCE.getIcon("arrow-left-02")), false, data.getOnPrevWeek(), startRestartGroup, ButtonIcon.Left.$stable << 18, 190);
                    Unit unit = Unit.INSTANCE;
                    startRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), startRestartGroup, 0);
                LinkSimpleKt.m12065LinkSimple64BRcE(data.getNextWeekLabel(), null, 0, null, null, null, new ButtonIcon.Right(HugeIcons.INSTANCE.getIcon("arrow-right-02")), false, data.getOnNextWeek(), startRestartGroup, ButtonIcon.Right.$stable << 18, 190);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, selectorChevron), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
                String slotsLabel = data.getSlotsLabel();
                SelectorChevron selectorChevron2 = SelectorChevron.Right;
                if (!data.getSlotsEnabled()) {
                    selectorChevron2 = selectorChevron;
                }
                if (selectorChevron2 == null) {
                    selectorChevron2 = SelectorChevron.None;
                }
                SelectorKt.Selector(slotsLabel, selectorChevron2, data.getSlotsEnabled(), data.getOnSlotsClick(), m1225paddingqDBjuR0$default, startRestartGroup, 0, 0);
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
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BookAppointment$lambda$6;
                        BookAppointment$lambda$6 = BookAppointmentKt.BookAppointment$lambda$6(BookAppointmentData.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return BookAppointment$lambda$6;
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

    private static final void DayItem(final Modifier modifier, final VMCellPhoneAppointment.DayEntry dayEntry, final BookAppointmentData bookAppointmentData, Composer composer, final int i) {
        int i2;
        ScopeUpdateScope endRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        BorderStroke borderStroke;
        Composer startRestartGroup = composer.startRestartGroup(-1961154149);
        ComposerKt.sourceInformation(startRestartGroup, "C(DayItem)N(modifier,item,data)133@4673L12,142@4985L6,140@4916L1658:BookAppointment.kt#b118cj");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(dayEntry) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(bookAppointmentData) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1961154149, i2, -1, "com.moneyfarm.ui.compose.DayItem (BookAppointment.kt:126)");
            }
            if (dayEntry == null) {
                startRestartGroup.startReplaceGroup(-302991945);
                ComposerKt.sourceInformation(startRestartGroup, "*128@4501L13");
                BoxKt.Box(modifier, startRestartGroup, i2 & 14);
                startRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    function2 = new Function2() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit DayItem$lambda$8$lambda$7;
                            DayItem$lambda$8$lambda$7 = BookAppointmentKt.DayItem$lambda$8$lambda$7(Modifier.this, dayEntry, bookAppointmentData, i, (Composer) obj, ((Integer) obj2).intValue());
                            return DayItem$lambda$8$lambda$7;
                        }
                    };
                    endRestartGroup.updateScope(function2);
                }
                return;
            }
            startRestartGroup.startReplaceGroup(821509811);
            startRestartGroup.endReplaceGroup();
            boolean areEqual = Intrinsics.areEqual(bookAppointmentData.getSelectedDay(), dayEntry);
            boolean isEmpty = dayEntry.getSlots().isEmpty();
            startRestartGroup.startReplaceGroup(821516604);
            ComposerKt.sourceInformation(startRestartGroup, "");
            Pair<Color, CardBorder> cardColors = TickersKt.cardColors(areEqual, startRestartGroup, 0);
            Color first = cardColors.getFirst();
            CardBorder second = cardColors.getSecond();
            if (second instanceof CardBorder.Custom) {
                startRestartGroup.startReplaceGroup(-619506278);
                ComposerKt.sourceInformation(startRestartGroup, "135@4787L12");
                borderStroke = ((CardBorder.Custom) second).getBorderStroke(startRestartGroup, 0);
                startRestartGroup.endReplaceGroup();
            } else if (second instanceof CardBorder.Default) {
                startRestartGroup.startReplaceGroup(-619504454);
                ComposerKt.sourceInformation(startRestartGroup, "136@4844L12");
                borderStroke = ((CardBorder.Default) second).getBorderStroke(startRestartGroup, 0);
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(second instanceof CardBorder.None)) {
                    startRestartGroup.startReplaceGroup(-619508497);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-2024722513);
                startRestartGroup.endReplaceGroup();
                borderStroke = null;
            }
            Pair pair = TuplesKt.to(first, borderStroke);
            startRestartGroup.endReplaceGroup();
            long m6114unboximpl = ((Color) pair.component1()).m6114unboximpl();
            BorderStroke borderStroke2 = (BorderStroke) pair.component2();
            startRestartGroup.startReplaceGroup(821538073);
            ComposerKt.sourceInformation(startRestartGroup, "");
            startRestartGroup.startReplaceGroup(821528445);
            ComposerKt.sourceInformation(startRestartGroup, "");
            Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(modifier, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getMedium()), m6114unboximpl, null, 2, null);
            if (borderStroke2 == null) {
                startRestartGroup.startReplaceGroup(1306153222);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(1306205116);
                ComposerKt.sourceInformation(startRestartGroup, "150@5277L6");
                m646backgroundbw27NRU$default = BorderKt.border(m646backgroundbw27NRU$default, borderStroke2, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getMedium());
                startRestartGroup.endReplaceGroup();
            }
            Modifier modifier2 = m646backgroundbw27NRU$default;
            startRestartGroup.endReplaceGroup();
            if (isEmpty) {
                startRestartGroup.startReplaceGroup(-799348172);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-799299006);
                ComposerKt.sourceInformation(startRestartGroup, "158@5487L28");
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1134161120, "CC(remember):BookAppointment.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(bookAppointmentData) | startRestartGroup.changedInstance(dayEntry);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit DayItem$lambda$13$lambda$12$lambda$11;
                            DayItem$lambda$13$lambda$12$lambda$11 = BookAppointmentKt.DayItem$lambda$13$lambda$12$lambda$11(BookAppointmentData.this, dayEntry);
                            return DayItem$lambda$13$lambda$12$lambda$11;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                modifier2 = ClickableKt.m687clickableoSLSa3U$default(modifier2, false, null, null, null, (Function0) rememberedValue, 15, null);
                startRestartGroup.endReplaceGroup();
            }
            startRestartGroup.endReplaceGroup();
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(AlphaKt.alpha(modifier2, !isEmpty ? 1.0f : 0.5f), Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1222paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1079686804, "C168@5913L6,169@5973L10,166@5826L241,176@6163L6,177@6225L10,174@6077L244,184@6412L6,185@6472L10,182@6331L237:BookAppointment.kt#b118cj");
            String invoke = bookAppointmentData.getGetMonth().invoke(dayEntry);
            if (invoke == null) {
                invoke = "";
            }
            TextKt.m2626Text4IGK_g(invoke, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody2(), startRestartGroup, 0, 3072, 56826);
            String invoke2 = bookAppointmentData.getGetDate().invoke(dayEntry);
            if (invoke2 == null) {
                invoke2 = "";
            }
            TextKt.m2626Text4IGK_g(invoke2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getNumber1(), startRestartGroup, 0, 3072, 56826);
            TextKt.m2626Text4IGK_g(bookAppointmentData.getGetSlots().invoke(dayEntry), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), startRestartGroup, 0, 3072, 56826);
            startRestartGroup = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            function2 = new Function2() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DayItem$lambda$15;
                    DayItem$lambda$15 = BookAppointmentKt.DayItem$lambda$15(Modifier.this, dayEntry, bookAppointmentData, i, (Composer) obj, ((Integer) obj2).intValue());
                    return DayItem$lambda$15;
                }
            };
            endRestartGroup.updateScope(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DayItem$lambda$13$lambda$12$lambda$11(BookAppointmentData bookAppointmentData, VMCellPhoneAppointment.DayEntry dayEntry) {
        bookAppointmentData.getOnDaySelected().invoke(dayEntry);
        return Unit.INSTANCE;
    }

    public static final void BookAppointmentWithDaySelectedData(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(64645176);
        ComposerKt.sourceInformation(startRestartGroup, "C(BookAppointmentWithDaySelectedData)196@6681L119:BookAppointment.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(64645176, i, -1, "com.moneyfarm.ui.compose.BookAppointmentWithDaySelectedData (BookAppointment.kt:194)");
            }
            I18n i18n = I18n.INSTANCE;
            Locale UK = Locale.UK;
            Intrinsics.checkNotNullExpressionValue(UK, "UK");
            i18n.init(UK);
            BookAppointment(bookAppointmentPreviewData, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), startRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BookAppointmentWithDaySelectedData$lambda$16;
                    BookAppointmentWithDaySelectedData$lambda$16 = BookAppointmentKt.BookAppointmentWithDaySelectedData$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BookAppointmentWithDaySelectedData$lambda$16;
                }
            });
        }
    }

    public static final void BookAppointmentWithDaySelectedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1958970508);
        ComposerKt.sourceInformation(startRestartGroup, "C(BookAppointmentWithDaySelectedPreview)206@6975L99:BookAppointment.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1958970508, i, -1, "com.moneyfarm.ui.compose.BookAppointmentWithDaySelectedPreview (BookAppointment.kt:205)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$BookAppointmentKt.INSTANCE.m21302getLambda$1559251960$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BookAppointmentWithDaySelectedPreview$lambda$17;
                    BookAppointmentWithDaySelectedPreview$lambda$17 = BookAppointmentKt.BookAppointmentWithDaySelectedPreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BookAppointmentWithDaySelectedPreview$lambda$17;
                }
            });
        }
    }

    public static final void BookAppointmentWithoutDaySelectedData(Composer composer, final int i) {
        BookAppointmentData copy;
        Composer startRestartGroup = composer.startRestartGroup(2019772266);
        ComposerKt.sourceInformation(startRestartGroup, "C(BookAppointmentWithoutDaySelectedData)217@7184L276:BookAppointment.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2019772266, i, -1, "com.moneyfarm.ui.compose.BookAppointmentWithoutDaySelectedData (BookAppointment.kt:215)");
            }
            I18n i18n = I18n.INSTANCE;
            Locale UK = Locale.UK;
            Intrinsics.checkNotNullExpressionValue(UK, "UK");
            i18n.init(UK);
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            copy = r4.copy((r29 & 1) != 0 ? r4.title : null, (r29 & 2) != 0 ? r4.prevWeekLabel : null, (r29 & 4) != 0 ? r4.nextWeekLabel : null, (r29 & 8) != 0 ? r4.slotsLabel : "Select a date", (r29 & 16) != 0 ? r4.slotsEnabled : false, (r29 & 32) != 0 ? r4.weekEntry : null, (r29 & 64) != 0 ? r4.selectedDay : null, (r29 & 128) != 0 ? r4.getMonth : null, (r29 & 256) != 0 ? r4.getDate : null, (r29 & 512) != 0 ? r4.getSlots : null, (r29 & 1024) != 0 ? r4.onDaySelected : null, (r29 & 2048) != 0 ? r4.onPrevWeek : null, (r29 & 4096) != 0 ? r4.onNextWeek : null, (r29 & 8192) != 0 ? bookAppointmentPreviewData.onSlotsClick : null);
            BookAppointment(copy, m1221padding3ABfNKs, startRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BookAppointmentWithoutDaySelectedData$lambda$18;
                    BookAppointmentWithoutDaySelectedData$lambda$18 = BookAppointmentKt.BookAppointmentWithoutDaySelectedData$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BookAppointmentWithoutDaySelectedData$lambda$18;
                }
            });
        }
    }

    public static final void BookAppointmentWithoutDaySelectedPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1196359654);
        ComposerKt.sourceInformation(startRestartGroup, "C(BookAppointmentWithoutDaySelectedPreview)232@7638L102:BookAppointment.kt#b118cj");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1196359654, i, -1, "com.moneyfarm.ui.compose.BookAppointmentWithoutDaySelectedPreview (BookAppointment.kt:231)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$BookAppointmentKt.INSTANCE.getLambda$1819987742$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BookAppointmentWithoutDaySelectedPreview$lambda$19;
                    BookAppointmentWithoutDaySelectedPreview$lambda$19 = BookAppointmentKt.BookAppointmentWithoutDaySelectedPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return BookAppointmentWithoutDaySelectedPreview$lambda$19;
                }
            });
        }
    }

    static {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, 2025);
        calendar.set(2, 1);
        calendar.set(5, 28);
        Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
        List createListBuilder = CollectionsKt.createListBuilder();
        for (int i = 0; i < 18; i++) {
            createListBuilder.add("2025-02-28T08:00:00Z");
        }
        selectedDay = new VMCellPhoneAppointment.DayEntry(calendar, CollectionsKt.build(createListBuilder));
        VMCellPhoneAppointment.DayEntry[] dayEntryArr = new VMCellPhoneAppointment.DayEntry[5];
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(1, 2025);
        calendar2.set(2, 1);
        calendar2.set(5, 24);
        Unit unit = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(calendar2, "apply(...)");
        dayEntryArr[0] = new VMCellPhoneAppointment.DayEntry(calendar2, CollectionsKt.emptyList());
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(1, 2025);
        calendar3.set(2, 1);
        calendar3.set(5, 25);
        Unit unit2 = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(calendar3, "apply(...)");
        dayEntryArr[1] = new VMCellPhoneAppointment.DayEntry(calendar3, CollectionsKt.emptyList());
        Calendar calendar4 = Calendar.getInstance();
        calendar4.set(1, 2025);
        calendar4.set(2, 1);
        calendar4.set(5, 26);
        Unit unit3 = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(calendar4, "apply(...)");
        List createListBuilder2 = CollectionsKt.createListBuilder();
        for (int i2 = 0; i2 < 21; i2++) {
            createListBuilder2.add("2025-02-28T08:00:00Z");
        }
        Unit unit4 = Unit.INSTANCE;
        dayEntryArr[2] = new VMCellPhoneAppointment.DayEntry(calendar4, CollectionsKt.build(createListBuilder2));
        Calendar calendar5 = Calendar.getInstance();
        calendar5.set(1, 2025);
        calendar5.set(2, 1);
        calendar5.set(5, 27);
        Unit unit5 = Unit.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(calendar5, "apply(...)");
        List createListBuilder3 = CollectionsKt.createListBuilder();
        for (int i3 = 0; i3 < 21; i3++) {
            createListBuilder3.add("2025-02-27T08:00:00Z");
        }
        Unit unit6 = Unit.INSTANCE;
        dayEntryArr[3] = new VMCellPhoneAppointment.DayEntry(calendar5, CollectionsKt.build(createListBuilder3));
        VMCellPhoneAppointment.DayEntry dayEntry = selectedDay;
        dayEntryArr[4] = dayEntry;
        bookAppointmentPreviewData = new BookAppointmentData("Select a date and time", "Previous week", "Next week", "09:30", true, new VMCellPhoneAppointment.WeekEntry(CollectionsKt.listOf((Object[]) dayEntryArr)), dayEntry, new Function1() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String bookAppointmentPreviewData$lambda$31;
                bookAppointmentPreviewData$lambda$31 = BookAppointmentKt.bookAppointmentPreviewData$lambda$31((VMCellPhoneAppointment.DayEntry) obj);
                return bookAppointmentPreviewData$lambda$31;
            }
        }, new Function1() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String bookAppointmentPreviewData$lambda$32;
                bookAppointmentPreviewData$lambda$32 = BookAppointmentKt.bookAppointmentPreviewData$lambda$32((VMCellPhoneAppointment.DayEntry) obj);
                return bookAppointmentPreviewData$lambda$32;
            }
        }, new Function1() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String bookAppointmentPreviewData$lambda$33;
                bookAppointmentPreviewData$lambda$33 = BookAppointmentKt.bookAppointmentPreviewData$lambda$33((VMCellPhoneAppointment.DayEntry) obj);
                return bookAppointmentPreviewData$lambda$33;
            }
        }, new Function1() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit bookAppointmentPreviewData$lambda$34;
                bookAppointmentPreviewData$lambda$34 = BookAppointmentKt.bookAppointmentPreviewData$lambda$34((VMCellPhoneAppointment.DayEntry) obj);
                return bookAppointmentPreviewData$lambda$34;
            }
        }, new Function0() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit7;
                unit7 = Unit.INSTANCE;
                return unit7;
            }
        }, new Function0() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit7;
                unit7 = Unit.INSTANCE;
                return unit7;
            }
        }, new Function0() { // from class: com.moneyfarm.ui.compose.BookAppointmentKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit7;
                unit7 = Unit.INSTANCE;
                return unit7;
            }
        });
    }

    public static final BookAppointmentData getBookAppointmentPreviewData() {
        return bookAppointmentPreviewData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bookAppointmentPreviewData$lambda$31(VMCellPhoneAppointment.DayEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String formatDateLongMonth = MfStringUtils.INSTANCE.formatDateLongMonth(it.getCalendar().getTime());
        return formatDateLongMonth == null ? "" : formatDateLongMonth;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bookAppointmentPreviewData$lambda$32(VMCellPhoneAppointment.DayEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String formatDateShortWeekdayDay = MfStringUtils.INSTANCE.formatDateShortWeekdayDay(it.getCalendar().getTime());
        return formatDateShortWeekdayDay == null ? "" : formatDateShortWeekdayDay;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bookAppointmentPreviewData$lambda$33(VMCellPhoneAppointment.DayEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSlots().size() + " slots";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bookAppointmentPreviewData$lambda$34(VMCellPhoneAppointment.DayEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
