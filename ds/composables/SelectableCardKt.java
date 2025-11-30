package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.ActionCardStyle;
import com.moneyfarm.ds.composables.models.CheckboxState;
import com.moneyfarm.ds.composables.models.SelectableComponentState;
import com.moneyfarm.ds.composables.models.SelectableComponentStateKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectableCard.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aJ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u001d\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u000e\u001a\u001d\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0014\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0011¨\u0006\u001b"}, d2 = {"SelectableCard", "", "state", "Lcom/moneyfarm/ds/composables/models/SelectableComponentState;", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "style", "Lcom/moneyfarm/ds/composables/models/ActionCardStyle;", "content", "Landroidx/compose/runtime/Composable;", "(Lcom/moneyfarm/ds/composables/models/SelectableComponentState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/composables/models/ActionCardStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Preview", "(Lcom/moneyfarm/ds/composables/models/SelectableComponentState;Lcom/moneyfarm/ds/composables/models/ActionCardStyle;Landroidx/compose/runtime/Composer;I)V", "SelectableComponentPreviewContent", "SelectableCardWithCheckboxFilledPreview", "(Landroidx/compose/runtime/Composer;I)V", "SelectableCardWithCheckboxFilledSecondaryPreview", "SelectableCardWithCheckboxPartialPreview", "SelectableCardWithCheckboxPartialSecondaryPreview", "SelectableCardWithCheckboxEmptyPreview", "SelectableCardWithCheckboxEmptySecondaryPreview", "SelectableCardWithRadioFilledPreview", "SelectableCardWithRadioFilledSecondaryPreview", "SelectableCardWithRadioEmptyPreview", "SelectableCardWithRadioEmptySecondaryPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SelectableCardKt {

    /* compiled from: SelectableCard.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SelectableComponentState.Checkbox.values().length];
            try {
                iArr[SelectableComponentState.Checkbox.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectableComponentState.Checkbox.Partial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectableComponentState.Checkbox.Empty.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SelectableComponentState.RadioButton.values().length];
            try {
                iArr2[SelectableComponentState.RadioButton.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SelectableComponentState.RadioButton.Empty.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$7(SelectableComponentState selectableComponentState, ActionCardStyle actionCardStyle, int i, Composer composer, int i2) {
        Preview(selectableComponentState, actionCardStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCard$lambda$3(SelectableComponentState selectableComponentState, Function0 function0, Modifier modifier, ActionCardStyle actionCardStyle, Function2 function2, int i, int i2, Composer composer, int i3) {
        SelectableCard(selectableComponentState, function0, modifier, actionCardStyle, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithCheckboxEmptyPreview$lambda$15(int i, Composer composer, int i2) {
        SelectableCardWithCheckboxEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithCheckboxEmptySecondaryPreview$lambda$16(int i, Composer composer, int i2) {
        SelectableCardWithCheckboxEmptySecondaryPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithCheckboxFilledPreview$lambda$11(int i, Composer composer, int i2) {
        SelectableCardWithCheckboxFilledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithCheckboxFilledSecondaryPreview$lambda$12(int i, Composer composer, int i2) {
        SelectableCardWithCheckboxFilledSecondaryPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithCheckboxPartialPreview$lambda$13(int i, Composer composer, int i2) {
        SelectableCardWithCheckboxPartialPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithCheckboxPartialSecondaryPreview$lambda$14(int i, Composer composer, int i2) {
        SelectableCardWithCheckboxPartialSecondaryPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithRadioEmptyPreview$lambda$19(int i, Composer composer, int i2) {
        SelectableCardWithRadioEmptyPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithRadioEmptySecondaryPreview$lambda$20(int i, Composer composer, int i2) {
        SelectableCardWithRadioEmptySecondaryPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithRadioFilledPreview$lambda$17(int i, Composer composer, int i2) {
        SelectableCardWithRadioFilledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableCardWithRadioFilledSecondaryPreview$lambda$18(int i, Composer composer, int i2) {
        SelectableCardWithRadioFilledSecondaryPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectableComponentPreviewContent$lambda$10(SelectableComponentState selectableComponentState, ActionCardStyle actionCardStyle, int i, Composer composer, int i2) {
        SelectableComponentPreviewContent(selectableComponentState, actionCardStyle, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SelectableCard(final SelectableComponentState state, final Function0<Unit> onClick, Modifier modifier, ActionCardStyle actionCardStyle, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        ActionCardStyle actionCardStyle2;
        int i5;
        final Modifier modifier3;
        final ActionCardStyle actionCardStyle3;
        ScopeUpdateScope endRestartGroup;
        boolean z;
        CheckboxState checkboxState;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-146913175);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCard)N(state,onClick,modifier,style,content)33@1532L6,34@1577L25,36@1656L20,36@1677L12,37@1730L6,31@1466L1356:SelectableCard.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                actionCardStyle2 = actionCardStyle;
                i3 |= startRestartGroup.changed(actionCardStyle2) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(content) ? 16384 : 8192;
                }
                i5 = i3;
                if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    actionCardStyle3 = actionCardStyle2;
                } else {
                    Modifier.Companion companion = i6 != 0 ? Modifier.INSTANCE : modifier2;
                    ActionCardStyle.Primary primary = i4 != 0 ? ActionCardStyle.Primary.INSTANCE : actionCardStyle2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-146913175, i5, -1, "com.moneyfarm.ds.composables.SelectableCard (SelectableCard.kt:30)");
                    }
                    Modifier clip = ClipKt.clip(companion, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium());
                    int i7 = ((i5 >> 9) & 14) | ((i5 << 3) & b.p);
                    Modifier modifier4 = companion;
                    ActionCardStyle actionCardStyle4 = primary;
                    Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(BorderKt.border(BackgroundKt.m646backgroundbw27NRU$default(clip, SelectableComponentStateKt.backgroundColorFor(primary, state, startRestartGroup, i7), null, 2, null), SelectableComponentStateKt.cardBorderFor(primary, state, startRestartGroup, i7).getBorderStroke(startRestartGroup, 0), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium()), false, null, null, null, onClick, 15, null);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m687clickableoSLSa3U$default);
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -893562748, "C44@1902L69,48@1981L835:SelectableCard.kt#o4hur0");
                    Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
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
                    Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                        m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                        m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                    }
                    Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -249760089, "C45@1952L9:SelectableCard.kt#o4hur0");
                    content.invoke(startRestartGroup, Integer.valueOf((i5 >> 12) & 14));
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(startRestartGroup, m1221padding3ABfNKs);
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
                    Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                        m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                        m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                    }
                    Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -21229439, "C:SelectableCard.kt#o4hur0");
                    if (state instanceof SelectableComponentState.Checkbox) {
                        startRestartGroup.startReplaceGroup(-1386156265);
                        ComposerKt.sourceInformation(startRestartGroup, "50@2117L365");
                        int i8 = WhenMappings.$EnumSwitchMapping$0[((SelectableComponentState.Checkbox) state).ordinal()];
                        if (i8 == 1) {
                            checkboxState = CheckboxState.Filled;
                        } else if (i8 == 2) {
                            checkboxState = CheckboxState.Partial;
                        } else {
                            if (i8 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            checkboxState = CheckboxState.Empty;
                        }
                        TickerCheckboxKt.TickerCheckbox(checkboxState, startRestartGroup, 0);
                        startRestartGroup.endReplaceGroup();
                    } else {
                        if (!(state instanceof SelectableComponentState.RadioButton)) {
                            startRestartGroup.startReplaceGroup(-1386158142);
                            startRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        startRestartGroup.startReplaceGroup(-1386142749);
                        ComposerKt.sourceInformation(startRestartGroup, "58@2543L249");
                        int i9 = WhenMappings.$EnumSwitchMapping$1[((SelectableComponentState.RadioButton) state).ordinal()];
                        if (i9 == 1) {
                            z = true;
                        } else {
                            if (i9 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            z = false;
                        }
                        TickerRadioKt.TickerRadio(z, startRestartGroup, 0);
                        startRestartGroup.endReplaceGroup();
                    }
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
                    modifier3 = modifier4;
                    actionCardStyle3 = actionCardStyle4;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit SelectableCard$lambda$3;
                            SelectableCard$lambda$3 = SelectableCardKt.SelectableCard$lambda$3(SelectableComponentState.this, onClick, modifier3, actionCardStyle3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return SelectableCard$lambda$3;
                        }
                    });
                    return;
                }
                return;
            }
            actionCardStyle2 = actionCardStyle;
            if ((i & 24576) == 0) {
            }
            i5 = i3;
            if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        actionCardStyle2 = actionCardStyle;
        if ((i & 24576) == 0) {
        }
        i5 = i3;
        if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final void Preview(final SelectableComponentState selectableComponentState, final ActionCardStyle actionCardStyle, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-612135063);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(state,style)71@2936L194,71@2921L209:SelectableCard.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(selectableComponentState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(actionCardStyle) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-612135063, i2, -1, "com.moneyfarm.ds.composables.Preview (SelectableCard.kt:70)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1747544429, true, new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$6;
                    Preview$lambda$6 = SelectableCardKt.Preview$lambda$6(SelectableComponentState.this, actionCardStyle, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$6;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$7;
                    Preview$lambda$7 = SelectableCardKt.Preview$lambda$7(SelectableComponentState.this, actionCardStyle, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$6(final SelectableComponentState selectableComponentState, final ActionCardStyle actionCardStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C72@2954L170,72@2946L178:SelectableCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1747544429, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (SelectableCard.kt:72)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(684973481, true, new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$6$lambda$5;
                    Preview$lambda$6$lambda$5 = SelectableCardKt.Preview$lambda$6$lambda$5(SelectableComponentState.this, actionCardStyle, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$6$lambda$5;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$6$lambda$5(SelectableComponentState selectableComponentState, ActionCardStyle actionCardStyle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C73@2968L146:SelectableCard.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(684973481, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (SelectableCard.kt:73)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 214374689, "C74@3037L63:SelectableCard.kt#o4hur0");
            SelectableComponentPreviewContent(selectableComponentState, actionCardStyle, composer, 0);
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

    public static final void SelectableComponentPreviewContent(SelectableComponentState state, ActionCardStyle style, Composer composer, final int i) {
        int i2;
        final SelectableComponentState selectableComponentState;
        final ActionCardStyle actionCardStyle;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(style, "style");
        Composer startRestartGroup = composer.startRestartGroup(352981465);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableComponentPreviewContent)N(state,style)85@3351L2,82@3262L479:SelectableCard.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(style) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            selectableComponentState = state;
            actionCardStyle = style;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(352981465, i2, -1, "com.moneyfarm.ds.composables.SelectableComponentPreviewContent (SelectableCard.kt:82)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -87221573, "CC(remember):SelectableCard.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda3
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
            selectableComponentState = state;
            actionCardStyle = style;
            SelectableCard(selectableComponentState, (Function0) rememberedValue, fillMaxWidth$default, actionCardStyle, ComposableSingletons$SelectableCardKt.INSTANCE.m11796getLambda$105143184$designSystem_playStoreRelease(), startRestartGroup, (i2 & 14) | 25008 | ((i2 << 6) & 7168), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableComponentPreviewContent$lambda$10;
                    SelectableComponentPreviewContent$lambda$10 = SelectableCardKt.SelectableComponentPreviewContent$lambda$10(SelectableComponentState.this, actionCardStyle, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableComponentPreviewContent$lambda$10;
                }
            });
        }
    }

    public static final void SelectableCardWithCheckboxFilledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-890430591);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithCheckboxFilledPreview)107@3914L90:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-890430591, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithCheckboxFilledPreview (SelectableCard.kt:106)");
            }
            Preview(SelectableComponentState.Checkbox.Filled, ActionCardStyle.Primary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithCheckboxFilledPreview$lambda$11;
                    SelectableCardWithCheckboxFilledPreview$lambda$11 = SelectableCardKt.SelectableCardWithCheckboxFilledPreview$lambda$11(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithCheckboxFilledPreview$lambda$11;
                }
            });
        }
    }

    public static final void SelectableCardWithCheckboxFilledSecondaryPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(338482059);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithCheckboxFilledSecondaryPreview)114@4188L92:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(338482059, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithCheckboxFilledSecondaryPreview (SelectableCard.kt:113)");
            }
            Preview(SelectableComponentState.Checkbox.Filled, ActionCardStyle.Secondary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithCheckboxFilledSecondaryPreview$lambda$12;
                    SelectableCardWithCheckboxFilledSecondaryPreview$lambda$12 = SelectableCardKt.SelectableCardWithCheckboxFilledSecondaryPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithCheckboxFilledSecondaryPreview$lambda$12;
                }
            });
        }
    }

    public static final void SelectableCardWithCheckboxPartialPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1783462556);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithCheckboxPartialPreview)121@4456L91:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1783462556, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithCheckboxPartialPreview (SelectableCard.kt:120)");
            }
            Preview(SelectableComponentState.Checkbox.Partial, ActionCardStyle.Primary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithCheckboxPartialPreview$lambda$13;
                    SelectableCardWithCheckboxPartialPreview$lambda$13 = SelectableCardKt.SelectableCardWithCheckboxPartialPreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithCheckboxPartialPreview$lambda$13;
                }
            });
        }
    }

    public static final void SelectableCardWithCheckboxPartialSecondaryPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-981056816);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithCheckboxPartialSecondaryPreview)128@4732L93:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-981056816, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithCheckboxPartialSecondaryPreview (SelectableCard.kt:127)");
            }
            Preview(SelectableComponentState.Checkbox.Partial, ActionCardStyle.Secondary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithCheckboxPartialSecondaryPreview$lambda$14;
                    SelectableCardWithCheckboxPartialSecondaryPreview$lambda$14 = SelectableCardKt.SelectableCardWithCheckboxPartialSecondaryPreview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithCheckboxPartialSecondaryPreview$lambda$14;
                }
            });
        }
    }

    public static final void SelectableCardWithCheckboxEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-547421808);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithCheckboxEmptyPreview)135@4999L89:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-547421808, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithCheckboxEmptyPreview (SelectableCard.kt:134)");
            }
            Preview(SelectableComponentState.Checkbox.Empty, ActionCardStyle.Primary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithCheckboxEmptyPreview$lambda$15;
                    SelectableCardWithCheckboxEmptyPreview$lambda$15 = SelectableCardKt.SelectableCardWithCheckboxEmptyPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithCheckboxEmptyPreview$lambda$15;
                }
            });
        }
    }

    public static final void SelectableCardWithCheckboxEmptySecondaryPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1161081252);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithCheckboxEmptySecondaryPreview)142@5271L91:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1161081252, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithCheckboxEmptySecondaryPreview (SelectableCard.kt:141)");
            }
            Preview(SelectableComponentState.Checkbox.Empty, ActionCardStyle.Secondary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithCheckboxEmptySecondaryPreview$lambda$16;
                    SelectableCardWithCheckboxEmptySecondaryPreview$lambda$16 = SelectableCardKt.SelectableCardWithCheckboxEmptySecondaryPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithCheckboxEmptySecondaryPreview$lambda$16;
                }
            });
        }
    }

    public static final void SelectableCardWithRadioFilledPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1105545731);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithRadioFilledPreview)149@5534L93:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1105545731, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithRadioFilledPreview (SelectableCard.kt:148)");
            }
            Preview(SelectableComponentState.RadioButton.Filled, ActionCardStyle.Primary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithRadioFilledPreview$lambda$17;
                    SelectableCardWithRadioFilledPreview$lambda$17 = SelectableCardKt.SelectableCardWithRadioFilledPreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithRadioFilledPreview$lambda$17;
                }
            });
        }
    }

    public static final void SelectableCardWithRadioFilledSecondaryPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-448838513);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithRadioFilledSecondaryPreview)156@5808L95:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-448838513, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithRadioFilledSecondaryPreview (SelectableCard.kt:155)");
            }
            Preview(SelectableComponentState.RadioButton.Filled, ActionCardStyle.Secondary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithRadioFilledSecondaryPreview$lambda$18;
                    SelectableCardWithRadioFilledSecondaryPreview$lambda$18 = SelectableCardKt.SelectableCardWithRadioFilledSecondaryPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithRadioFilledSecondaryPreview$lambda$18;
                }
            });
        }
    }

    public static final void SelectableCardWithRadioEmptyPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1662396308);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithRadioEmptyPreview)163@6074L92:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1662396308, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithRadioEmptyPreview (SelectableCard.kt:162)");
            }
            Preview(SelectableComponentState.RadioButton.Empty, ActionCardStyle.Primary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithRadioEmptyPreview$lambda$19;
                    SelectableCardWithRadioEmptyPreview$lambda$19 = SelectableCardKt.SelectableCardWithRadioEmptyPreview$lambda$19(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithRadioEmptyPreview$lambda$19;
                }
            });
        }
    }

    public static final void SelectableCardWithRadioEmptySecondaryPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(753183960);
        ComposerKt.sourceInformation(startRestartGroup, "C(SelectableCardWithRadioEmptySecondaryPreview)170@6346L94:SelectableCard.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(753183960, i, -1, "com.moneyfarm.ds.composables.SelectableCardWithRadioEmptySecondaryPreview (SelectableCard.kt:169)");
            }
            Preview(SelectableComponentState.RadioButton.Empty, ActionCardStyle.Secondary.INSTANCE, startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SelectableCardKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SelectableCardWithRadioEmptySecondaryPreview$lambda$20;
                    SelectableCardWithRadioEmptySecondaryPreview$lambda$20 = SelectableCardKt.SelectableCardWithRadioEmptySecondaryPreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SelectableCardWithRadioEmptySecondaryPreview$lambda$20;
                }
            });
        }
    }
}
