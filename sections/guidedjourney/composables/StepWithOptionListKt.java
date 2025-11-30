package com.moneyfarm.sections.guidedjourney.composables;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.guidedjourney.shared.OptionStyle;
import com.moneyfarm.sections.guidedjourney.shared.StepStyle;
import com.moneyfarm.sections.guidedjourney.uimodel.UiOption;
import com.moneyfarm.sections.guidedjourney.uimodel.UiStep;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StepWithOptionList.kt */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a^\u0010\u0007\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002\u001a \u0010\u0017\u001a\u00020\u00012\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00010\u0019¢\u0006\u0002\b\u001aH\u0003¢\u0006\u0002\u0010\u001b\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010 \u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010!\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010\"\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010#\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001d\u001a\r\u0010$\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\u0015\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010'\u001a\r\u0010(\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d\u001a\r\u0010)\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001d¨\u0006*"}, d2 = {"StepWithOptionList", "", "modifier", "Landroidx/compose/ui/Modifier;", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithOptionList;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/guidedjourney/uimodel/UiStep$StepWithOptionList;Landroidx/compose/runtime/Composer;II)V", "add", "", "Lcom/moneyfarm/sections/guidedjourney/uimodel/UiOption;", "index", "", "id", "", "title", "subtitle", "icon", "Lcom/moneyfarm/ds/IconInterface;", "style", "Lcom/moneyfarm/sections/guidedjourney/shared/OptionStyle;", "tags", "", "Lcom/moneyfarm/ds/composables/models/Tag;", "Preview", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "StepCollectionContent", "(Landroidx/compose/runtime/Composer;I)V", "StepCollectionContentPreview", "StepCollectionWithLongTextsContent", "StepCollectionWithLongTextsContentPreview", "StepFormContent", "StepFormContentPreview", "StepFormWithLongTextsContent", "StepFormWithLongTextsContentPreview", "StepFormWithAlertsContent", "alertsCount", "(ILandroidx/compose/runtime/Composer;I)V", "StepFormWithAlertContentPreview", "StepFormWithAlertsContentPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class StepWithOptionListKt {

    /* compiled from: StepWithOptionList.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OptionStyle.values().length];
            try {
                iArr[OptionStyle.Choice.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OptionStyle.Grid.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OptionStyle.List.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$11(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepCollectionContent$lambda$15(int i, Composer composer, int i2) {
        StepCollectionContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepCollectionContentPreview$lambda$16(int i, Composer composer, int i2) {
        StepCollectionContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepCollectionWithLongTextsContent$lambda$22(int i, Composer composer, int i2) {
        StepCollectionWithLongTextsContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepCollectionWithLongTextsContentPreview$lambda$23(int i, Composer composer, int i2) {
        StepCollectionWithLongTextsContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepFormContent$lambda$26(int i, Composer composer, int i2) {
        StepFormContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepFormContentPreview$lambda$27(int i, Composer composer, int i2) {
        StepFormContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepFormWithAlertContentPreview$lambda$38(int i, Composer composer, int i2) {
        StepFormWithAlertContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepFormWithAlertsContent$lambda$37(int i, int i2, Composer composer, int i3) {
        StepFormWithAlertsContent(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepFormWithAlertsContentPreview$lambda$39(int i, Composer composer, int i2) {
        StepFormWithAlertsContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepFormWithLongTextsContent$lambda$31(int i, Composer composer, int i2) {
        StepFormWithLongTextsContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepFormWithLongTextsContentPreview$lambda$32(int i, Composer composer, int i2) {
        StepFormWithLongTextsContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepWithOptionList$lambda$7(Modifier modifier, UiStep.StepWithOptionList stepWithOptionList, int i, int i2, Composer composer, int i3) {
        StepWithOptionList(modifier, stepWithOptionList, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void StepWithOptionList(Modifier modifier, final UiStep.StepWithOptionList step, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Intrinsics.checkNotNullParameter(step, "step");
        Composer startRestartGroup = composer.startRestartGroup(2110808691);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepWithOptionList)N(modifier,step)*36@1657L21,34@1593L2908:StepWithOptionList.kt#6rgw39");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = i | (startRestartGroup.changed(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(step) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2110808691, i3, -1, "com.moneyfarm.sections.guidedjourney.composables.StepWithOptionList (StepWithOptionList.kt:33)");
            }
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(modifier3, ScrollKt.rememberScrollState(0, startRestartGroup, 0, 1), false, null, false, 14, null);
            Modifier modifier4 = modifier3;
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1470680528, "C46@1973L10,47@2023L6,38@1696L362,50@2068L10,60@2427L2068,53@2146L2349:StepWithOptionList.kt#6rgw39");
            TextKt.m2626Text4IGK_g(step.getTitle(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH3(), startRestartGroup, 0, 0, 65528);
            startRestartGroup = startRestartGroup;
            SpacersKt.Spacer24(startRestartGroup, 0);
            final float m8848constructorimpl = Dp.m8848constructorimpl(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM() / 2);
            FlowLayoutKt.FlowRow(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m8848constructorimpl(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM() - m8848constructorimpl), 0.0f, Dp.m8848constructorimpl(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM() - m8848constructorimpl), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 2, null), null, null, null, 0, 0, ComposableLambdaKt.rememberComposableLambda(210141183, true, new Function3() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit StepWithOptionList$lambda$6$lambda$5$lambda$4;
                    StepWithOptionList$lambda$6$lambda$5$lambda$4 = StepWithOptionListKt.StepWithOptionList$lambda$6$lambda$5$lambda$4(UiStep.StepWithOptionList.this, m8848constructorimpl, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return StepWithOptionList$lambda$6$lambda$5$lambda$4;
                }
            }, startRestartGroup, 54), startRestartGroup, 1572864, 62);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepWithOptionList$lambda$7;
                    StepWithOptionList$lambda$7 = StepWithOptionListKt.StepWithOptionList$lambda$7(Modifier.this, step, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return StepWithOptionList$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StepWithOptionList$lambda$6$lambda$5$lambda$4(UiStep.StepWithOptionList stepWithOptionList, float f, FlowRowScope FlowRow, Composer composer, int i) {
        float m12346getXsD9Ej5fM;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer2, "C:StepWithOptionList.kt#6rgw39");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(210141183, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepWithOptionList.<anonymous>.<anonymous>.<anonymous> (StepWithOptionList.kt:61)");
            }
            composer2.startReplaceGroup(82216043);
            ComposerKt.sourceInformation(composer2, "*62@2499L1134");
            int i2 = 0;
            for (Object obj : stepWithOptionList.getOptions()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UiOption uiOption = (UiOption) obj;
                Modifier.Companion companion = Modifier.INSTANCE;
                int i4 = WhenMappings.$EnumSwitchMapping$0[uiOption.getStyle().ordinal()];
                float f2 = 1.0f;
                if (i4 != 1) {
                    if (i4 == 2) {
                        f2 = 0.5f;
                    } else if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                Modifier fillMaxWidth = SizeKt.fillMaxWidth(companion, f2);
                int i5 = WhenMappings.$EnumSwitchMapping$0[uiOption.getStyle().ordinal()];
                if (i5 == 1) {
                    m12346getXsD9Ej5fM = Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM();
                } else if (i5 == 2) {
                    m12346getXsD9Ej5fM = Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM();
                } else {
                    if (i5 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m12346getXsD9Ej5fM = Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM();
                }
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(fillMaxWidth, f, 0.0f, f, m12346getXsD9Ej5fM, 2, null);
                OptionStyle style = uiOption.getStyle();
                IconInterface icon = uiOption.getIcon();
                String title = uiOption.getTitle();
                String subtitle = uiOption.getSubtitle();
                List<Tag> tags = uiOption.getTags();
                if (tags == null) {
                    tags = CollectionsKt.emptyList();
                }
                OptionKt.Option(m1225paddingqDBjuR0$default, style, icon, title, subtitle, tags, uiOption.getCallback(), composer, 0, 0);
                UiOption uiOption2 = (UiOption) CollectionsKt.getOrNull(stepWithOptionList.getOptions(), i3);
                if (uiOption2 == null) {
                    composer.startReplaceGroup(1052750850);
                } else {
                    composer.startReplaceGroup(1052750851);
                    ComposerKt.sourceInformation(composer, "");
                    if (uiOption.getStyle() == uiOption2.getStyle()) {
                        composer.startReplaceGroup(-1303650293);
                    } else {
                        composer.startReplaceGroup(-1299930479);
                        ComposerKt.sourceInformation(composer, "90@3773L10");
                        SpacersKt.Spacer12(composer, 0);
                    }
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
                composer2 = composer;
                i2 = i3;
            }
            Composer composer3 = composer2;
            composer3.endReplaceGroup();
            if (stepWithOptionList.getAlerts() == null) {
                composer3.startReplaceGroup(-1744894864);
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(-1744894863);
                ComposerKt.sourceInformation(composer3, "*96@3881L10");
                SpacersKt.Spacer24(composer3, 0);
                composer3.startReplaceGroup(82262154);
                ComposerKt.sourceInformation(composer3, "*99@3955L498");
                Iterator<T> it = stepWithOptionList.getAlerts().iterator();
                while (it.hasNext()) {
                    AlertKt.Alert(null, (String) it.next(), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f, 0.0f, f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 2, null), new AlertStyle.Tip(null, 1, null), null, false, composer, (AlertStyle.Tip.$stable << 9) | 6, 48);
                }
                composer.endReplaceGroup();
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ void add$default(List list, int i, String str, String str2, String str3, IconInterface iconInterface, OptionStyle optionStyle, List list2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "item" + i;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = "Item " + i;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            iconInterface = HugeIcons.INSTANCE.getIcon("filter-horizontal");
        }
        IconInterface iconInterface2 = iconInterface;
        if ((i2 & 64) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        add(list, i, str4, str5, str6, iconInterface2, optionStyle, list2);
    }

    private static final void add(List<UiOption> list, int i, String str, String str2, String str3, IconInterface iconInterface, OptionStyle optionStyle, List<Tag> list2) {
        list.add(new UiOption(str, optionStyle, str2, str3, iconInterface, list2, new Function0() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                unit = Unit.INSTANCE;
                return unit;
            }
        }));
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-1625165285);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)140@5065L57,140@5050L72:StepWithOptionList.kt#6rgw39");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1625165285, i2, -1, "com.moneyfarm.sections.guidedjourney.composables.Preview (StepWithOptionList.kt:139)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-143152745, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$10;
                    Preview$lambda$10 = StepWithOptionListKt.Preview$lambda$10(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$11;
                    Preview$lambda$11 = StepWithOptionListKt.Preview$lambda$11(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$10(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C141@5083L33,141@5075L41:StepWithOptionList.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-143152745, i, -1, "com.moneyfarm.sections.guidedjourney.composables.Preview.<anonymous> (StepWithOptionList.kt:141)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1285293093, true, new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$10$lambda$9;
                    Preview$lambda$10$lambda$9 = StepWithOptionListKt.Preview$lambda$10$lambda$9(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$10$lambda$9(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C142@5097L9:StepWithOptionList.kt#6rgw39");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1285293093, i, -1, "com.moneyfarm.sections.guidedjourney.composables.Preview.<anonymous>.<anonymous> (StepWithOptionList.kt:142)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void StepCollectionContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1135043439);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepCollectionContent)149@5187L404:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1135043439, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepCollectionContent (StepWithOptionList.kt:149)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            StepStyle stepStyle = StepStyle.Collection;
            List createListBuilder = CollectionsKt.createListBuilder();
            int i2 = 0;
            int i3 = 0;
            while (i2 < 4) {
                int i4 = i3 + 1;
                add$default(createListBuilder, i4, null, null, null, null, OptionStyle.Grid, null, 94, null);
                i2++;
                i3 = i4;
            }
            int i5 = 0;
            while (i5 < 3) {
                int i6 = i3 + 1;
                add$default(createListBuilder, i6, null, null, null, null, OptionStyle.List, null, 94, null);
                i5++;
                i3 = i6;
            }
            Unit unit = Unit.INSTANCE;
            StepKt.Step(fillMaxSize$default, new UiStep.StepWithOptionList(AddPensionActivity.STEP_ID, stepStyle, "Step title", CollectionsKt.build(createListBuilder), null), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepCollectionContent$lambda$15;
                    StepCollectionContent$lambda$15 = StepWithOptionListKt.StepCollectionContent$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepCollectionContent$lambda$15;
                }
            });
        }
    }

    public static final void StepCollectionContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(152039255);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepCollectionContentPreview)168@5761L47:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(152039255, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepCollectionContentPreview (StepWithOptionList.kt:167)");
            }
            Preview(ComposableSingletons$StepWithOptionListKt.INSTANCE.m18838getLambda$298391014$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepCollectionContentPreview$lambda$16;
                    StepCollectionContentPreview$lambda$16 = StepWithOptionListKt.StepCollectionContentPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepCollectionContentPreview$lambda$16;
                }
            });
        }
    }

    public static final void StepCollectionWithLongTextsContent(Composer composer, final int i) {
        String str;
        String str2;
        String str3;
        Composer startRestartGroup = composer.startRestartGroup(-1135385091);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepCollectionWithLongTextsContent)175@5886L726:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1135385091, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepCollectionWithLongTextsContent (StepWithOptionList.kt:175)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            StepStyle stepStyle = StepStyle.Collection;
            List createListBuilder = CollectionsKt.createListBuilder();
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                str = "very very  very ";
                str2 = "long title";
                str3 = "Item with ";
                if (i2 >= 4) {
                    break;
                }
                for (int i4 = 0; i4 < i3; i4++) {
                    sb.append("very very  very ");
                }
                i3++;
                add$default(createListBuilder, i3, null, "Item with " + ((Object) sb) + "long title", null, null, OptionStyle.Grid, null, 90, null);
                i2++;
            }
            int i5 = 0;
            while (i5 < 3) {
                for (int i6 = 0; i6 < i3; i6++) {
                    sb.append(str);
                }
                i3++;
                add$default(createListBuilder, i3, null, str3 + ((Object) sb) + str2, null, null, OptionStyle.List, null, 90, null);
                i5++;
                str3 = str3;
                str2 = str2;
                str = str;
            }
            Unit unit = Unit.INSTANCE;
            StepKt.Step(fillMaxSize$default, new UiStep.StepWithOptionList(AddPensionActivity.STEP_ID, stepStyle, "Step with very very very very very long title", CollectionsKt.build(createListBuilder), null), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepCollectionWithLongTextsContent$lambda$22;
                    StepCollectionWithLongTextsContent$lambda$22 = StepWithOptionListKt.StepCollectionWithLongTextsContent$lambda$22(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepCollectionWithLongTextsContent$lambda$22;
                }
            });
        }
    }

    public static final void StepCollectionWithLongTextsContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1693453205);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepCollectionWithLongTextsContentPreview)201@6795L60:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1693453205, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepCollectionWithLongTextsContentPreview (StepWithOptionList.kt:200)");
            }
            Preview(ComposableSingletons$StepWithOptionListKt.INSTANCE.getLambda$1719651976$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepCollectionWithLongTextsContentPreview$lambda$23;
                    StepCollectionWithLongTextsContentPreview$lambda$23 = StepWithOptionListKt.StepCollectionWithLongTextsContentPreview$lambda$23(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepCollectionWithLongTextsContentPreview$lambda$23;
                }
            });
        }
    }

    public static final void StepFormContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(418921643);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepFormContent)208@6914L362:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(418921643, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepFormContent (StepWithOptionList.kt:208)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            StepStyle stepStyle = StepStyle.Form;
            List createListBuilder = CollectionsKt.createListBuilder();
            int i2 = 0;
            int i3 = 0;
            while (i2 < 3) {
                int i4 = i3 + 1;
                add$default(createListBuilder, i4, null, null, "Item " + i4 + " subtitle", null, OptionStyle.Choice, null, 86, null);
                i2++;
                i3 = i4;
            }
            Unit unit = Unit.INSTANCE;
            StepKt.Step(fillMaxSize$default, new UiStep.StepWithOptionList(AddPensionActivity.STEP_ID, stepStyle, "Step title", CollectionsKt.build(createListBuilder), null), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepFormContent$lambda$26;
                    StepFormContent$lambda$26 = StepWithOptionListKt.StepFormContent$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepFormContent$lambda$26;
                }
            });
        }
    }

    public static final void StepFormContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1417338365);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepFormContentPreview)226@7440L41:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1417338365, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepFormContentPreview (StepWithOptionList.kt:225)");
            }
            Preview(ComposableSingletons$StepWithOptionListKt.INSTANCE.getLambda$1981409024$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepFormContentPreview$lambda$27;
                    StepFormContentPreview$lambda$27 = StepWithOptionListKt.StepFormContentPreview$lambda$27(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepFormContentPreview$lambda$27;
                }
            });
        }
    }

    public static final void StepFormWithLongTextsContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1466023901);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepFormWithLongTextsContent)233@7553L577:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1466023901, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepFormWithLongTextsContent (StepWithOptionList.kt:233)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            StepStyle stepStyle = StepStyle.Collection;
            List createListBuilder = CollectionsKt.createListBuilder();
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            for (int i3 = 0; i3 < 3; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    sb.append("very very  very ");
                }
                i2++;
                add$default(createListBuilder, i2, null, "Item with " + ((Object) sb) + "long title", "Item with " + ((Object) sb) + "long subtitle", null, OptionStyle.Choice, null, 82, null);
            }
            Unit unit = Unit.INSTANCE;
            StepKt.Step(fillMaxSize$default, new UiStep.StepWithOptionList(AddPensionActivity.STEP_ID, stepStyle, "Step with very very very very very long title", CollectionsKt.build(createListBuilder), null), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepFormWithLongTextsContent$lambda$31;
                    StepFormWithLongTextsContent$lambda$31 = StepWithOptionListKt.StepFormWithLongTextsContent$lambda$31(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepFormWithLongTextsContent$lambda$31;
                }
            });
        }
    }

    public static final void StepFormWithLongTextsContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1395164037);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepFormWithLongTextsContentPreview)255@8307L54:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1395164037, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepFormWithLongTextsContentPreview (StepWithOptionList.kt:254)");
            }
            Preview(ComposableSingletons$StepWithOptionListKt.INSTANCE.getLambda$2107209570$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepFormWithLongTextsContentPreview$lambda$32;
                    StepFormWithLongTextsContentPreview$lambda$32 = StepWithOptionListKt.StepFormWithLongTextsContentPreview$lambda$32(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepFormWithLongTextsContentPreview$lambda$32;
                }
            });
        }
    }

    public static final void StepFormWithAlertsContent(final int i, Composer composer, final int i2) {
        Composer startRestartGroup = composer.startRestartGroup(1516920659);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepFormWithAlertsContent)N(alertsCount)262@8446L463:StepWithOptionList.kt#6rgw39");
        int i3 = (i2 & 6) == 0 ? (startRestartGroup.changed(i) ? 4 : 2) | i2 : i2;
        if (!startRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1516920659, i3, -1, "com.moneyfarm.sections.guidedjourney.composables.StepFormWithAlertsContent (StepWithOptionList.kt:262)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            StepStyle stepStyle = StepStyle.Form;
            List createListBuilder = CollectionsKt.createListBuilder();
            int i4 = 0;
            int i5 = 0;
            while (i4 < 3) {
                int i6 = i5 + 1;
                add$default(createListBuilder, i6, null, null, "Item " + i6 + " subtitle", null, OptionStyle.Choice, null, 86, null);
                i4++;
                i5 = i6;
            }
            Unit unit = Unit.INSTANCE;
            List build = CollectionsKt.build(createListBuilder);
            List createListBuilder2 = CollectionsKt.createListBuilder();
            int i7 = 0;
            for (int i8 = 0; i8 < i; i8++) {
                i7++;
                createListBuilder2.add("Alert " + i7 + " label");
            }
            Unit unit2 = Unit.INSTANCE;
            StepKt.Step(fillMaxSize$default, new UiStep.StepWithOptionList(AddPensionActivity.STEP_ID, stepStyle, "Step title", build, CollectionsKt.build(createListBuilder2)), startRestartGroup, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepFormWithAlertsContent$lambda$37;
                    StepFormWithAlertsContent$lambda$37 = StepWithOptionListKt.StepFormWithAlertsContent$lambda$37(i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return StepFormWithAlertsContent$lambda$37;
                }
            });
        }
    }

    public static final void StepFormWithAlertContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(709407255);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepFormWithAlertContentPreview)283@9082L66:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(709407255, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepFormWithAlertContentPreview (StepWithOptionList.kt:282)");
            }
            Preview(ComposableSingletons$StepWithOptionListKt.INSTANCE.m18840getLambda$580903820$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepFormWithAlertContentPreview$lambda$38;
                    StepFormWithAlertContentPreview$lambda$38 = StepWithOptionListKt.StepFormWithAlertContentPreview$lambda$38(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepFormWithAlertContentPreview$lambda$38;
                }
            });
        }
    }

    public static final void StepFormWithAlertsContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1310768410);
        ComposerKt.sourceInformation(startRestartGroup, "C(StepFormWithAlertsContentPreview)292@9324L66:StepWithOptionList.kt#6rgw39");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1310768410, i, -1, "com.moneyfarm.sections.guidedjourney.composables.StepFormWithAlertsContentPreview (StepWithOptionList.kt:291)");
            }
            Preview(ComposableSingletons$StepWithOptionListKt.INSTANCE.m18839getLambda$34169251$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.guidedjourney.composables.StepWithOptionListKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit StepFormWithAlertsContentPreview$lambda$39;
                    StepFormWithAlertsContentPreview$lambda$39 = StepWithOptionListKt.StepFormWithAlertsContentPreview$lambda$39(i, (Composer) obj, ((Integer) obj2).intValue());
                    return StepFormWithAlertsContentPreview$lambda$39;
                }
            });
        }
    }
}
