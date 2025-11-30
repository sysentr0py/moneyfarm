package com.moneyfarm.sections.quickactions;

import android.os.Parcelable;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.QuickActionButtonKt;
import com.moneyfarm.ds.composables.QuickActionButtonStyle;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.quickactions.QuickActionUIModel;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: QuickActionsSection.kt */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0002\u001a\u0014\u0010\t\u001a\u00020\n*\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001aw\u0010\r\u001a\u00020\u000e\"\b\b\u0000\u0010\u000f*\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000f0\u00130\u00122 \u0010\u0014\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000f0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u000e0\u00152\u001e\u0010\u0018\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000f0\u00130\u0012\u0012\u0004\u0012\u00020\u000e0\u00192\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u001b\u001a!\u0010'\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00130\u0012H\u0007¢\u0006\u0002\u0010(\u001a\r\u0010)\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010*\u001a\r\u0010+\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010*\u001a\r\u0010,\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010*\u001a\r\u0010-\u001a\u00020\u000eH\u0007¢\u0006\u0002\u0010*\"\u0015\u0010\u0000\u001a\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"!\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"!\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 \"!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 ¨\u0006."}, d2 = {"QuickActionSpacing", "Landroidx/compose/ui/unit/Dp;", "getQuickActionSpacing", "()F", "QuickActionMinSize", "getQuickActionMinSize", "maxVisibleQuickActions", "", "Landroidx/compose/foundation/layout/BoxWithConstraintsScope;", "quickActionSize", "Landroidx/compose/ui/Modifier;", "rowScope", "Landroidx/compose/foundation/layout/RowScope;", "QuickActionsSection", "", "CustomActionType", "Landroid/os/Parcelable;", "actions", "", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "onQuickActionClick", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "onShowCollapsedActions", "Lkotlin/Function1;", "modifier", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DummyQuickAction", "getDummyQuickAction$annotations", "()V", "getDummyQuickAction", "()Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "DummyDisabledQuickAction", "getDummyDisabledQuickAction$annotations", "getDummyDisabledQuickAction", "DummyCollapsedQuickAction", "getDummyCollapsedQuickAction$annotations", "getDummyCollapsedQuickAction", "QuickActionsSectionPreviewBase", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "QuickActionsSectionBelowMaxVisiblePreview", "(Landroidx/compose/runtime/Composer;I)V", "QuickActionsSectionEqualMaxVisiblePreview", "QuickActionsSectionAboveMaxVisiblePreview", "QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class QuickActionsSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSection$lambda$16(List list, Function2 function2, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        QuickActionsSection(list, function2, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSectionAboveMaxVisiblePreview$lambda$26(int i, Composer composer, int i2) {
        QuickActionsSectionAboveMaxVisiblePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSectionBelowMaxVisiblePreview$lambda$24(int i, Composer composer, int i2) {
        QuickActionsSectionBelowMaxVisiblePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview$lambda$27(int i, Composer composer, int i2) {
        QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSectionEqualMaxVisiblePreview$lambda$25(int i, Composer composer, int i2) {
        QuickActionsSectionEqualMaxVisiblePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSectionPreviewBase$lambda$23(List list, int i, Composer composer, int i2) {
        QuickActionsSectionPreviewBase(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void getDummyCollapsedQuickAction$annotations() {
    }

    public static /* synthetic */ void getDummyDisabledQuickAction$annotations() {
    }

    public static /* synthetic */ void getDummyQuickAction$annotations() {
    }

    private static final int maxVisibleQuickActions(BoxWithConstraintsScope boxWithConstraintsScope) {
        float f = 2;
        return RangesKt.coerceIn((int) ((boxWithConstraintsScope.mo1109getMaxWidthD9Ej5fM() + Dp.m8848constructorimpl(f)) / (Dp.m8848constructorimpl(76) + Dp.m8848constructorimpl(f))), 1, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <CustomActionType extends Parcelable> void QuickActionsSection(final List<QuickActionUIModel<CustomActionType>> actions, final Function2<? super QuickActionUIModel.ClickAction<? extends CustomActionType>, ? super ITrackableEvent, Unit> onQuickActionClick, final Function1<? super List<QuickActionUIModel<CustomActionType>>, Unit> onShowCollapsedActions, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(onQuickActionClick, "onQuickActionClick");
        Intrinsics.checkNotNullParameter(onShowCollapsedActions, "onShowCollapsedActions");
        Composer startRestartGroup = composer.startRestartGroup(1617615395);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionsSection)N(actions,onQuickActionClick,onShowCollapsedActions,modifier)54@2393L2018,54@2353L2058:QuickActionsSection.kt#fgoeut");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(actions) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onQuickActionClick) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onShowCollapsedActions) ? 256 : 128;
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
                    ComposerKt.traceEventStart(1617615395, i3, -1, "com.moneyfarm.sections.quickactions.QuickActionsSection (QuickActionsSection.kt:54)");
                }
                BoxWithConstraintsKt.BoxWithConstraints(modifier4, null, false, ComposableLambdaKt.rememberComposableLambda(-139115635, true, new Function3() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit QuickActionsSection$lambda$15;
                        QuickActionsSection$lambda$15 = QuickActionsSectionKt.QuickActionsSection$lambda$15(actions, onQuickActionClick, onShowCollapsedActions, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return QuickActionsSection$lambda$15;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 9) & 14) | 3072, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit QuickActionsSection$lambda$16;
                        QuickActionsSection$lambda$16 = QuickActionsSectionKt.QuickActionsSection$lambda$16(actions, onQuickActionClick, onShowCollapsedActions, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return QuickActionsSection$lambda$16;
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
    public static final Unit QuickActionsSection$lambda$15(List list, final Function2 function2, final Function1 function1, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        boolean z;
        Pair pair;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer2, "C57@2455L1954:QuickActionsSection.kt#fgoeut");
        int i2 = (i & 6) == 0 ? i | (composer2.changed(BoxWithConstraints) ? 4 : 2) : i;
        int i3 = 0;
        boolean z2 = true;
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-139115635, i2, -1, "com.moneyfarm.sections.quickactions.QuickActionsSection.<anonymous> (QuickActionsSection.kt:55)");
            }
            int maxVisibleQuickActions = maxVisibleQuickActions(BoxWithConstraints);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dp.m8848constructorimpl(2));
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -222207064, "C61@2616L7,62@2673L750:QuickActionsSection.kt#fgoeut");
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer2.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(composer2, 962664855, "CC(remember):QuickActionsSection.kt#9igjgp");
            boolean changed = composer2.changed(list) | composer2.changed(maxVisibleQuickActions);
            Object rememberedValue = composer2.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                List list2 = list;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    boolean z3 = z2;
                    if (((QuickActionUIModel) obj).getBehaviour() == QuickActionUIModel.Behaviour.Collapsed) {
                        arrayList.add(obj);
                    }
                    z2 = z3;
                }
                z = z2;
                ArrayList arrayList2 = arrayList;
                if (!arrayList2.isEmpty()) {
                    List take = CollectionsKt.take(CollectionsKt.minus((Iterable) list2, (Iterable) CollectionsKt.toSet(arrayList2)), maxVisibleQuickActions - 1);
                    pair = TuplesKt.to(take, CollectionsKt.minus((Iterable) list2, (Iterable) CollectionsKt.toSet(take)));
                } else if (list.size() > maxVisibleQuickActions) {
                    int i4 = maxVisibleQuickActions - 1;
                    pair = TuplesKt.to(list.subList(0, i4), list.subList(i4, list.size()));
                } else {
                    pair = TuplesKt.to(list, null);
                }
                rememberedValue = pair;
                composer2.updateRememberedValue(rememberedValue);
            } else {
                z = true;
            }
            Pair pair2 = (Pair) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            List list3 = (List) pair2.component1();
            final List list4 = (List) pair2.component2();
            composer2.startReplaceGroup(962689421);
            ComposerKt.sourceInformation(composer2, "*85@3532L53,86@3611L38,87@3677L56,84@3490L464");
            for (Object obj2 : list3) {
                int i5 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final QuickActionUIModel quickActionUIModel = (QuickActionUIModel) obj2;
                boolean z4 = z;
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(2000017498, z4, new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$5;
                        QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$5 = QuickActionsSectionKt.QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$5(QuickActionUIModel.this, (Composer) obj3, ((Integer) obj4).intValue());
                        return QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$5;
                    }
                }, composer2, 54);
                ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(591806747, z4, new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$6;
                        QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$6 = QuickActionsSectionKt.QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$6(SmithersContext.this, quickActionUIModel, (Composer) obj3, ((Integer) obj4).intValue());
                        return QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$6;
                    }
                }, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -773307908, "CC(remember):QuickActionsSection.kt#9igjgp");
                boolean changed2 = composer2.changed(function2) | composer2.changedInstance(quickActionUIModel);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$8$lambda$7;
                            QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$8$lambda$7 = QuickActionsSectionKt.QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$8$lambda$7(Function2.this, quickActionUIModel);
                            return QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$8$lambda$7;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                Function0 function0 = (Function0) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier quickActionSize = quickActionSize(Modifier.INSTANCE, rowScopeInstance);
                QuickActionButtonStyle quickActionButtonStyle = i3 == 0 ? QuickActionButtonStyle.Primary.INSTANCE : QuickActionButtonStyle.Secondary.INSTANCE;
                Composer composer3 = composer2;
                QuickActionButtonKt.QuickActionButton(rememberComposableLambda, rememberComposableLambda2, function0, quickActionSize, quickActionButtonStyle, quickActionUIModel.getEnabled(), composer3, 54 | (QuickActionButtonStyle.$stable << 12), 0);
                composer2 = composer3;
                i3 = i5;
                z = true;
            }
            composer2.endReplaceGroup();
            if (list4 == null) {
                composer2.startReplaceGroup(-220862627);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-220862626);
                ComposerKt.sourceInformation(composer2, "*97@4148L56,98@4232L30,95@4010L383");
                Function2<Composer, Integer, Unit> lambda$1169443684$app_playStoreRelease = ComposableSingletons$QuickActionsSectionKt.INSTANCE.getLambda$1169443684$app_playStoreRelease();
                ComposableLambda rememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1893392317, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$10;
                        QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$10 = QuickActionsSectionKt.QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$10(SmithersContext.this, (Composer) obj3, ((Integer) obj4).intValue());
                        return QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$10;
                    }
                }, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1730138344, "CC(remember):QuickActionsSection.kt#9igjgp");
                boolean changed3 = composer2.changed(function1) | composer2.changedInstance(list4);
                Object rememberedValue3 = composer2.rememberedValue();
                if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11;
                            QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11 = QuickActionsSectionKt.QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(Function1.this, list4);
                            return QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                QuickActionButtonKt.QuickActionButton(lambda$1169443684$app_playStoreRelease, rememberComposableLambda3, (Function0) rememberedValue3, quickActionSize(Modifier.INSTANCE, rowScopeInstance), QuickActionButtonStyle.Secondary.INSTANCE, false, composer2, (QuickActionButtonStyle.Secondary.$stable << 12) | 54, 32);
                composer.endReplaceGroup();
            }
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
    public static final Unit QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$5(QuickActionUIModel quickActionUIModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C85@3534L49:QuickActionsSection.kt#fgoeut");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2000017498, i, -1, "com.moneyfarm.sections.quickactions.QuickActionsSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickActionsSection.kt:85)");
            }
            UniconKt.m12227UniconfWhpE4E(quickActionUIModel.getIcon(), null, null, 0L, false, 0, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$6(SmithersContext smithersContext, QuickActionUIModel quickActionUIModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C86@3613L34:QuickActionsSection.kt#fgoeut");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(591806747, i, -1, "com.moneyfarm.sections.quickactions.QuickActionsSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickActionsSection.kt:86)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(quickActionUIModel.m20628getLabelJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSection$lambda$15$lambda$14$lambda$9$lambda$8$lambda$7(Function2 function2, QuickActionUIModel quickActionUIModel) {
        function2.invoke(quickActionUIModel.getClickAction(), quickActionUIModel.getTrackingEvent());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$10(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C97@4150L52:QuickActionsSection.kt#fgoeut");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1893392317, i, -1, "com.moneyfarm.sections.quickactions.QuickActionsSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QuickActionsSection.kt:97)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13915getGenericMoreJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSection$lambda$15$lambda$14$lambda$13$lambda$12$lambda$11(Function1 function1, List list) {
        function1.invoke(list);
        return Unit.INSTANCE;
    }

    public static final QuickActionUIModel<Parcelable> getDummyQuickAction() {
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null);
    }

    public static final QuickActionUIModel<Parcelable> getDummyDisabledQuickAction() {
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("user-check-01"), MfSSmithersKey.INSTANCE.m13457getDashboardQuickActionsWithdrawTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13456getDashboardQuickActionsWithdrawDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, 224, null);
    }

    public static final QuickActionUIModel<Parcelable> getDummyCollapsedQuickAction() {
        return new QuickActionUIModel<>(HugeIcons.INSTANCE.getIcon("fry"), MfSSmithersKey.INSTANCE.m13452getDashboardQuickActionsTopUpTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13451getDashboardQuickActionsTopUpDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, QuickActionUIModel.Behaviour.Collapsed, null, null, 208, null);
    }

    public static final void QuickActionsSectionPreviewBase(final List<QuickActionUIModel<Parcelable>> actions, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer startRestartGroup = composer.startRestartGroup(-1232702568);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionsSectionPreviewBase)N(actions)137@5762L371,137@5747L386:QuickActionsSection.kt#fgoeut");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(actions) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1232702568, i2, -1, "com.moneyfarm.sections.quickactions.QuickActionsSectionPreviewBase (QuickActionsSection.kt:137)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1752910100, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionsSectionPreviewBase$lambda$22;
                    QuickActionsSectionPreviewBase$lambda$22 = QuickActionsSectionKt.QuickActionsSectionPreviewBase$lambda$22(actions, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionsSectionPreviewBase$lambda$22;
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionsSectionPreviewBase$lambda$23;
                    QuickActionsSectionPreviewBase$lambda$23 = QuickActionsSectionKt.QuickActionsSectionPreviewBase$lambda$23(actions, i, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionsSectionPreviewBase$lambda$23;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSectionPreviewBase$lambda$22(final List list, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C138@5784L347,138@5768L363:QuickActionsSection.kt#fgoeut");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1752910100, i, -1, "com.moneyfarm.sections.quickactions.QuickActionsSectionPreviewBase.<anonymous> (QuickActionsSection.kt:138)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(1665640436, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionsSectionPreviewBase$lambda$22$lambda$21;
                    QuickActionsSectionPreviewBase$lambda$22$lambda$21 = QuickActionsSectionKt.QuickActionsSectionPreviewBase$lambda$22$lambda$21(list, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionsSectionPreviewBase$lambda$22$lambda$21;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSectionPreviewBase$lambda$22$lambda$21(List list, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C141@5890L6,145@6062L11,146@6112L3,139@5794L331:QuickActionsSection.kt#fgoeut");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1665640436, i, -1, "com.moneyfarm.sections.quickactions.QuickActionsSectionPreviewBase.<anonymous>.<anonymous> (QuickActionsSection.kt:139)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m1221padding3ABfNKs(BackgroundKt.m646backgroundbw27NRU$default(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU(), null, 2, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1342333505, "CC(remember):QuickActionsSection.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$18$lambda$17;
                        QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$18$lambda$17 = QuickActionsSectionKt.QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$18$lambda$17((QuickActionUIModel.ClickAction) obj, (ITrackableEvent) obj2);
                        return QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$18$lambda$17;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1342331913, "CC(remember):QuickActionsSection.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$20$lambda$19;
                        QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$20$lambda$19 = QuickActionsSectionKt.QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$20$lambda$19((List) obj);
                        return QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$20$lambda$19;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            QuickActionsSection(list, function2, (Function1) rememberedValue2, fillMaxWidth$default, composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$18$lambda$17(QuickActionUIModel.ClickAction clickAction, ITrackableEvent iTrackableEvent) {
        Intrinsics.checkNotNullParameter(clickAction, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickActionsSectionPreviewBase$lambda$22$lambda$21$lambda$20$lambda$19(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void QuickActionsSectionBelowMaxVisiblePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1883686420);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionsSectionBelowMaxVisiblePreview)154@6270L106:QuickActionsSection.kt#fgoeut");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1883686420, i, -1, "com.moneyfarm.sections.quickactions.QuickActionsSectionBelowMaxVisiblePreview (QuickActionsSection.kt:154)");
            }
            QuickActionsSectionPreviewBase(CollectionsKt.listOf((Object[]) new QuickActionUIModel[]{new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("user-check-01"), MfSSmithersKey.INSTANCE.m13457getDashboardQuickActionsWithdrawTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13456getDashboardQuickActionsWithdrawDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, 224, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null)}), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionsSectionBelowMaxVisiblePreview$lambda$24;
                    QuickActionsSectionBelowMaxVisiblePreview$lambda$24 = QuickActionsSectionKt.QuickActionsSectionBelowMaxVisiblePreview$lambda$24(i, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionsSectionBelowMaxVisiblePreview$lambda$24;
                }
            });
        }
    }

    public static final void QuickActionsSectionEqualMaxVisiblePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1127106255);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionsSectionEqualMaxVisiblePreview)161@6513L124:QuickActionsSection.kt#fgoeut");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1127106255, i, -1, "com.moneyfarm.sections.quickactions.QuickActionsSectionEqualMaxVisiblePreview (QuickActionsSection.kt:161)");
            }
            QuickActionsSectionPreviewBase(CollectionsKt.listOf((Object[]) new QuickActionUIModel[]{new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("user-check-01"), MfSSmithersKey.INSTANCE.m13457getDashboardQuickActionsWithdrawTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13456getDashboardQuickActionsWithdrawDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, 224, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null)}), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionsSectionEqualMaxVisiblePreview$lambda$25;
                    QuickActionsSectionEqualMaxVisiblePreview$lambda$25 = QuickActionsSectionKt.QuickActionsSectionEqualMaxVisiblePreview$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionsSectionEqualMaxVisiblePreview$lambda$25;
                }
            });
        }
    }

    public static final void QuickActionsSectionAboveMaxVisiblePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-584299736);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionsSectionAboveMaxVisiblePreview)168@6774L142:QuickActionsSection.kt#fgoeut");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-584299736, i, -1, "com.moneyfarm.sections.quickactions.QuickActionsSectionAboveMaxVisiblePreview (QuickActionsSection.kt:168)");
            }
            QuickActionsSectionPreviewBase(CollectionsKt.listOf((Object[]) new QuickActionUIModel[]{new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("user-check-01"), MfSSmithersKey.INSTANCE.m13457getDashboardQuickActionsWithdrawTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13456getDashboardQuickActionsWithdrawDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, 224, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null)}), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionsSectionAboveMaxVisiblePreview$lambda$26;
                    QuickActionsSectionAboveMaxVisiblePreview$lambda$26 = QuickActionsSectionKt.QuickActionsSectionAboveMaxVisiblePreview$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionsSectionAboveMaxVisiblePreview$lambda$26;
                }
            });
        }
    }

    public static final void QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-661326872);
        ComposerKt.sourceInformation(startRestartGroup, "C(QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview)175@7073L115:QuickActionsSection.kt#fgoeut");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-661326872, i, -1, "com.moneyfarm.sections.quickactions.QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview (QuickActionsSection.kt:175)");
            }
            QuickActionsSectionPreviewBase(CollectionsKt.listOf((Object[]) new QuickActionUIModel[]{new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("user-check-01"), MfSSmithersKey.INSTANCE.m13457getDashboardQuickActionsWithdrawTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13456getDashboardQuickActionsWithdrawDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, 224, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("fry"), MfSSmithersKey.INSTANCE.m13452getDashboardQuickActionsTopUpTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13451getDashboardQuickActionsTopUpDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, QuickActionUIModel.Behaviour.Collapsed, null, null, 208, null), new QuickActionUIModel(HugeIcons.INSTANCE.getIcon("view"), MfSSmithersKey.INSTANCE.m13427getDashboardQuickActionsBuyAndSellTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m13426getDashboardQuickActionsBuyAndSellDescriptionJxLJQgU(), new QuickActionUIModel.ClickAction.GoToRoute(new AppRoute.RouteToInvite()), false, null, null, null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, null)}), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.quickactions.QuickActionsSectionKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview$lambda$27;
                    QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview$lambda$27 = QuickActionsSectionKt.QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview$lambda$27(i, (Composer) obj, ((Integer) obj2).intValue());
                    return QuickActionsSectionBelowMaxVisibleWithCollapsedActionsPreview$lambda$27;
                }
            });
        }
    }

    private static final float getQuickActionSpacing() {
        return Dp.m8848constructorimpl(2);
    }

    private static final float getQuickActionMinSize() {
        return Dp.m8848constructorimpl(76);
    }

    private static final Modifier quickActionSize(Modifier modifier, RowScope rowScope) {
        return RowScope.weight$default(rowScope, SizeKt.m1280widthInVpY3zN4$default(modifier, Dp.m8848constructorimpl(76), 0.0f, 2, null), 1.0f, false, 2, null);
    }
}
