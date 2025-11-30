package com.moneyfarm.sections.account.pension;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.pullrefresh.PullRefreshIndicatorKt;
import androidx.compose.material.pullrefresh.PullRefreshKt;
import androidx.compose.material.pullrefresh.PullRefreshState;
import androidx.compose.material.pullrefresh.PullRefreshStateKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.ds.composables.InboxConversationsKt;
import com.moneyfarm.i18n.MfStringUtils;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ConversationScreen.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u001aT\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"ConversationScreen", "", "conversations", "", "Lcom/moneyfarm/domain/entities/pension/PensionConversationEntity;", "isRefreshing", "", "onRefresh", "Lkotlin/Function0;", "onItemClick", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "conversation", "(Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "shimmerIndex", "", "refreshing"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ConversationScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationScreen$lambda$15(List list, boolean z, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        ConversationScreen(list, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r12v25 */
    public static final void ConversationScreen(final List<PensionConversationEntity> conversations, final boolean z, final Function0<Unit> onRefresh, final Function1<? super PensionConversationEntity, Unit> onItemClick, Composer composer, final int i) {
        int i2;
        final MutableIntState mutableIntState;
        int i3;
        String str;
        ?? r12;
        ConversationScreenKt$ConversationScreen$1$1 conversationScreenKt$ConversationScreen$1$1;
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        Composer startRestartGroup = composer.startRestartGroup(-722953389);
        ComposerKt.sourceInformation(startRestartGroup, "C(ConversationScreen)N(conversations,isRefreshing,onRefresh,onItemClick)28@1353L34,30@1434L34,34@1576L72,32@1497L157,40@1689L134,40@1660L163,47@1829L1101:ConversationScreen.kt#8reoby");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(conversations) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onRefresh) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onItemClick) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-722953389, i2, -1, "com.moneyfarm.sections.account.pension.ConversationScreen (ConversationScreen.kt:27)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1026503413, "CC(remember):ConversationScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(-1);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableIntState mutableIntState2 = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1026506005, "CC(remember):ConversationScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            boolean ConversationScreen$lambda$4 = ConversationScreen$lambda$4(mutableState);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1026510587, "CC(remember):ConversationScreen.kt#9igjgp");
            boolean z2 = (i2 & 896) == 256;
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.account.pension.ConversationScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ConversationScreen$lambda$7$lambda$6;
                        ConversationScreen$lambda$7$lambda$6 = ConversationScreenKt.ConversationScreen$lambda$7$lambda$6(Function0.this, mutableState);
                        return ConversationScreen$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            PullRefreshState m2656rememberPullRefreshStateUuyPYSY = PullRefreshStateKt.m2656rememberPullRefreshStateUuyPYSY(ConversationScreen$lambda$4, (Function0) rememberedValue3, 0.0f, 0.0f, startRestartGroup, 0, 12);
            Boolean valueOf = Boolean.valueOf(z);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1026514265, "CC(remember):ConversationScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(conversations);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                mutableIntState = mutableIntState2;
                i3 = i2;
                str = "CC(remember):ConversationScreen.kt#9igjgp";
                r12 = 0;
                conversationScreenKt$ConversationScreen$1$1 = new ConversationScreenKt$ConversationScreen$1$1(conversations, 50L, mutableIntState, null);
                startRestartGroup.updateRememberedValue(conversationScreenKt$ConversationScreen$1$1);
            } else {
                i3 = i2;
                str = "CC(remember):ConversationScreen.kt#9igjgp";
                r12 = 0;
                mutableIntState = mutableIntState2;
                conversationScreenKt$ConversationScreen$1$1 = rememberedValue4;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) conversationScreenKt$ConversationScreen$1$1, startRestartGroup, (i3 >> 3) & 14);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r12);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, r12));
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -993036931, "C52@1977L772,48@1843L906,72@2759L165:ConversationScreen.kt#8reoby");
            Modifier pullRefresh$default = PullRefreshKt.pullRefresh$default(TestTagKt.testTag(Modifier.INSTANCE, "list"), m2656rememberPullRefreshStateUuyPYSY, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -586218799, str);
            boolean changedInstance2 = startRestartGroup.changedInstance(conversations) | ((i3 & b.p) == 32) | ((i3 & 7168) == 2048);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function1() { // from class: com.moneyfarm.sections.account.pension.ConversationScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ConversationScreen$lambda$14$lambda$13$lambda$12;
                        ConversationScreen$lambda$14$lambda$13$lambda$12 = ConversationScreenKt.ConversationScreen$lambda$14$lambda$13$lambda$12(conversations, z, onItemClick, mutableIntState, (LazyListScope) obj);
                        return ConversationScreen$lambda$14$lambda$13$lambda$12;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyDslKt.LazyColumn(pullRefresh$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue5, startRestartGroup, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            PullRefreshIndicatorKt.m2650PullRefreshIndicatorjB83MbM(ConversationScreen$lambda$4(mutableState), m2656rememberPullRefreshStateUuyPYSY, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0L, 0L, false, startRestartGroup, PullRefreshState.$stable << 3, 56);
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
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.pension.ConversationScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ConversationScreen$lambda$15;
                    ConversationScreen$lambda$15 = ConversationScreenKt.ConversationScreen$lambda$15(conversations, z, onRefresh, onItemClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ConversationScreen$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ConversationScreen$lambda$1(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final boolean ConversationScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ConversationScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationScreen$lambda$7$lambda$6(Function0 function0, MutableState mutableState) {
        ConversationScreen$lambda$5(mutableState, true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationScreen$lambda$14$lambda$13$lambda$12(final List list, final boolean z, final Function1 function1, final MutableIntState mutableIntState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function2 function2 = new Function2() { // from class: com.moneyfarm.sections.account.pension.ConversationScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Object ConversationScreen$lambda$14$lambda$13$lambda$12$lambda$9;
                ConversationScreen$lambda$14$lambda$13$lambda$12$lambda$9 = ConversationScreenKt.ConversationScreen$lambda$14$lambda$13$lambda$12$lambda$9(((Integer) obj).intValue(), (PensionConversationEntity) obj2);
                return ConversationScreen$lambda$14$lambda$13$lambda$12$lambda$9;
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.account.pension.ConversationScreenKt$ConversationScreen$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function2.this.invoke(Integer.valueOf(i), list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.account.pension.ConversationScreenKt$ConversationScreen$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                list.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.account.pension.ConversationScreenKt$ConversationScreen$lambda$14$lambda$13$lambda$12$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
            
                if (r13 <= r15) goto L33;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
            
                r3 = false;
             */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x006f, code lost:
            
                r3 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x006d, code lost:
            
                if (r13 > r15) goto L33;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                int ConversationScreen$lambda$1;
                boolean z2;
                int ConversationScreen$lambda$12;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final PensionConversationEntity pensionConversationEntity = (PensionConversationEntity) list.get(i);
                composer.startReplaceGroup(1910790928);
                ComposerKt.sourceInformation(composer, "CN(index,conversation)*66@2653L72,60@2273L452:ConversationScreen.kt#8reoby");
                if (z) {
                    ConversationScreen$lambda$12 = ConversationScreenKt.ConversationScreen$lambda$1(mutableIntState);
                } else {
                    ConversationScreen$lambda$1 = ConversationScreenKt.ConversationScreen$lambda$1(mutableIntState);
                }
                int i4 = R.drawable.ic_adviser_inbox;
                String formatDateTimeShortMonthNoSeconds = MfStringUtils.INSTANCE.formatDateTimeShortMonthNoSeconds(pensionConversationEntity.getUpdatedAt());
                if (formatDateTimeShortMonthNoSeconds == null) {
                    formatDateTimeShortMonthNoSeconds = "";
                }
                String str = formatDateTimeShortMonthNoSeconds;
                String subject = pensionConversationEntity.getSubject();
                boolean z3 = pensionConversationEntity.getUnreadMessages() > 0;
                ComposerKt.sourceInformationMarkerStart(composer, -2016554112, "CC(remember):ConversationScreen.kt#9igjgp");
                boolean changed = composer.changed(function1) | composer.changedInstance(pensionConversationEntity);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function1 function12 = function1;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.account.pension.ConversationScreenKt$ConversationScreen$2$1$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function12.invoke(pensionConversationEntity);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                InboxConversationsKt.ConversationItem(z2, i4, str, subject, z3, (Function0) rememberedValue, composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ConversationScreen$lambda$14$lambda$13$lambda$12$lambda$9(int i, PensionConversationEntity item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getId();
    }
}
