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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.certificates.GsRoute;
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

/* compiled from: TabBar.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\u001aR\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"TabBar", "", "tabs", "", "", "modifier", "Landroidx/compose/ui/Modifier;", "preSelectedTab", "", "tabChangeCallback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", GsRoute.SELECTED_TAB_KEY, "(Ljava/util/List;Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TabBarPreviewTwoItems", "(Landroidx/compose/runtime/Composer;I)V", "TabBarPreviewThreeItems", "designSystem_playStoreRelease", "selectedTabIndex", "buttonOffset", "Landroidx/compose/ui/unit/Dp;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TabBarKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabBar$lambda$12(List list, Modifier modifier, int i, Function1 function1, int i2, int i3, Composer composer, int i4) {
        TabBar(list, modifier, i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabBarPreviewThreeItems$lambda$14(int i, Composer composer, int i2) {
        TabBarPreviewThreeItems(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabBarPreviewTwoItems$lambda$13(int i, Composer composer, int i2) {
        TabBarPreviewTwoItems(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TabBar(final List<String> tabs, Modifier modifier, int i, final Function1<? super Integer, Unit> tabChangeCallback, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        final Modifier.Companion companion;
        final int i7;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(tabChangeCallback, "tabChangeCallback");
        Composer startRestartGroup = composer.startRestartGroup(208936239);
        ComposerKt.sourceInformation(startRestartGroup, "C(TabBar)N(tabs,modifier,preSelectedTab,tabChangeCallback)36@1674L46,43@1907L12,45@2028L6,47@2083L2494,38@1726L2851:TabBar.kt#o4hur0");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changedInstance(tabs) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                i6 = i;
                i4 |= startRestartGroup.changed(i6) ? 256 : 128;
                if ((i2 & 3072) == 0) {
                    i4 |= startRestartGroup.changedInstance(tabChangeCallback) ? 2048 : 1024;
                }
                if (!startRestartGroup.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    companion = modifier2;
                    i7 = i6;
                } else {
                    companion = i8 != 0 ? Modifier.INSTANCE : modifier2;
                    i7 = i5 != 0 ? 0 : i6;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(208936239, i4, -1, "com.moneyfarm.ds.composables.TabBar (TabBar.kt:35)");
                    }
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1075731555, "CC(remember):TabBar.kt#9igjgp");
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotIntStateKt.mutableIntStateOf(i7);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableIntState mutableIntState = (MutableIntState) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    BoxWithConstraintsKt.BoxWithConstraints(BorderKt.m658borderxT4_qwU(SizeKt.m1259height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12349getXxxlD9Ej5fM()), CardBorder.Default.INSTANCE.getBorderStroke(startRestartGroup, 6).getWidth(), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU(), RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM())), null, false, ComposableLambdaKt.rememberComposableLambda(-1938297083, true, new Function3() { // from class: com.moneyfarm.ds.composables.TabBarKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit TabBar$lambda$11;
                            TabBar$lambda$11 = TabBarKt.TabBar$lambda$11(tabs, mutableIntState, tabChangeCallback, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return TabBar$lambda$11;
                        }
                    }, startRestartGroup, 54), startRestartGroup, 3072, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TabBarKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit TabBar$lambda$12;
                            TabBar$lambda$12 = TabBarKt.TabBar$lambda$12(tabs, companion, i7, tabChangeCallback, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return TabBar$lambda$12;
                        }
                    });
                    return;
                }
                return;
            }
            i6 = i;
            if ((i2 & 3072) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i;
        if ((i2 & 3072) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i4 & 1171) != 1170, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final int TabBar$lambda$1(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TabBar$lambda$11(List list, final MutableIntState mutableIntState, final Function1 function1, BoxWithConstraintsScope BoxWithConstraints, Composer composer, int i) {
        float m8848constructorimpl;
        Object obj;
        float f;
        char c;
        long m12666getRegular0d7_KjU;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
        ComposerKt.sourceInformation(composer2, "C49@2154L105,71@2988L6,64@2743L377,76@3130L1441:TabBar.kt#o4hur0");
        int i2 = (i & 6) == 0 ? i | (composer2.changed(BoxWithConstraints) ? 4 : 2) : i;
        int i3 = 1;
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1938297083, i2, -1, "com.moneyfarm.ds.composables.TabBar.<anonymous> (TabBar.kt:48)");
            }
            float m8848constructorimpl2 = Dp.m8848constructorimpl(BoxWithConstraints.mo1109getMaxWidthD9Ej5fM() / list.size());
            if (TabBar$lambda$1(mutableIntState) == 0) {
                m8848constructorimpl = Dp.m8848constructorimpl(0);
            } else {
                m8848constructorimpl = Dp.m8848constructorimpl(TabBar$lambda$1(mutableIntState) * m8848constructorimpl2);
            }
            State<Dp> m525animateDpAsStateAjpBEmI = AnimateAsStateKt.m525animateDpAsStateAjpBEmI(m8848constructorimpl, null, "", null, composer2, 384, 10);
            composer2.startReplaceGroup(1312316272);
            ComposerKt.sourceInformation(composer2, "");
            List list2 = list;
            Iterator it = list2.iterator();
            int i4 = 0;
            while (true) {
                obj = null;
                f = 0.0f;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (i4 != 0) {
                    composer2.startReplaceGroup(206129263);
                    ComposerKt.sourceInformation(composer2, "55@2444L12,59@2672L12,53@2349L360");
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxHeight$default(OffsetKt.m1176offsetVpY3zN4$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, CardBorder.Default.INSTANCE.getBorderStroke(composer2, 6).getWidth()), 0.0f, Dp.m8848constructorimpl(6), 1, null), Dp.m8848constructorimpl(i4 * m8848constructorimpl2), 0.0f, 2, null), 0.0f, 1, null), CardBorder.Default.INSTANCE.getBorderStroke(composer2, 6).getBrush(), null, 0.0f, 6, null), composer2, 0);
                } else {
                    composer2.startReplaceGroup(203803767);
                }
                composer2.endReplaceGroup();
                i4 = i5;
            }
            composer2.endReplaceGroup();
            BoxKt.Box(BackgroundKt.m645backgroundbw27NRU(OffsetKt.m1176offsetVpY3zN4$default(SizeKt.fillMaxHeight$default(PaddingKt.m1221padding3ABfNKs(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, m8848constructorimpl2), Dp.m8848constructorimpl(6)), 0.0f, 1, null), TabBar$lambda$11$lambda$3(m525animateDpAsStateAjpBEmI), 0.0f, 2, null), MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getAccent().getToken().getSecondary().m12399getRegular0d7_KjU(), RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM())), composer2, 0);
            Modifier fillMaxHeight$default = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            int i6 = -1159599143;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, fillMaxHeight$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i7 = -553112988;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            ComposerKt.sourceInformationMarkerStart(composer2, -246071334, "C:TabBar.kt#o4hur0");
            composer2.startReplaceGroup(-2086147612);
            ComposerKt.sourceInformation(composer2, "*82@3396L133,87@3621L403,78@3239L1308");
            final int i8 = 0;
            for (Object obj2 : list2) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str3 = (String) obj2;
                RowScopeInstance rowScopeInstance2 = rowScopeInstance;
                Modifier fillMaxHeight$default2 = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), f, i3, obj);
                ComposerKt.sourceInformationMarkerStart(composer2, -1233541772, "CC(remember):TabBar.kt#9igjgp");
                boolean changed = composer2.changed(i8) | composer2.changed(function1);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.ds.composables.TabBarKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TabBar$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5;
                            TabBar$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5 = TabBarKt.TabBar$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5(i8, function1, mutableIntState);
                            return TabBar$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier testTag = TestTagKt.testTag(ClickableKt.m687clickableoSLSa3U$default(fillMaxHeight$default2, false, null, null, null, (Function0) rememberedValue, 15, null), "tab_" + i8);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -1233534302, "CC(remember):TabBar.kt#9igjgp");
                boolean changed2 = composer2.changed(i8) | composer2.changed(function1);
                PointerInputEventHandler rememberedValue2 = composer2.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new PointerInputEventHandler() { // from class: com.moneyfarm.ds.composables.TabBarKt$TabBar$1$2$1$2$1

                        /* compiled from: TabBar.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                        @DebugMetadata(c = "com.moneyfarm.ds.composables.TabBarKt$TabBar$1$2$1$2$1$1", f = "TabBar.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.moneyfarm.ds.composables.TabBarKt$TabBar$1$2$1$2$1$1, reason: invalid class name */
                        /* loaded from: classes9.dex */
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ int $index;
                            final /* synthetic */ MutableIntState $selectedTabIndex$delegate;
                            final /* synthetic */ Function1<Integer, Unit> $tabChangeCallback;
                            final /* synthetic */ PointerInputScope $this_pointerInput;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(PointerInputScope pointerInputScope, int i, Function1<? super Integer, Unit> function1, MutableIntState mutableIntState, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$this_pointerInput = pointerInputScope;
                                this.$index = i;
                                this.$tabChangeCallback = function1;
                                this.$selectedTabIndex$delegate = mutableIntState;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$this_pointerInput, this.$index, this.$tabChangeCallback, this.$selectedTabIndex$delegate, continuation);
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
                                    if (TapGestureDetectorKt.detectTapGestures$default(this.$this_pointerInput, null, null, new C02301(this.$index, this.$tabChangeCallback, this.$selectedTabIndex$delegate, null), null, this, 11, null) == coroutine_suspended) {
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
                            /* compiled from: TabBar.kt */
                            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/foundation/gestures/PressGestureScope;", g.h, "Landroidx/compose/ui/geometry/Offset;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                            @DebugMetadata(c = "com.moneyfarm.ds.composables.TabBarKt$TabBar$1$2$1$2$1$1$1", f = "TabBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                            /* renamed from: com.moneyfarm.ds.composables.TabBarKt$TabBar$1$2$1$2$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* loaded from: classes9.dex */
                            public static final class C02301 extends SuspendLambda implements Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> {
                                final /* synthetic */ int $index;
                                final /* synthetic */ MutableIntState $selectedTabIndex$delegate;
                                final /* synthetic */ Function1<Integer, Unit> $tabChangeCallback;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                C02301(int i, Function1<? super Integer, Unit> function1, MutableIntState mutableIntState, Continuation<? super C02301> continuation) {
                                    super(3, continuation);
                                    this.$index = i;
                                    this.$tabChangeCallback = function1;
                                    this.$selectedTabIndex$delegate = mutableIntState;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(PressGestureScope pressGestureScope, Offset offset, Continuation<? super Unit> continuation) {
                                    return m12185invoked4ec7I(pressGestureScope, offset.m5844unboximpl(), continuation);
                                }

                                /* renamed from: invoke-d-4ec7I, reason: not valid java name */
                                public final Object m12185invoked4ec7I(PressGestureScope pressGestureScope, long j, Continuation<? super Unit> continuation) {
                                    return new C02301(this.$index, this.$tabChangeCallback, this.$selectedTabIndex$delegate, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    if (this.label != 0) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                    this.$selectedTabIndex$delegate.setIntValue(this.$index);
                                    this.$tabChangeCallback.invoke(Boxing.boxInt(this.$index));
                                    return Unit.INSTANCE;
                                }
                            }
                        }

                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            Object coroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(pointerInputScope, i8, function1, mutableIntState, null), continuation);
                            return coroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? coroutineScope : Unit.INSTANCE;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(testTag, unit, (PointerInputEventHandler) rememberedValue2);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer2, i6, str);
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer2, pointerInput);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, i7, str2);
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
                Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -153245417, "C101@4213L10,99@4122L407:TabBar.kt#o4hur0");
                TextStyle label3 = MoneyfarmTheme.INSTANCE.getTypography(composer2, 6).getLabel3();
                if (TabBar$lambda$1(mutableIntState) == i8) {
                    composer2.startReplaceGroup(-153083009);
                    ComposerKt.sourceInformation(composer2, "103@4340L6");
                    long m12383getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getAccent().getOnToken().getSecondary().m12383getRegular0d7_KjU();
                    composer2.endReplaceGroup();
                    m12666getRegular0d7_KjU = m12383getRegular0d7_KjU;
                    c = 6;
                } else {
                    composer2.startReplaceGroup(-152968371);
                    ComposerKt.sourceInformation(composer2, "105@4456L6");
                    c = 6;
                    m12666getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer2, 6).getText().getLabel().m12666getRegular0d7_KjU();
                    composer2.endReplaceGroup();
                }
                TextKt.m2626Text4IGK_g(str3, (Modifier) null, m12666getRegular0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, label3, composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                i8 = i9;
                rowScopeInstance = rowScopeInstance2;
                i7 = i7;
                str2 = str2;
                i6 = -1159599143;
                obj = null;
                str = str;
                f = f;
                i3 = 1;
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
    public static final Unit TabBar$lambda$11$lambda$10$lambda$9$lambda$6$lambda$5(int i, Function1 function1, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i);
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final void TabBarPreviewTwoItems(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(675817648);
        ComposerKt.sourceInformation(startRestartGroup, "C(TabBarPreviewTwoItems)120@4729L216:TabBar.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(675817648, i, -1, "com.moneyfarm.ds.composables.TabBarPreviewTwoItems (TabBar.kt:120)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TabBarKt.INSTANCE.m11886getLambda$139344972$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TabBarKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TabBarPreviewTwoItems$lambda$13;
                    TabBarPreviewTwoItems$lambda$13 = TabBarKt.TabBarPreviewTwoItems$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TabBarPreviewTwoItems$lambda$13;
                }
            });
        }
    }

    public static final void TabBarPreviewThreeItems(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-13319394);
        ComposerKt.sourceInformation(startRestartGroup, "C(TabBarPreviewThreeItems)134@5097L225:TabBar.kt#o4hur0");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-13319394, i, -1, "com.moneyfarm.ds.composables.TabBarPreviewThreeItems (TabBar.kt:134)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TabBarKt.INSTANCE.m11887getLambda$1700549342$designSystem_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.TabBarKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TabBarPreviewThreeItems$lambda$14;
                    TabBarPreviewThreeItems$lambda$14 = TabBarKt.TabBarPreviewThreeItems$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TabBarPreviewThreeItems$lambda$14;
                }
            });
        }
    }

    private static final float TabBar$lambda$11$lambda$3(State<Dp> state) {
        return state.getValue().m8862unboximpl();
    }
}
