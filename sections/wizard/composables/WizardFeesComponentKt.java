package com.moneyfarm.sections.wizard.composables;

import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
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
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.ui.Table;
import com.moneyfarm.ui.compose.CustodyFeeContentKt;
import defpackage.SpanEntry;
import defpackage.isNotAttached;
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
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: WizardFeesComponent.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a!\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0002\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b\u001a\r\u0010\f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000b\u001a\b\u0010\r\u001a\u00020\u0003H\u0007\u001a\b\u0010\u000e\u001a\u00020\u0003H\u0007\u001a\b\u0010\u000f\u001a\u00020\u0003H\u0007¨\u0006\u0010²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"WizardFeesComponent", "", "data", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Preview", "pipData", "(Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;Landroidx/compose/runtime/Composer;II)V", "WizardFeesComponentIT", "(Landroidx/compose/runtime/Composer;I)V", "WizardFeesComponentGB", "wizardFeesComponentDataIT", "wizardFeesComponentDataPipIT", "wizardFeesComponentDataGB", "app_playStoreRelease", GsRoute.SELECTED_TAB_KEY, ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class WizardFeesComponentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$27(FeesTableBottomSheet.BottomSheetData bottomSheetData, FeesTableBottomSheet.BottomSheetData bottomSheetData2, int i, int i2, Composer composer, int i3) {
        Preview(bottomSheetData, bottomSheetData2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WizardFeesComponent$lambda$22(FeesTableBottomSheet.BottomSheetData bottomSheetData, Modifier modifier, int i, int i2, Composer composer, int i3) {
        WizardFeesComponent(bottomSheetData, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WizardFeesComponentGB$lambda$29(int i, Composer composer, int i2) {
        WizardFeesComponentGB(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WizardFeesComponentIT$lambda$28(int i, Composer composer, int i2) {
        WizardFeesComponentIT(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void WizardFeesComponent(final FeesTableBottomSheet.BottomSheetData data, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        final FeesTableBottomSheet.BottomSheetData bottomSheetData;
        ScopeUpdateScope endRestartGroup;
        Modifier modifier3;
        String str;
        String str2;
        String str3;
        String str4;
        float f;
        String str5;
        int i4;
        String str6;
        String str7;
        String str8;
        Intrinsics.checkNotNullParameter(data, "data");
        Composer startRestartGroup = composer.startRestartGroup(934969113);
        ComposerKt.sourceInformation(startRestartGroup, "C(WizardFeesComponent)N(data,modifier)31@1336L33,33@1375L4400:WizardFeesComponent.kt#321li6");
        if ((i & 6) == 0) {
            i3 = i | (startRestartGroup.changedInstance(data) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                bottomSheetData = data;
                startRestartGroup.skipToGroupEnd();
            } else {
                Modifier.Companion companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(934969113, i3, -1, "com.moneyfarm.sections.wizard.composables.WizardFeesComponent (WizardFeesComponent.kt:30)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 857157114, "CC(remember):WizardFeesComponent.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableIntState mutableIntState = (MutableIntState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1771421092, "C100@3799L41,103@3863L1135,98@3716L1292:WizardFeesComponent.kt#321li6");
                if (data.getHeadingTitle() == null && data.getHeadingSubtitle() == null) {
                    startRestartGroup.startReplaceGroup(1769802643);
                    startRestartGroup.endReplaceGroup();
                    str6 = "CC(remember):WizardFeesComponent.kt#9igjgp";
                    modifier3 = companion;
                    str5 = null;
                    str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                    str7 = "C89@4557L9:Column.kt#2w3rfo";
                    i4 = 1;
                    f = 0.0f;
                    str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    str2 = "C:WizardFeesComponent.kt#321li6";
                } else {
                    startRestartGroup.startReplaceGroup(1771378249);
                    ComposerKt.sourceInformation(startRestartGroup, "38@1574L850");
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_42, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -672859959, "C:WizardFeesComponent.kt#321li6");
                    String headingTitle = data.getHeadingTitle();
                    if (headingTitle != null) {
                        startRestartGroup.startReplaceGroup(-672852427);
                        ComposerKt.sourceInformation(startRestartGroup, "*46@1937L6,47@2011L10,43@1789L257");
                        modifier3 = companion;
                        str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                        str2 = "C:WizardFeesComponent.kt#321li6";
                        str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                        str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        f = 0.0f;
                        str5 = null;
                        i4 = 1;
                        str6 = "CC(remember):WizardFeesComponent.kt#9igjgp";
                        str7 = "C89@4557L9:Column.kt#2w3rfo";
                        TextKt.m2626Text4IGK_g(headingTitle, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 48, 0, 65528);
                        startRestartGroup = startRestartGroup;
                        Unit unit = Unit.INSTANCE;
                        startRestartGroup.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        startRestartGroup.startReplaceGroup(-672852428);
                        startRestartGroup.endReplaceGroup();
                        modifier3 = companion;
                        str4 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                        str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                        str7 = "C89@4557L9:Column.kt#2w3rfo";
                        str3 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                        str2 = "C:WizardFeesComponent.kt#321li6";
                        str6 = "CC(remember):WizardFeesComponent.kt#9igjgp";
                        i4 = 1;
                        str5 = null;
                        f = 0.0f;
                    }
                    String headingSubtitle = data.getHeadingSubtitle();
                    if (headingSubtitle == null) {
                        startRestartGroup.startReplaceGroup(-672514001);
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(-672514000);
                        ComposerKt.sourceInformation(startRestartGroup, "*55@2278L6,56@2352L10,52@2130L262");
                        Composer composer2 = startRestartGroup;
                        TextKt.m2626Text4IGK_g(headingSubtitle, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i4, str5), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), composer2, 48, 0, 65528);
                        startRestartGroup = composer2;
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
                    startRestartGroup.endReplaceGroup();
                }
                if (data.getTitle() == null && data.getSubtitle() == null) {
                    startRestartGroup.startReplaceGroup(1769802643);
                } else {
                    startRestartGroup.startReplaceGroup(1772303351);
                    ComposerKt.sourceInformation(startRestartGroup, "63@2507L836");
                    Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i4, str5);
                    Arrangement.HorizontalOrVertical m1080spacedBy0680j_43 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, str);
                    MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_43, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, str3);
                    int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default2);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, str4);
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
                    Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                        m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                        m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                    }
                    Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, str7);
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 182343168, str2);
                    String title = data.getTitle();
                    if (title == null) {
                        startRestartGroup.startReplaceGroup(182344189);
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(182344190);
                        ComposerKt.sourceInformation(startRestartGroup, "*71@2863L6,72@2937L10,68@2715L257");
                        Composer composer3 = startRestartGroup;
                        TextKt.m2626Text4IGK_g(title, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i4, str5), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), composer3, 48, 0, 65528);
                        startRestartGroup = composer3;
                        Unit unit5 = Unit.INSTANCE;
                        startRestartGroup.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                    }
                    String subtitle = data.getSubtitle();
                    if (subtitle == null) {
                        startRestartGroup.startReplaceGroup(182675672);
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(182675673);
                        ComposerKt.sourceInformation(startRestartGroup, "*80@3197L6,81@3271L10,77@3049L262");
                        Composer composer4 = startRestartGroup;
                        TextKt.m2626Text4IGK_g(subtitle, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i4, str5), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), composer4, 48, 0, 65528);
                        startRestartGroup = composer4;
                        Unit unit7 = Unit.INSTANCE;
                        startRestartGroup.endReplaceGroup();
                        Unit unit8 = Unit.INSTANCE;
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                }
                startRestartGroup.endReplaceGroup();
                if (data.getTables().size() <= i4) {
                    str8 = str6;
                    startRestartGroup.startReplaceGroup(1769802643);
                } else {
                    startRestartGroup.startReplaceGroup(1773175350);
                    ComposerKt.sourceInformation(startRestartGroup, "93@3648L48,88@3403L293");
                    Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i4, str5);
                    Variant.Secondary secondary = Variant.Secondary.INSTANCE;
                    List<FeesTableBottomSheet.TableData> tables = data.getTables();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(tables, 10));
                    Iterator<T> it = tables.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((FeesTableBottomSheet.TableData) it.next()).getTableSelectorLabel());
                    }
                    ArrayList arrayList2 = arrayList;
                    int WizardFeesComponent$lambda$1 = WizardFeesComponent$lambda$1(mutableIntState);
                    Variant.Secondary secondary2 = secondary;
                    str8 = str6;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -774076769, str8);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit WizardFeesComponent$lambda$21$lambda$11$lambda$10;
                                WizardFeesComponent$lambda$21$lambda$11$lambda$10 = WizardFeesComponentKt.WizardFeesComponent$lambda$21$lambda$11$lambda$10(MutableIntState.this, ((Integer) obj).intValue());
                                return WizardFeesComponent$lambda$21$lambda$11$lambda$10;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Composer composer5 = startRestartGroup;
                    SegmentedControlKt.SegmentedControl(secondary2, arrayList2, fillMaxWidth$default3, WizardFeesComponent$lambda$1, (Function1) rememberedValue2, composer5, Variant.Secondary.$stable | 24960, 0);
                    startRestartGroup = composer5;
                }
                startRestartGroup.endReplaceGroup();
                Modifier fillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i4, str5);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -774071944, str8);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Table WizardFeesComponent$lambda$21$lambda$13$lambda$12;
                            WizardFeesComponent$lambda$21$lambda$13$lambda$12 = WizardFeesComponentKt.WizardFeesComponent$lambda$21$lambda$13$lambda$12((Context) obj);
                            return WizardFeesComponent$lambda$21$lambda$13$lambda$12;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                Function1 function1 = (Function1) rememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -774068802, str8);
                boolean changedInstance = startRestartGroup.changedInstance(data);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit WizardFeesComponent$lambda$21$lambda$18$lambda$17;
                            WizardFeesComponent$lambda$21$lambda$18$lambda$17 = WizardFeesComponentKt.WizardFeesComponent$lambda$21$lambda$18$lambda$17(FeesTableBottomSheet.BottomSheetData.this, mutableIntState, (Table) obj);
                            return WizardFeesComponent$lambda$21$lambda$18$lambda$17;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                AndroidView_androidKt.AndroidView(function1, fillMaxWidth$default4, (Function1) rememberedValue4, startRestartGroup, 54, 0);
                String footer = data.getTables().get(WizardFeesComponent$lambda$1(mutableIntState)).getFooter();
                String str9 = footer;
                String str10 = (str9 == null || StringsKt.isBlank(str9)) ? str5 : footer;
                if (str10 == null) {
                    startRestartGroup.startReplaceGroup(1774855766);
                    startRestartGroup.endReplaceGroup();
                    bottomSheetData = data;
                } else {
                    startRestartGroup.startReplaceGroup(1774855767);
                    ComposerKt.sourceInformation(startRestartGroup, "*131@5227L6,132@5295L10,128@5103L224");
                    Composer composer6 = startRestartGroup;
                    bottomSheetData = data;
                    TextKt.m2626Text4IGK_g(str10, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i4, str5), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), composer6, 48, 0, 65528);
                    startRestartGroup = composer6;
                    Unit unit9 = Unit.INSTANCE;
                    startRestartGroup.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                }
                FeesTableBottomSheet.CustomContent customContent = bottomSheetData.getCustomContent();
                if (customContent instanceof FeesTableBottomSheet.CustomContent.CustodyFeeData) {
                    startRestartGroup.startReplaceGroup(1775231301);
                    ComposerKt.sourceInformation(startRestartGroup, "138@5481L238");
                    CustodyFeeContentKt.CustodyFeeContent((FeesTableBottomSheet.CustomContent.CustodyFeeData) customContent, PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i4, str5), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), startRestartGroup, 0, 0);
                    startRestartGroup.endReplaceGroup();
                } else {
                    if (customContent != null) {
                        startRestartGroup.startReplaceGroup(-774022027);
                        startRestartGroup.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    startRestartGroup.startReplaceGroup(-774009389);
                    startRestartGroup.endReplaceGroup();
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
                modifier2 = modifier3;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit WizardFeesComponent$lambda$22;
                        WizardFeesComponent$lambda$22 = WizardFeesComponentKt.WizardFeesComponent$lambda$22(FeesTableBottomSheet.BottomSheetData.this, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return WizardFeesComponent$lambda$22;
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

    private static final int WizardFeesComponent$lambda$1(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WizardFeesComponent$lambda$21$lambda$11$lambda$10(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Table WizardFeesComponent$lambda$21$lambda$13$lambda$12(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new Table(it, null, 0, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WizardFeesComponent$lambda$21$lambda$18$lambda$17(FeesTableBottomSheet.BottomSheetData bottomSheetData, MutableIntState mutableIntState, Table table) {
        Iterator it;
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(table, "table");
        List<FeesTableBottomSheet.TableData.SectionData> sections = bottomSheetData.getTables().get(WizardFeesComponent$lambda$1(mutableIntState)).getSections();
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sections, 10));
        Iterator it2 = sections.iterator();
        while (it2.hasNext()) {
            FeesTableBottomSheet.TableData.SectionData sectionData = (FeesTableBottomSheet.TableData.SectionData) it2.next();
            String title = sectionData.getTitle();
            List<FeesTableBottomSheet.TableData.SectionData.EntryData> entries = sectionData.getEntries();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, i));
            for (FeesTableBottomSheet.TableData.SectionData.EntryData entryData : entries) {
                String label = entryData.getLabel();
                String discountedValue = entryData.getDiscountedValue();
                if (discountedValue != null) {
                    Context context = table.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    it = it2;
                    charSequence = isNotAttached.setSpanEntries(context, entryData.getValue() + StringUtils.SPACE + discountedValue, new SpanEntry(entryData.getValue(), Integer.valueOf(R.color.TextLabelLighter), false, false, true, 12, null), new SpanEntry(discountedValue, null, false, false, false, 30, null));
                    if (charSequence != null) {
                        arrayList2.add(new Table.SectionModel.LabelValue(label, charSequence, null, null, 12, null));
                        it2 = it;
                    }
                } else {
                    it = it2;
                }
                charSequence = entryData.getValue();
                arrayList2.add(new Table.SectionModel.LabelValue(label, charSequence, null, null, 12, null));
                it2 = it;
            }
            arrayList.add(new Table.SectionModel(title, 0, arrayList2, 2, null));
            i = 10;
        }
        table.setup(arrayList);
        return Unit.INSTANCE;
    }

    private static final void Preview(final FeesTableBottomSheet.BottomSheetData bottomSheetData, final FeesTableBottomSheet.BottomSheetData bottomSheetData2, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(-1497342867);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(data,pipData)153@5931L338,153@5916L353:WizardFeesComponent.kt#321li6");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(bottomSheetData) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(bottomSheetData2) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                bottomSheetData2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1497342867, i3, -1, "com.moneyfarm.sections.wizard.composables.Preview (WizardFeesComponent.kt:152)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-550140183, true, new Function2() { // from class: com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$26;
                    Preview$lambda$26 = WizardFeesComponentKt.Preview$lambda$26(FeesTableBottomSheet.BottomSheetData.this, bottomSheetData2, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$26;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$27;
                    Preview$lambda$27 = WizardFeesComponentKt.Preview$lambda$27(FeesTableBottomSheet.BottomSheetData.this, bottomSheetData2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$27;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$26(final FeesTableBottomSheet.BottomSheetData bottomSheetData, final FeesTableBottomSheet.BottomSheetData bottomSheetData2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C154@5949L314,154@5941L322:WizardFeesComponent.kt#321li6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-550140183, i, -1, "com.moneyfarm.sections.wizard.composables.Preview.<anonymous> (WizardFeesComponent.kt:154)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-968616403, true, new Function2() { // from class: com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$26$lambda$25;
                    Preview$lambda$26$lambda$25 = WizardFeesComponentKt.Preview$lambda$26$lambda$25(FeesTableBottomSheet.BottomSheetData.this, bottomSheetData2, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$26$lambda$25;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$26$lambda$25(FeesTableBottomSheet.BottomSheetData bottomSheetData, FeesTableBottomSheet.BottomSheetData bottomSheetData2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C155@5963L290:WizardFeesComponent.kt#321li6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-968616403, i, -1, "com.moneyfarm.sections.wizard.composables.Preview.<anonymous>.<anonymous> (WizardFeesComponent.kt:155)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -66049440, "C159@6143L32:WizardFeesComponent.kt#321li6");
            WizardFeesComponent(bottomSheetData, null, composer, 0, 2);
            if (bottomSheetData2 == null) {
                composer.startReplaceGroup(-65993704);
            } else {
                composer.startReplaceGroup(-65993703);
                ComposerKt.sourceInformation(composer, "*160@6207L30");
                WizardFeesComponent(bottomSheetData2, null, composer, 0, 2);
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

    private static final void WizardFeesComponentIT(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-300350103);
        ComposerKt.sourceInformation(startRestartGroup, "C(WizardFeesComponentIT)170@6435L107:WizardFeesComponent.kt#321li6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-300350103, i, -1, "com.moneyfarm.sections.wizard.composables.WizardFeesComponentIT (WizardFeesComponent.kt:169)");
            }
            Preview(wizardFeesComponentDataIT(), wizardFeesComponentDataPipIT(), startRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit WizardFeesComponentIT$lambda$28;
                    WizardFeesComponentIT$lambda$28 = WizardFeesComponentKt.WizardFeesComponentIT$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return WizardFeesComponentIT$lambda$28;
                }
            });
        }
    }

    private static final void WizardFeesComponentGB(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-936499943);
        ComposerKt.sourceInformation(startRestartGroup, "C(WizardFeesComponentGB)180@6708L43:WizardFeesComponent.kt#321li6");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-936499943, i, -1, "com.moneyfarm.sections.wizard.composables.WizardFeesComponentGB (WizardFeesComponent.kt:179)");
            }
            Preview(wizardFeesComponentDataGB(), null, startRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit WizardFeesComponentGB$lambda$29;
                    WizardFeesComponentGB$lambda$29 = WizardFeesComponentKt.WizardFeesComponentGB$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return WizardFeesComponentGB$lambda$29;
                }
            });
        }
    }

    public static final FeesTableBottomSheet.BottomSheetData wizardFeesComponentDataIT() {
        return new FeesTableBottomSheet.BottomSheetData("Gestione Patrimoniale", "Investimento minimo [2.500 €]", "Costi di gestione", "Compara i costi in base allo stile d’investimento", CollectionsKt.listOf((Object[]) new FeesTableBottomSheet.TableData[]{new FeesTableBottomSheet.TableData("Classico & ESG", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData("", CollectionsKt.listOf((Object[]) new FeesTableBottomSheet.TableData.SectionData.EntryData[]{new FeesTableBottomSheet.TableData.SectionData.EntryData("Fino a 100k €", "0.75%", null, 4, null), new FeesTableBottomSheet.TableData.SectionData.EntryData("Da 100k - 200k €", "0.65%", null, 4, null), new FeesTableBottomSheet.TableData.SectionData.EntryData("Da 200k - 1.5 MM €", "0.35%", null, 4, null), new FeesTableBottomSheet.TableData.SectionData.EntryData("Sopra i 1.5MM €", "Gratuito", null, 4, null)}))), "Le commissioni con comprendono l’IVA pari al 22% della fattura mensile, il costo medio dei fondi 0,20% e il bid-ask spread annuale in media dello 0,8%", null, null, null, null, MenuKt.InTransitionDuration, null), new FeesTableBottomSheet.TableData("Liquidità +", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData("", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData.EntryData("Placeholder", "Placeholder", null, 4, null)))), null, null, null, null, null, 124, null)}), null, new FeesTableBottomSheet.CustomContent.CustodyFeeData("Spese di custodia", "Tutti i portafogli gestiti", null, "€1.49/mese", "IVA inclusa nel costo di custodia dei portafogli"), "Not used", 32, null);
    }

    public static final FeesTableBottomSheet.BottomSheetData wizardFeesComponentDataPipIT() {
        return new FeesTableBottomSheet.BottomSheetData("Fondo Pensione", "Nessun investimento minimo", null, null, CollectionsKt.listOf(new FeesTableBottomSheet.TableData("Placeholder", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData("", CollectionsKt.listOf((Object[]) new FeesTableBottomSheet.TableData.SectionData.EntryData[]{new FeesTableBottomSheet.TableData.SectionData.EntryData("Costo di gestione", "1,25%", null, 4, null), new FeesTableBottomSheet.TableData.SectionData.EntryData("Costo amministrativo", "10€/anno", null, 4, null)}))), null, null, null, null, null, 124, null)), null, null, "Not used", AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
    }

    public static final FeesTableBottomSheet.BottomSheetData wizardFeesComponentDataGB() {
        return new FeesTableBottomSheet.BottomSheetData(null, null, "Management fee", "Compare the fees according to the management style.", CollectionsKt.listOf((Object[]) new FeesTableBottomSheet.TableData[]{new FeesTableBottomSheet.TableData("Actively managed", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData("", CollectionsKt.listOf((Object[]) new FeesTableBottomSheet.TableData.SectionData.EntryData[]{new FeesTableBottomSheet.TableData.SectionData.EntryData("Up to £50k", "0.45%", null, 4, null), new FeesTableBottomSheet.TableData.SectionData.EntryData("From £50k - £100k", "0.20%", null, 4, null), new FeesTableBottomSheet.TableData.SectionData.EntryData("From £100k - £1.5 million", "0.10%", null, 4, null), new FeesTableBottomSheet.TableData.SectionData.EntryData("Above £1.5 million", "No fees", null, 4, null)}))), "Management fees are calculated on the invested amount. You’ll also be subject to an average investment fund fees (0.20%/year) and the effect of market spread (up to 0,09%/year)", null, null, null, null, MenuKt.InTransitionDuration, null), new FeesTableBottomSheet.TableData("Fixed allocation", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData("", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData.EntryData("Placeholder", "Placeholder", null, 4, null)))), null, null, null, null, null, 124, null), new FeesTableBottomSheet.TableData("Liquidity +", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData("", CollectionsKt.listOf(new FeesTableBottomSheet.TableData.SectionData.EntryData("Placeholder", "Placeholder", null, 4, null)))), null, null, null, null, null, 124, null)}), null, new FeesTableBottomSheet.CustomContent.CustodyFeeData("Custody fee", "All managed portfolios", "(Min £1.25/month)", "0.25%", "No VAT is included in the Custody fees. "), "Not used", 35, null);
    }
}
