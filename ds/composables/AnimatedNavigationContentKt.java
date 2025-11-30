package com.moneyfarm.ds.composables;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AnimatedNavigationContent.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a\u0086\u0001\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00070\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00070\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n2#\u0010\u000b\u001a\u001f\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\u0014\u0010\u0010\u001a\u0002H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003X\u008a\u008e\u0002²\u0006\u0016\u0010\u0011\u001a\u0004\u0018\u0001H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"AnimatedNavigationContent", "", ExifInterface.GPS_DIRECTION_TRUE, "", "currentState", "fadeStateTypes", "", "Lkotlin/reflect/KClass;", "skipBackStackStateTypes", "onNavigateBack", "Lkotlin/Function0;", "content", "Lkotlin/Function2;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;II)V", "designSystem_playStoreRelease", "state", "previousState", "navigationDirection", "Lcom/moneyfarm/ds/composables/AnimationType;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AnimatedNavigationContentKt {

    /* compiled from: AnimatedNavigationContent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationType.values().length];
            try {
                iArr[AnimationType.Forward.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationType.Backward.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimationType.Fade.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AnimationType.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedNavigationContent$lambda$22(Object obj, List list, List list2, Function0 function0, Function4 function4, int i, int i2, Composer composer, int i3) {
        AnimatedNavigationContent(obj, list, list2, function0, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> void AnimatedNavigationContent(final T currentState, List<? extends KClass<? extends T>> list, List<? extends KClass<? extends T>> list2, Function0<Unit> function0, Function4<? super T, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        List<? extends KClass<? extends T>> list3;
        int i4;
        int i5;
        Function0<Unit> function02;
        final int i6;
        final Function4<? super T, ? super Function0<Unit>, ? super Composer, ? super Integer, Unit> function4;
        Composer composer2;
        final List<? extends KClass<? extends T>> list4;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Function0<Unit> function04;
        ?? r9;
        ?? r10;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(1573653619);
        ComposerKt.sourceInformation(startRestartGroup, "C(AnimatedNavigationContent)N(currentState,fadeStateTypes,skipBackStackStateTypes,onNavigateBack,content)27@1116L41,28@1183L37,29@1252L50,30@1321L31,33@1407L60,38@1492L295,54@2104L1027,54@2075L1056,82@3188L30,82@3176L42,88@3295L1198,112@4520L63,86@3224L1359:AnimatedNavigationContent.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(currentState) : startRestartGroup.changedInstance(currentState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            list3 = list;
            i3 |= startRestartGroup.changedInstance(list3) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(list2) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else if ((i & 3072) == 0) {
                    function02 = function0;
                    i3 |= startRestartGroup.changedInstance(function02) ? 2048 : 1024;
                    if ((i & 24576) == 0) {
                        i3 |= startRestartGroup.changedInstance(content) ? 16384 : 8192;
                    }
                    i6 = i3;
                    if (startRestartGroup.shouldExecute((i6 & 9363) == 9362, i6 & 1)) {
                        function4 = content;
                        composer2 = startRestartGroup;
                        composer2.skipToGroupEnd();
                        list4 = list2;
                        function03 = function02;
                    } else {
                        if (i7 != 0) {
                            list3 = CollectionsKt.emptyList();
                        }
                        List<? extends KClass<? extends T>> emptyList = i4 != 0 ? CollectionsKt.emptyList() : list2;
                        final Function0<Unit> function05 = i5 != 0 ? null : function02;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1573653619, i6, -1, "com.moneyfarm.ds.composables.AnimatedNavigationContent (AnimatedNavigationContent.kt:26)");
                        }
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 452652284, "CC(remember):AnimatedNavigationContent.kt#9igjgp");
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(currentState, null, 2, null);
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        final MutableState mutableState = (MutableState) rememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 452654424, "CC(remember):AnimatedNavigationContent.kt#9igjgp");
                        Object rememberedValue2 = startRestartGroup.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        final MutableState mutableState2 = (MutableState) rememberedValue2;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 452656645, "CC(remember):AnimatedNavigationContent.kt#9igjgp");
                        Object rememberedValue3 = startRestartGroup.rememberedValue();
                        if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AnimationType.Forward, null, 2, null);
                            startRestartGroup.updateRememberedValue(rememberedValue3);
                        }
                        final MutableState mutableState3 = (MutableState) rememberedValue3;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 452658834, "CC(remember):AnimatedNavigationContent.kt#9igjgp");
                        Object rememberedValue4 = startRestartGroup.rememberedValue();
                        if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue4 = (List) new ArrayList();
                            startRestartGroup.updateRememberedValue(rememberedValue4);
                        }
                        final List list5 = (List) rememberedValue4;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 452661615, "CC(remember):AnimatedNavigationContent.kt#9igjgp");
                        boolean changedInstance = startRestartGroup.changedInstance(list5);
                        Object rememberedValue5 = startRestartGroup.rememberedValue();
                        if (changedInstance || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue5 = new Function0() { // from class: com.moneyfarm.ds.composables.AnimatedNavigationContentKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit AnimatedNavigationContent$lambda$11$lambda$10;
                                    AnimatedNavigationContent$lambda$11$lambda$10 = AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$11$lambda$10(list5, mutableState2);
                                    return AnimatedNavigationContent$lambda$11$lambda$10;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue5);
                        }
                        final Function0 function06 = (Function0) rememberedValue5;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 452664570, "CC(remember):AnimatedNavigationContent.kt#9igjgp");
                        boolean changedInstance2 = startRestartGroup.changedInstance(list5) | ((i6 & 7168) == 2048);
                        Object rememberedValue6 = startRestartGroup.rememberedValue();
                        if (changedInstance2 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue6 = new Function0() { // from class: com.moneyfarm.ds.composables.AnimatedNavigationContentKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit AnimatedNavigationContent$lambda$13$lambda$12;
                                    AnimatedNavigationContent$lambda$13$lambda$12 = AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$13$lambda$12(list5, function05, mutableState2, mutableState, mutableState3);
                                    return AnimatedNavigationContent$lambda$13$lambda$12;
                                }
                            };
                            function04 = function05;
                            startRestartGroup.updateRememberedValue(rememberedValue6);
                        } else {
                            function04 = function05;
                        }
                        final Function0 function07 = (Function0) rememberedValue6;
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 452684886, "CC(remember):AnimatedNavigationContent.kt#9igjgp");
                        boolean changedInstance3 = ((i6 & 14) == 4 || ((i6 & 8) != 0 && startRestartGroup.changedInstance(currentState))) | startRestartGroup.changedInstance(list5) | startRestartGroup.changedInstance(list3) | startRestartGroup.changedInstance(emptyList);
                        Object rememberedValue7 = startRestartGroup.rememberedValue();
                        if (changedInstance3 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            r9 = 1;
                            r10 = 0;
                            rememberedValue7 = (Function2) new AnimatedNavigationContentKt$AnimatedNavigationContent$1$1(currentState, list5, mutableState2, mutableState, mutableState3, list3, emptyList, null);
                            startRestartGroup.updateRememberedValue(rememberedValue7);
                        } else {
                            r9 = 1;
                            r10 = 0;
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        int i8 = i6 & 8;
                        EffectsKt.LaunchedEffect(currentState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue7, startRestartGroup, i6 & 14);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 452718577, "CC(remember):AnimatedNavigationContent.kt#9igjgp");
                        boolean changed = startRestartGroup.changed(function07);
                        Object rememberedValue8 = startRestartGroup.rememberedValue();
                        if (changed || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue8 = new Function0() { // from class: com.moneyfarm.ds.composables.AnimatedNavigationContentKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit AnimatedNavigationContent$lambda$18$lambda$17;
                                    AnimatedNavigationContent$lambda$18$lambda$17 = AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$18$lambda$17(Function0.this);
                                    return AnimatedNavigationContent$lambda$18$lambda$17;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        BackHandlerKt.BackHandler(r10, (Function0) rememberedValue8, startRestartGroup, r10, r9);
                        Object AnimatedNavigationContent$lambda$1 = AnimatedNavigationContent$lambda$1(mutableState);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 452723169, "CC(remember):AnimatedNavigationContent.kt#9igjgp");
                        Object rememberedValue9 = startRestartGroup.rememberedValue();
                        if (rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            final int i9 = 300;
                            rememberedValue9 = new Function1() { // from class: com.moneyfarm.ds.composables.AnimatedNavigationContentKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    ContentTransform AnimatedNavigationContent$lambda$20$lambda$19;
                                    AnimatedNavigationContent$lambda$20$lambda$19 = AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$20$lambda$19(i9, mutableState3, (AnimatedContentTransitionScope) obj);
                                    return AnimatedNavigationContent$lambda$20$lambda$19;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue9);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        function4 = content;
                        composer2 = startRestartGroup;
                        AnimatedContentKt.AnimatedContent(AnimatedNavigationContent$lambda$1, null, (Function1) rememberedValue9, null, "", null, ComposableLambdaKt.rememberComposableLambda(-1592948094, r9, new Function4() { // from class: com.moneyfarm.ds.composables.AnimatedNavigationContentKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                Unit AnimatedNavigationContent$lambda$21;
                                AnimatedNavigationContent$lambda$21 = AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$21(Function4.this, function06, i6, (AnimatedContentScope) obj, obj2, (Composer) obj3, ((Integer) obj4).intValue());
                                return AnimatedNavigationContent$lambda$21;
                            }
                        }, startRestartGroup, 54), composer2, i8 | 1597824, 42);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        list4 = emptyList;
                        function03 = function04;
                    }
                    final List<? extends KClass<? extends T>> list6 = list3;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.AnimatedNavigationContentKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit AnimatedNavigationContent$lambda$22;
                                AnimatedNavigationContent$lambda$22 = AnimatedNavigationContentKt.AnimatedNavigationContent$lambda$22(currentState, list6, list4, function03, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                return AnimatedNavigationContent$lambda$22;
                            }
                        });
                        return;
                    }
                    return;
                }
                function02 = function0;
                if ((i & 24576) == 0) {
                }
                i6 = i3;
                if (startRestartGroup.shouldExecute((i6 & 9363) == 9362, i6 & 1)) {
                }
                final List list62 = list3;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            function02 = function0;
            if ((i & 24576) == 0) {
            }
            i6 = i3;
            if (startRestartGroup.shouldExecute((i6 & 9363) == 9362, i6 & 1)) {
            }
            final List list622 = list3;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        list3 = list;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        function02 = function0;
        if ((i & 24576) == 0) {
        }
        i6 = i3;
        if (startRestartGroup.shouldExecute((i6 & 9363) == 9362, i6 & 1)) {
        }
        final List list6222 = list3;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final <T> T AnimatedNavigationContent$lambda$1(MutableState<T> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T AnimatedNavigationContent$lambda$4(MutableState<T> mutableState) {
        return mutableState.getValue();
    }

    private static final AnimationType AnimatedNavigationContent$lambda$7(MutableState<AnimationType> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedNavigationContent$lambda$11$lambda$10(List list, MutableState mutableState) {
        list.clear();
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedNavigationContent$lambda$13$lambda$12(List list, Function0 function0, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        if (list.isEmpty()) {
            if (function0 == null) {
                return null;
            }
            function0.invoke();
            return Unit.INSTANCE;
        }
        Object remove = list.remove(list.size() - 1);
        mutableState.setValue(remove);
        mutableState2.setValue(remove);
        mutableState3.setValue(AnimationType.Backward);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> boolean AnimatedNavigationContent$classMatch(T t, T t2) {
        return t.getClass() == t2.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> boolean AnimatedNavigationContent$isInFadeStates(List<? extends KClass<? extends T>> list, T t) {
        List<? extends KClass<? extends T>> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual((KClass) it.next(), Reflection.getOrCreateKotlinClass(t.getClass()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> boolean AnimatedNavigationContent$isInSkipBackStackStates(List<? extends KClass<? extends T>> list, T t) {
        List<? extends KClass<? extends T>> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual((KClass) it.next(), Reflection.getOrCreateKotlinClass(t.getClass()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedNavigationContent$lambda$18$lambda$17(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentTransform AnimatedNavigationContent$lambda$20$lambda$19(int i, MutableState mutableState, AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        int i2 = WhenMappings.$EnumSwitchMapping$0[AnimatedNavigationContent$lambda$7(mutableState).ordinal()];
        if (i2 == 1) {
            return AnimatedContentKt.togetherWith(AnimatedContentTransitionScope.m428slideIntoContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m441getLeftDKzdypw(), AnimationSpecKt.tween$default(i, 0, null, 6, null), null, 4, null), AnimatedContentTransitionScope.m429slideOutOfContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m441getLeftDKzdypw(), AnimationSpecKt.tween$default(i, 0, null, 6, null), null, 4, null));
        }
        if (i2 == 2) {
            return AnimatedContentKt.togetherWith(AnimatedContentTransitionScope.m428slideIntoContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m442getRightDKzdypw(), AnimationSpecKt.tween$default(i, 0, null, 6, null), null, 4, null), AnimatedContentTransitionScope.m429slideOutOfContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m442getRightDKzdypw(), AnimationSpecKt.tween$default(i, 0, null, 6, null), null, 4, null));
        }
        if (i2 == 3) {
            return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(i, 0, null, 6, null), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(i, 0, null, 6, null), 0.0f, 2, null));
        }
        if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(0, 0, null, 6, null), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(0, 0, null, 6, null), 0.0f, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedNavigationContent$lambda$21(Function4 function4, Function0 function0, int i, AnimatedContentScope AnimatedContent, Object targetState, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        ComposerKt.sourceInformation(composer, "CN(targetState)113@4545L32:AnimatedNavigationContent.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1592948094, i2, -1, "com.moneyfarm.ds.composables.AnimatedNavigationContent.<anonymous> (AnimatedNavigationContent.kt:113)");
        }
        function4.invoke(targetState, function0, composer, Integer.valueOf((i & 8) | ((i2 >> 3) & 14)));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
