package com.moneyfarm.ds.composables;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.OffsetKt;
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
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.salesforce.marketingcloud.push.g;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: SegmentedControl.kt */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aZ\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\u0010\u001a \u0010\u0011\u001a\u00020\u00012\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u0013¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0002\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0019\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0017¨\u0006\u001b²\u0006\n\u0010\u001c\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u001eX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"SegmentedControl", "", "variant", "Lcom/moneyfarm/ds/composables/Variant;", "segments", "", "", "modifier", "Landroidx/compose/ui/Modifier;", "selectedSegment", "", "onSelected", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "index", "(Lcom/moneyfarm/ds/composables/Variant;Ljava/util/List;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Preview", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SegmentedControlPrimary", "(Landroidx/compose/runtime/Composer;I)V", "SegmentedControlPrimary2", "SegmentedControlSecondary", "SegmentedControlSecondary2", "designSystem_playStoreRelease", "selectedIndex", "rowHeight", "Landroidx/compose/ui/unit/Dp;", "cursorWidth", "cursorOffset"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SegmentedControlKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$27(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedControl$lambda$23(Variant variant, List list, Modifier modifier, int i, Function1 function1, int i2, int i3, Composer composer, int i4) {
        SegmentedControl(variant, list, modifier, i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedControlPrimary$lambda$28(int i, Composer composer, int i2) {
        SegmentedControlPrimary(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedControlPrimary2$lambda$29(int i, Composer composer, int i2) {
        SegmentedControlPrimary2(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedControlSecondary$lambda$30(int i, Composer composer, int i2) {
        SegmentedControlSecondary(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedControlSecondary2$lambda$31(int i, Composer composer, int i2) {
        SegmentedControlSecondary2(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SegmentedControl(final Variant variant, final List<String> segments, Modifier modifier, int i, final Function1<? super Integer, Unit> onSelected, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        final Modifier modifier3;
        final int i7;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(onSelected, "onSelected");
        Composer startRestartGroup = composer.startRestartGroup(-517035204);
        ComposerKt.sourceInformation(startRestartGroup, "C(SegmentedControl)N(variant,segments,modifier,selectedSegment,onSelected)97@4482L47,98@4566L7,99@4595L33,104@4736L7,105@4777L12,107@4855L12,108@4907L7,109@4948L8,112@5015L4222,101@4634L4603:SegmentedControl.kt#o4hur0");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(variant) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(segments) ? 32 : 16;
        }
        int i8 = i3 & 4;
        if (i8 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i6 = i;
                i4 |= startRestartGroup.changed(i6) ? 2048 : 1024;
                if ((i2 & 24576) == 0) {
                    i4 |= startRestartGroup.changedInstance(onSelected) ? 16384 : 8192;
                }
                if (!startRestartGroup.shouldExecute((i4 & 9363) != 9362, i4 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    i7 = i6;
                } else {
                    if (i8 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    int i9 = i5 != 0 ? 0 : i6;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-517035204, i4, -1, "com.moneyfarm.ds.composables.SegmentedControl (SegmentedControl.kt:96)");
                    }
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1345383019, "CC(remember):SegmentedControl.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotIntStateKt.mutableIntStateOf(i9);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableIntState mutableIntState = (MutableIntState) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localDensity);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final Density density = (Density) consume;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1345386621, "CC(remember):SegmentedControl.kt#9igjgp");
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Dp.m8846boximpl(Dp.m8848constructorimpl(0)), null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(BorderKt.m658borderxT4_qwU(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), variant.getShape().invoke(startRestartGroup, 0)), variant.getBackground().invoke(startRestartGroup, 0).m6114unboximpl(), null, 2, null), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getWidth(), variant.getBorder().invoke(startRestartGroup, 0).m6114unboximpl(), variant.getShape().invoke(startRestartGroup, 0)), variant.getPadding());
                    ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-788004846, true, new Function3() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit SegmentedControl$lambda$22;
                            SegmentedControl$lambda$22 = SegmentedControlKt.SegmentedControl$lambda$22(segments, variant, density, mutableIntState, mutableState, onSelected, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return SegmentedControl$lambda$22;
                        }
                    }, startRestartGroup, 54);
                    Modifier modifier4 = modifier2;
                    BoxWithConstraintsKt.BoxWithConstraints(m1221padding3ABfNKs, null, false, rememberComposableLambda, startRestartGroup, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    i7 = i9;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit SegmentedControl$lambda$23;
                            SegmentedControl$lambda$23 = SegmentedControlKt.SegmentedControl$lambda$23(Variant.this, segments, modifier3, i7, onSelected, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return SegmentedControl$lambda$23;
                        }
                    });
                    return;
                }
                return;
            }
            i6 = i;
            if ((i2 & 24576) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i4 & 9363) != 9362, i4 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i6 = i;
        if ((i2 & 24576) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i4 & 9363) != 9362, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final int SegmentedControl$lambda$1(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final float SegmentedControl$lambda$4(MutableState<Dp> mutableState) {
        return mutableState.getValue().m8862unboximpl();
    }

    private static final void SegmentedControl$lambda$5(MutableState<Dp> mutableState, float f) {
        mutableState.setValue(Dp.m8846boximpl(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedControl$lambda$22(List list, Variant variant, final Density density, MutableIntState mutableIntState, final MutableState mutableState, final Function1 function1, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        float m8848constructorimpl;
        String str;
        final MutableIntState mutableIntState2;
        TextStyle invoke;
        boolean z;
        long m6114unboximpl;
        State<Dp> state;
        String str2;
        State<Dp> state2;
        float f;
        String str3;
        final Variant variant2 = variant;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer, "C114@5089L243,118@5361L220,124@5611L1296,160@7067L86,163@7184L7,164@7229L18,166@7321L12,167@7377L7,168@7422L14,156@6935L529,176@7601L120,173@7494L1737:SegmentedControl.kt#o4hur0");
        int i2 = (i & 6) == 0 ? i | (composer.changed(BoxWithConstraints) ? 4 : 2) : i;
        int i3 = 1;
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-788004846, i2, -1, "com.moneyfarm.ds.composables.SegmentedControl.<anonymous> (SegmentedControl.kt:113)");
            }
            final float m8848constructorimpl2 = Dp.m8848constructorimpl(BoxWithConstraints.mo1109getMaxWidthD9Ej5fM() / list.size());
            State<Dp> m525animateDpAsStateAjpBEmI = AnimateAsStateKt.m525animateDpAsStateAjpBEmI(Dp.m8848constructorimpl(m8848constructorimpl2 - Dp.m8848constructorimpl(Dp.m8848constructorimpl(variant2.getDividerThickness() + variant2.getDividerPaddingHorizontal()) * ((SegmentedControl$lambda$1(mutableIntState) == 0 || SegmentedControl$lambda$1(mutableIntState) == CollectionsKt.getLastIndex(list)) ? 1 : 2))), null, "cursorWidthAnimation", null, composer, 384, 10);
            float m8848constructorimpl3 = Dp.m8848constructorimpl(SegmentedControl$lambda$1(mutableIntState) * m8848constructorimpl2);
            if (SegmentedControl$lambda$1(mutableIntState) == 0) {
                m8848constructorimpl = Dp.m8848constructorimpl(0);
            } else {
                m8848constructorimpl = Dp.m8848constructorimpl(variant2.getDividerThickness() + variant2.getDividerPaddingHorizontal());
            }
            Object obj = null;
            Composer composer2 = composer;
            State<Dp> m525animateDpAsStateAjpBEmI2 = AnimateAsStateKt.m525animateDpAsStateAjpBEmI(Dp.m8848constructorimpl(m8848constructorimpl3 + m8848constructorimpl), null, "cursorOffsetAnimation", null, composer2, 384, 10);
            Modifier m1259height3ABfNKs = SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), SegmentedControl$lambda$4(mutableState));
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, m1259height3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            String str4 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            String str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 752096741, "C:SegmentedControl.kt#o4hur0");
            composer2.startReplaceGroup(994092789);
            ComposerKt.sourceInformation(composer2, "");
            List list2 = list;
            Iterator it = list2.iterator();
            final int i4 = 0;
            while (true) {
                str = "CC(remember):SegmentedControl.kt#9igjgp";
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i4 != 0) {
                    composer2.startReplaceGroup(-1665315182);
                    ComposerKt.sourceInformation(composer2, "134@6008L148,138@6225L439,149@6811L6,131@5831L1034");
                    State<Dp> state3 = m525animateDpAsStateAjpBEmI2;
                    Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, variant2.getDividerPaddingVertical(), i3, obj);
                    ComposerKt.sourceInformationMarkerStart(composer2, 639022258, "CC(remember):SegmentedControl.kt#9igjgp");
                    boolean changed = composer2.changed(m8848constructorimpl2) | composer2.changed(i4) | composer2.changed(variant2);
                    Object rememberedValue = composer2.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function1() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                IntOffset SegmentedControl$lambda$22$lambda$11$lambda$10$lambda$9$lambda$8;
                                SegmentedControl$lambda$22$lambda$11$lambda$10$lambda$9$lambda$8 = SegmentedControlKt.SegmentedControl$lambda$22$lambda$11$lambda$10$lambda$9$lambda$8(m8848constructorimpl2, i4, variant2, (Density) obj2);
                                return SegmentedControl$lambda$22$lambda$11$lambda$10$lambda$9$lambda$8;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier offset = OffsetKt.offset(m1223paddingVpY3zN4$default, (Function1) rememberedValue);
                    float f2 = (Intrinsics.areEqual(variant2, Variant.Secondary.INSTANCE) && CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(SegmentedControl$lambda$1(mutableIntState)), Integer.valueOf(SegmentedControl$lambda$1(mutableIntState) + i3)}).contains(Integer.valueOf(i4))) ? 0.0f : 1.0f;
                    String str6 = str4;
                    state = m525animateDpAsStateAjpBEmI;
                    str2 = str6;
                    f = m8848constructorimpl2;
                    state2 = state3;
                    str3 = str5;
                    composer2 = composer;
                    DividersKt.m12017VerticalDivider9IZ8Weo(AlphaKt.alpha(offset, AnimateAsStateKt.animateFloatAsState(f2, null, 0.0f, null, null, composer, 0, 30).getValue().floatValue()), variant.getDividerThickness(), MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getInterface().getNeutral().m12585getLight0d7_KjU(), composer2, 0, 0);
                } else {
                    String str7 = str4;
                    state = m525animateDpAsStateAjpBEmI;
                    str2 = str7;
                    state2 = m525animateDpAsStateAjpBEmI2;
                    f = m8848constructorimpl2;
                    str3 = str5;
                    composer2.startReplaceGroup(-1671111996);
                }
                composer2.endReplaceGroup();
                State<Dp> state4 = state;
                str4 = str2;
                m525animateDpAsStateAjpBEmI = state4;
                variant2 = variant;
                m525animateDpAsStateAjpBEmI2 = state2;
                str5 = str3;
                i4 = i5;
                obj = null;
                i3 = 1;
                m8848constructorimpl2 = f;
            }
            String str8 = str4;
            final State<Dp> state5 = m525animateDpAsStateAjpBEmI2;
            String str9 = str5;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier m1259height3ABfNKs2 = SizeKt.m1259height3ABfNKs(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, SegmentedControl$lambda$22$lambda$6(m525animateDpAsStateAjpBEmI)), SegmentedControl$lambda$4(mutableState));
            ComposerKt.sourceInformationMarkerStart(composer2, -1358347160, "CC(remember):SegmentedControl.kt#9igjgp");
            boolean changed2 = composer2.changed(state5);
            Object rememberedValue2 = composer2.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        IntOffset SegmentedControl$lambda$22$lambda$13$lambda$12;
                        SegmentedControl$lambda$22$lambda$13$lambda$12 = SegmentedControlKt.SegmentedControl$lambda$22$lambda$13$lambda$12(State.this, (Density) obj2);
                        return SegmentedControl$lambda$22$lambda$13$lambda$12;
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            BoxKt.Box(BorderKt.m658borderxT4_qwU(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(OffsetKt.offset(m1259height3ABfNKs2, (Function1) rememberedValue2), variant.getShape().invoke(composer2, 0)), variant.getCursorBackground().invoke(composer2, 0).m6114unboximpl(), null, 2, null), CardBorder.Default.INSTANCE.getBorderStroke(composer2, 6).getWidth(), variant.getCursorBorder().invoke(composer2, 0).m6114unboximpl(), variant.getShape().invoke(composer2, 0)), composer2, 0);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, -1358330038, "CC(remember):SegmentedControl.kt#9igjgp");
            boolean changed3 = composer2.changed(density);
            Object rememberedValue3 = composer2.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit SegmentedControl$lambda$22$lambda$16$lambda$15;
                        SegmentedControl$lambda$22$lambda$16$lambda$15 = SegmentedControlKt.SegmentedControl$lambda$22$lambda$16$lambda$15(Density.this, mutableState, (LayoutCoordinates) obj2);
                        return SegmentedControl$lambda$22$lambda$16$lambda$15;
                    }
                };
                composer2.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier onGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(fillMaxWidth$default, (Function1) rememberedValue3);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str8);
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, onGloballyPositioned);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str9);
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
            Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1247249818, "C:SegmentedControl.kt#o4hur0");
            composer2.startReplaceGroup(-1979896236);
            ComposerKt.sourceInformation(composer2, "*189@8132L123,193@8300L393,182@7864L1343");
            final int i6 = 0;
            for (Object obj2 : list2) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str10 = (String) obj2;
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8848constructorimpl(8), Dp.m8848constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart(composer2, 1960002071, str);
                boolean changed4 = composer2.changed(i6) | composer2.changed(function1);
                Object rememberedValue4 = composer2.rememberedValue();
                if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    mutableIntState2 = mutableIntState;
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit SegmentedControl$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17;
                            SegmentedControl$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17 = SegmentedControlKt.SegmentedControl$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17(i6, function1, mutableIntState2);
                            return SegmentedControl$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue4);
                } else {
                    mutableIntState2 = mutableIntState;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(m1222paddingVpY3zN4, false, null, null, null, (Function0) rememberedValue4, 15, null);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 1960007717, str);
                boolean changed5 = composer2.changed(i6) | composer2.changed(function1);
                PointerInputEventHandler rememberedValue5 = composer2.rememberedValue();
                if (changed5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new PointerInputEventHandler() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$SegmentedControl$1$4$1$2$1

                        /* compiled from: SegmentedControl.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                        @DebugMetadata(c = "com.moneyfarm.ds.composables.SegmentedControlKt$SegmentedControl$1$4$1$2$1$1", f = "SegmentedControl.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.moneyfarm.ds.composables.SegmentedControlKt$SegmentedControl$1$4$1$2$1$1, reason: invalid class name */
                        /* loaded from: classes9.dex */
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ int $index;
                            final /* synthetic */ Function1<Integer, Unit> $onSelected;
                            final /* synthetic */ MutableIntState $selectedIndex$delegate;
                            final /* synthetic */ PointerInputScope $this_pointerInput;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(PointerInputScope pointerInputScope, int i, Function1<? super Integer, Unit> function1, MutableIntState mutableIntState, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$this_pointerInput = pointerInputScope;
                                this.$index = i;
                                this.$onSelected = function1;
                                this.$selectedIndex$delegate = mutableIntState;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$this_pointerInput, this.$index, this.$onSelected, this.$selectedIndex$delegate, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    this.label = 1;
                                    if (TapGestureDetectorKt.detectTapGestures$default(this.$this_pointerInput, null, null, new C02291(this.$index, this.$onSelected, this.$selectedIndex$delegate, null), null, this, 11, null) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                }
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* compiled from: SegmentedControl.kt */
                            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", g.h, "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                            @DebugMetadata(c = "com.moneyfarm.ds.composables.SegmentedControlKt$SegmentedControl$1$4$1$2$1$1$1", f = "SegmentedControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                            /* renamed from: com.moneyfarm.ds.composables.SegmentedControlKt$SegmentedControl$1$4$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* loaded from: classes9.dex */
                            public static final class C02291 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
                                final /* synthetic */ int $index;
                                final /* synthetic */ Function1<Integer, Unit> $onSelected;
                                final /* synthetic */ MutableIntState $selectedIndex$delegate;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                C02291(int i, Function1<? super Integer, Unit> function1, MutableIntState mutableIntState, Continuation<? super C02291> continuation) {
                                    super(3, continuation);
                                    this.$index = i;
                                    this.$onSelected = function1;
                                    this.$selectedIndex$delegate = mutableIntState;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(PressGestureScope pressGestureScope, Offset offset, Continuation<? super Unit> continuation) {
                                    return m12132invoked4ec7I(pressGestureScope, offset.m5844unboximpl(), continuation);
                                }

                                /* renamed from: invoke-d-4ec7I, reason: not valid java name */
                                public final Object m12132invoked4ec7I(PressGestureScope pressGestureScope, long j, Continuation<? super Unit> continuation) {
                                    return new C02291(this.$index, this.$onSelected, this.$selectedIndex$delegate, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    if (this.label != 0) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                    this.$selectedIndex$delegate.setIntValue(this.$index);
                                    this.$onSelected.invoke(Boxing.boxInt(this.$index));
                                    return Unit.INSTANCE;
                                }
                            }
                        }

                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            Object coroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(pointerInputScope, i6, function1, mutableIntState2, null), continuation);
                            return coroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutineScope : Unit.INSTANCE;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m687clickableoSLSa3U$default, unit, (PointerInputEventHandler) rememberedValue5);
                int m8704getCentere0LSkKk = TextAlign.INSTANCE.m8704getCentere0LSkKk();
                if (SegmentedControl$lambda$1(mutableIntState2) == i6) {
                    composer2.startReplaceGroup(631217916);
                    ComposerKt.sourceInformation(composer2, "206@8869L18");
                    invoke = variant.getCursorLabelStyle().invoke(composer2, 0);
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(631297090);
                    ComposerKt.sourceInformation(composer2, "208@8949L12");
                    invoke = variant.getLabelStyle().invoke(composer2, 0);
                    composer2.endReplaceGroup();
                }
                TextStyle textStyle = invoke;
                if (SegmentedControl$lambda$1(mutableIntState2) == i6) {
                    composer2.startReplaceGroup(631422268);
                    ComposerKt.sourceInformation(composer2, "211@9075L18");
                    z = false;
                    m6114unboximpl = variant.getCursorLabelColor().invoke(composer2, 0).m6114unboximpl();
                    composer2.endReplaceGroup();
                } else {
                    z = false;
                    composer2.startReplaceGroup(631501442);
                    ComposerKt.sourceInformation(composer2, "213@9155L12");
                    m6114unboximpl = variant.getLabelColor().invoke(composer2, 0).m6114unboximpl();
                    composer2.endReplaceGroup();
                }
                TextKt.m2626Text4IGK_g(str10, pointerInput, m6114unboximpl, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(m8704getCentere0LSkKk), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, composer, 0, 0, 65016);
                composer2 = composer;
                str = str;
                i6 = i7;
                rowScopeInstance = rowScopeInstance2;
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
    public static final IntOffset SegmentedControl$lambda$22$lambda$13$lambda$12(State state, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m8967boximpl(IntOffset.m8970constructorimpl((offset.mo802roundToPx0680j_4(SegmentedControl$lambda$22$lambda$7(state)) << 32) | (0 & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedControl$lambda$22$lambda$16$lambda$15(Density density, MutableState mutableState, LayoutCoordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        SegmentedControl$lambda$5(mutableState, density.mo805toDpu2uoSUM((int) (coordinates.mo7530getSizeYbymL2g() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SegmentedControl$lambda$22$lambda$21$lambda$20$lambda$18$lambda$17(int i, Function1 function1, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i);
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-340257250);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)223@9327L140,223@9312L155:SegmentedControl.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-340257250, i2, -1, "com.moneyfarm.ds.composables.Preview (SegmentedControl.kt:222)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(348951194, true, new Function2() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$26;
                    Preview$lambda$26 = SegmentedControlKt.Preview$lambda$26(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$26;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$27;
                    Preview$lambda$27 = SegmentedControlKt.Preview$lambda$27(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$27;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$26(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C224@9345L116,224@9337L124:SegmentedControl.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(348951194, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (SegmentedControl.kt:224)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-417337378, true, new Function2() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$26$lambda$25;
                    Preview$lambda$26$lambda$25 = SegmentedControlKt.Preview$lambda$26$lambda$25(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit Preview$lambda$26$lambda$25(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C225@9359L92:SegmentedControl.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-417337378, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous> (SegmentedControl.kt:225)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1647562230, "C226@9428L9:SegmentedControl.kt#o4hur0");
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

    public static final void SegmentedControlPrimary(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-2139036772);
        ComposerKt.sourceInformation(startRestartGroup, "C(SegmentedControlPrimary)236@9621L195:SegmentedControl.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2139036772, i, -1, "com.moneyfarm.ds.composables.SegmentedControlPrimary (SegmentedControl.kt:235)");
            }
            Preview(ComposableSingletons$SegmentedControlKt.INSTANCE.m11790getLambda$928850247$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SegmentedControlPrimary$lambda$28;
                    SegmentedControlPrimary$lambda$28 = SegmentedControlKt.SegmentedControlPrimary$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SegmentedControlPrimary$lambda$28;
                }
            });
        }
    }

    public static final void SegmentedControlPrimary2(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(786342556);
        ComposerKt.sourceInformation(startRestartGroup, "C(SegmentedControlPrimary2)249@9971L195:SegmentedControl.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(786342556, i, -1, "com.moneyfarm.ds.composables.SegmentedControlPrimary2 (SegmentedControl.kt:248)");
            }
            Preview(ComposableSingletons$SegmentedControlKt.INSTANCE.m11789getLambda$352580833$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SegmentedControlPrimary2$lambda$29;
                    SegmentedControlPrimary2$lambda$29 = SegmentedControlKt.SegmentedControlPrimary2$lambda$29(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SegmentedControlPrimary2$lambda$29;
                }
            });
        }
    }

    public static final void SegmentedControlSecondary(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1464142158);
        ComposerKt.sourceInformation(startRestartGroup, "C(SegmentedControlSecondary)262@10322L197:SegmentedControl.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1464142158, i, -1, "com.moneyfarm.ds.composables.SegmentedControlSecondary (SegmentedControl.kt:261)");
            }
            Preview(ComposableSingletons$SegmentedControlKt.INSTANCE.getLambda$517255467$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SegmentedControlSecondary$lambda$30;
                    SegmentedControlSecondary$lambda$30 = SegmentedControlKt.SegmentedControlSecondary$lambda$30(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SegmentedControlSecondary$lambda$30;
                }
            });
        }
    }

    public static final void SegmentedControlSecondary2(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(815739690);
        ComposerKt.sourceInformation(startRestartGroup, "C(SegmentedControlSecondary2)275@10676L197:SegmentedControl.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(815739690, i, -1, "com.moneyfarm.ds.composables.SegmentedControlSecondary2 (SegmentedControl.kt:274)");
            }
            Preview(ComposableSingletons$SegmentedControlKt.INSTANCE.getLambda$1527023341$designSystem_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.SegmentedControlKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SegmentedControlSecondary2$lambda$31;
                    SegmentedControlSecondary2$lambda$31 = SegmentedControlKt.SegmentedControlSecondary2$lambda$31(i, (Composer) obj, ((Integer) obj2).intValue());
                    return SegmentedControlSecondary2$lambda$31;
                }
            });
        }
    }

    private static final float SegmentedControl$lambda$22$lambda$6(State<Dp> state) {
        return state.getValue().m8862unboximpl();
    }

    private static final float SegmentedControl$lambda$22$lambda$7(State<Dp> state) {
        return state.getValue().m8862unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset SegmentedControl$lambda$22$lambda$11$lambda$10$lambda$9$lambda$8(float f, int i, Variant variant, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return IntOffset.m8967boximpl(IntOffset.m8970constructorimpl((offset.mo802roundToPx0680j_4(Dp.m8848constructorimpl(Dp.m8848constructorimpl(f * i) - Dp.m8848constructorimpl(variant.getDividerThickness() / 2))) << 32) | (0 & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)));
    }
}
